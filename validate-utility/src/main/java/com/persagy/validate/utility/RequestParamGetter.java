package com.persagy.validate.utility;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.validate.ConditionValidator;

import java.util.Map;

/**
 * 请求参数获取入口类
 *
 * <p>该类为当前组件请求参数获取核心入口类
 * <p>使用介绍: 该类通过构建 {@link DataSource} 初始化数据源, 初始化后即可选择 {@link DataSource} 中支持的请求参数类型,
 * 最后将会由 {@link Provider} 调用 {@link com.persagy.validate.utility.getter.GetterProvider} 中支持的请求参数获取方法
 * <hr>
 * <p>使用须知:
 * <p><b>Tip1: </b>每个 {@code get...}方法都可以指定其自定义校验方式, 当校验表达式返回 {@code false} 时则校验不通过</p>
 * <p><b>Tip2: </b>获取不为空的方法区别在于 {@code getNotNull()} 与 {@code getNotEmpty()} 中,
 * {@code getNotNull()} 判断的是 {@code null}, {@code getNotEmpty()} 判断的是 {@code null} 和 [空],
 * 当参数类型为 {@code String} 或 {@code List} 时尤为重要 (大多数情况下我们更推荐使用 {@code getNotEmpty()},
 * 因为我们更想得到非 {@code null} 且非空的数据, 在这种情况下实际使用中可以只使用 {@code getNotEmpty()} 方法避免混淆,
 * 仅在需要判断 {@code null} 的情况下再使用 {@code getNotNull})</p>
 * <p><b>Top3: </b>目前支持的请求参数类型有
 * {@code Boolean} / {@code String} / {@code Integer} / {@code Long}
 * / {@code Date} / {@code LocalDateTime} / {@code LocalDate} / {@code LocalTime}
 * / {@code Json} / {@code BaseEnum} / {@code Enum} / {@code BigDecimal}
 * / {@code Object} / {@code List} / {@code Map}</p>
 * <p><b>Tip4: </b>当请求参数类型为 {@code List} 或 {@code Map} 时如果校验失败则会返回大小为 {@code 0} 的空集合或键值对, 不会返回 {@code null} 值</p>
 * <p><b>Tip5: </b>当请求参数接收类型为自定义类时可在数据类型后添加 {@link Provider#validate(Class[])} 方法,
 * 用于注解式校验 (用法与 [spring-boot-starter-validation] 验证组件一致),
 * 支持注解可参考 {@code javax.validation.constraints} 包下的注解, 也可自定义注解</p>
 * <p>代码说明 (以 {@code String} 类型为例):</p>
 * <pre>
 *     // source: Map的实现类
 *     // key: source/Map 中的键
 *
 *     RequestParamGetter.map(source, key).stringValue().get();
 *     RequestParamGetter.map(source, key).stringValue().getNotNull();
 *     RequestParamGetter.map(source, key).stringValue().getNotEmpty();
 *     RequestParamGetter.map(source, key).stringValue().getNotEmpty();
 *
 *     RequestParamGetter.map(source, key).stringValue().get(Condition.of("参数不能为空", StringUtils::isNotBlank));
 *     RequestParamGetter.map(source, key).stringValue().get(
 *         Condition.of("参数不能为空", StringUtils::isNotBlank),
 *         Condition.of("参数必须以 [abc] 开头", value -&gt; value.startsWith("abc"))
 *     );
 *     RequestParamGetter.map(source, key).stringValue().getNotEmpty();
 *     RequestParamGetter.map(source, key).stringValue().getNotEmpty(Condition.of("参数必须以 [abc] 开头", value -&gt; value.startsWith("abc"));
 *
 *     // Validate验证示例, 假如自定义类名称为 [UserQuery], 自定义分组为 [Group] 类, 内部有 [Insert] 类与 [Update] 类
 *     RequestParamGetter.map(source, key).listValue(UserQuery.class).validate().getNotEmpty();
 *     RequestParamGetter.map(source, key).listValue(UserQuery.class).validate(Group.Insert.class).getNotEmpty();
 *     RequestParamGetter.map(source, key).listValue(UserQuery.class).validate(Group.Insert.class, Group.Update.class).getNotEmpty();
 * </pre>
 * <hr>
 * <p><b>Note: </b>更多详细的使用方法请查看 {@link com.persagy.validate.utility.getter.GetterProvider} 的相关实现</p>
 *
 * @author JiYinchuan
 * @see com.persagy.validate.utility.parser.BaseParser
 * @see com.persagy.validate.utility.getter.GetterProvider
 * @see ConditionValidator
 * @see com.persagy.validate.utility.validate.HibernateValidator
 * @see DataSource
 * @see Provider
 * @since 1.1.0
 */
public class RequestParamGetter {

    /**
     * 构造器
     *
     * @since 1.1.0
     */
    private RequestParamGetter() {
    }

    /**
     * 根据 Map 构建请求参数获取数据源类
     *
     * @param source 数据源键值对
     * @param key    数据源的键
     * @return 数据源类
     * @since 1.1.0
     */
    @SuppressWarnings("rawtypes")
    public static DataSource map(@NonNull final Map source, @NonNull final String key) {
        return new DataSource(source, key);
    }
}
