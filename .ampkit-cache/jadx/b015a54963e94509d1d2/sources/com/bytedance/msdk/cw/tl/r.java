package com.bytedance.msdk.cw.tl;

import android.text.TextUtils;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.tl.la;
import com.bytedance.sdk.openadsdk.i.cw.cw.xt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public static Map<String, List<com.bytedance.msdk.core.oq.up>> j = new ConcurrentHashMap();
    public static Map<String, String> xt = new ConcurrentHashMap();

    private static void cw() {
        String strXt = com.bytedance.msdk.ae.j.cw().xt("mediation_adn_map");
        if (TextUtils.isEmpty(strXt)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strXt);
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = jSONObject.getString(next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string)) {
                        xt.put(next, string);
                    }
                }
            }
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static PluginValueSet j(String str, xt.j jVar, int i) {
        String strXt;
        long j2;
        int i2;
        if (TextUtils.isEmpty(str)) {
            return com.bytedance.sdk.openadsdk.mediation.xt.xt.j.j(jVar.j());
        }
        if (com.bytedance.msdk.core.qv.j.j().j(str)) {
            return com.bytedance.sdk.openadsdk.mediation.xt.xt.j.j(jVar.j());
        }
        String strJ = j(str);
        if (TextUtils.isEmpty(strJ)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            strXt = xt(str);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (TextUtils.isEmpty(strXt)) {
                i2 = 3;
                j2 = jCurrentTimeMillis2;
            } else {
                j2 = jCurrentTimeMillis2;
                i2 = 2;
            }
        } else {
            strXt = strJ;
            j2 = 0;
            i2 = 1;
        }
        com.bytedance.msdk.up.m.j(i, i2, j2, str, strXt);
        if (TextUtils.isEmpty(strXt)) {
            return com.bytedance.sdk.openadsdk.mediation.xt.xt.j.j(jVar.j());
        }
        jVar.r(strXt);
        return com.bytedance.sdk.openadsdk.mediation.xt.xt.j.j(jVar.j(), str, i2 == 2);
    }

    private static String xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (xt.size() == 0) {
            cw();
        }
        return xt.get(str);
    }

    private static void xt() {
        String strXt = com.bytedance.msdk.ae.j.cw().xt("mediation_csj_map");
        if (TextUtils.isEmpty(strXt)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strXt);
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArray = jSONObject.getJSONArray(next);
                    if (jSONArray.length() > 0) {
                        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            String strOptString = jSONObjectOptJSONObject.optString("csj_code_id");
                            if (TextUtils.isEmpty(strOptString)) {
                                strOptString = jSONObjectOptJSONObject.optString("csj_rit_id");
                            }
                            double dOptDouble = jSONObjectOptJSONObject.optDouble("price");
                            if (dOptDouble <= 0.0d) {
                                dOptDouble = jSONObjectOptJSONObject.optDouble(MediationConstant.KEY_ECPM);
                            }
                            copyOnWriteArrayList.add(new com.bytedance.msdk.core.oq.up(strOptString, dOptDouble, jSONObjectOptJSONObject.optInt("load_sort"), jSONObjectOptJSONObject.optInt("show_sort")));
                        }
                        j.put(next, copyOnWriteArrayList);
                    }
                }
            }
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static void j(final JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        double dDoubleValue;
        if (jSONObject == null) {
            return;
        }
        j.clear();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(next)) != null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        String strOptString = jSONObject2.optString("price");
                        long jOptLong = jSONObject2.optLong("csj_code_id");
                        try {
                            dDoubleValue = Double.valueOf(strOptString).doubleValue();
                        } catch (Throwable unused) {
                            dDoubleValue = 0.0d;
                        }
                        copyOnWriteArrayList.add(new com.bytedance.msdk.core.oq.up(String.valueOf(jOptLong), dDoubleValue, 0, 0));
                    }
                    j.put(next, copyOnWriteArrayList);
                }
            }
        } catch (Throwable unused2) {
        }
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.cw.tl.r.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.ae.j.cw().j("mediation_csj_map", jSONObject.toString());
            }
        });
    }

    public static void j() {
        if (xt.size() == 0) {
            return;
        }
        final JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : xt.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.cw.tl.r.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.ae.j.cw().j("mediation_adn_map", jSONObject.toString());
            }
        });
    }

    public static boolean j(String str, String str2) {
        List<com.bytedance.msdk.core.oq.up> list;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (list = j.get(str)) == null || list.size() == 0) {
            return true;
        }
        la.j(list);
        return str2.equals(list.get(0).j());
    }

    private static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (j.size() == 0) {
            xt();
        }
        for (String str2 : j.keySet()) {
            List<com.bytedance.msdk.core.oq.up> list = j.get(str2);
            if (list != null) {
                Iterator<com.bytedance.msdk.core.oq.up> it = list.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().j())) {
                        return str2;
                    }
                }
            }
        }
        return null;
    }
}
