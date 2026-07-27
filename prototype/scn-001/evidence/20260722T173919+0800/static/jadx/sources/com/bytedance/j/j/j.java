package com.bytedance.j.j;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.j.xt.ae.up;
import com.bytedance.j.xt.tl;
import com.bytedance.j.xt.tl.oq;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    static volatile JSONObject j;

    public static void j(xt xtVar) {
        Map<String, Object> mapJ = tl.j().j();
        if (mapJ == null && mapJ.get("aid") == null) {
            return;
        }
        try {
            com.bytedance.j.xt.ae.xt.j(new up.j().j(com.bytedance.j.xt.ae.xt.xt(mapJ) + "?device_platform=android&version_code=137&iid=iid&aid=" + mapJ.get("aid")).j(true).j(j(mapJ).toString().getBytes("UTF-8")).j());
        } catch (Throwable unused) {
        }
    }

    private static String j() {
        String str = Build.VERSION.RELEASE;
        if (str.contains(".")) {
            return str;
        }
        return str + ".0";
    }

    private static JSONObject j(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        if (j == null) {
            Context contextR = tl.r();
            try {
                JSONObject jSONObject2 = new JSONObject();
                j = jSONObject2;
                jSONObject2.put("os", AnalyticsConstants.SDK_TYPE);
                j.put(DispatchConstants.PLATFORM, AnalyticsConstants.SDK_TYPE);
                j.put("sdk_lib", AnalyticsConstants.SDK_TYPE);
                j.put(bt.y, j());
                j.put("os_api", Build.VERSION.SDK_INT);
                j.put("use_apm_sdk", "1");
                j.put("sdk_version", MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
                j.put("sdk_version_code", MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
                j.put("sdk_version_name", "0.0.1-alpha.17-cloud");
                String str = Build.MODEL;
                String str2 = Build.BRAND;
                if (str == null) {
                    str = str2;
                } else if (str2 != null && !str.contains(str2)) {
                    str = str2 + ' ' + str;
                }
                j.put("device_model", str);
                j.put(bt.F, str2);
                j.put(bt.H, Build.MANUFACTURER);
                if (map != null) {
                    j.put("aid", String.valueOf(map.get("aid")));
                    j.put("app_version", map.get("app_version"));
                    j.put("version_code", map.get("version_code"));
                    j.put("update_version_code", map.get("update_version_code"));
                    j.put("manifest_version_code", map.get("version_code"));
                    j.put("channel", map.get("channel"));
                }
                j.put("bd_did", tl.cw().j());
                j.put("package", contextR.getPackageName());
                j.put(bt.s, contextR.getApplicationInfo().name);
                j(j);
            } catch (Exception unused) {
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        jSONObject.put("header", j);
        jSONObject.put("local_time", jCurrentTimeMillis);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        jSONObject3.put("local_time_ms", jCurrentTimeMillis2);
        jSONObject3.put("tea_event_index", 10001);
        jSONObject3.put("session_id", UUID.randomUUID().toString());
        jSONObject3.put("datetime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(jCurrentTimeMillis2)));
        jSONArray.put(jSONObject3);
        jSONObject.put("launch", jSONArray);
        return jSONObject;
    }

    private static void j(JSONObject jSONObject) {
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
}
