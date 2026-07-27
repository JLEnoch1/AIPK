package com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.oq;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qa;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends j {
    public cw(Activity activity, n nVar, qa qaVar) {
        super(activity, nVar, qaVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public int ae() {
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.j, com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public xt.j j(oq oqVar) {
        return cw(oqVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public boolean m() {
        return (TextUtils.isEmpty(this.qv) || TextUtils.isEmpty(this.vl)) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    protected float tl() {
        return 0.75f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public String j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MediationConstant.REWARD_NAME, this.qv);
            jSONObject.put(MediationConstant.REWARD_AMOUNT, this.vl);
            jSONObject.put("extra_info", this.j);
        } catch (JSONException e) {
            vl.j(e);
        }
        return jSONObject.toString();
    }
}
