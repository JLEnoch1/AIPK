package com.bytedance.sdk.openadsdk.core.component.reward.cw;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qa;
import com.umeng.analytics.pro.f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r extends j {
    private int i;
    private String kt;
    private String mi;
    private int w;

    r(Activity activity, n nVar, qa qaVar) {
        JSONObject jSONObjectOptJSONObject;
        super(activity, nVar, qaVar);
        JSONObject jSONObjectXt = qaVar.xt();
        if (jSONObjectXt == null || (jSONObjectOptJSONObject = jSONObjectXt.optJSONObject("coupon")) == null) {
            return;
        }
        this.i = jSONObjectOptJSONObject.optInt("amount");
        this.w = jSONObjectOptJSONObject.optInt("threshold");
        this.mi = jSONObjectOptJSONObject.optString(f.p);
        this.kt = jSONObjectOptJSONObject.optString("expire_time");
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public int ae() {
        return 6;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public String j() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("amount", this.i);
            jSONObject.put("threshold", "满" + this.w + "元可用");
            if (TextUtils.isEmpty(this.mi)) {
                if (TextUtils.isEmpty(this.kt)) {
                    str = "领取当日起30分钟内有效";
                } else {
                    str = "有效期至" + this.kt;
                }
            } else if (TextUtils.isEmpty(this.kt)) {
                str = "有效期至" + this.mi;
            } else {
                str = "有效期" + this.mi + "至" + this.kt;
            }
            jSONObject.put(f.p, this.mi);
            jSONObject.put("expire_text", str);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public boolean m() {
        return (this.i == 0 || this.w == 0) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    protected float tl() {
        return 0.55f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.j, com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public xt.j xt(oq oqVar) {
        return cw(oqVar);
    }
}
