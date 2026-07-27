package com.bytedance.sdk.openadsdk.core.cw;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.cw.r;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.rn.ch;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.f;
import com.bytedance.sdk.openadsdk.core.rn.oq;
import com.bytedance.sdk.openadsdk.core.rn.qv;
import com.bytedance.sdk.openadsdk.core.rn.s;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.rn.v;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static AtomicBoolean cw = new AtomicBoolean(false);
    private static long j = -1;
    private static volatile String r = null;
    private static boolean xt = false;

    public static String cw() {
        if (!TextUtils.isEmpty(r)) {
            return r;
        }
        String strCw = r.j().cw((String) null);
        r = strCw;
        return strCw;
    }

    public static boolean xt() {
        if (xt) {
            return true;
        }
        if (j == -1) {
            return false;
        }
        boolean z = SystemClock.elapsedRealtime() - j > 60000;
        xt = z;
        return z;
    }

    public static void j() {
        if (j > -1) {
            return;
        }
        j = SystemClock.elapsedRealtime();
    }

    public static JSONObject j(Context context, int i) {
        return xt(context, i);
    }

    public static void j(JSONObject jSONObject, int i) throws JSONException {
        if (!cw.j().j(i)) {
            xt(jSONObject);
            return;
        }
        JSONArray jSONArrayI = r.j().i();
        if (jSONArrayI != null) {
            if (jSONArrayI.length() > 0) {
                jSONObject.put("scheme_success_list", jSONArrayI);
            }
            if (cw.get()) {
                return;
            }
            cw.set(true);
            ae.xt(new g("tt-scheme") { // from class: com.bytedance.sdk.openadsdk.core.cw.j.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        j.xt(null);
                    } catch (Exception unused) {
                    }
                    j.cw.set(false);
                }
            });
            return;
        }
        xt(jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x034e A[Catch: all -> 0x03a1, TryCatch #0 {all -> 0x03a1, blocks: (B:3:0x0009, B:7:0x0019, B:10:0x0025, B:12:0x002f, B:15:0x0036, B:22:0x004b, B:24:0x0055, B:27:0x005c, B:32:0x006d, B:35:0x007a, B:37:0x0084, B:40:0x008b, B:45:0x009c, B:48:0x00a8, B:52:0x00bb, B:54:0x00c5, B:57:0x00cc, B:62:0x00dd, B:65:0x017b, B:67:0x0185, B:70:0x018c, B:75:0x019d, B:79:0x01e7, B:81:0x0267, B:84:0x0274, B:86:0x027e, B:89:0x0285, B:97:0x029b, B:99:0x02a5, B:102:0x02ac, B:110:0x02c2, B:112:0x02cc, B:115:0x02d3, B:123:0x02e9, B:125:0x02f3, B:129:0x02fb, B:137:0x0311, B:139:0x031b, B:144:0x032c, B:147:0x033c, B:149:0x034a, B:151:0x0359, B:153:0x036c, B:154:0x0371, B:156:0x0380, B:157:0x0385, B:161:0x039d, B:160:0x039a, B:150:0x034e, B:140:0x031f, B:143:0x0329, B:130:0x02ff, B:134:0x030a, B:116:0x02d7, B:120:0x02e2, B:103:0x02b0, B:107:0x02bb, B:90:0x0289, B:94:0x0294, B:71:0x0190, B:74:0x019a, B:58:0x00d0, B:61:0x00da, B:49:0x00b0, B:41:0x008f, B:44:0x0099, B:28:0x0060, B:31:0x006a, B:16:0x003a, B:19:0x0044), top: B:166:0x0009, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject xt(Context context, int i) {
        String strWs;
        String strJy;
        String strVl;
        String strQv;
        String strOq;
        String strAv;
        String strG;
        String strTl;
        String strAe;
        String strQv2;
        JSONObject jSONObject = new JSONObject();
        try {
            com.bytedance.sdk.openadsdk.core.x.j jVar = new com.bytedance.sdk.openadsdk.core.x.j();
            int i2 = 0;
            boolean z = !xt();
            r.xt xtVar = new r.xt();
            String str = null;
            if (z && (strQv2 = r.j().qv(null)) != null) {
                if (TextUtils.isEmpty(strQv2)) {
                    strQv2 = null;
                }
                jSONObject.put(Constants.KEY_IMEI, strQv2);
            } else {
                String strJ = kt.j(jVar);
                jSONObject.put(Constants.KEY_IMEI, strJ);
                if (strJ == null) {
                    strJ = "";
                }
                xtVar.j(strJ);
            }
            if (z && (strAe = r.j().ae()) != null) {
                if (TextUtils.isEmpty(strAe)) {
                    strAe = null;
                }
                jSONObject.put("android_id", strAe);
            } else {
                String strM = kt.m();
                jSONObject.put("android_id", strM);
                if (strM == null) {
                    strM = "";
                }
                xtVar.xt(strM);
            }
            jSONObject.put("uuid", cw());
            if (z && (strTl = r.j().tl()) != null) {
                if (TextUtils.isEmpty(strTl)) {
                    strTl = null;
                }
                jSONObject.put("ssid", strTl);
            } else {
                String strCw = kt.cw(jVar);
                jSONObject.put("ssid", strCw);
                if (strCw == null) {
                    strCw = "";
                }
                xtVar.cw(strCw);
            }
            if (r.j().ae(i)) {
                jSONObject.put("wifi_mac", kt.qv());
            } else {
                jSONObject.put("wifi_mac", kt.r(jVar));
            }
            if (z && (strG = r.j().g()) != null) {
                if (TextUtils.isEmpty(strG)) {
                    strG = null;
                }
                jSONObject.put(Constants.KEY_IMSI, strG);
            } else {
                String strXt = kt.xt(jVar);
                jSONObject.put(Constants.KEY_IMSI, strXt);
                if (strXt == null) {
                    strXt = "";
                }
                xtVar.r(strXt);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis() - SystemClock.elapsedRealtime());
            jSONObject.put("boot", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(SystemClock.elapsedRealtime());
            jSONObject.put("power_on_time", sb2.toString());
            jSONObject.put("rom_version", ch.j());
            jSONObject.put("rom_new_version", ch.az());
            jSONObject.put("sys_compiling_time", kt.r());
            jSONObject.put("type", oq.j(context, z));
            jSONObject.put("os", 1);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put(bt.y, Build.VERSION.RELEASE);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put(Constants.KEY_MODEL, kt.v());
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put(Constants.KEY_CONN_TYPE, oq.r());
            if (z && (strAv = r.j().av()) != null) {
                if (TextUtils.isEmpty(strAv)) {
                    strAv = null;
                }
                jSONObject.put("mac", strAv);
            } else {
                String strUp = kt.up(jVar);
                jSONObject.put("mac", strUp);
                if (strUp == null) {
                    strUp = "";
                }
                xtVar.up(strUp);
            }
            int[] iArrCw = ed.cw(context);
            jSONObject.put("screen_width", iArrCw[0]);
            jSONObject.put("screen_height", iArrCw[1]);
            jSONObject.put("oaid", f.j(z));
            jSONObject.put("free_space", qv.j);
            jSONObject.put("locale_language", oq.qv());
            jSONObject.put("screen_bright", Math.ceil(oq.vl() * 10.0f) / 10.0d);
            if (!oq.j()) {
                i2 = 1;
            }
            jSONObject.put("is_screen_off", i2);
            jSONObject.put("cpu_num", uf.ws());
            jSONObject.put("cpu_max_freq", uf.az());
            jSONObject.put("cpu_min_freq", uf.av());
            jSONObject.put("battery_remaining_pct", (int) oq.j.xt(context));
            jSONObject.put("is_charging", oq.j.j(context));
            jSONObject.put("total_mem", String.valueOf(Long.parseLong(uf.vl()) * 1024));
            jSONObject.put("total_space", String.valueOf(uf.i()));
            jSONObject.put("free_space_in", String.valueOf(uf.mi()));
            jSONObject.put("sdcard_size", String.valueOf(uf.kt()));
            jSONObject.put("rooted", uf.f());
            if (!r.j().ae(i)) {
                jSONObject.put("enable_assisted_clicking", oq.ws());
            }
            if (z && (strOq = r.j().oq()) != null) {
                if (TextUtils.isEmpty(strOq)) {
                    strOq = null;
                }
                jSONObject.put(DispatchConstants.MNC, strOq);
            } else {
                String strMi = kt.mi();
                jSONObject.put(DispatchConstants.MNC, strMi);
                if (strMi == null) {
                    strMi = "";
                }
                xtVar.m(strMi);
            }
            if (z && (strQv = r.j().qv()) != null) {
                if (TextUtils.isEmpty(strQv)) {
                    strQv = null;
                }
                jSONObject.put("mcc", strQv);
            } else {
                String strI = kt.i();
                jSONObject.put("mcc", strI);
                if (strI == null) {
                    strI = "";
                }
                xtVar.ae(strI);
            }
            if (z && (strVl = r.j().vl()) != null) {
                if (TextUtils.isEmpty(strVl)) {
                    strVl = null;
                }
                jSONObject.put("mnc_2", strVl);
            } else {
                String strKt = kt.kt();
                jSONObject.put("mnc_2", strKt);
                if (strKt == null) {
                    strKt = "";
                }
                xtVar.tl(strKt);
            }
            if (z && (strJy = r.j().jy()) != null) {
                if (!TextUtils.isEmpty(strJy)) {
                    str = strJy;
                }
                jSONObject.put("mcc_2", str);
            } else {
                String strW = kt.w();
                jSONObject.put("mcc_2", strW);
                if (strW == null) {
                    strW = "";
                }
                xtVar.g(strW);
            }
            if (z && (strWs = r.j().ws()) != null) {
                jSONObject.put("download_channel", strWs);
            } else {
                String strJ2 = com.bytedance.sdk.openadsdk.core.tl.j.j(context);
                jSONObject.put("download_channel", strJ2);
                xtVar.oq(strJ2 != null ? strJ2 : "");
            }
            xtVar.j();
            jSONObject.put("is_app_log_con", com.bytedance.sdk.component.tl.xt.cw.j.j());
            if (z) {
                String strAz = r.j().az();
                if (!TextUtils.isEmpty(strAz)) {
                    jSONObject.put("applog_did", strAz);
                } else {
                    jSONObject.put("applog_did", com.bytedance.sdk.openadsdk.core.m.j().cw());
                }
                jSONObject.put("sec_did", com.bytedance.sdk.openadsdk.j.j.j.xt());
                long jAv = oq.av();
                if (jAv != -1) {
                    jSONObject.put("client_global_did", jAv);
                }
                jSONObject.put("sys_vol", oq.i());
                String strTl2 = v.tl();
                if (strTl2 != null) {
                    jSONObject.put("ud", strTl2);
                }
                try {
                    jSONObject.put("device_score", Double.parseDouble(com.bytedance.sdk.openadsdk.core.ch.j.j().j("DeviceRate", "bytebench_value")));
                } catch (NumberFormatException unused) {
                    jSONObject.put("device_score", -1);
                }
                oq.j(jSONObject);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return jSONObject;
    }

    public static String[] j(int i) {
        try {
            return oq.j(!xt());
        } catch (Exception unused) {
            return new String[]{"", ""};
        }
    }

    public static String j(String str, int i) {
        return oq.j(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(JSONObject jSONObject) throws JSONException {
        Set<String> setNu = com.bytedance.sdk.openadsdk.core.v.xt().nu();
        if (setNu == null || setNu.size() <= 0) {
            return;
        }
        Map<String, Boolean> mapJ = s.j(259200000L);
        final JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        for (Map.Entry<String, Boolean> entry : mapJ.entrySet()) {
            String key = entry.getKey();
            if (setNu.contains(key)) {
                String scheme = Uri.parse(key).getScheme();
                if (entry.getValue().booleanValue()) {
                    jSONArray.put(scheme);
                } else {
                    jSONArray2.put(scheme);
                }
            }
        }
        if (jSONObject != null && jSONArray.length() > 0) {
            jSONObject.put("scheme_success_list", jSONArray);
        }
        if (jSONObject != null && jSONArray2.length() > 0) {
            jSONObject.put("scheme_fail_list", jSONArray2);
        }
        if (jSONObject == null) {
            r.j().j(jSONArray);
        } else {
            ae.xt(new g("tt-scheme-save") { // from class: com.bytedance.sdk.openadsdk.core.cw.j.2
                @Override // java.lang.Runnable
                public void run() {
                    r.j().j(jSONArray);
                }
            });
        }
    }
}
