package com.bytedance.j.xt;

import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public enum cw {
    LAUNCH("launch"),
    JAVA("java"),
    NATIVE(AMPSConstants.AdType.AD_TYPE_NATIVE),
    ANR("anr"),
    BLOCK("block"),
    ENSURE("ensure"),
    DART("dart"),
    CUSTOM_JAVA("custom_java"),
    ALL("all");

    private String oq;

    cw(String str) {
        this.oq = str;
    }

    public String j() {
        return this.oq;
    }
}
