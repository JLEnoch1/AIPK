package com.bytedance.msdk.cw.j.j;

import android.util.SparseArray;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cw extends com.bytedance.msdk.xt.cw {
    protected com.bytedance.msdk.cw.cw.xt.j.j.xt g;
    protected Function<SparseArray<Object>, Object> oq;

    public cw(com.bytedance.msdk.cw.cw.xt.j.j.xt xtVar, Function<SparseArray<Object>, Object> function) {
        this.g = xtVar;
        this.oq = function;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void av() {
        super.av();
        com.bytedance.msdk.cw.cw.xt.j.j.xt xtVar = this.g;
        if (xtVar != null) {
            xtVar.qv();
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void i() {
        super.i();
        com.bytedance.msdk.cw.cw.xt.j.j.xt xtVar = this.g;
        if (xtVar != null) {
            xtVar.vl();
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(Map<String, Object> map) {
        int i;
        if (map == null) {
            return;
        }
        try {
            Object obj = map.get("bidding_lose_reason_NUM");
            int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
            i = iIntValue > 0 ? iIntValue : 10001;
        } catch (Exception unused) {
            i = 10001;
        }
        j(false, -1.0d, i, null);
    }

    @Override // com.bytedance.msdk.xt.cw
    public Integer m() {
        com.bytedance.msdk.cw.cw.xt.j.j.xt xtVar = this.g;
        return xtVar != null ? xtVar.oq() : super.m();
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean up() {
        return false;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void w() {
        super.w();
        com.bytedance.msdk.cw.cw.xt.j.j.xt xtVar = this.g;
        if (xtVar != null) {
            xtVar.jy();
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void xt(Map<String, Object> map) {
        j(true, t(), -1, null);
    }

    public void j(boolean z, double d, int i, Map<String, Object> map) {
        com.bytedance.msdk.cw.cw.xt.j.j.xt xtVar = this.g;
        if (xtVar != null) {
            xtVar.j(z, d, i, map);
        }
    }
}
