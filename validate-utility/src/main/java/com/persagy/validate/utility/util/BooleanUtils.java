package com.persagy.validate.utility.util;

/**
 * 布尔工具类, 仅作为框架内部使用
 *
 * <p>完整使用推荐<a href="https://commons.apache.org/proper/commons-lang/">Apache's Commons Lang</a>
 *
 * @author JiYinchuan
 * @since 1.3.0
 */
public class BooleanUtils {

    /**
     * 检查布尔值是否为 {@code true}
     *
     * <pre>
     *   BooleanUtils.isTrue(Boolean.TRUE)  = true
     *   BooleanUtils.isTrue(Boolean.FALSE) = false
     *   BooleanUtils.isTrue(null)          = false
     * </pre>
     *
     * @param bool 需要检查的布尔值, 可以为 {@code null}
     * @return 当 {@code bool} 不为 {@code null} 且为 {@code true} 时返回 {@code true}, 否则返回 {@code false}
     * @since 1.3.0
     */
    public static boolean isTrue(final Boolean bool) {
        return Boolean.TRUE.equals(bool);
    }
}
