package com.persagy.apccontrol.basic.structure.cache.enumeration;

import com.persagy.validate.utility.enumeration.base.BaseEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.jspecify.annotations.NonNull;

/**
 * 缓存对象关系主体所在的一端。
 *
 * <p>RWD 物理关系有 from/to 两端，{@code cache_object_rel} 用 {@code object_id} 承载 from、
 * {@code rel_object_id} 承载 to。调用方声明关系主体时，必须同时声明主体站在哪一端：
 * 只有知道方向，才能确定「向哪个方向反查目标」以及「按哪一列做整片删除」。</p>
 *
 * @author JiYinchuan
 * @since v7.261001.0
 */
@Getter
@AllArgsConstructor
public enum CacheObjectRelSubjectSideEnum implements BaseEnum<String> {

    /**
     * 主体位于关系的 {@code objFrom} 端，例如「设备所在空间」中的设备。
     */
    FROM("FROM", "关系起点"),

    /**
     * 主体位于关系的 {@code objTo} 端，例如「设备所在空间」中的空间。
     */
    TO("TO", "关系终点");

    /**
     * 枚举值。
     *
     * @since v7.261001.0
     */
    private final String value;

    /**
     * 枚举说明。
     *
     * @since v7.261001.0
     */
    private final String reasonPhrase;

    @Override
    public @NonNull String value() {
        return this.value;
    }

    /**
     * 内部关系写入枚举，不对外展示，直接返回中文说明而不走国际化资源。
     *
     * @return 枚举说明
     * @since v7.261001.0
     */
    @Override
    public @NonNull String getReasonPhrase() {
        return this.reasonPhrase;
    }
}
