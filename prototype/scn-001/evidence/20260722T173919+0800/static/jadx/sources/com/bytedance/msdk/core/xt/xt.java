package com.bytedance.msdk.core.xt;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.msdk.tl.tj;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private int j;
    private final Map<String, Float> xt = new ConcurrentHashMap();
    private final Map<String, r> cw = new ConcurrentHashMap();

    public xt(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject != null) {
            this.j = jSONObject.optInt("lt_days");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("estimate");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.xt.put(next, Float.valueOf((float) jSONObjectOptJSONObject.optDouble(next)));
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("rule_excs");
            if (jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject2.length() == 0) {
                return;
            }
            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next2);
                if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("prime_rits")) != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        this.cw.put(strOptString, new r(next2, strOptString, jSONObjectOptJSONObject3));
                    }
                }
            }
        }
    }

    public String cw(String str) {
        r rVarXt;
        if (str == null || (rVarXt = xt(str)) == null) {
            return null;
        }
        return rVarXt.j();
    }

    public JSONObject j(String str, @NonNull tj tjVar) {
        up upVar;
        if (!com.bytedance.msdk.core.xt.xt().ed() || str == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        float fJ = j(str);
        r rVar = this.cw.get(str);
        if (rVar != null) {
            Map<String, up> mapUp = rVar.up();
            String[] strArrCw = rVar.cw();
            if (mapUp != null && !mapUp.isEmpty() && strArrCw != null && strArrCw.length > 0) {
                for (String str2 : strArrCw) {
                    if (!TextUtils.isEmpty(str2) && (upVar = mapUp.get(str2)) != null) {
                        try {
                            jSONObject.putOpt(str2, Integer.valueOf(upVar.j(fJ)));
                        } catch (Exception e) {
                            com.bytedance.msdk.j.up.cw.r("", "calculateRangeByScore计算异常：(tableName：" + str2 + ",primeRit:" + str + "），" + e.getMessage());
                        }
                    }
                }
            }
        }
        tjVar.put(MediationConstant.KEY_GM_POLICY, jSONObject);
        tjVar.put("adl_scr", Float.valueOf(fJ));
        com.bytedance.msdk.core.j.qv().j(str, fJ);
        return jSONObject;
    }

    public r xt(String str) {
        return this.cw.get(str);
    }

    public float j(String str) {
        r rVar = this.cw.get(str);
        float fJ = -1.0f;
        if (rVar != null) {
            Map<String, Float> mapXt = rVar.xt();
            String strR = rVar.r();
            if (mapXt != null) {
                if (mapXt.containsKey("lt_x_times")) {
                    Float f = mapXt.get("lt_x_times");
                    int iXt = j.xt();
                    if (f != null) {
                        fJ = j(strR, f.floatValue() * iXt, -1.0f);
                    }
                }
                if (mapXt.containsKey("active_duration")) {
                    Float f2 = mapXt.get("active_duration");
                    long jM = j.m();
                    if (f2 != null) {
                        fJ = j(strR, f2.floatValue() * jM, fJ);
                    }
                }
                if (mapXt.containsKey("active_count")) {
                    Float f3 = mapXt.get("active_count");
                    int iR = j.r();
                    if (f3 != null) {
                        fJ = j(strR, f3.floatValue() * iR, fJ);
                    }
                }
                if (mapXt.containsKey("show_period")) {
                    Float f4 = mapXt.get("show_period");
                    long jTl = j.tl(str);
                    if (f4 != null) {
                        fJ = j(strR, f4.floatValue() * jTl, fJ);
                    }
                }
                if (mapXt.containsKey("show_count")) {
                    Float f5 = mapXt.get("show_count");
                    int iR2 = j.r(str);
                    if (f5 != null) {
                        fJ = j(strR, f5.floatValue() * iR2, fJ);
                    }
                }
                if (mapXt.containsKey("dislike_count")) {
                    Float f6 = mapXt.get("dislike_count");
                    int iXt2 = j.xt(str);
                    if (f6 != null) {
                        fJ = j(strR, f6.floatValue() * iXt2, fJ);
                    }
                }
                if (mapXt.containsKey("click_count")) {
                    Float f7 = mapXt.get("click_count");
                    int iM = j.m(str);
                    if (f7 != null) {
                        fJ = j(strR, f7.floatValue() * iM, fJ);
                    }
                }
                if (mapXt.containsKey("install_days")) {
                    Float f8 = mapXt.get("install_days");
                    int iUp = j.up();
                    if (f8 != null) {
                        fJ = j(strR, f8.floatValue() * iUp, fJ);
                    }
                }
                if (!this.xt.isEmpty()) {
                    for (Map.Entry<String, Float> entry : this.xt.entrySet()) {
                        if (entry != null) {
                            String key = entry.getKey();
                            float fFloatValue = entry.getValue().floatValue();
                            Float f9 = mapXt.get(key);
                            if (f9 != null) {
                                fJ = j(strR, f9.floatValue() * fFloatValue, fJ);
                            }
                        }
                    }
                }
            }
        }
        return fJ;
    }

    private float j(String str, float f, float f2) {
        if (f2 == -1.0f) {
            return f;
        }
        str.hashCode();
        switch (str) {
            case "*":
                return f2 * f;
            case "+":
                return f2 + f;
            case "max":
                return Math.max(f, f2);
            case "min":
                return Math.min(f, f2);
            default:
                return f2;
        }
    }

    public int j() {
        return this.j;
    }
}
