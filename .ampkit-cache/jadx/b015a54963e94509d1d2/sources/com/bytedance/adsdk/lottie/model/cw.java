package com.bytedance.adsdk.lottie.model;

import android.graphics.Typeface;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class cw {
    private final String cw;
    private final String j;
    private final float r;
    private Typeface up;
    private final String xt;

    public cw(String str, String str2, String str3, float f) {
        this.j = str;
        this.xt = str2;
        this.cw = str3;
        this.r = f;
    }

    public String cw() {
        return this.cw;
    }

    public String j() {
        return this.j;
    }

    public Typeface r() {
        return this.up;
    }

    public String xt() {
        return this.xt;
    }

    public void j(Typeface typeface) {
        this.up = typeface;
    }
}
