package com.bytedance.sdk.component.j;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.j.qv;
import com.taobao.accs.common.Constants;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class oq {
    boolean ae;
    qv.xt av;
    boolean az;
    jy g;
    com.bytedance.sdk.component.jy.cw j;
    boolean m;
    ws oq;
    tl r;
    boolean tl;
    Context up;
    boolean ws;
    j xt;
    String cw = "IESJSBridge";
    String qv = Constants.KEY_HOST;
    final Set<String> vl = new LinkedHashSet();
    final Set<String> jy = new LinkedHashSet();

    oq(com.bytedance.sdk.component.jy.cw cwVar) {
        this.j = cwVar;
    }

    private void cw() {
        if ((this.j == null && !this.ws && this.xt == null) || ((TextUtils.isEmpty(this.cw) && this.j != null) || this.r == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }

    public Context getContext() {
        return this.up;
    }

    public oq j(j jVar) {
        this.xt = jVar;
        return this;
    }

    public oq xt(boolean z) {
        this.ae = z;
        return this;
    }

    public oq j(String str) {
        this.cw = str;
        return this;
    }

    public i xt() {
        cw();
        return new i(this);
    }

    public oq j(vl vlVar) {
        this.r = tl.j(vlVar);
        return this;
    }

    public oq j(boolean z) {
        this.m = z;
        return this;
    }

    public oq j() {
        this.az = true;
        return this;
    }

    oq() {
    }
}
