package com.persagy.apccontrol.basic.config.xxljob;

import com.persagy.apccontrol.basic.executor.log.LogComponent;
import com.persagy.apccontrol.basic.utils.JSONArray;
import com.persagy.apccontrol.basic.utils.JSONObject;
import com.persagy.framework.common.exception.BusinessException;
import jakarta.annotation.Resource;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.*;


/**
 * xxl-job 调度中心控制台接口封装（适配 xxl-job-admin 3.5.0）。
 * <p>
 * 3.x 的 OpenAPI 只有新增/更新/删除/启停/触发，没有按执行器查询任务的接口，
 * 所以仍沿用控制台接口（登录 Cookie）。与 2.x 的差异：
 * <ul>
 *     <li>登录 {@code /login} → {@code /auth/doLogin}，Cookie 为 {@code xxl_job_login_token}，默认 7 天有效，过期自动重登；</li>
 *     <li>返回体 {@code {code:200, msg, data}}，分页数据在 {@code data.data}；</li>
 *     <li>任务描述字段 {@code jobDesc} → {@code name}，执行器标题 {@code title} → {@code name}；</li>
 *     <li>{@code /jobinfo/add} → {@code /jobinfo/insert}，{@code /jobinfo/remove} → {@code /jobinfo/delete}，删除/启停按 {@code ids[]}；</li>
 *     <li>执行器（jobgroup）带 accessToken，执行器注册与调度都按执行器上的 accessToken 校验。</li>
 * </ul>
 *
 * @author yuyao
 * @date 2022/9/11 15:58
 */
@Component
@Data
public class XxlJobUtil implements LogComponent {

    private static final String XXLJOB_LOGIN = "/auth/doLogin";
    private static final String XXLJOB_JOBGROUP_PAGELIST = "/jobgroup/pageList";
    private static final String XXLJOB_JOBGROUP_INSERT = "/jobgroup/insert";
    private static final String XXLJOB_JOBGROUP_UPDATE = "/jobgroup/update";
    private static final String XXLJOB_STOP = "/jobinfo/stop";
    private static final String XXLJOB_ADD = "/jobinfo/insert";
    private static final String XXLJOB_START = "/jobinfo/start";
    private static final String XXLJOB_REMOVE = "/jobinfo/delete";
    private static final String XXLJOB_UPDATE = "/jobinfo/update";
    private static final String XXLJOB_TRIGGER = "/jobinfo/trigger";
    private static final String XXLJON_JOBINFO_PAGELIST = "/jobinfo/pageList";

    /** 3.x 成功码 */
    private static final int CODE_SUCCESS = 200;
    /** 单个执行器下任务数远小于该值，一页取完 */
    private static final int PAGE_SIZE_ALL = 1000;

    private volatile String cookie;
    /** ys-cloud 不再提供 RestTemplate Bean，这里自建一个只给调度中心用的客户端 */
    private final RestTemplate restTemplate = buildRestTemplate();
    @Resource
    private XxlJobConfig xxlJobConfig;

    @Override
    public String logTag() {
        return "XxlJobUtil";
    }

    /**
     * 新增job，成功时 {@code data} 为新任务 ID
     */
    public JSONObject addJob(LinkedMultiValueMap<String, Object> map) {
        return doPost(XXLJOB_ADD, map);
    }

    /**
     * 新增执行器（自动注册，带 accessToken）
     */
    public JSONObject addGroup() {
        LinkedMultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
        map.add("appname", xxlJobConfig.getAppname());
        map.add("name", groupName());
        map.add("addressType", 0);
        map.add("addressList", "");
        map.add("accessToken", xxlJobConfig.getAccessToken());
        return doPost(XXLJOB_JOBGROUP_INSERT, map);
    }

