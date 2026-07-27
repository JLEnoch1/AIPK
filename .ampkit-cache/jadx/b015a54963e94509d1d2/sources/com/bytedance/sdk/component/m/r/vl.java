package com.bytedance.sdk.component.m.r;

/* JADX INFO: loaded from: classes2.dex */
public class vl extends j {
    @Override // com.bytedance.sdk.component.m.r.g
    public String j() {
        return "raw_cache";
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public void j(com.bytedance.sdk.component.m.cw.cw cwVar) {
        byte[] bArrJ = cwVar.kt().xt(cwVar.tj()).j(cwVar.m());
        if (bArrJ == null) {
            cwVar.j(new m());
        } else {
            cwVar.j(new xt(bArrJ, null));
        }
    }
}
