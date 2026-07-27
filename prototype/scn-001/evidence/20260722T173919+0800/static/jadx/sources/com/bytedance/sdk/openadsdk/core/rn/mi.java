package com.bytedance.sdk.openadsdk.core.rn;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class mi {
    private static final String j = null;
    private static long xt = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public static void cw(Context context) {
        try {
            List<String> listJ = com.bytedance.sdk.openadsdk.core.p.cw.j().j(context);
            if (listJ != null && !listJ.isEmpty()) {
                List<String> listR = r(com.bytedance.sdk.openadsdk.core.xt.j().xt("install_app_string", j));
                xt(j(listJ));
                if (listR != null && !listR.isEmpty()) {
                    listJ.removeAll(listR);
                }
                cw(j(listJ));
            }
        } catch (Exception unused) {
        }
    }

    public static JSONArray j(final Context context) {
        if (System.currentTimeMillis() - xt <= 1000) {
            return null;
        }
        xt = System.currentTimeMillis();
        if (!com.bytedance.sdk.openadsdk.core.p.tl.r() || !xt() || !com.bytedance.sdk.openadsdk.core.v.xt().om() || !com.bytedance.sdk.openadsdk.core.oq.i().w().xt()) {
            return null;
        }
        com.bytedance.sdk.component.oq.ae.j(new com.bytedance.sdk.component.oq.g("getIncrementalInstallApps") { // from class: com.bytedance.sdk.openadsdk.core.rn.mi.1
            @Override // java.lang.Runnable
            public void run() {
                mi.cw(context);
            }
        }, 1);
        return j();
    }

    private static List<String> r(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Arrays.asList(str.split(Constants.ACCEPT_TIME_SEPARATOR_SP));
    }

    private static void xt(String str) {
        com.bytedance.sdk.openadsdk.core.xt.j().j("install_app_string", str);
    }

    private static boolean xt() {
        long jXt = com.bytedance.sdk.openadsdk.core.xt.j().xt("apptime", -1L);
        return jXt == -1 || System.currentTimeMillis() - jXt > 43200000;
    }

    private static void cw(String str) {
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
        xtVarJ.j("install_app_incremental_string", str);
        xtVarJ.j("apptime", System.currentTimeMillis());
    }

    private static JSONArray j() {
        try {
            String strXt = com.bytedance.sdk.openadsdk.core.xt.j().xt("install_app_incremental_string", j);
            if (TextUtils.isEmpty(strXt)) {
                return null;
            }
            return new JSONArray((Collection) r(strXt));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String j(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i != list.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        return sb.toString().trim();
    }

    public static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            j(0, 0, null);
            return false;
        }
        if (uf.xt(com.bytedance.sdk.openadsdk.core.v.getContext()) && !uf.cw(com.bytedance.sdk.openadsdk.core.v.getContext(), str)) {
            j(0, 0, null);
        }
        return false;
    }

    private static void j(final int i, final int i2, final String str) {
        com.bytedance.sdk.openadsdk.core.kt.xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.rn.mi.2
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("call_api_status", i);
                    jSONObject.put("has_actived", i2);
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put("error_msg", str);
                    }
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("call_active_api").xt(jSONObject.toString());
            }
        }, "call_active_api", true);
    }
}
