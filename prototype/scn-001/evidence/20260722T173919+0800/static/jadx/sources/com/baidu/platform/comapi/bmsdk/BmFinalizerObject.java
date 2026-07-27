package com.baidu.platform.comapi.bmsdk;

/* JADX INFO: loaded from: classes2.dex */
public class BmFinalizerObject {
    private BmFinalizerObject() {
    }

    public static void a(long j) {
        if (j != 0) {
            nativeFinalizer(j);
        }
    }

    private static native void nativeFinalizer(long j);
}
