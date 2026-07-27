package com.bytedance.sdk.openadsdk.core.component.splash.cw.j;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class ae extends j {
    private int ae;
    private com.bytedance.sdk.openadsdk.i.cw.xt.xt g;
    private boolean m;
    private long oq;
    private int qv;
    private int r;
    private boolean tl;
    private String up;

    public ae() {
        this.r = -1;
        this.up = "unknown";
        this.m = false;
        this.tl = false;
        this.qv = -1;
    }

    public int ae() {
        return this.ae;
    }

    public void cw(int i) {
        this.qv = i;
    }

    public com.bytedance.sdk.openadsdk.i.cw.xt.xt g() {
        return this.g;
    }

    public void j(String str) {
        this.up = str;
    }

    public boolean m() {
        return this.m;
    }

    public int r() {
        return this.r;
    }

    public boolean tl() {
        return this.tl;
    }

    public String up() {
        return TextUtils.isEmpty(this.up) ? "unknown" : this.up;
    }

    public void xt(int i) {
        this.r = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.j.j
    public long cw() {
        return this.oq;
    }

    public void j(boolean z) {
        this.m = z;
    }

    public void r(int i) {
        this.ae = i;
    }

    public void xt(boolean z) {
        this.tl = z;
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar) {
        this.g = xtVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.j.j
    public void j(long j) {
        this.oq = j;
    }

    public ae(int i, String str, boolean z) {
        this.m = false;
        this.qv = -1;
        this.r = i;
        this.up = str;
        this.tl = z;
    }
}
