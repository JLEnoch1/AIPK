package com.bytedance.sdk.component.m.r;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends j {
    @Override // com.bytedance.sdk.component.m.r.g
    public String j() {
        return "generate_key";
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public void j(com.bytedance.sdk.component.m.cw.cw cwVar) {
        if (TextUtils.isEmpty(cwVar.ae())) {
            com.bytedance.sdk.component.m.vl vlVarUp = cwVar.kt().up();
            cwVar.xt(vlVarUp.j(cwVar));
            cwVar.j(vlVarUp.xt(cwVar));
        }
        cwVar.j(new ae());
    }
}
