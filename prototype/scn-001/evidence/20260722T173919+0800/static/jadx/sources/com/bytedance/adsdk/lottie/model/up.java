package com.bytedance.adsdk.lottie.model;

import com.bytedance.adsdk.lottie.ws;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class up {
    private static final up j = new up();
    private final ws<String, com.bytedance.adsdk.lottie.m> xt = new ws<>(20);

    up() {
    }

    public static up j() {
        return j;
    }

    public com.bytedance.adsdk.lottie.m j(String str) {
        if (str == null) {
            return null;
        }
        return this.xt.j(str);
    }

    public void j(String str, com.bytedance.adsdk.lottie.m mVar) {
        if (str == null) {
            return;
        }
        this.xt.j(str, mVar);
    }
}
