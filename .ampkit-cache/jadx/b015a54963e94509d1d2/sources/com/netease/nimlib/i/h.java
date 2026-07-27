package com.netease.nimlib.i;

import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes4.dex */
public final class h {
    static Object a(Class<?> cls) {
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new g());
    }
}
