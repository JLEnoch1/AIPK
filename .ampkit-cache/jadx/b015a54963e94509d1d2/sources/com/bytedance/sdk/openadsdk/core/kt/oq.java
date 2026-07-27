package com.bytedance.sdk.openadsdk.core.kt;

/* JADX INFO: loaded from: classes3.dex */
class oq implements com.bytedance.sdk.component.tl.j.j.xt {
    com.bytedance.sdk.component.g.xt.cw j;

    oq(com.bytedance.sdk.component.g.xt.cw cwVar) {
        this.j = cwVar;
    }

    @Override // com.bytedance.sdk.component.tl.j.j.xt
    public void j(String str) {
        com.bytedance.sdk.component.g.xt.cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(str);
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.j.xt
    public void j(String str, String str2) {
        com.bytedance.sdk.component.g.xt.cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.xt(str, str2);
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.j.xt
    public com.bytedance.sdk.component.tl.j.j.up j() {
        com.bytedance.sdk.component.g.xt.cw cwVar = this.j;
        if (cwVar == null) {
            return null;
        }
        return new qv(cwVar.j());
    }
}
