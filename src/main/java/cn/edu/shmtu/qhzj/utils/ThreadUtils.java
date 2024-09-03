package cn.edu.shmtu.qhzj.utils;

import io.netty.util.concurrent.FastThreadLocal;

public class ThreadUtils {
    private static final FastThreadLocal THREAD_LOCAL = new FastThreadLocal();

    public static <T> T get() {
        return (T) THREAD_LOCAL.get();
    }

    public static void set(Object object) {
        THREAD_LOCAL.set(object);
    }

    public static void remove() {
        THREAD_LOCAL.remove();
    }
}
