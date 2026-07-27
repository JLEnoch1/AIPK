package com.bytedance.sdk.openadsdk.core.rn;

import android.util.Pair;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class gx extends com.bytedance.sdk.component.g.xt.up {
    public gx(com.bytedance.sdk.component.xt.j.vl vlVar) {
        super(vlVar);
    }

    public void cw(JSONObject jSONObject, String str) {
        if (com.bytedance.sdk.openadsdk.core.v.xt().ik()) {
            j(jSONObject, str);
        } else {
            cw(com.bytedance.sdk.component.utils.j.j(jSONObject).toString());
        }
    }

    public void j(JSONObject jSONObject, String str) {
        Pair<Integer, ?> pairJ;
        Object obj;
        try {
            pairJ = com.bytedance.sdk.openadsdk.core.cw.m.j().j(jSONObject.toString(), str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.cw(th.getMessage());
            pairJ = null;
        }
        if (pairJ == null || (obj = pairJ.first) == null) {
            cw(com.bytedance.sdk.component.utils.j.j(jSONObject).toString());
        } else {
            if (((Integer) obj).intValue() != 4) {
                j((JSONObject) pairJ.second);
                return;
            }
            j("application/octet-stream", (byte[]) pairJ.second);
            j(true);
            xt("x-pglcypher", String.valueOf(pairJ.first));
        }
    }

    public void xt(JSONObject jSONObject, String str) {
        if (com.bytedance.sdk.openadsdk.core.v.xt().ka()) {
            j(jSONObject, str);
        } else {
            cw(com.bytedance.sdk.component.utils.j.j(jSONObject).toString());
        }
    }
}