    /**
     * 执行器已存在但 accessToken 与本服务配置不一致时，执行器注册会被调度中心拒绝，这里改成本服务的 accessToken。
     */
    public void ensureGroupAccessToken(JSONObject group) {
        String expected = xxlJobConfig.getAccessToken();
        if (StringUtils.isBlank(expected) || expected.equals(group.getString("accessToken"))) {
            return;
        }
        LinkedMultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
        map.add("id", group.getInteger("id"));
        map.add("appname", group.getString("appname"));
        map.add("name", StringUtils.defaultIfBlank(group.getString("name"), groupName()));
        map.add("addressType", group.getIntValue("addressType"));
        map.add("addressList", StringUtils.defaultString(group.getString("addressList")));
        map.add("accessToken", expected);
        doPost(XXLJOB_JOBGROUP_UPDATE, map);
        logInstance().warn("执行器 accessToken 与配置不一致，已按 xxl.job.accessToken 更新",
                Pair.of("appname", group.getString("appname")));
    }

    /**
     * 更新job
     */
    public JSONObject updateJob(LinkedMultiValueMap<String, Object> map) {
        return doPost(XXLJOB_UPDATE, map);
    }

    /**
     * 删除任务
     */
    public JSONObject removeJob(Integer id) {
        return doPost(XXLJOB_REMOVE, ids(id));
    }

    /**
     * 开始任务
     */
    public JSONObject startJob(Integer id) {
        return doPost(XXLJOB_START, ids(id));
    }

    /**
     * 停止任务
     */
    public JSONObject stopJob(Integer id) {
        return doPost(XXLJOB_STOP, ids(id));
    }

    /**
     * 执行任务
     */
    public JSONObject triggerJob(Integer id, String executorParam) {
        MultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
        map.add("id", id);
        map.add("executorParam", StringUtils.defaultString(executorParam));
        map.add("addressList", "");
        return doPost(XXLJOB_TRIGGER, map);
    }

    /**
     * 请求调度中心；未登录或登录过期（返回非 JSON 或非 200）时重新登录并重试一次。
     * 返回体 {@code code != 200} 时抛出业务异常。
     */
    public JSONObject doPost(String path, MultiValueMap<String, Object> map) {
        if (StringUtils.isBlank(cookie)) {
            login();
        }
        JSONObject body = post(path, map);
        if (body == null || body.getIntValue("code") != CODE_SUCCESS) {
            login();
            body = post(path, map);
        }
        if (body == null || body.getIntValue("code") != CODE_SUCCESS) {
            String msg = body == null ? "非 JSON 返回" : body.getString("msg");
            throw new BusinessException("访问xxlJob失败", "访问xxlJob失败: " + path + " " + msg);
        }
        return body;
    }

