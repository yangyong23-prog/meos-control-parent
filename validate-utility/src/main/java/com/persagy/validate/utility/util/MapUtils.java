package com.persagy.validate.utility.util;

import java.util.Map;

/**
 * Map工具类, 仅作为框架内部使用
 *
 * <p>完整使用推荐<a href="https://commons.apache.org/proper/commons-collections/">Apache's Commons Collections</a>
 *
 * @author JiYinchuan
 * @since 1.3.0
 */
public class MapUtils {

    /**
     * 检查Map是否为空
     *
     * @param map 需要检查的mMap, 可以为 {@code null}
     * @return 当 {@code map} 为 {@code null} 或为空时返回 {@code true}, 否则返回 {@code false}
     * @since 1.3.0
     */
    public static boolean isEmpty(final Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    /**
     * 检查Map是否不为空
     *
     * @param map 需要检查的mMap, 可以为 {@code null}
     * @return 当 {@code map} 为不 {@code null} 且不为空时返回 {@code true}, 否则返回 {@code false}
     * @since 1.3.0
     */
    public static boolean isNotEmpty(final Map<?, ?> map) {
        return !MapUtils.isEmpty(map);
    }
}
