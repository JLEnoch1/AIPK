package com.bytedance.sdk.component.m.cw.j.xt;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.m.w;

/* JADX INFO: loaded from: classes2.dex */
public class r implements w {
    private final w j;
    private final com.bytedance.sdk.component.m.cw.j.xt xt;

    public r(w wVar) {
        this(wVar, null);
    }

    public r(w wVar, com.bytedance.sdk.component.m.cw.j.xt xtVar) {
        this.j = wVar;
        this.xt = xtVar;
    }

    @Override // com.bytedance.sdk.component.m.j
    public boolean xt(String str) {
        return this.j.xt(str);
    }

    @Override // com.bytedance.sdk.component.m.j
    public boolean j(String str, Bitmap bitmap) {
        return this.j.j(str, bitmap);
    }

    @Override // com.bytedance.sdk.component.m.j
    public Bitmap j(String str) {
        return this.j.j(str);
    }

    @Override // com.bytedance.sdk.component.m.j
    public void j(double d) {
        this.j.j(d);
    }
}
