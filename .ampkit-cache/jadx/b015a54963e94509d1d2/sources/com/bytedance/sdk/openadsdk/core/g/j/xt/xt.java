package com.bytedance.sdk.openadsdk.core.g.j.xt;

import android.content.Context;
import com.bytedance.sdk.component.qv.j.xt;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.rn.m;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class xt implements com.bytedance.sdk.component.qv.j.j.cw {

    @com.bytedance.sdk.component.qv.xt.j(j = "deny_event")
    private String ae;

    @com.bytedance.sdk.component.qv.xt.j(j = MediationConstant.EXTRA_ADID)
    private String cw;

    @com.bytedance.sdk.component.qv.xt.j(j = f.X)
    private Context j;

    @com.bytedance.sdk.component.qv.xt.j(j = "confirm_event")
    private String m;

    @com.bytedance.sdk.component.qv.xt.j(j = "function_desc_popup_listener")
    private m.j r;

    @com.bytedance.sdk.component.qv.xt.j(j = "cancel_event")
    private String tl;

    @com.bytedance.sdk.component.qv.xt.j(j = "app_manage_model")
    private String up;

    @com.bytedance.sdk.component.qv.xt.j(j = "material_meta")
    private n xt;

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        com.bytedance.sdk.openadsdk.core.rn.m.j(this.cw, j());
        TTDelegateActivity.cw(this.j, this.cw, this.up);
        jVar.j(map2);
        return true;
    }

    private m.j j() {
        return new m.j() { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.xt.1
            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnNo() {
                if (xt.this.r == null) {
                    return;
                }
                xt.this.r.onDialogBtnNo();
                xt xtVar = xt.this;
                xtVar.j(xtVar.ae);
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogBtnYes() {
                if (xt.this.r == null) {
                    return;
                }
                xt.this.r.onDialogBtnYes();
                xt xtVar = xt.this;
                xtVar.j(xtVar.m);
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.m.j
            public void onDialogCancel() {
                if (xt.this.r == null) {
                    return;
                }
                xt.this.r.onDialogCancel();
                xt xtVar = xt.this;
                xtVar.j(xtVar.tl);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str) {
        HashMap map = new HashMap();
        map.put("material_meta", this.xt);
        map.put(f.X, this.j);
        new xt.j(str).j(this.xt.tv()).j(map).j().j();
    }
}
