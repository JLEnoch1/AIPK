package com.bytedance.sdk.openadsdk.m.xt;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static Map<String, Map<String, Map<String, Integer>>> j = new HashMap();

    private static void ae(String str, String str2) {
        j(str, str2, "pe_c");
    }

    private static void cw(String str, String str2) {
        j(str, str2, "fpl_c");
    }

    private static void g(String str, String str2) {
        j(str, str2, "lvsu_c");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(String str, n nVar) {
        String strValueOf;
        String strJ;
        if (TextUtils.isEmpty(str)) {
        }
        com.bytedance.sdk.openadsdk.core.ch.cw cwVar = (com.bytedance.sdk.openadsdk.core.ch.cw) AutoService.j(com.bytedance.sdk.openadsdk.core.ch.cw.class);
        if (cwVar == null || cwVar.cw()) {
            try {
                strValueOf = String.valueOf(uf.tl(nVar));
                strJ = uf.j(nVar, "-1");
                switch (str) {
                    case "load_video_start":
                        tl(strValueOf, strJ);
                        break;
                    case "load_video_cancel":
                        qv(strValueOf, strJ);
                        break;
                    case "load_video_success":
                        g(strValueOf, strJ);
                        break;
                    case "load_video_error":
                        oq(strValueOf, strJ);
                        break;
                    case "play_start":
                        xt(strValueOf, strJ);
                        break;
                    case "feed_play":
                        cw(strValueOf, strJ);
                        break;
                    case "feed_break":
                        m(strValueOf, strJ);
                        break;
                    case "feed_pause":
                        up(strValueOf, strJ);
                        break;
                    case "feed_over":
                        r(strValueOf, strJ);
                        break;
                    case "play_error":
                        ae(strValueOf, strJ);
                        break;
                    case "show":
                        j(strValueOf, strJ);
                        break;
                }
            } catch (Throwable th) {
                vl.j(th);
            }
        }
    }

    private static void m(String str, String str2) {
        j(str, str2, "fb_c");
    }

    private static void oq(String str, String str2) {
        j(str, str2, "lve_c");
    }

    private static void qv(String str, String str2) {
        j(str, str2, "lvc_c");
    }

    private static void r(String str, String str2) {
        j(str, str2, "fo_c");
    }

    private static void tl(String str, String str2) {
        j(str, str2, "lvs_c");
    }

    private static void up(String str, String str2) {
        j(str, str2, "fpu_c");
    }

    private static void xt(String str, String str2) {
        j(str, str2, "ps_c");
    }

    private static void j(String str, String str2) {
        j(str, str2, "show_c");
    }

    private static void j(String str, String str2, String str3) {
        Map<String, Map<String, Integer>> map = j.get(str);
        if (map == null) {
            map = new HashMap<>();
            j.put(str, map);
        }
        Map<String, Integer> map2 = map.get(str2);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(str2, map2);
        }
        Integer num = map2.get(str3);
        if (num == null) {
            map2.put(str3, 1);
        } else {
            map2.put(str3, Integer.valueOf(num.intValue() + 1));
        }
    }

    public static JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        if (j.isEmpty()) {
            return jSONObject;
        }
        try {
            for (Map.Entry<String, Map<String, Map<String, Integer>>> entry : j.entrySet()) {
                String key = entry.getKey();
                Map<String, Map<String, Integer>> value = entry.getValue();
                JSONObject jSONObject2 = new JSONObject();
                if (value != null) {
                    for (Map.Entry<String, Map<String, Integer>> entry2 : value.entrySet()) {
                        String key2 = entry2.getKey();
                        Map<String, Integer> value2 = entry2.getValue();
                        JSONObject jSONObject3 = new JSONObject();
                        if (value2 != null) {
                            for (Map.Entry<String, Integer> entry3 : value2.entrySet()) {
                                jSONObject3.put(entry3.getKey(), entry3.getValue());
                            }
                        }
                        jSONObject2.put(key2, jSONObject3);
                    }
                }
                jSONObject.put(key, jSONObject2);
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return jSONObject;
    }
}
