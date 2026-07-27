package com.bytedance.sdk.openadsdk.tl;

import android.text.TextUtils;
import com.bytedance.sdk.component.g.xt.r;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class cw extends j {
    public static xt j;

    public static String j(r rVar, String str) {
        Map map;
        xt xtVarJ = com.bytedance.sdk.openadsdk.core.wq.j.cw.j("net");
        if (xtVarJ == null || (map = (Map) xtVarJ.call(1, str)) == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get("header");
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                rVar.xt(str3, (String) map2.get(str3));
            }
        }
        return str;
    }

    public static void xt(JSONObject jSONObject, int i) {
        try {
            xt xtVarJ = com.bytedance.sdk.openadsdk.core.wq.j.cw.j("net");
            if (xtVarJ != null && jSONObject != null) {
                String string = com.bytedance.sdk.component.utils.j.j(jSONObject.toString()).toString();
                HashMap map = new HashMap();
                map.put(AgooConstants.MESSAGE_BODY, string);
                map.put("type", Integer.valueOf(i));
                xtVarJ.call(3, map);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.tl.j
    public String j() {
        return "net";
    }

    public static void j(JSONObject jSONObject, int i) {
        try {
            xt xtVarJ = com.bytedance.sdk.openadsdk.core.wq.j.cw.j("net");
            if (xtVarJ == null) {
                return;
            }
            String string = com.bytedance.sdk.component.utils.j.j(jSONObject.toString()).toString();
            HashMap map = new HashMap();
            map.put(AgooConstants.MESSAGE_BODY, string);
            map.put("type", Integer.valueOf(i));
            xtVarJ.call(2, map);
        } catch (Throwable unused) {
        }
    }
}
