package com.bytedance.sdk.openadsdk.core.cw;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.sdk.component.panglearmor.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.v;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private static volatile m j;

    public static m j() {
        if (j == null) {
            synchronized (m.class) {
                if (j == null) {
                    j = new m();
                }
            }
        }
        return j;
    }

    private Pair<Integer, JSONObject> m(String str) {
        return r(str);
    }

    public Pair<Integer, ?> cw(String str) {
        try {
            if (!TextUtils.isEmpty(str) && v.xt().ik()) {
                return j(str, "get_ad");
            }
        } catch (Throwable th) {
            vl.cw(th.getMessage());
        }
        return r(str);
    }

    public Pair<Integer, JSONObject> r(String str) {
        return new Pair<>(3, com.bytedance.sdk.component.utils.j.j(str));
    }

    public JSONObject up(String str) {
        if (TextUtils.isEmpty(str) || !g.xt()) {
            return null;
        }
        try {
            byte[] bArrJ = g.j().j(str.getBytes(StandardCharsets.UTF_8));
            if (bArrJ == null) {
                return null;
            }
            String strEncodeToString = Base64.encodeToString(bArrJ, 0);
            if (TextUtils.isEmpty(strEncodeToString)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", strEncodeToString);
            jSONObject.put("cypher", 4);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public com.bytedance.sdk.openadsdk.core.l.xt xt(String str) {
        int iIntValue;
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.core.l.xt xtVar = new com.bytedance.sdk.openadsdk.core.l.xt();
        HashMap map = new HashMap();
        try {
            xtVar.j(str.length());
            Pair<Integer, JSONObject> pairJ = j().j(str, false);
            if (pairJ != null) {
                JSONObject jSONObject2 = (JSONObject) pairJ.second;
                try {
                    Object obj = pairJ.first;
                    iIntValue = obj != null ? ((Integer) obj).intValue() : 3;
                    jSONObject = jSONObject2;
                } catch (Throwable unused) {
                    jSONObject = jSONObject2;
                }
            } else {
                iIntValue = 3;
            }
            jSONObject.put("ad_sdk_version", h.cw);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
            if (iIntValue != 3) {
                map.put("x-ad-sdk-version", h.cw);
                map.put("x-plugin-version", "7.0.1.2");
                map.put("x-pglcypher", String.valueOf(iIntValue));
            }
        } catch (Throwable unused2) {
        }
        xtVar.j(map);
        xtVar.xt(jSONObject);
        return xtVar;
    }

    public com.bytedance.sdk.openadsdk.core.l.xt j(String str) {
        Object obj;
        com.bytedance.sdk.openadsdk.core.l.xt xtVar = new com.bytedance.sdk.openadsdk.core.l.xt();
        HashMap map = new HashMap();
        try {
            xtVar.j(str.length());
            Pair<Integer, ?> pairCw = j().cw(str);
            int iIntValue = 3;
            if (pairCw != null) {
                obj = pairCw.second;
                Object obj2 = pairCw.first;
                if (obj2 != null) {
                    iIntValue = ((Integer) obj2).intValue();
                }
            } else {
                obj = null;
            }
            if (iIntValue == 4) {
                map.put("x-ad-sdk-version", h.cw);
                map.put("x-plugin-version", "7.0.1.2");
                map.put("x-pglcypher", String.valueOf(iIntValue));
                map.put("Content-Type", "application/octet-stream");
                xtVar.j((byte[]) obj);
                xtVar.j(map);
            } else {
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.put("ad_sdk_version", h.cw);
                jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
                xtVar.xt(jSONObject);
                xtVar.j(map);
            }
        } catch (Throwable unused) {
        }
        return xtVar;
    }

    private Pair<Integer, JSONObject> xt(String str, boolean z) {
        JSONObject jSONObjectUp = (TextUtils.isEmpty(str) || !g.xt()) ? null : up(str);
        if (jSONObjectUp != null && !TextUtils.isEmpty(jSONObjectUp.optString("message"))) {
            return new Pair<>(4, jSONObjectUp);
        }
        if (g.xt() && z) {
            ws.j().j(3, -1L, (String) null);
        }
        return m(str);
    }

    private static String xt(byte[] bArr, String str) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    byte[] bArrXt = g.j().xt(bArr);
                    String strXt = com.bytedance.sdk.openadsdk.core.rn.vl.xt(bArrXt);
                    if (!TextUtils.isEmpty(strXt)) {
                        return strXt;
                    }
                    ws.j().j((bArrXt == null || bArrXt.length == 0) ? 1 : 2, -1L, str);
                    return null;
                }
            } catch (Exception e) {
                vl.j(e);
            }
        }
        return null;
    }

    public Pair<Integer, JSONObject> j(String str, boolean z) {
        try {
            if (v.xt().ik()) {
                return xt(str, z);
            }
        } catch (Throwable th) {
            vl.cw(th.getMessage());
        }
        return r(str);
    }

    public Pair<Integer, ?> j(String str, String str2) {
        byte[] bArrJ;
        if (TextUtils.isEmpty(str)) {
            return m(str);
        }
        if (g.xt()) {
            bArrJ = g.j().j(com.bytedance.sdk.openadsdk.core.rn.vl.j(str.getBytes(StandardCharsets.UTF_8)));
        } else {
            bArrJ = null;
        }
        if (bArrJ != null && bArrJ.length != 0) {
            return new Pair<>(4, bArrJ);
        }
        if (g.xt()) {
            ws.j().j(3, -1L, str2);
        }
        return m(str);
    }

    public static Pair<Boolean, JSONObject> j(com.bytedance.sdk.component.g.xt xtVar, String str, boolean z) {
        if (com.bytedance.sdk.component.g.r.j.j(xtVar.cw())) {
            return new Pair<>(Boolean.FALSE, j(xtVar.oq(), str));
        }
        String strR = xtVar.r();
        if (strR != null && !strR.startsWith("{") && !strR.endsWith("}") && !strR.contains("message") && !strR.contains("cypher")) {
            return new Pair<>(Boolean.FALSE, j(xtVar.oq(), str));
        }
        JSONObject jSONObject = null;
        if (strR != null) {
            try {
                jSONObject = new JSONObject(strR);
            } catch (JSONException e) {
                vl.j(e);
            }
        }
        return new Pair<>(Boolean.TRUE, j(jSONObject, true, z));
    }

    public static JSONObject j(JSONObject jSONObject, boolean z, boolean z2) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String strJ = j(jSONObject, z);
            String strOptString = jSONObject.optString("auction_price", "");
            if (TextUtils.isEmpty(strJ)) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(strJ);
            if (z2) {
                try {
                    jSONObject2.put("auction_price", strOptString);
                } catch (Throwable unused) {
                }
            }
            return jSONObject2;
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    public static String j(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return null;
        }
        try {
            int iOptInt = jSONObject.optInt("cypher", -1);
            String strOptString = jSONObject.optString("message");
            if (iOptInt == 3) {
                return com.bytedance.sdk.component.utils.j.cw(strOptString);
            }
            if (iOptInt != 4) {
                return strOptString;
            }
            String strJ = g.j().j(strOptString);
            if (!TextUtils.isEmpty(strJ) || !z) {
                return strJ;
            }
            ws.j().j(1, -1L, (String) null);
            return strJ;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject j(byte[] bArr, String str) {
        try {
            String strXt = xt(bArr, str);
            if (TextUtils.isEmpty(strXt)) {
                return null;
            }
            return new JSONObject(strXt);
        } catch (Exception e) {
            vl.j(e);
            return null;
        }
    }
}
