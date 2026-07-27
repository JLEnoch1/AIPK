package com.bytedance.sdk.component.tl.xt.m;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile xt j;

    public static xt j(com.bytedance.sdk.component.tl.j.up upVar) {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new cw(new m(upVar), upVar);
                }
            }
        }
        return j;
    }
}
