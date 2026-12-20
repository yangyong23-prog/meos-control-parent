package com.persagy.apccontrol.basic.utils;

import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 　　* @author weiyizhong
    * @Company yushu.biz
　　 * @date 2025/3/24 18:33
　　 * @description: List集合的拷贝
*/

public class BeanListCopyUtil {


    @FunctionalInterface
    public interface BeanCopyUtilCallBack<S, T> {
        void callBack(S t, T s);
    }


    /**
     * 支持递归深度拷贝的工具方法
     *
     * @param sources 源数据列表
     * @param target  目标类构造器
     * @param childGetter 获取子节点的方法引用 (源对象 -> 子节点列表)
     * @param childSetter 设置子节点的方法引用 (目标对象, 子节点列表) -> void
     * @param <S> 源类型
     * @param <T> 目标类型
     * @return 拷贝后的列表
     */
    public static <S, T> List<T> deepCopyListProperties(
            List<S> sources,
            Supplier<T> target,
            Function<S, List<S>> childGetter,
            BiConsumer<T, List<T>> childSetter) {

        if (sources == null || sources.isEmpty()) {
            return new ArrayList<>();
        }

        List<T> list = new ArrayList<>(sources.size());
        for (S source : sources) {
            T t = target.get();
            BeanUtils.copyProperties(source, t);
            list.add(t);

            // 递归处理子节点
            List<S> children = childGetter.apply(source);
            if (children != null && !children.isEmpty()) {
                List<T> copiedChildren = deepCopyListProperties(children, target, childGetter, childSetter);
                childSetter.accept(t, copiedChildren);
            }
        }
        return list;
    }
}


