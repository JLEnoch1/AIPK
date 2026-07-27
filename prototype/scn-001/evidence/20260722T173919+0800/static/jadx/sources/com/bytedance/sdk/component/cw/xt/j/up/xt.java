package com.bytedance.sdk.component.cw.xt.j.up;

/* JADX INFO: loaded from: classes2.dex */
public enum xt {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8);

    public final int ae;

    xt(int i) {
        this.ae = i;
    }

    public static xt j(int i) {
        try {
            for (xt xtVar : values()) {
                if (xtVar.ae == i) {
                    return xtVar;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
