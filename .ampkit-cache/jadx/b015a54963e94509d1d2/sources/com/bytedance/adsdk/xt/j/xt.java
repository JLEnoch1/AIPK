package com.bytedance.adsdk.xt.j;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends RuntimeException {
    public xt(String str, Throwable th) {
        super("Unable to parse expression:".concat(String.valueOf(str)), th);
    }
}
