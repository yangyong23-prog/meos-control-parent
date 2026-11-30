package com.persagy.validate.utility.executor;

import org.springframework.lang.Nullable;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * 线程处理器
 *
 * @author JiYinchuan
 * @since 1.4.1
 */
public class ThreadExecutor {

    /**
     * 判断是否线程中断
     *
     * @throws InterruptedException 线程中断异常
     * @since 1.4.1
     */
    public static void ifInterruptThrow() throws InterruptedException {
        ifInterruptThrow(null, null);
    }

    /**
     * 判断是否线程中断
     *
     * @param callback 线程中断回调
     * @throws InterruptedException 线程中断异常
     * @since 1.4.1
     */
    public static void ifInterruptThrow(@Nullable Consumer<Thread> callback) throws InterruptedException {
        ifInterruptThrow(null, callback);
    }

    /**
     * 判断是否线程中断
     *
     * @param thread 线程
     * @throws InterruptedException 线程中断异常
     * @since 1.4.1
     */
    public static void ifInterruptThrow(@Nullable Thread thread) throws InterruptedException {
        ifInterruptThrow(thread, null);
    }

    /**
     * 判断是否线程中断
     *
     * @param thread   线程
     * @param callback 线程中断回调
     * @throws InterruptedException 线程中断异常
     * @since 1.4.1
     */
    public static void ifInterruptThrow(
            @Nullable Thread thread, @Nullable Consumer<Thread> callback)
            throws InterruptedException {
        if (Objects.isNull(thread)) {
            thread = Thread.currentThread();
        }
        if (thread.isInterrupted()) {
            if (Objects.nonNull(callback)) {
                callback.accept(thread);
            }
            throw new InterruptedException();
        }
    }
}
