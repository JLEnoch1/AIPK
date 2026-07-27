package com.bytedance.pangle.up;

import com.bytedance.pangle.m;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private static m j;

    public static void cw(Runnable runnable) {
        j.cw(runnable);
    }

    public static void j(m mVar) {
        j = mVar;
    }

    public static void xt(Runnable runnable) {
        j.xt(runnable);
    }

    public static void j(Runnable runnable, boolean z) {
        if (z) {
            j(runnable);
        } else {
            xt(runnable);
        }
    }

    public static void j(Runnable runnable) {
        j.j(runnable);
    }
}
