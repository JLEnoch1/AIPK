package com.netease.nimlib.o;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: com.netease.nimlib.o.a$a, reason: collision with other inner class name */
    public interface InterfaceC0568a<T, S> {
        S transform(T t);
    }

    public static <T> void a(@Nullable T[] tArr, @Nullable InterfaceC0568a<T, T> interfaceC0568a) {
        if (tArr == null || interfaceC0568a == null) {
            return;
        }
        for (int i = 0; i < tArr.length; i++) {
            tArr[i] = interfaceC0568a.transform(tArr[i]);
        }
    }
}
