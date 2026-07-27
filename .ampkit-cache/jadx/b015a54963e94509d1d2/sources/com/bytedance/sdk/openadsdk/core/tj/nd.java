package com.bytedance.sdk.openadsdk.core.tj;

import android.os.Bundle;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nd {
    public Bundle az;
    public int cw;
    public long g;
    public long oq;
    public long qv;
    public int r;
    public String xt;
    private String av = com.bytedance.sdk.openadsdk.core.rn.uf.tl();
    public int j = -1;
    public JSONArray up = null;
    public int m = 1;
    public long ae = System.currentTimeMillis();
    public long tl = System.currentTimeMillis();
    public JSONObject vl = null;
    public int jy = -1;
    public com.bytedance.sdk.openadsdk.core.ch ws = com.bytedance.sdk.openadsdk.core.ch.j("");

    public nd j() {
        nd ndVar = new nd();
        ndVar.j = this.j;
        ndVar.up = this.up;
        ndVar.m = this.m;
        ndVar.ae = this.ae;
        ndVar.g = this.g;
        ndVar.oq = this.oq;
        ndVar.qv = this.qv;
        ndVar.jy = this.jy;
        return ndVar;
    }

    public String xt() {
        return this.av;
    }

    public void j(String str) {
        this.av = str;
    }

    public void j(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.ch chVar;
        if (!z || (chVar = this.ws) == null || str == null) {
            return;
        }
        chVar.xt("cst_".concat(str));
    }

    public void j(String str, long j, boolean z) {
        com.bytedance.sdk.openadsdk.core.ch chVar;
        if (!z || (chVar = this.ws) == null || str == null) {
            return;
        }
        chVar.j("cst_".concat(str), j);
    }
}
