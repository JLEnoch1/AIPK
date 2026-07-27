package com.bytedance.sdk.openadsdk.core.mi;

import com.bytedance.sdk.openadsdk.core.rn;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up implements com.bytedance.sdk.openadsdk.az.cw {
    rn j;

    public up(rn rnVar) {
        this.j = rnVar;
    }

    @Override // com.bytedance.sdk.openadsdk.az.cw
    public void j(String str, JSONObject jSONObject) {
        rn rnVar = this.j;
        if (rnVar != null) {
            rnVar.j(str, jSONObject);
        }
    }
}
