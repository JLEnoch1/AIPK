package com.bytedance.sdk.openadsdk.av;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bytedance.sdk.component.utils.up;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.mi;
import com.bytedance.sdk.openadsdk.core.v;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static String j;

    public static void cw() {
        com.bytedance.sdk.openadsdk.core.p.cw.j().xt();
    }

    public static void j(JSONObject jSONObject) {
        try {
            float f = 0.0f;
            float f2 = com.bytedance.sdk.openadsdk.core.rn.r.j() == null ? 0.0f : com.bytedance.sdk.openadsdk.core.rn.r.j().j;
            if (com.bytedance.sdk.openadsdk.core.rn.r.j() != null) {
                f = com.bytedance.sdk.openadsdk.core.rn.r.j().xt;
            }
            jSONObject.put("latitude", f2);
            jSONObject.put("longitude", f);
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    public static String r() {
        return "";
    }

    private static String up() {
        if (TextUtils.isEmpty(j)) {
            String strAe = kt.ae();
            if (!TextUtils.isEmpty(strAe)) {
                j = up.xt(strAe);
            }
        }
        return j;
    }

    public static void xt(JSONObject jSONObject) {
        try {
            jSONObject.put(Constants.KEY_IMEI, kt.ae());
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    public static void xt(Context context, JSONObject jSONObject) {
        try {
            JSONArray jSONArrayJ = mi.j(context);
            if (jSONArrayJ != null) {
                jSONObject.put("app_list", jSONArrayJ);
            }
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    public static void j(com.bytedance.sdk.openadsdk.i.cw.cw.r rVar, List<String> list) {
        if (rVar.j()) {
            list.add("android.permission.ACCESS_COARSE_LOCATION");
            list.add("android.permission.ACCESS_FINE_LOCATION");
        }
    }

    public static void xt() {
        com.bytedance.sdk.openadsdk.core.rn.r.j();
    }

    public static void j(JSONObject jSONObject, int i) {
        if (com.bytedance.sdk.openadsdk.core.rn.r.j() != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("latitude", r5.j);
                jSONObject2.put("longitude", r5.xt);
                jSONObject.put(MapBundleKey.MapObjKey.OBJ_GEO, jSONObject2);
            } catch (Exception unused) {
            }
        }
    }

    public static String j() {
        if (oq.i().w().r()) {
            return kt.oq();
        }
        return null;
    }

    public static void j(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put("udid", kt.ae());
            jSONObject.put(bt.A, kt.f());
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public static boolean j(String str) {
        return mi.j(str);
    }

    public static void j(Context context) {
        if ((v.xt().to() & 8) != 0) {
            return;
        }
        j.j(context);
    }
}
