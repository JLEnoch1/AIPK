package com.bytedance.sdk.component.m.r;

/* JADX INFO: loaded from: classes2.dex */
public class r extends j {
    @Override // com.bytedance.sdk.component.m.r.g
    public String j() {
        return "cache_policy";
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public void j(com.bytedance.sdk.component.m.cw.cw cwVar) {
        com.bytedance.sdk.component.m.xt xtVarTj = cwVar.tj();
        if (xtVarTj != null) {
            if (xtVarTj.cw()) {
                cwVar.j(new oq());
                return;
            } else if (xtVarTj.r()) {
                cwVar.j(new m());
                return;
            }
        }
        cwVar.j(new qv());
    }
}
