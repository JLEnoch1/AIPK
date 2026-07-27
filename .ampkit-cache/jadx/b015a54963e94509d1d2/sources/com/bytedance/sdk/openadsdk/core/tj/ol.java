package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ol {
    private int j;

    public ol(JSONObject jSONObject) {
        this.j = 0;
        if (jSONObject == null) {
            return;
        }
        this.j = jSONObject.optInt("playable_reward_type", 0);
    }

    private static ol xt(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.e();
    }

    public void j(JSONObject jSONObject) {
        try {
            jSONObject.put("playable_reward_type", this.j);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public static int j(n nVar) {
        int i;
        ol olVarXt = xt(nVar);
        if (olVarXt == null || (i = olVarXt.j) < 0 || i > 1) {
            return 0;
        }
        if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.v.xt().ed()) || kt.qv(nVar)) {
            return olVarXt.j;
        }
        return 1;
    }

    public static int j(n nVar, int i) {
        com.bykv.vk.openvk.component.video.api.cw.cw cwVarJ = ln.j(nVar, i);
        String strG = cwVarJ != null ? cwVarJ.g() : null;
        try {
            if (TextUtils.isEmpty(strG)) {
                return 0;
            }
            String[] strArrSplit = strG.split("x");
            if (strArrSplit.length < 2) {
                return 0;
            }
            if (Integer.parseInt(strArrSplit[0]) > Integer.parseInt(strArrSplit[1])) {
                return 1;
            }
        } catch (Exception unused) {
        }
        return 0;
    }
}
