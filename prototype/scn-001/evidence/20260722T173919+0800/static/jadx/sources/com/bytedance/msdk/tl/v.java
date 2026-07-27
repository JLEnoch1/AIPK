package com.bytedance.msdk.tl;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.litepal_n.crud.LitePalSupport;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class v {
    private static JSONObject cw() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.KEY_IMEI, x.tj());
            jSONObject.put(com.xiaomi.mipush.sdk.Constants.EXTRA_KEY_IMEI_MD5, f.j(x.tj()));
            jSONObject.put("gaid", tl.j().xt());
            jSONObject.put("applog_did", x.j());
            jSONObject.put("publisher_did", com.bytedance.msdk.core.j.qv().w());
            jSONObject.put("android_id", x.r());
            jSONObject.put("oaid", x.xt());
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", x.jy());
            jSONObject.put(Constants.KEY_IMEI, x.tj());
            jSONObject.put(com.xiaomi.mipush.sdk.Constants.EXTRA_KEY_IMEI_MD5, f.j(x.tj()));
            jSONObject.put("gaid", tl.j().xt());
            jSONObject.put("oaid", x.xt());
            jSONObject.put("applog_did", x.j());
            jSONObject.put("device_model", x.ae());
            jSONObject.put("vendor", x.i());
            jSONObject.put(bd.d, x.h());
            jSONObject.put("ip", x.f());
            jSONObject.put("package_name", rn.j());
            jSONObject.put("publisher_did", com.bytedance.msdk.core.j.qv().w());
            jSONObject.put("android_id", x.r());
            jSONObject.put(bt.y, x.ws());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static JSONObject xt() {
        JSONObject jSONObject = new JSONObject();
        Context context = com.bytedance.msdk.core.xt.getContext();
        try {
            jSONObject.put("device_id", x.j());
            jSONObject.put("user_unique_id", !TextUtils.isEmpty(x.j()) ? x.j() : UUID.randomUUID().toString());
            jSONObject.put("sdk_version", com.bytedance.msdk.xt.xt.xt());
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, com.bytedance.msdk.xt.xt.r());
            jSONObject.put("os", AnalyticsConstants.SDK_TYPE);
            jSONObject.put(bt.y, x.ws());
            jSONObject.put("device_model", x.ae());
            jSONObject.put("resolution", com.bytedance.msdk.j.up.ae.cw(com.bytedance.msdk.core.xt.getContext()) + "x" + com.bytedance.msdk.j.up.ae.xt(com.bytedance.msdk.core.xt.getContext()));
            jSONObject.put("language", x.g());
            jSONObject.put(bt.M, x.gq());
            jSONObject.put(bt.Q, x.m());
            jSONObject.put("openudid", x.r());
            jSONObject.put("aid", "5685");
            jSONObject.put(bt.s, g.xt());
            jSONObject.put("app_version", g.j());
            jSONObject.put("package", rn.j());
            jSONObject.put("region", Locale.getDefault().getCountry());
            jSONObject.put("tz_name", Calendar.getInstance().getTimeZone().getID());
            jSONObject.put("tz_offset", Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000);
            jSONObject.put("rom", x.la());
            jSONObject.put(bt.H, Build.MANUFACTURER);
            j(context, jSONObject);
            jSONObject.put("display_density", x.rn());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("density_dpi", com.bytedance.msdk.j.up.ae.up(context));
            jSONObject.put(bt.F, Build.BRAND);
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("build_serial", x.a());
            jSONObject.put("version_code", rn.xt());
            jSONObject.put("udid", x.tj());
            jSONObject.put("custom", cw());
            String strF = x.f();
            if (TextUtils.isEmpty(strF)) {
                strF = "127.0.0.1";
            } else if (strF.contains(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                strF = j(strF);
            }
            jSONObject.put("ip", strF);
        } catch (Exception e) {
            com.bytedance.msdk.up.xt.xt.j("getUploadEventV3Header", "exception: " + e.toString());
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject;
    }

    public static JSONObject j(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.KEY_IMEI, x.tj());
            jSONObject.put("android_id", x.r());
            jSONObject.put("uuid", x.v());
            jSONObject.put("ssid", x.ch());
            jSONObject.put("wifi_mac", x.s());
            jSONObject.put(Constants.KEY_IMSI, x.x());
            StringBuilder sb = new StringBuilder();
            sb.append(SystemClock.elapsedRealtime());
            jSONObject.put("power_on_time", sb.toString());
            jSONObject.put("rom_version", a.j());
            jSONObject.put("sys_compiling_time", x.cw());
            jSONObject.put("type", x.p());
            jSONObject.put("os", x.jy());
            jSONObject.put(bt.y, x.ws());
            jSONObject.put("vendor", x.i());
            jSONObject.put("device_model", x.ae());
            jSONObject.put("language", x.g());
            jSONObject.put(Constants.KEY_CONN_TYPE, x.up());
            jSONObject.put("mac", x.l());
            jSONObject.put("screen_width", com.bytedance.msdk.j.up.ae.xt(context));
            jSONObject.put("screen_height", com.bytedance.msdk.j.up.ae.cw(context));
            jSONObject.put("oaid", x.xt());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private static void j(Context context, JSONObject jSONObject) {
        ArrayList<String> arrayListJ;
        if (context == null || jSONObject == null || (arrayListJ = oq.j(context, LitePalSupport.MD5)) == null || arrayListJ.isEmpty()) {
            return;
        }
        try {
            jSONObject.put("sig_hash", Build.MANUFACTURER);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private static String j(String str) {
        String[] strArrSplit = str.split(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
        return (strArrSplit == null || strArrSplit.length <= 0 || TextUtils.isEmpty(strArrSplit[0])) ? "127.0.0.1" : strArrSplit[0].trim();
    }
}
