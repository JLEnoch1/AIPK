package com.bytedance.sdk.openadsdk.core.i.j;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.widget.SSWebView;
import com.taobao.agoo.a.a.b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class uf extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private com.bytedance.sdk.openadsdk.core.rn cw;
    private SSWebView j;
    private String xt;

    public uf(SSWebView sSWebView, String str, com.bytedance.sdk.openadsdk.core.rn rnVar) {
        this.j = sSWebView;
        this.xt = str;
        this.cw = rnVar;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, SSWebView sSWebView, com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("closeWebview", (com.bytedance.sdk.component.j.up<?, ?>) new uf(sSWebView, "closeWebview", rnVar));
        iVar.j("makeVisible", (com.bytedance.sdk.component.j.up<?, ?>) new uf(sSWebView, "makeVisible", rnVar));
        iVar.j("getCurrentVisibleState", (com.bytedance.sdk.component.j.up<?, ?>) new uf(sSWebView, "getCurrentVisibleState", rnVar));
        iVar.j("changeSize", (com.bytedance.sdk.component.j.up<?, ?>) new uf(sSWebView, "changeSize", rnVar));
        iVar.j("changeFrame", (com.bytedance.sdk.component.j.up<?, ?>) new uf(sSWebView, "changeFrame", rnVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.j.up
    @Nullable
    public JSONObject j(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.j.m mVar) throws Exception {
        JSONObject jSONObject2;
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        jSONObject2 = new JSONObject();
        String str = this.xt;
        str.hashCode();
        switch (str) {
            case "changeSize":
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("size");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 2) {
                    int iOptInt4 = jSONArrayOptJSONArray.optInt(0);
                    int iOptInt5 = jSONArrayOptJSONArray.optInt(1);
                    com.bytedance.sdk.openadsdk.core.rn rnVar = this.cw;
                    if (rnVar != null) {
                        rnVar.j(iOptInt4, iOptInt5);
                    }
                }
                return jSONObject2;
            case "changeFrame":
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("point");
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("size");
                int iOptInt6 = Integer.MAX_VALUE;
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() != 2) {
                    iOptInt = Integer.MAX_VALUE;
                    iOptInt2 = Integer.MAX_VALUE;
                } else {
                    iOptInt2 = jSONArrayOptJSONArray2.optInt(0);
                    iOptInt = jSONArrayOptJSONArray2.optInt(1);
                }
                if (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() != 2) {
                    iOptInt3 = Integer.MAX_VALUE;
                } else {
                    iOptInt6 = jSONArrayOptJSONArray3.optInt(0);
                    iOptInt3 = jSONArrayOptJSONArray3.optInt(1);
                }
                com.bytedance.sdk.openadsdk.core.rn rnVar2 = this.cw;
                if (rnVar2 != null) {
                    rnVar2.j(iOptInt2, iOptInt, iOptInt6, iOptInt3);
                }
                return jSONObject2;
            case "getCurrentVisibleState":
                jSONObject2.put("visibleState", !com.bytedance.sdk.openadsdk.core.uf.xt(this.j, 50, 5) ? 1 : 0);
                return jSONObject2;
            case "closeWebview":
                com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.i.j.uf.1
                    @Override // java.lang.Runnable
                    public void run() {
                        uf.this.j.setVisibility(8);
                    }
                });
                com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g gVarCw = this.cw.cw();
                if (gVarCw != null) {
                    gVarCw.xt();
                    jSONObject2.put(b.JSON_SUCCESS, true);
                } else {
                    jSONObject2.put(b.JSON_SUCCESS, false);
                }
                return jSONObject2;
            case "makeVisible":
                if (this.j != null) {
                    jSONObject2.put(b.JSON_SUCCESS, true);
                    com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.i.j.uf.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (uf.this.j != null) {
                                uf.this.j.setVisibility(0);
                            }
                            com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g gVarCw2 = uf.this.cw.cw();
                            if (gVarCw2 != null) {
                                gVarCw2.F_();
                            }
                        }
                    });
                } else {
                    jSONObject2.put(b.JSON_SUCCESS, false);
                }
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }
}
