package com.bytedance.sdk.openadsdk.core.component.splash.cw.j;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends j {
    private String ae;
    private int g;
    private Context m;
    private com.bytedance.sdk.openadsdk.i.cw.cw.xt oq;
    private boolean qv;
    public tl r;
    private int tl = 1;
    private m up;

    public cw(Context context, String str, m mVar, tl tlVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        this.m = context;
        this.ae = str;
        this.up = mVar;
        this.qv = mVar.up();
        this.xt = mVar.xt();
        this.r = tlVar;
        this.oq = xtVar;
    }

    public com.bytedance.sdk.openadsdk.i.cw.cw.xt ae() {
        return this.oq;
    }

    public boolean g() {
        return this.qv;
    }

    public Context getContext() {
        return this.m;
    }

    public String m() {
        return this.ae;
    }

    public m r() {
        return this.up;
    }

    public int tl() {
        return this.g;
    }

    public tl up() {
        return this.r;
    }
}