    private @Nullable JSONObject post(String path, MultiValueMap<String, Object> map) {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.COOKIE, cookie);
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        logInstance().info("请求xxlJob", Pair.of("path", path));
        try {
            ResponseEntity<String> entity = restTemplate.postForEntity(
                    xxlJobConfig.getAdminAddresses() + path, new HttpEntity<>(map, headers), String.class);
            String text = entity.getBody();
            if (!entity.getStatusCode().is2xxSuccessful() || text == null || !text.trim().startsWith("{")) {
                return null;
            }
            return JSONObject.parseObject(text);
        } catch (RestClientException e) {
            logInstance().warn("请求xxlJob失败", e);
            return null;
        }
    }


    /**
     * 登录xxl-job获取cookie
     */
    public synchronized String login() {
        MultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
        map.add("userName", xxlJobConfig.getUsername());
        map.add("password", xxlJobConfig.getPassword());
        map.add("ifRemember", "on");
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        ResponseEntity<String> entity = restTemplate.postForEntity(
                xxlJobConfig.getAdminAddresses() + XXLJOB_LOGIN, new HttpEntity<>(map, headers), String.class);
        JSONObject body = entity.getBody() == null ? null : JSONObject.parseObject(entity.getBody());
        List<String> cookies = entity.getHeaders().get(HttpHeaders.SET_COOKIE);
        if (body == null || body.getIntValue("code") != CODE_SUCCESS || CollectionUtils.isEmpty(cookies)) {
            throw new BusinessException("登录xxlJob失败", "登录xxlJob失败: "
                    + (body == null ? "无返回" : body.getString("msg")));
        }
        StringBuilder tmpcookies = new StringBuilder();
        for (String c : cookies) {
            // 只取 name=value，去掉 Path/Max-Age 等属性
            tmpcookies.append(c.split(";", 2)[0]).append("; ");
        }
        cookie = tmpcookies.toString();
        return cookie;
    }

    /**
     * 按 appname 查询执行器，不存在返回 null
     */
    public @Nullable JSONObject getJobGroupByAppName() {
        MultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
        map.add("appname", xxlJobConfig.getAppname());
        map.add("offset", 0);
        map.add("pagesize", PAGE_SIZE_ALL);
        for (Object datum : pageData(doPost(XXLJOB_JOBGROUP_PAGELIST, map))) {
            JSONObject jo = (JSONObject) datum;
            if (xxlJobConfig.getAppname().equals(jo.getString("appname"))) {
                return jo;
            }
        }
        return null;
    }

    /**
     * 根据appname获取id
     */
    public @Nullable String getJobGroupIdByAppName() {
        JSONObject group = getJobGroupByAppName();
        return group == null ? null : group.getString("id");
    }

    /**
     * 根据appname获取id列表
     */
    public List<Integer> getTaskIdsByAppName() {
        List<Integer> taskIds = new ArrayList<>();
        for (Object datum : listJobs("", "")) {
            taskIds.add(((JSONObject) datum).getInteger("id"));
        }
        return taskIds;
    }

    /**
     * 根据appname获取 handler → 任务ID
     */
    public Map<String, Integer> getTaskByAppName() {
        Map<String, Integer> taskIds = new HashMap<>();
        for (Object datum : listJobs("", "")) {
            JSONObject jo = (JSONObject) datum;
            taskIds.put(jo.getString("executorHandler"), jo.getInteger("id"));
        }
        return taskIds;
    }

    /**
     * 根据 handler 获取任务，只返回第一个
     */
    public @Nullable JSONObject getJobInfoByJobExecutorHandler(String executorHandler) {
        for (Object datum : listJobs("", executorHandler)) {
            JSONObject jo = (JSONObject) datum;
            if (executorHandler.equals(jo.getString("executorHandler"))) {
                return jo;
            }
        }
        return null;
    }

    /**
     * 根据任务描述（3.x 字段名 name）获取任务
     */
    public @Nullable JSONObject getJobInfoByJobDesc(String desc) {
        for (Object datum : listJobs(desc, "")) {
            JSONObject jo = (JSONObject) datum;
            if (desc.equals(jo.getString("name"))) {
                return jo;
            }
        }
        return null;
    }

    /**
     * 通过jobdesc获取任务id
     */
    public @Nullable Integer getJobInfoIdByJobDesc(String desc) {
        JSONObject jobInfoByJobDesc = getJobInfoByJobDesc(desc);
        if (jobInfoByJobDesc == null || jobInfoByJobDesc.get("id") == null) {
            return null;
        }
        return jobInfoByJobDesc.getInteger("id");
    }

    private JSONArray listJobs(String name, String executorHandler) {
        String jobGroup = getJobGroupIdByAppName();
        if (StringUtils.isBlank(jobGroup)) {
            throw new BusinessException("获取执行器失败", "获取执行器失败");
        }
        MultiValueMap<String, Object> params = new LinkedMultiValueMap<>();
        params.add("jobGroup", jobGroup);
        params.add("triggerStatus", -1);
        params.add("name", name);
        params.add("executorHandler", executorHandler);
        params.add("author", "");
        params.add("offset", 0);
        params.add("pagesize", PAGE_SIZE_ALL);
        return pageData(doPost(XXLJON_JOBINFO_PAGELIST, params));
    }

    private static JSONArray pageData(JSONObject body) {
        JSONObject page = body.getJSONObject("data");
        JSONArray data = page == null ? null : page.getJSONArray("data");
        return data == null ? new JSONArray() : data;
    }

    private static MultiValueMap<String, Object> ids(Integer id) {
        MultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
        map.add("ids[]", id);
        return map;
    }

    private static RestTemplate buildRestTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(5));
        factory.setReadTimeout(Duration.ofSeconds(30));
        return new RestTemplate(factory);
    }

    private String groupName() {
        return StringUtils.defaultIfBlank(xxlJobConfig.getTitle(), xxlJobConfig.getAppname());
    }
}
