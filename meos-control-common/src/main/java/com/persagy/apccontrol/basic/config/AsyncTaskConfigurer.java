package com.persagy.apccontrol.basic.config;

import com.alibaba.ttl.TtlRunnable;
import com.persagy.apccontrol.basic.executor.log.LogExecutor;
import com.persagy.apccontrol.basic.opt.OptRejectedExecutionHandler;
import com.persagy.framework.common.context.ContextUtil;
import com.persagy.framework.common.context.ThreadLocalParam;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.task.TaskExecutionAutoConfiguration;
import org.springframework.boot.autoconfigure.task.TaskExecutionProperties;
import org.springframework.boot.task.ThreadPoolTaskExecutorBuilder;
import org.springframework.boot.task.ThreadPoolTaskExecutorCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.task.TaskDecorator;
import org.springframework.scheduling.annotation.AsyncAnnotationBeanPostProcessor;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * 异步任务配置
 *
 * @author JiYinchuan
 * @see TaskExecutionProperties
 * @since v5.1.0
 */
@EnableAsync
@Configuration
public class AsyncTaskConfigurer implements AsyncConfigurer {

    private static final String LOG_TAG = "异步任务";

    /**
     * 默认 CallerRuns；opt 分支 B0：switch.opt.asyncDiscardOnFull=true 时改为丢弃并计数
     */
    public static final RejectedExecutionHandler REJECTED_EXECUTION_HANDLER =
            new OptRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

    @Autowired
    private TaskExecutionProperties properties;
    @Autowired
    private ObjectProvider<ThreadPoolTaskExecutorCustomizer> taskExecutorCustomizers;

    /**
     * 保留业务 TTL，并在调用线程执行拒绝任务时恢复其上下文。
     *
     * @return 应用异步池专用装饰器
     * @since v7.261102.0
     */
    @Bean
    public @NonNull TaskDecorator taskDecorator() {
        return runnable -> {
            ThreadLocalParam context = ContextUtil.getContextOrNull();
            ThreadLocalParam snapshot = context == null ? null : context.copy();
            Map<String, String> submittedMdc = MDC.getCopyOfContextMap();
            // opt：用具名包装类（而不是 lambda），拒绝策略需要拆包看到原始任务，判断是否有人在等它完成
            Runnable captured = Objects.requireNonNull(TtlRunnable.get(new OptRejectedExecutionHandler.WrappedRunnable(runnable) {
                @Override
                public void run() {
                    // TTL 默认按引用捕获；复制框架上下文，避免任务修改调用方对象。
                    if (snapshot == null) {
                        ContextUtil.remove();
                    } else {
                        ContextUtil.setContext(snapshot.copy());
                    }
                    if (submittedMdc == null) {
                        MDC.clear();
                    } else {
                        MDC.setContextMap(submittedMdc);
                    }
                    runnable.run();
                }
            }));
            return new OptRejectedExecutionHandler.WrappedRunnable(captured) {
                @Override
                public void run() {
                    Map<String, String> previousMdc = MDC.getCopyOfContextMap();
                    try {
                        captured.run();
                    } finally {
                        // MDC 不是 TTL；必须在 TTL 自身的 trace 清理完成后恢复。
                        if (previousMdc == null) {
                            MDC.clear();
                        } else {
                            MDC.setContextMap(previousMdc);
                        }
                    }
                }
            };
        };
    }

    @Bean
    public ThreadPoolTaskExecutorCustomizer taskExecutorCustomizer() {
        return taskExecutor -> taskExecutor.setRejectedExecutionHandler(REJECTED_EXECUTION_HANDLER);
    }

    @Bean({
            TaskExecutionAutoConfiguration.APPLICATION_TASK_EXECUTOR_BEAN_NAME,
            AsyncAnnotationBeanPostProcessor.DEFAULT_TASK_EXECUTOR_BEAN_NAME
    })
    @Primary
    @Override
    public Executor getAsyncExecutor() {
        TaskExecutionProperties.Pool pool = properties.getPool();
        ThreadPoolTaskExecutorBuilder builder = new ThreadPoolTaskExecutorBuilder();
        builder = builder.queueCapacity(pool.getQueueCapacity());
        builder = builder.corePoolSize(pool.getCoreSize());
        builder = builder.maxPoolSize(pool.getMaxSize());
        builder = builder.allowCoreThreadTimeOut(pool.isAllowCoreThreadTimeout());
        builder = builder.keepAlive(pool.getKeepAlive());
        TaskExecutionProperties.Shutdown shutdown = properties.getShutdown();
        builder = builder.awaitTermination(shutdown.isAwaitTermination());
        builder = builder.awaitTerminationPeriod(shutdown.getAwaitTerminationPeriod());
        builder = builder.threadNamePrefix(properties.getThreadNamePrefix());
        builder = builder.customizers(taskExecutorCustomizers.orderedStream()::iterator);
        // 框架可能额外提供 TaskDecorator，不能依赖 getIfUnique 的自动选择。
        builder = builder.taskDecorator(this.taskDecorator());
        return builder.build();
    }

    @Override
    public AsyncUncaughtExceptionHandler getAsyncUncaughtExceptionHandler() {
        return (ex, method, params) -> {
            Logger logger = LoggerFactory.getLogger(method.getClass());
            LogExecutor.instance().error(logger, LOG_TAG, "异步任务异常", ex, Arrays.asList(
                    Pair.of("method", method.getName()),
                    Pair.of("params", params)
            ));
        };
    }
}
