package ru.thendont;

import java.lang.reflect.Proxy;

public class LoggingProxy {

    @SuppressWarnings("unchecked")
    public static <T> T createProxy(T target, Class<T> iface) {
        return (T) Proxy.newProxyInstance(
                target.getClass().getClassLoader(),
                new Class<?>[] { iface },
                new LoggingInvocationHandler(target));
    }

    public static Calculator createProxy(Calculator target) {
        return createProxy(target, Calculator.class);
    }
}