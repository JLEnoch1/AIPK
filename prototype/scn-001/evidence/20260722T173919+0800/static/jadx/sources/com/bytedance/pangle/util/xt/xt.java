package com.bytedance.pangle.util.xt;

import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.r.xt;
import com.bytedance.sdk.openadsdk.api.m;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static boolean j(String str, boolean z, boolean z2, String str2, int i, int i2) {
        int i3;
        int i4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            new j(new com.bytedance.pangle.util.xt.j.j().j(str)).j(z, z2);
            if (i2 == 0) {
                return true;
            }
            if (i2 == 1) {
                i4 = xt.j.j;
            } else {
                if (i2 != 2) {
                    i3 = 0;
                    String str3 = "rmSo:" + z2 + " rmDex:" + z;
                    ZeusLogger.d(ZeusLogger.TAG, "[shootsTag]".concat(String.valueOf(str3)));
                    j(i3, str2, i, System.currentTimeMillis() - jCurrentTimeMillis, (Throwable) null, str3);
                    return true;
                }
                i4 = xt.j.xt;
            }
            i3 = i4;
            String str32 = "rmSo:" + z2 + " rmDex:" + z;
            ZeusLogger.d(ZeusLogger.TAG, "[shootsTag]".concat(String.valueOf(str32)));
            j(i3, str2, i, System.currentTimeMillis() - jCurrentTimeMillis, (Throwable) null, str32);
            return true;
        } catch (Throwable th) {
            try {
                ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "rmEntries failed. zipFile:" + str + " rmDex:" + z + " rmSO:" + z2, th);
                if (i2 != 0) {
                    int i5 = i2 == 1 ? xt.j.cw : i2 == 2 ? xt.j.r : 0;
                    String str4 = "rmSo:" + z2 + " rmDex:" + z;
                    ZeusLogger.d(ZeusLogger.TAG, "[shootsTag]".concat(String.valueOf(str4)));
                    j(i5, str2, i, System.currentTimeMillis() - jCurrentTimeMillis, th, str4);
                }
                return false;
            } finally {
            }
        }
    }

    private static void j(int i, String str, int i2, long j, Throwable th, String str2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt("status_code", com.bytedance.pangle.log.xt.j(Integer.valueOf(i)));
            jSONObject.putOpt("plugin_package_name", com.bytedance.pangle.log.xt.j(str));
            jSONObject.putOpt("version_code", com.bytedance.pangle.log.xt.j(Integer.valueOf(i2)));
            jSONObject3.putOpt("duration", Integer.valueOf(com.bytedance.pangle.log.xt.xt(Long.valueOf(j))));
            jSONObject2.putOpt("message", str2 + com.bytedance.pangle.log.xt.j(th));
        } catch (JSONException e) {
            m.j(e);
        }
        com.bytedance.pangle.r.xt.j().j(com.bytedance.pangle.r.xt.oq, jSONObject, jSONObject3, jSONObject2);
    }
}
