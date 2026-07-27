package com.bytedance.j.xt.cw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.j.xt.tl;
import com.bytedance.j.xt.tl.g;
import com.bytedance.j.xt.tl.jy;
import com.bytedance.j.xt.tl.oq;
import com.bytedance.sdk.component.utils.vl;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class xt {
    private static final String[] j = {"version_code", "manifest_version_code", "aid", "update_version_code"};
    private JSONObject cw = new JSONObject();
    private Context xt;

    public xt(Context context) {
        this.xt = context;
    }

    private void ae(JSONObject jSONObject) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.xt.getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!TextUtils.isEmpty(networkOperatorName)) {
                    jSONObject.put("carrier", networkOperatorName);
                }
                String networkOperator = telephonyManager.getNetworkOperator();
                if (TextUtils.isEmpty(networkOperator)) {
                    return;
                }
                jSONObject.put("mcc_mnc", networkOperator);
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }

    private String cw() {
        String str = Build.VERSION.RELEASE;
        if (str.contains(".")) {
            return str;
        }
        return str + ".0";
    }

    public static xt j(Context context) {
        xt xtVar = new xt(context);
        JSONObject jSONObjectJ = xtVar.j();
        xtVar.j(jSONObjectJ);
        xtVar.cw(jSONObjectJ);
        xtVar.r(jSONObjectJ);
        xtVar.up(jSONObjectJ);
        xtVar.m(jSONObjectJ);
        xtVar.ae(jSONObjectJ);
        xtVar.xt(jSONObjectJ);
        return xtVar;
    }

    private void m(JSONObject jSONObject) {
        try {
            jSONObject.put(bt.Q, g.j(this.xt));
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    private void r(JSONObject jSONObject) {
        try {
            String language = this.xt.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put("language", language);
            }
            String country = Locale.getDefault().getCountry();
            if (!TextUtils.isEmpty(country)) {
                jSONObject.put("region", country);
            }
            int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
            if (rawOffset < -12) {
                rawOffset = -12;
            }
            if (rawOffset > 12) {
                rawOffset = 12;
            }
            jSONObject.put(bt.M, rawOffset);
        } catch (Exception unused) {
        }
    }

    private void up(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder();
        try {
            if (com.bytedance.j.xt.tl.cw.cw()) {
                sb.append("MIUI-");
            } else if (com.bytedance.j.xt.tl.cw.r()) {
                sb.append("FLYME-");
            } else {
                String strJ = com.bytedance.j.xt.tl.cw.j();
                if (com.bytedance.j.xt.tl.cw.j(strJ)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strJ)) {
                    sb.append(strJ);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
            if (sb.length() > 0) {
                jSONObject.put("rom", sb.toString());
            }
            jSONObject.put("rom_version", jy.j());
        } catch (Throwable unused) {
        }
    }

    private String xt() {
        try {
            StringBuilder sb = new StringBuilder();
            if (Build.SUPPORTED_ABIS.length > 0) {
                int i = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (i >= strArr.length) {
                        break;
                    }
                    sb.append(strArr[i]);
                    if (i != strArr.length - 1) {
                        sb.append(", ");
                    }
                    i++;
                }
            } else {
                sb = new StringBuilder(Build.CPU_ABI);
            }
            return TextUtils.isEmpty(sb.toString()) ? "unknown" : sb.toString();
        } catch (Exception e) {
            oq.xt(e);
            return "unknown";
        }
    }

    private void cw(JSONObject jSONObject) {
        try {
            DisplayMetrics displayMetrics = this.xt.getResources().getDisplayMetrics();
            int i = displayMetrics.densityDpi;
            String str = i != 120 ? i != 240 ? i != 320 ? "mdpi" : "xhdpi" : "hdpi" : "ldpi";
            jSONObject.put("density_dpi", i);
            jSONObject.put("display_density", str);
            jSONObject.put("resolution", displayMetrics.heightPixels + "x" + displayMetrics.widthPixels);
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"MissingPermission"})
    private void j(JSONObject jSONObject) {
        int i;
        try {
            ApplicationInfo applicationInfo = this.xt.getPackageManager().getPackageInfo(this.xt.getPackageName(), 0).applicationInfo;
            if (applicationInfo != null && (i = applicationInfo.labelRes) > 0) {
                jSONObject.put(bt.s, this.xt.getString(i));
            }
            jSONObject.put("sdk_version", MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
            jSONObject.put("sdk_version_name", "0.0.1-alpha.17-cloud");
            jSONObject.put("os", AnalyticsConstants.SDK_TYPE);
            jSONObject.put(bt.y, cw());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put(bt.F, Build.BRAND);
            jSONObject.put(bt.H, Build.MANUFACTURER);
            jSONObject.put("cpu_abi", xt());
        } catch (Exception unused) {
        }
    }

    private void xt(JSONObject jSONObject) {
        Map<String, Object> mapXt;
        Object obj;
        com.bytedance.j.xt.up.j jVarJ = tl.j();
        if (jVarJ == null || jSONObject == null || (mapXt = jVarJ.xt()) == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (String str : mapXt.keySet()) {
                if (!TextUtils.isEmpty(str) && (obj = mapXt.get(str)) != null) {
                    jSONObject2.put(str, obj);
                }
            }
            jSONObject.put("custom", jSONObject2);
        } catch (Exception e) {
            oq.xt(e);
        }
    }

    public JSONObject xt(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.cw.put("user_id", str);
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        return this.cw;
    }

    public JSONObject j(@Nullable Map<String, Object> map) {
        if (map == null) {
            return this.cw;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!this.cw.has(entry.getKey())) {
                this.cw.put(entry.getKey(), entry.getValue());
            }
        }
        for (String str : j) {
            if (map.containsKey(str)) {
                try {
                    this.cw.put(str, Integer.parseInt((String) map.get(str)));
                } catch (Exception unused) {
                    this.cw.put(str, map.get(str));
                }
            }
        }
        if (map.containsKey("version_code") && !map.containsKey("manifest_version_code")) {
            this.cw.put("manifest_version_code", Integer.parseInt((String) map.get("version_code")));
        }
        if (map.containsKey("iid")) {
            this.cw.put("udid", map.get("iid"));
            this.cw.remove("iid");
        }
        return this.cw;
    }

    public JSONObject j(String str) {
        try {
            this.cw.put("device_id", str);
        } catch (JSONException e) {
            vl.j(e);
        }
        return this.cw;
    }

    public JSONObject j() {
        return this.cw;
    }
}
