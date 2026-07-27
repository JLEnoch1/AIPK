package com.bytedance.adsdk.lottie.model;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private final String cw;
    public final float j;
    public final float xt;

    public m(String str, float f, float f2) {
        this.cw = str;
        this.xt = f2;
        this.j = f;
    }

    public boolean j(String str) {
        if (this.cw.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.cw.endsWith("\r")) {
            String str2 = this.cw;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
