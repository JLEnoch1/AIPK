package com.bytedance.sdk.openadsdk.core.ugeno.component.r;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.widget.frame.UGFrameLayout;
import com.bytedance.adsdk.ugeno.xt.cw;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j extends com.bytedance.adsdk.ugeno.widget.cw.j {
    public j(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: qb, reason: merged with bridge method [inline-methods] */
    public UGFrameLayout j() {
        UGFrameLayout uGFrameLayout = new UGFrameLayout(this.xt);
        uGFrameLayout.j(this);
        return uGFrameLayout;
    }

    @Override // com.bytedance.adsdk.ugeno.widget.cw.j, com.bytedance.adsdk.ugeno.xt.j, com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
    }

    public void j(long j, long j2) {
        av avVar;
        JSONObject jSONObjectCw;
        if (!j(12) || (avVar = this.ka.get(12)) == null || (jSONObjectCw = avVar.cw()) == null) {
            return;
        }
        jSONObjectCw.optString("type");
        JSONArray jSONArrayOptJSONArray = jSONObjectCw.optJSONArray("actions");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("type");
                int iOptInt = jSONObjectOptJSONObject.optInt(NotificationCompat.CATEGORY_PROGRESS) * 1000;
                if (iOptInt > j2) {
                    iOptInt = (int) j2;
                }
                if (j == iOptInt && TextUtils.equals(strOptString, "onShow")) {
                    cw cwVarXt = xt(this);
                    String strOptString2 = jSONObjectOptJSONObject.optString("nodeId");
                    if (cwVarXt != null) {
                        cwVarXt.r(strOptString2).xt(0);
                    }
                }
            }
        }
    }
}
