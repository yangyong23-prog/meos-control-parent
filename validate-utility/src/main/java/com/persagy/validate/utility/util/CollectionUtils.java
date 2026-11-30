package com.persagy.validate.utility.util;

import java.util.Collection;

/**
 * 集合工具类, 仅作为框架内部使用
 *
 * <p>完整使用推荐<a href="https://commons.apache.org/proper/commons-collections/">Apache's Commons Collections</a>
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public class CollectionUtils {

    /**
     * 检查集合是否为空
     *
     * @param coll 需要检查的集合, 可以为 {@code null}
     * @return 当 {@code coll} 为 {@code null} 或为空时返回 {@code true}, 否则返回 {@code false}
     * @since 1.0.0
     */
    public static boolean isEmpty(final Collection<?> coll) {
        return coll == null || coll.isEmpty();
    }

    /**
     * 检查集合是否不为空
     *
     * @param coll 需要检查的集合, 可以为 {@code null}
     * @return 当 {@code coll} 不为 {@code null} 或不为空时返回 {@code true}, 否则返回 {@code false}
     * @since 1.0.0
     */
    public static boolean isNotEmpty(final Collection<?> coll) {
        return !isEmpty(coll);
    }
}
