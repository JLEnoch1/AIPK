package com.bytedance.msdk.j.cw;

import android.text.TextUtils;
import com.bytedance.msdk.api.r.oq;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.i.cw.cw.xt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static String cw(Map<String, Object> map) {
        if (map == null || map.get("request_id") == null) {
            return null;
        }
        return (String) map.get("request_id");
    }

    public static boolean j(String str) {
        String strCw = cw();
        return (TextUtils.isEmpty(strCw) || TextUtils.isEmpty(str) || strCw.compareTo(str) < 0) ? false : true;
    }

    public static long xt(Map<String, Object> map) {
        if (map == null) {
            return 0L;
        }
        try {
            if (map.get(MediationConstant.EXTRA_ADID) != null) {
                return ((Long) map.get(MediationConstant.EXTRA_ADID)).longValue();
            }
            return 0L;
        } catch (Throwable th) {
            vl.j(th);
            return 0L;
        }
    }

    static JSONArray cw(String str) {
        JSONArray jSONArray;
        try {
            if (TextUtils.isEmpty(str)) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray(str);
            }
        } catch (Exception e) {
            vl.j(e);
            jSONArray = null;
        }
        return jSONArray == null ? new JSONArray() : jSONArray;
    }

    public static String j(String str, String str2, String str3) {
        JSONArray jSONArray;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        jSONArray = new JSONArray(str);
                    } catch (JSONException unused) {
                        jSONArray = new JSONArray();
                    }
                } else {
                    jSONArray = new JSONArray();
                }
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i < jSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null && str2.equals(jSONObjectOptJSONObject.getString("name"))) {
                            jSONObjectOptJSONObject.put("value", str3);
                            z = true;
                            break;
                        }
                        i++;
                    } else {
                        break;
                    }
                }
                if (!z) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", str2);
                    jSONObject.put("value", str3);
                    jSONArray.put(jSONObject);
                }
                return jSONArray.toString();
            } catch (Exception e) {
                vl.j(e);
            }
        }
        return str;
    }

    public static void xt(String str) {
        oq.xt(str);
    }

    private static Map<String, String> xt() {
        return oq.tl();
    }

    private static JSONArray xt(com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar) {
        if (jVar == null || TextUtils.isEmpty(jVar.f())) {
            return null;
        }
        try {
            return new JSONArray(jVar.f());
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    private static String cw() {
        try {
            return com.bytedance.sdk.gromore.init.j.cw();
        } catch (Throwable unused) {
            return "0.0";
        }
    }

    public static double j(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Float) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        try {
            if (obj instanceof String) {
                return Double.valueOf((String) obj).doubleValue();
            }
            return 0.0d;
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static long j(Map<String, Object> map) {
        if (map == null) {
            return 0L;
        }
        try {
            if (map.get("creative_id") != null) {
                return ((Long) map.get("creative_id")).longValue();
            }
            return 0L;
        } catch (Throwable th) {
            vl.j(th);
            return 0L;
        }
    }

    public static String j() {
        return oq.ae();
    }

    public static JSONArray j(com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar) {
        JSONArray jSONArrayCw = cw(j());
        try {
            Map<String, String> mapXt = xt();
            if (mapXt != null && mapXt.size() > 0) {
                for (String str : mapXt.keySet()) {
                    String str2 = mapXt.get(str);
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("name", str);
                        jSONObject.putOpt("value", str2);
                        jSONArrayCw.put(jSONObject);
                    }
                }
            }
            JSONArray jSONArrayXt = xt(jVar);
            if (jSONArrayXt != null) {
                for (int i = 0; i < jSONArrayXt.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayXt.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && !TextUtils.equals("personal_ads_type", jSONObjectOptJSONObject.optString("name"))) {
                        jSONArrayCw.put(jSONObjectOptJSONObject);
                    }
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return jSONArrayCw;
    }

    private static void j(xt.j jVar, String str, String str2, boolean z, com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar2) {
        JSONObject jSONObject;
        JSONArray jSONArrayJ = j(jVar2);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("name", "mediation_sdk_version");
            jSONObject2.putOpt("value", com.bytedance.msdk.xt.xt.xt());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("name", "mediation_req_type");
            jSONObject3.putOpt("value", "1");
            if (TextUtils.isEmpty(str)) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject();
                jSONObject.putOpt("name", "waterfall_abtest");
                jSONObject.putOpt("value", str);
            }
            jSONArrayJ.put(jSONObject3);
            jSONArrayJ.put(jSONObject2);
            if (jSONObject != null) {
                jSONArrayJ.put(jSONObject);
            }
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.putOpt("name", "m_req_id");
                jSONObject4.putOpt("value", str2);
                jSONArrayJ.put(jSONObject4);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        if (!z) {
            j(jVar);
        }
        com.bytedance.sdk.gromore.init.j.j(oq.m());
        if (jVar != null) {
            jVar.g(jSONArrayJ.toString());
        }
    }

    public static void j(xt.j jVar) {
        if (jVar != null && oq.g()) {
            try {
                String strCw = oq.cw("tt_pangle_preview_ad_id");
                String strCw2 = oq.cw("tt_pangle_preview_creative_id");
                String strCw3 = oq.cw("tt_pangle_preview_ext");
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "pangle preview adId:" + strCw + " creativeId:" + strCw2 + " ext" + strCw3);
                if (!TextUtils.isEmpty(strCw) && !TextUtils.isEmpty(strCw2)) {
                    jVar.j(strCw).xt(strCw2);
                }
                if (TextUtils.isEmpty(strCw3)) {
                    return;
                }
                jVar.cw(strCw3);
            } catch (Throwable th) {
                vl.j(th);
            }
        }
    }

    public static xt.j j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.cw.m.xt.xt xtVar2, boolean z) {
        return j(xtVar, xtVar2.vl(), xtVar2.av(), xtVar2.i(), xtVar2.ch(), z);
    }

    public static xt.j j(com.bytedance.msdk.api.j.xt xtVar, String str, String str2, String str3, String str4, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVarTj;
        xt.j jVarCw = new xt.j().r(str).cw(1);
        if (xtVar != null) {
            jVarCw.m(xtVar.xt()).ae(xtVar.v()).xt(xtVar.l());
            jVarTj = xtVar.tj();
            if (jVarTj != null) {
                jVarCw.m(jVarTj.ws()).j(jVarTj.up()).r(jVarTj.s()).j(jVarTj.j()).xt(jVarTj.xt()).r(jVarTj.az()).j(jVarTj.v()).up(jVarTj.jy()).cw(jVarTj.cw());
                String strMi = jVarTj.mi();
                if (!TextUtils.isEmpty(strMi)) {
                    jVarCw.ae(strMi);
                }
                if (jVarTj.w() != 0) {
                    jVarCw.m(jVarTj.w());
                }
            }
            int[] iArrJ = j(xtVar, jVarTj);
            if (iArrJ != null && iArrJ.length > 0) {
                jVarCw.j(iArrJ);
            }
            if (5 == xtVar.f() || 9 == xtVar.f()) {
                jVarCw.cw(xtVar.a());
            }
        } else {
            jVarTj = null;
        }
        if (!TextUtils.isEmpty(str4)) {
            jVarCw.tl(str4);
        }
        j(jVarCw, str2, str3, z, jVarTj);
        return jVarCw;
    }

    private static int[] j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar) {
        if (jVar != null && jVar.i() != null && jVar.i().length > 0) {
            return jVar.i();
        }
        try {
            Map<String, Object> mapC = xtVar.c();
            if (mapC != null) {
                return (int[]) mapC.get(MediationConstant.PANGLE_VID);
            }
            return null;
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    public static boolean j(com.bytedance.msdk.api.j.xt xtVar) {
        if (xtVar != null && xtVar.c() != null) {
            Object obj = xtVar.c().get(MediationConstant.BANNER_AUTO_HEIGHT);
            try {
                if (obj instanceof Boolean) {
                    return ((Boolean) obj).booleanValue();
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
