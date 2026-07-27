package com.bytedance.msdk.core.xt;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    public static void j(com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar, Map<String, Object> map) {
        if (com.bytedance.msdk.core.xt.xt().ed()) {
            String strV = xtVar != null ? xtVar.v() : null;
            xt xtVarGx = com.bytedance.msdk.core.xt.xt().gx();
            if (xtVarGx != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("lt_days", Integer.valueOf(xtVarGx.j()));
                    jSONObject.putOpt("rule_id", xtVarGx.cw(strV));
                } catch (Exception e) {
                    com.bytedance.msdk.j.up.cw.r("AdLoadEventManager", "put 元素 异常：" + e.getMessage());
                }
                try {
                    jSONObject.putOpt("score", Float.valueOf(com.bytedance.msdk.core.j.qv().j(strV)));
                } catch (Exception e2) {
                    com.bytedance.msdk.j.up.cw.r("AdLoadEventManager", "put 元素异常：" + e2.getMessage());
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("dis_c", Integer.valueOf(j.xt(strV)));
                    jSONObject2.putOpt("ins_d", Integer.valueOf(j.up()));
                    jSONObject2.putOpt("act_d", Integer.valueOf(j.xt()));
                    jSONObject2.putOpt("act_times", Integer.valueOf(j.r()));
                    jSONObject.putOpt("active_target", jSONObject2);
                } catch (Exception e3) {
                    com.bytedance.msdk.j.up.cw.r("AdLoadEventManager", "put 元素异常：" + e3.getMessage());
                }
                if (xtVar != null && xtVar.c() != null) {
                    Map<String, Object> mapC = xtVar.c();
                    if (mapC.containsKey(MediationConstant.KEY_USE_POLICY)) {
                        try {
                            jSONObject.putOpt("user_enter", mapC.get(MediationConstant.KEY_USE_POLICY));
                        } catch (Exception e4) {
                            com.bytedance.msdk.j.up.cw.r("AdLoadEventManager", "put 元素异常：" + e4.getMessage());
                        }
                    }
                }
                map.put("dynamic_policy", jSONObject);
            }
        }
    }
}
