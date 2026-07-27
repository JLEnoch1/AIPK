package com.bytedance.adsdk.ugeno.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    int ae;
    int av;
    int az;
    int g;
    boolean i;
    int jy;
    int m;
    float oq;
    float qv;
    int tl;
    int up;
    int vl;
    boolean w;
    int j = Integer.MAX_VALUE;
    int xt = Integer.MAX_VALUE;
    int cw = Integer.MIN_VALUE;
    int r = Integer.MIN_VALUE;
    List<Integer> ws = new ArrayList();

    cw() {
    }

    public int j() {
        return this.ae;
    }

    public int xt() {
        return this.tl - this.g;
    }

    void j(View view, int i, int i2, int i3, int i4) {
        xt xtVar = (xt) view.getLayoutParams();
        this.j = Math.min(this.j, (view.getLeft() - xtVar.jy()) - i);
        this.xt = Math.min(this.xt, (view.getTop() - xtVar.ws()) - i2);
        this.cw = Math.max(this.cw, view.getRight() + xtVar.az() + i3);
        this.r = Math.max(this.r, view.getBottom() + xtVar.av() + i4);
    }
}
