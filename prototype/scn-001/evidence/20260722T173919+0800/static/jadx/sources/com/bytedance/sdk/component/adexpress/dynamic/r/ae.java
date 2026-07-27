package com.bytedance.sdk.component.adexpress.dynamic.r;

import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ae implements tl {
    private com.bytedance.sdk.component.adexpress.dynamic.up.xt j;

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(jy jyVar) {
        try {
            JSONObject jSONObjectUp = jyVar.up();
            JSONObject jSONObject = new JSONObject(jSONObjectUp.optString("template_Plugin"));
            JSONObject jSONObjectOptJSONObject = jSONObjectUp.optJSONObject("creative");
            com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVarJ = new m(jSONObject, jSONObjectOptJSONObject, jSONObjectUp.optJSONObject("AdSize"), new JSONObject(jSONObjectUp.optString("diff_template_Plugin"))).j(jyVar.r(), jyVar.jy(), jSONObjectOptJSONObject.optDouble("score_exact_i18n"), jSONObjectOptJSONObject.optString("comment_num_i18n"), jyVar);
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObjectOptJSONObject.optString("dynamic_creative"));
                tlVarJ.j(jSONObject2.optString(RemoteMessageConst.Notification.COLOR));
                tlVarJ.j(jSONObject2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.j.j(tlVarJ);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.r.tl
    public void j(com.bytedance.sdk.component.adexpress.dynamic.up.xt xtVar) {
        this.j = xtVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.r.tl
    public void j(final jy jyVar) {
        if (jyVar.az() == 1) {
            xt(jyVar);
        } else {
            com.bytedance.sdk.component.adexpress.r.up.j(new com.bytedance.sdk.component.oq.g("dynamicparse") { // from class: com.bytedance.sdk.component.adexpress.dynamic.r.ae.1
                @Override // java.lang.Runnable
                public void run() {
                    ae.this.xt(jyVar);
                }
            }, 5);
        }
    }
}
