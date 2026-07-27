package com.bytedance.sdk.openadsdk.core.tl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.component.sdk.annotation.HungeonFlag;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.netease.nimlib.sdk.robot.model.RobotMsgType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static String cw;
    private static volatile String j;
    private static volatile String xt;

    public static String ae() {
        return kt.cw();
    }

    public static int cw(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion;
        } catch (PackageManager.NameNotFoundException e) {
            vl.j(e);
            return 0;
        }
    }

    public static String cw() {
        return "7.0.1.2";
    }

    public static String j() {
        return "open_news";
    }

    public static String j(Context context) {
        try {
        } catch (Throwable th) {
            vl.xt("getApplicationName:", th);
        }
        if (j != null) {
            return j;
        }
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        if (applicationInfo == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        Bundle bundle = applicationInfo.metaData;
        if (bundle != null && bundle.keySet() != null) {
            for (String str : bundle.keySet()) {
                if (str != null && str.toLowerCase().contains("channel")) {
                    Object obj = bundle.get(str);
                    jSONObject.putOpt(str, obj != null ? obj.toString() : "");
                }
            }
        }
        j = jSONObject.toString();
        return j;
    }

    public static String m() {
        return ws.ae(v.getContext());
    }

    public static String r() {
        return uf.qv();
    }

    @HungeonFlag
    public static String tl() {
        if (!TextUtils.isEmpty(cw)) {
            return cw;
        }
        String strCw = com.bytedance.sdk.openadsdk.core.cw.r.j().cw("app_sha1", 2592000000L);
        cw = strCw;
        if (!TextUtils.isEmpty(strCw)) {
            return cw;
        }
        String strJ = com.bytedance.sdk.component.utils.cw.j(v.getContext());
        cw = strJ;
        if (j(strJ)) {
            cw = cw.toUpperCase(Locale.getDefault());
            com.bytedance.sdk.openadsdk.core.cw.r.j().r("app_sha1", cw);
            return cw;
        }
        return "";
    }

    public static String up() {
        return oq.i().v();
    }

    public static String xt() {
        return "1371";
    }

    public static String xt(Context context) {
        if (xt != null) {
            return xt;
        }
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            xt = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (Exception unused) {
        }
        return xt;
    }

    private static boolean j(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split(Constants.COLON_SEPARATOR)) == null || strArrSplit.length < 20) {
            return false;
        }
        for (String str2 : strArrSplit) {
            if (!RobotMsgType.WELCOME.equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
