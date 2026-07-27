package com.bytedance.j.xt.tl;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class qv {
    public static void j(com.bytedance.j.xt.cw.j jVar, com.bytedance.j.xt.cw.xt xtVar, com.bytedance.j.xt.cw cwVar) {
        if (jVar == null || jVar.j() == null || cwVar == null) {
            return;
        }
        JSONObject jSONObjectJ = jVar.j();
        long jOptLong = jSONObjectJ.optLong("crash_time");
        int iXt = xt(j("aid"));
        String strJ = com.bytedance.j.xt.tl.cw().j();
        if (jOptLong <= 0 || iXt <= 0 || TextUtils.isEmpty(strJ) || "0".equals(strJ) || TextUtils.isEmpty(cwVar.j())) {
            return;
        }
        try {
            String str = "android_" + iXt + HXBridgeUtil.UNDERLINE_STR + strJ + HXBridgeUtil.UNDERLINE_STR + jOptLong + HXBridgeUtil.UNDERLINE_STR + cwVar;
            if (xtVar == null) {
                jSONObjectJ.put("unique_key", str);
                return;
            }
            JSONObject jSONObjectJ2 = xtVar.j();
            if (jSONObjectJ2 != null) {
                jSONObjectJ2.put("unique_key", str);
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public static int xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            oq.xt(e);
            return 0;
        }
    }

    public static String j(String str) {
        Map<String, Object> mapJ;
        if (com.bytedance.j.xt.tl.j() == null || (mapJ = com.bytedance.j.xt.tl.j().j()) == null) {
            return null;
        }
        Object obj = mapJ.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
