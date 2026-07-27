package com.bytedance.sdk.openadsdk.core.rn;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.bytedance.embedapplog.up;
import com.huawei.hms.common.PackageConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class f {
    private static volatile boolean cw = false;
    private static volatile String j = "";
    private static volatile String xt = "";

    public static String cw(com.bytedance.sdk.openadsdk.av.r rVar) {
        if (rVar == null) {
            return null;
        }
        String type = rVar.getType();
        if (TextUtils.equals(type, "error")) {
            return "error";
        }
        if (TextUtils.equals(type, "timeout")) {
            return "timeout";
        }
        up.j jVarJ = rVar.j();
        return (jVarJ == null || TextUtils.isEmpty(jVarJ.j)) ? "error" : jVarJ.j;
    }

    public static void j(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            cw = true;
            j = str;
            com.bytedance.sdk.openadsdk.tools.xt.xt(7, j == null ? "" : j);
            update();
        } catch (Throwable unused) {
        }
    }

    private static void update() {
        if (TextUtils.isEmpty(j)) {
            return;
        }
        String strXt = com.bytedance.sdk.component.utils.j.xt(j);
        com.bytedance.sdk.openadsdk.core.cw.r.j().r("app_log_oaid", j);
        com.bytedance.sdk.openadsdk.core.cw.r.j().r("new_app_log_oaid", strXt);
    }

    public static String xt(com.bytedance.sdk.openadsdk.av.r rVar) {
        JSONObject jSONObjectJ;
        if (rVar != null) {
            String type = rVar.getType();
            if (TextUtils.equals(type, "error")) {
                return "error";
            }
            if (TextUtils.equals(type, "timeout")) {
                return "timeout";
            }
            up.j jVarJ = rVar.j();
            if (jVarJ != null && !TextUtils.isEmpty(jVarJ.j) && (jSONObjectJ = j(jVarJ)) != null) {
                return jSONObjectJ.toString();
            }
        }
        return "error";
    }

    public static void j(com.bytedance.sdk.openadsdk.av.r rVar) {
        com.bytedance.sdk.openadsdk.j.j.j.j(rVar);
        com.bytedance.sdk.openadsdk.core.live.xt.j().j(rVar);
    }

    public static up.j cw(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new up.j(str, false, j(com.bytedance.sdk.openadsdk.core.v.getContext()));
    }

    private static JSONObject j(up.j jVar) {
        if (jVar == null) {
            return null;
        }
        String str = jVar.j;
        long j2 = jVar.cw;
        boolean z = jVar.xt;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("oaid", str);
            jSONObject.putOpt("isTrackLimited", Boolean.valueOf(z));
            jSONObject.putOpt("hWIdVersionCode", Long.valueOf(j2));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return "error";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("oaid", str);
            jSONObject.putOpt("isTrackLimited", Boolean.FALSE);
            jSONObject.putOpt("hWIdVersionCode", Integer.valueOf(j(com.bytedance.sdk.openadsdk.core.v.getContext())));
            return jSONObject.toString();
        } catch (Exception unused) {
            return "error";
        }
    }

    private static int j(Context context) {
        String str = "com.huawei.hwid.tv";
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                str = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) == null) {
                str = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return 0;
        }
    }

    public static String j(boolean z) {
        long j2;
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        if (z && !TextUtils.isEmpty(xt)) {
            return xt;
        }
        try {
            String strCw = com.bytedance.sdk.openadsdk.core.cw.r.j().cw("new_app_log_oaid", (String) null);
            if (TextUtils.isEmpty(strCw)) {
                j2 = 0;
            } else {
                JSONObject jSONObject = new JSONObject(strCw);
                xt = com.bytedance.sdk.component.utils.j.cw(jSONObject.getString("value"));
                j2 = jSONObject.getLong("time");
            }
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(xt) && (z || System.currentTimeMillis() - j2 < 86400000)) {
            return xt;
        }
        if (!cw) {
            com.bytedance.sdk.openadsdk.core.m.j().xt();
            com.bytedance.sdk.openadsdk.i.cw.cw.r rVarKt = com.bytedance.sdk.openadsdk.core.oq.i().kt();
            if (rVarKt != null && !TextUtils.isEmpty(rVarKt.vl())) {
                j = rVarKt.vl();
                update();
            }
            com.bytedance.sdk.openadsdk.tools.xt.xt(7, j == null ? "" : j);
        }
        if (TextUtils.isEmpty(j) && !TextUtils.isEmpty(xt) && com.bytedance.sdk.openadsdk.core.oq.i().g()) {
            return xt;
        }
        return j == null ? "" : j;
    }
}
