package com.bytedance.sdk.openadsdk.core.kt;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class ae implements com.bytedance.sdk.component.tl.j.j.up {
    private com.bytedance.sdk.component.g.xt j;

    public ae(com.bytedance.sdk.component.g.xt xtVar) {
        this.j = xtVar;
    }

    @Override // com.bytedance.sdk.component.tl.j.j.up
    public int cw() {
        com.bytedance.sdk.component.g.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.j();
        }
        return -1;
    }

    @Override // com.bytedance.sdk.component.tl.j.j.up
    public boolean j() {
        com.bytedance.sdk.component.g.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.tl();
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.tl.j.j.up
    public String r() {
        com.bytedance.sdk.component.g.xt xtVar = this.j;
        return xtVar != null ? xtVar.xt() : "";
    }

    @Override // com.bytedance.sdk.component.tl.j.j.up
    public Map<String, String> up() {
        com.bytedance.sdk.component.g.xt xtVar = this.j;
        return xtVar != null ? xtVar.cw() : new HashMap();
    }

    @Override // com.bytedance.sdk.component.tl.j.j.up
    public String xt() {
        com.bytedance.sdk.component.g.xt xtVar = this.j;
        return xtVar != null ? xtVar.r() : "";
    }
}
