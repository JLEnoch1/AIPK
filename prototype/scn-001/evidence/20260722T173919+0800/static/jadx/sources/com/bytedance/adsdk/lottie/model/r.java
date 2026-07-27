package com.bytedance.adsdk.lottie.model;

import com.bytedance.adsdk.lottie.model.xt.av;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class r {
    private final double cw;
    private final List<av> j;
    private final String m;
    private final double r;
    private final String up;
    private final char xt;

    public r(List<av> list, char c2, double d, double d2, String str, String str2) {
        this.j = list;
        this.xt = c2;
        this.cw = d;
        this.r = d2;
        this.up = str;
        this.m = str2;
    }

    public static int j(char c2, String str, String str2) {
        return (((c2 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public int hashCode() {
        return j(this.xt, this.m, this.up);
    }

    public double xt() {
        return this.r;
    }

    public List<av> j() {
        return this.j;
    }
}
