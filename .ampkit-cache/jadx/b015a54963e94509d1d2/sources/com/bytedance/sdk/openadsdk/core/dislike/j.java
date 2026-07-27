package com.bytedance.sdk.openadsdk.core.dislike;

import android.app.Dialog;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.i.cw.xt.m;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j implements com.bytedance.sdk.openadsdk.core.dislike.xt.j {
    private final n j;

    public j(n nVar) {
        this.j = nVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dislike.xt.j
    public boolean j(String str, Dialog dialog) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dislike.xt.j
    public boolean j(m mVar, String str, Dialog dialog) {
        if (!"7:1".equals(mVar.j())) {
            return false;
        }
        ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.dislike.j.1
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("stats_feedback_cannot_close");
                if (j.this.j != null) {
                    xtVarJ.m(j.this.j.ej()).tl(j.this.j.os());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("render_control", hh.xt(j.this.j));
                    jSONObject.put("ad_info", j.this.j.fj());
                    jSONObject.put("render_sequence", hh.xt(j.this.j));
                    xtVarJ.xt(jSONObject.toString());
                }
                return xtVarJ;
            }
        }, "stats_feedback_cannot_close");
        return true;
    }

    public static void j(com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar, n nVar) {
        if (jVar == null || nVar == null) {
            return;
        }
        jVar.j(new j(nVar));
    }
}
