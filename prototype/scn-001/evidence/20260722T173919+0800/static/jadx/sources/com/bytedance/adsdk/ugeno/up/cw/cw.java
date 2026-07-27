package com.bytedance.adsdk.ugeno.up.cw;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends xt implements com.bytedance.adsdk.ugeno.up.j.r {
    private com.bytedance.adsdk.ugeno.up.j.cw qv;

    public cw(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.up.cw.xt
    public boolean j(Object... objArr) {
        com.bytedance.adsdk.ugeno.up.j.j jVarGx = this.xt.gx();
        if (jVarGx == null) {
            return false;
        }
        com.bytedance.adsdk.ugeno.up.j.cw cwVarJ = jVarGx.j(this.m);
        this.qv = cwVarJ;
        if (cwVarJ != null) {
            cwVarJ.j(this);
            return false;
        }
        jVarGx.j(this.m, new com.bytedance.adsdk.ugeno.up.j.xt());
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.up.j.r
    public void j(String str) {
        this.j.j(this.xt, this.m, this.cw.xt());
    }
}
