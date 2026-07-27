package com.bytedance.sdk.openadsdk.core.component.reward.cw;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qa;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m extends j {
    private int i;
    private int w;

    m(Activity activity, n nVar, qa qaVar) {
        JSONObject jSONObjectXt;
        super(activity, nVar, qaVar);
        qa qaVar2 = this.g;
        if (qaVar2 == null || (jSONObjectXt = qaVar2.xt()) == null) {
            return;
        }
        this.i = jSONObjectXt.optInt("reduce_time");
        this.w = jSONObjectXt.optInt("reduce_duration");
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public int ae() {
        return 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public String j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("alert_title", "恭喜获得加速特权");
            jSONObject.put("reduce_time", this.i + "s");
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    protected void j(com.bytedance.sdk.openadsdk.core.widget.m mVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public boolean m() {
        int i;
        qa qaVar = this.g;
        return (qaVar == null || !qaVar.m()) && this.i > 0 && (i = this.w) > 0 && this.xt < i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    protected void r(oq oqVar) {
        if (oqVar != null) {
            oqVar.j(this.i);
        }
        this.g.j(true);
        if (oqVar != null) {
            oqVar.j();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    protected float tl() {
        return 0.75f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.j, com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public xt.j xt(oq oqVar) {
        return cw(oqVar);
    }
}
