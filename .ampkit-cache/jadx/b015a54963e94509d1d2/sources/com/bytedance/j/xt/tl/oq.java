package com.bytedance.j.xt.tl;

/* JADX INFO: loaded from: classes2.dex */
public final class oq {
    public static void j(String str) {
        if (com.bytedance.j.xt.tl.up().m()) {
            com.bytedance.sdk.component.utils.vl.j("npth", str);
        }
    }

    public static void xt(Throwable th) {
        if (com.bytedance.j.xt.tl.up().m()) {
            com.bytedance.sdk.component.utils.vl.xt("npth", "NPTH Catch Error", th);
        }
    }

    public static void j(Throwable th) {
        if (com.bytedance.j.xt.tl.up().m()) {
            com.bytedance.sdk.component.utils.vl.cw("npth", "NPTH Catch Error", th);
        }
    }
}
