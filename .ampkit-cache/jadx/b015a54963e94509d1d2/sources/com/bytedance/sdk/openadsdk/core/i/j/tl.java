package com.bytedance.sdk.openadsdk.core.i.j;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.tj.n;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class tl extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private String cw;
    private n j;
    private com.bytedance.sdk.openadsdk.core.rn xt;

    public tl(n nVar, com.bytedance.sdk.openadsdk.core.rn rnVar, String str) {
        this.j = nVar;
        this.xt = rnVar;
        this.cw = str;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, n nVar, com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("getEstimatedInteractionAreaInfo", (com.bytedance.sdk.component.j.up<?, ?>) new tl(nVar, rnVar, "getEstimatedInteractionAreaInfo"));
        iVar.j("interactionAreaInfo", (com.bytedance.sdk.component.j.up<?, ?>) new tl(nVar, rnVar, "interactionAreaInfo"));
    }

    @Override // com.bytedance.sdk.component.j.up
    @Nullable
    public JSONObject j(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.j.m mVar) throws Exception {
        com.bytedance.sdk.openadsdk.core.tj.av avVarJ;
        com.bytedance.sdk.openadsdk.core.tj.av avVarJ2;
        JSONObject jSONObject2;
        com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g gVarCw = this.xt.cw();
        String str = this.cw;
        str.hashCode();
        if (str.equals("interactionAreaInfo")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("areas");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObject2 = jSONArrayOptJSONArray.getJSONObject(0)) == null) {
                avVarJ = null;
                avVarJ2 = null;
            } else {
                avVarJ = com.bytedance.sdk.openadsdk.core.tj.av.j(jSONObject2);
                if (gVarCw != null) {
                    gVarCw.setEasyPlayInteractionAreaInfo(avVarJ);
                    avVarJ2 = com.bytedance.sdk.openadsdk.core.tj.av.j(gVarCw.getEstimatedInteractionAreaInfo());
                } else {
                    avVarJ2 = null;
                }
            }
            if (avVarJ2 == null) {
                if (gVarCw != null) {
                    gVarCw.j(com.bytedance.sdk.openadsdk.core.tj.av.xt(null, avVarJ), 1.0d);
                    this.xt.j("canMakeVisiable", (JSONObject) null);
                }
            } else if (avVarJ == null) {
                gVarCw.j(null, -1.0d);
                gVarCw.cw();
                this.xt.j("expressWebviewRecycle", (JSONObject) null);
            } else {
                double dJ = com.bytedance.sdk.openadsdk.core.tj.av.j(avVarJ2, avVarJ);
                double d = avVarJ.cw * avVarJ.r;
                double d2 = avVarJ2.cw * avVarJ2.r;
                if (d2 == 0.0d) {
                    gVarCw.j(com.bytedance.sdk.openadsdk.core.tj.av.xt(avVarJ2, avVarJ), 1.0d);
                    this.xt.j("canMakeVisiable", (JSONObject) null);
                    return null;
                }
                if (d == 0.0d) {
                    gVarCw.j(null, -1.0d);
                    gVarCw.cw();
                    this.xt.j("expressWebviewRecycle", (JSONObject) null);
                    return null;
                }
                double d3 = dJ / d;
                boolean z = d3 >= 0.8d;
                com.bytedance.sdk.component.utils.vl.j("xeasy", "A:" + d2 + " B:" + d + " o:" + dJ + " R:" + d3);
                if (!z) {
                    gVarCw.j(null, -1.0d);
                    gVarCw.cw();
                    this.xt.j("expressWebviewRecycle", (JSONObject) null);
                    return null;
                }
                gVarCw.j(com.bytedance.sdk.openadsdk.core.tj.av.xt(avVarJ2, avVarJ), (dJ - d2) / d2);
                this.xt.j("canMakeVisiable", (JSONObject) null);
                return null;
            }
        } else if (str.equals("getEstimatedInteractionAreaInfo") && gVarCw != null) {
            return gVarCw.getEstimatedInteractionAreaInfo();
        }
        return null;
    }
}
