package com.bytedance.sdk.gromore.j.j.r;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bytedance.sdk.gromore.j.j.r {
    private com.bytedance.msdk.api.xt j;

    public j(com.bytedance.msdk.api.xt xtVar) {
        this.j = xtVar;
    }

    @Override // com.bytedance.sdk.gromore.j.j.r
    public String cw() {
        com.bytedance.msdk.api.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.j();
        }
        return null;
    }

    @Override // com.bytedance.sdk.gromore.j.j.r
    public String j() {
        com.bytedance.msdk.api.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.xt();
        }
        return null;
    }

    @Override // com.bytedance.sdk.gromore.j.j.r
    public int r() {
        com.bytedance.msdk.api.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.up();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.gromore.j.j.r
    public String up() {
        com.bytedance.msdk.api.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.m();
        }
        return null;
    }

    @Override // com.bytedance.sdk.gromore.j.j.r
    public String xt() {
        com.bytedance.msdk.api.xt xtVar = this.j;
        if (xtVar != null) {
            return TextUtils.isEmpty(xtVar.cw()) ? this.j.r() : this.j.cw();
        }
        return null;
    }
}
