package com.bytedance.sdk.openadsdk.core.kt;

import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.app.NotificationCompat;
import com.baidu.location.LocationConst;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.core.ch;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qb;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.wq;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.agoo.a.a.b;
import com.umeng.ccg.a;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ws {
    private static volatile ws j;

    private ws() {
    }

    public static ws j() {
        if (j == null) {
            synchronized (ws.class) {
                if (j == null) {
                    j = new ws();
                }
            }
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void up(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !str.startsWith("zeus") && !TextUtils.equals("plugin_load_failed", str)) {
                str = "zeus_".concat(str);
            }
            JSONObject jSONObject = !TextUtils.isEmpty(str2) ? new JSONObject(str2) : null;
            if (str2 != null) {
                jSONObject.put("current_version", "7.0.1.2");
                jSONObject.put("os_api", Build.VERSION.SDK_INT);
                jSONObject.put("support_abi", Arrays.toString(Build.SUPPORTED_ABIS));
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            final int iOptInt = jSONObject.has("status_code") ? jSONObject.optInt("status_code") : jSONObject.optInt("code");
            final String strOptString = jSONObject.optString("message");
            final String strOptString2 = jSONObject.optString("duration");
            final String string = jSONObject.toString();
            final String str3 = str;
            xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.41
                @Override // com.bytedance.sdk.openadsdk.vl.j.j
                public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                    return "zeus_load_finish".equals(str3) ? com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j(str3).xt(string).xt(iOptInt).ae(strOptString).up(strOptString2).j(ws.j("7.0.1.2") ? 1 : 0) : com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j(str3).xt(string).xt(iOptInt).up(strOptString2).ae(strOptString);
                }
            }, str, true);
        } catch (Throwable unused) {
        }
    }

    private boolean xt(com.bytedance.sdk.openadsdk.core.kt.j.xt xtVar) {
        return xtVar == null;
    }

    public void ae(com.bytedance.sdk.openadsdk.vl.j.j jVar) {
        cw(jVar, "splash_creative_check");
    }

    public void cw(final String str, final String str2) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.42
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("lp_monitor").m(str2).xt(str);
            }
        }, "lp_monitor", true);
    }

    public void m(com.bytedance.sdk.openadsdk.vl.j.j jVar) {
        r(jVar, "show_backup_endcard");
    }

    public void tl(final com.bytedance.sdk.openadsdk.vl.j.j jVar) {
        if (jVar == null) {
            return;
        }
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.9
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                return ((com.bytedance.sdk.openadsdk.core.kt.j.xt) jVar.j()).j("app_env").j(System.currentTimeMillis() / 1000);
            }
        }, "app_env", true);
    }

    public void xt(final String str, final String str2) {
        com.bytedance.sdk.component.oq.ae.cw(new com.bytedance.sdk.component.oq.g("plugin_report") { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.40
            @Override // java.lang.Runnable
            public void run() {
                if (!"exception".equals(str)) {
                    ws.up(str, str2);
                    return;
                }
                try {
                    JSONObject jSONObject = !TextUtils.isEmpty(str2) ? new JSONObject(str2) : null;
                    if (str2 != null) {
                        ws.this.j(jSONObject.optString(a.j), jSONObject, (Throwable) null);
                    }
                } catch (JSONException unused) {
                }
            }
        });
    }

    private void cw(com.bytedance.sdk.openadsdk.vl.j.j jVar, String str) {
        j(jVar, str, true);
    }

    private void r(final com.bytedance.sdk.openadsdk.vl.j.j jVar, final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.5
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVar = (com.bytedance.sdk.openadsdk.core.kt.j.xt) jVar.j();
                xtVar.j(str);
                xtVar.j(jCurrentTimeMillis);
                return xtVar;
            }
        }, str, true);
    }

    public void m(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.37
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("landingpage_check_info");
                xtVarJ.xt(jSONObject.toString());
                return xtVarJ;
            }
        }, "landingpage_check_info", true);
    }

    public void xt() {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.43
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.i.cw.cw.r rVarKt = com.bytedance.sdk.openadsdk.core.oq.i().kt();
                boolean zXt = rVarKt.xt();
                boolean zJ = rVarKt.j();
                boolean zUp = rVarKt.up();
                boolean zR = rVarKt.r();
                boolean zCw = rVarKt.cw();
                boolean zM = rVarKt.m();
                String strVl = rVarKt.vl();
                JSONObject jSONObject = new JSONObject();
                int i = 1;
                try {
                    jSONObject.put("access_fine_location", zJ ? 1 : 0);
                    jSONObject.put("applist", zXt ? 1 : 0);
                    jSONObject.put("external_storage", zUp ? 1 : 0);
                    jSONObject.put("wifi_state", zR ? 1 : 0);
                    jSONObject.put("phone_state", zCw ? 1 : 0);
                    if (!zM) {
                        i = 0;
                    }
                    jSONObject.put("can_use_androidId", i);
                    jSONObject.put("dev_oaid", strVl);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("sdk_permission").xt(jSONObject.toString());
            }
        }, "sdk_permission", true);
    }

    public void cw(com.bytedance.sdk.openadsdk.vl.j.j jVar) {
        cw(jVar, "outer_call_no_rsp");
    }

    public void xt(com.bytedance.sdk.openadsdk.vl.j.j jVar) {
        cw(jVar, "outer_call_send");
    }

    public void cw(n nVar, String str) {
        j(nVar, str, (JSONObject) null);
    }

    public void r(com.bytedance.sdk.openadsdk.vl.j.j jVar) {
        cw(jVar, "load_timeout");
    }

    public void xt(final int i) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.18
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("get_ad_cache_failed").xt(i);
            }
        }, "get_ad_cache_failed", true);
    }

    public void cw(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.34
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("device_qty_compare");
                xtVarJ.xt(jSONObject.toString());
                return xtVarJ;
            }
        }, "device_qty_compare", true);
    }

    public void r(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.35
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("device_bytebench");
                xtVarJ.xt(jSONObject.toString());
                return xtVarJ;
            }
        }, "device_bytebench", true);
    }

    public void xt(final String str) {
        if (str == null) {
            return;
        }
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.19
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("error_ad_info").j(System.currentTimeMillis() / 1000).g(str);
            }
        }, "error_ad_info", true);
    }

    public void xt(com.bytedance.sdk.openadsdk.vl.j.j jVar, String str) {
        xt.cw().j(jVar, str, true);
    }

    public void j(com.bytedance.sdk.openadsdk.vl.j.j jVar, String str) {
        xt.cw().j(jVar, str, true);
    }

    public void xt(final JSONObject jSONObject) {
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.23
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("saas_schema").xt(jSONObject.toString());
            }
        }, "saas_schema");
    }

    public void j(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.1
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("render_backup").xt(jSONObject.toString());
            }
        }, "render_backup", true);
    }

    public void xt(final n nVar, final String str) {
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.31
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("uttie_close");
                n nVar2 = nVar;
                if (nVar2 != null) {
                    xtVarJ.m(nVar2.ej());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uttie_url", str);
                xtVarJ.xt(jSONObject.toString());
                return xtVarJ;
            }
        }, "uttie_close");
    }

    public static void j(SparseArray<Object> sparseArray, JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        com.bytedance.sdk.openadsdk.i.j jVar = new com.bytedance.sdk.openadsdk.i.j(sparseArray);
        PluginValueSet pluginValueSetR = jVar.r();
        boolean zJ = jVar.j();
        int iXt = jVar.xt();
        String strCw = jVar.cw();
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put(b.JSON_SUCCESS, zJ);
            jSONObject4.put("code", iXt);
            jSONObject4.put("message", strCw);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        if (pluginValueSetR != null) {
            JSONObject jSONObject5 = (JSONObject) pluginValueSetR.objectValue(10, JSONObject.class);
            String strStringValue = pluginValueSetR.stringValue(5);
            jCurrentTimeMillis = jSONObject5 != null ? System.currentTimeMillis() - jSONObject5.optLong("run_package_start", 0L) : -1L;
            JSONObject jSONObject6 = (JSONObject) pluginValueSetR.objectValue(3, JSONObject.class);
            jSONObject3 = (JSONObject) pluginValueSetR.objectValue(4, JSONObject.class);
            jSONObject2 = jSONObject6;
            str = strStringValue;
        } else {
            str = null;
            jSONObject2 = null;
            jSONObject3 = null;
        }
        j().j(str, jSONObject != null ? jSONObject.optString("business_type") : "", zJ, jCurrentTimeMillis, jSONObject2, jSONObject3, jSONObject4);
    }

    public void up(com.bytedance.sdk.openadsdk.vl.j.j jVar) {
        r(jVar, "express_ad_render");
    }

    public void up(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.36
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("render_timeout_opt");
                xtVarJ.xt(jSONObject.toString());
                return xtVarJ;
            }
        }, "render_timeout_opt", true);
    }

    public void j(final long j2, final long j3, final int i) {
        final long j4 = j3 - j2;
        if (j4 <= 0 || j4 >= 30000000) {
            return;
        }
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.12
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j2);
                    jSONObject.put("endtime", j3);
                    jSONObject.put("start_type", i);
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("general_label");
                StringBuilder sb = new StringBuilder();
                sb.append(j4);
                return xtVarJ.up(sb.toString()).xt(jSONObject.toString());
            }
        }, "general_label", true);
    }

    public void j(final String str, final String str2) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.22
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("close_time_1", str2);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("sdk_retention").up(str).xt(jSONObject.toString());
            }
        }, "sdk_retention", true);
    }

    public void j(final Object obj, final Object obj2, final String str, final String str2, final String str3) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.33
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj3 = obj;
                    if (obj3 instanceof Boolean) {
                        jSONObject.put("is_button", obj3);
                    }
                    Object obj4 = obj2;
                    if (obj4 instanceof Boolean) {
                        jSONObject.put("convert_result", obj4);
                    }
                    jSONObject.put("error_msg", str);
                    jSONObject.put("req_id", str2);
                    jSONObject.put(MediationConstant.EXTRA_ADID, str3);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("obm_result").xt(jSONObject.toString());
            }
        }, "obm_result", true);
    }

    public void j(String str, int i, int i2, String str2, final int i3, final String str3, final long j2) {
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", i3);
            jSONObject.put("message", str3);
            jSONObject.put("version", i2);
            jSONObject.put("current_version", i);
            jSONObject.put("package_name", str);
            jSONObject.put("url", str2);
            jSONObject.put("duration", j2);
        } catch (Throwable unused) {
        }
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.39
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarAe = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("plugin_download").xt(i3).ae(str3);
                StringBuilder sb = new StringBuilder();
                sb.append(j2);
                return xtVarAe.up(sb.toString()).xt(jSONObject.toString());
            }
        }, "plugin_download", true);
    }

    public static boolean j(String str) {
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
        String strXt = xtVarJ.xt("plugin_first_load", "");
        if (!TextUtils.isEmpty(strXt) && strXt.endsWith(str)) {
            return false;
        }
        if (!TextUtils.isEmpty(strXt)) {
            str = strXt + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str;
        }
        xtVarJ.j("plugin_first_load", str);
        return true;
    }

    public void j(final n nVar, final JSONObject jSONObject) {
        if (nVar == null) {
            return;
        }
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.2
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarM = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("jsb_video_action").m(nVar.ej());
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    xtVarM.xt(jSONObject2.toString());
                }
                xtVarM.cw(uf.j(nVar, ""));
                return xtVarM;
            }
        }, "jsb_video_action", true);
    }

    public static void j(final String str, final long j2, final boolean z) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.3
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_agg", z);
                jSONObject.put("timestamp", j2);
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("over_freq").cw(str).xt(jSONObject.toString());
            }
        }, "over_freq", true);
    }

    private void j(final com.bytedance.sdk.openadsdk.vl.j.j jVar, final String str, boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.4
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVar = (com.bytedance.sdk.openadsdk.core.kt.j.xt) jVar.j();
                xtVar.j(str);
                xtVar.j(jCurrentTimeMillis);
                return xtVar;
            }
        }, str, true);
    }

    public void j(com.bytedance.sdk.openadsdk.vl.j.j jVar) {
        cw(jVar, "outer_call");
    }

    private boolean j(String str, int i) {
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
        int iXt = xtVarJ.xt(str, 0);
        boolean z = (iXt & 2) == 0 || (iXt & 1) != i;
        if (z) {
            xtVarJ.j(str, i + 2);
        }
        return z;
    }

    public void j(final int i, n nVar, final boolean z) {
        final String strValueOf = String.valueOf(uf.g(nVar));
        if (j(strValueOf, z ? 1 : 0)) {
            xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.6
                @Override // com.bytedance.sdk.openadsdk.vl.j.j
                public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                    com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarCw = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j(i).cw(strValueOf);
                    if (z) {
                        xtVarCw.j("reg_creative");
                    } else {
                        xtVarCw.j("no_reg_creative");
                    }
                    return xtVarCw;
                }
            }, z ? "reg_creative" : "no_reg_creative", true);
        }
    }

    public void j(final com.bytedance.sdk.openadsdk.core.kt.j.xt xtVar) {
        if (xt(xtVar)) {
            return;
        }
        xtVar.j("load_icon_error");
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.7
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                return xtVar;
            }
        }, "load_icon_error", true);
    }

    public void j(final boolean z, final String[] strArr) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.8
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("if_sd", z ? 1 : 0);
                    String[] strArr2 = strArr;
                    if (strArr2 != null && strArr2.length > 0) {
                        StringBuilder sb = new StringBuilder();
                        for (String str : strArr) {
                            if (!TextUtils.isEmpty(str)) {
                                sb.append(str);
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                        }
                        jSONObject.put("permission", sb.toString());
                    }
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("download_permission").j(System.currentTimeMillis() / 1000).xt(jSONObject.toString());
            }
        }, "download_permission", true);
    }

    public void j(final String str, final String str2, final String str3, final boolean z) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.10
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("get_bidding_token");
                boolean zXt = v.xt().xt(str);
                JSONObject jSONObject = new JSONObject();
                if (zXt) {
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject.put("cache_req_id", str2);
                    }
                    if (TextUtils.equals(str3, "0")) {
                        jSONObject.put("no_cache_reason", 0);
                    } else if (TextUtils.equals(str3, "1")) {
                        jSONObject.put("no_cache_reason", 1);
                    }
                }
                if (z) {
                    jSONObject.put("opt_sample", 1);
                }
                xtVarJ.xt(jSONObject.toString());
                return xtVarJ;
            }
        }, "get_bidding_token", z);
    }

    public void j(final long j2, final com.bytedance.sdk.openadsdk.core.ch.r rVar) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.11
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j2);
                jSONObject.put("ext_plugin_code", wq.xt());
                com.bytedance.sdk.openadsdk.core.ch.r rVar2 = rVar;
                if (rVar2 != null) {
                    jSONObject.put(b.JSON_SUCCESS, rVar2.j() ? 1 : 0);
                    com.bytedance.sdk.openadsdk.core.ch.m mVarXt = rVar.xt();
                    if (mVarXt != null) {
                        jSONObject.put("msg", mVarXt.toString());
                        jSONObject.put("code", mVarXt.j());
                    }
                }
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("pitaya_init").xt(jSONObject.toString());
            }
        }, "pitaya_init", true);
    }

    public void j(final String str, final String str2, final boolean z, final long j2, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.13
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("duration", j2);
                jSONObject4.put("business", str);
                jSONObject4.put("biztype", str2);
                jSONObject4.put("result", z);
                JSONObject jSONObject5 = jSONObject;
                if (jSONObject5 != null) {
                    jSONObject4.put("package_info", jSONObject5.toString());
                }
                JSONObject jSONObject6 = jSONObject2;
                if (jSONObject6 != null) {
                    jSONObject4.put("error_info", jSONObject6.toString());
                }
                JSONObject jSONObject7 = jSONObject3;
                if (jSONObject7 != null) {
                    jSONObject4.put("common_info", jSONObject7.toString());
                }
                jSONObject4.put("ext_plugin_code", wq.xt());
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("pitaya_run_task").xt(jSONObject4.toString());
            }
        }, "pitaya_run_task", true);
    }

    public void j(final int i, ch chVar) {
        if (chVar == null) {
            return;
        }
        final JSONObject jSONObjectJ = chVar.j(-1L);
        final long jXt = chVar.xt();
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.14
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("bid_token_time");
                try {
                    jSONObjectJ.put("total", jXt);
                    jSONObjectJ.put("opt_sample", 1);
                    jSONObjectJ.put("slot_type", i);
                    xtVarJ.xt(jSONObjectJ.toString());
                } catch (Throwable unused) {
                }
                return xtVarJ;
            }
        }, "get_bidding_token", true);
    }

    public void j(int i, long j2, String str) {
        j(i, j2, (Boolean) null, str);
    }

    public void j(final int i, final long j2, final Boolean bool, final String str) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.15
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("encrypt_track");
                try {
                    JSONObject jSONObject = new JSONObject();
                    long j3 = j2;
                    if (j3 >= 0) {
                        jSONObject.put(HiAnalyticsConstant.BI_KEY_COST_TIME, j3);
                    }
                    Boolean bool2 = bool;
                    if (bool2 != null) {
                        jSONObject.put("init_succ", bool2.booleanValue() ? 1 : 2);
                    }
                    jSONObject.put("opt_sample", 1);
                    int i2 = i;
                    if (i2 != -1) {
                        jSONObject.put("event_res", i2);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put("type", str);
                    }
                    xtVarJ.xt(jSONObject.toString());
                } catch (Throwable unused) {
                }
                return xtVarJ;
            }
        }, "encrypt_track", true);
    }

    public void j(final int i) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.16
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("has_pre_req").xt(i);
            }
        }, "has_pre_req", true);
    }

    public void j(final int i, final String str, final String str2, final String str3, final String str4) {
        xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.17
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fetch_adm", i == 0 ? 1 : 0);
                jSONObject.put("code", i);
                jSONObject.put("msg", str);
                jSONObject.put("material_keys", str4);
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("fetch_adm_status").xt(i).cw(str3).m(str2).xt(jSONObject.toString());
            }
        }, "fetch_adm_status", true);
    }

    public void j(final String str, final JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.20
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j(str);
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    xtVarJ.xt(jSONObject2.toString());
                }
                return xtVarJ;
            }
        }, str);
    }

    public void j(String str, Throwable th) {
        j(str, (JSONObject) null, th);
    }

    public void j(final String str, final JSONObject jSONObject, final Throwable th) {
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.21
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt(a.j, str);
                jSONObject2.putOpt("object", jSONObject);
                jSONObject2.putOpt("exception", th);
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("exception").xt(jSONObject2.toString());
            }
        }, "exception");
    }

    public void j(final n nVar, final long j2, final boolean z, final boolean z2) {
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.24
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("req_id", nVar.ej());
                jSONObject.put(BaseMonitor.ALARM_POINT_AUTH, z);
                jSONObject.put("duration", j2);
                jSONObject.put("time_out", z2);
                qb qbVarUw = nVar.uw();
                if (qbVarUw != null) {
                    jSONObject.put("saas_info", qbVarUw.j());
                }
                jSONObject.put("ext", nVar.os());
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("auth_time").xt(jSONObject.toString());
            }
        }, "auth_time");
    }

    public void j(final String str, final String str2, final int i, final JSONObject jSONObject) {
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.25
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("event_type", str2);
                jSONObject2.putOpt(NotificationCompat.CATEGORY_EVENT, str);
                jSONObject2.putOpt("object", jSONObject);
                jSONObject2.putOpt(LocationConst.HDYawConst.KEY_HD_YAW_STATE, Integer.valueOf(i));
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("convert_event").xt(jSONObject2.toString());
            }
        }, "convert_event");
    }

    public void j(final boolean z) {
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.26
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(b.JSON_SUCCESS, z);
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("live_init_success").xt(jSONObject.toString());
            }
        }, "live_init_success");
    }

    public void j(final n nVar, final Object obj) {
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.27
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("upie_img_play_success");
                n nVar2 = nVar;
                if (nVar2 != null) {
                    xtVarJ.m(nVar2.ej());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", obj);
                com.bytedance.sdk.openadsdk.up.j.j(jSONObject, nVar);
                xtVarJ.xt(jSONObject.toString());
                return xtVarJ;
            }
        }, "upie_img_play_success");
    }

    public void j(final n nVar, final int i, final String str) {
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.28
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("upie_img_play_fail");
                n nVar2 = nVar;
                if (nVar2 != null) {
                    xtVarJ.m(nVar2.ej());
                }
                xtVarJ.xt(i);
                xtVarJ.ae(str);
                JSONObject jSONObject = new JSONObject();
                com.bytedance.sdk.openadsdk.up.j.j(jSONObject, nVar);
                xtVarJ.xt(jSONObject.toString());
                return xtVarJ;
            }
        }, "upie_img_play_fail");
    }

    public void j(final n nVar, final String str) {
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.29
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("uttie_start");
                n nVar2 = nVar;
                if (nVar2 != null) {
                    xtVarJ.m(nVar2.ej());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uttie_url", str);
                xtVarJ.xt(jSONObject.toString());
                return xtVarJ;
            }
        }, "uttie_start");
    }

    public void j(final n nVar, final String str, final long j2) {
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.30
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("uttie_played");
                n nVar2 = nVar;
                if (nVar2 != null) {
                    xtVarJ.m(nVar2.ej());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uttie_url", str);
                jSONObject.put("duration", j2);
                xtVarJ.xt(jSONObject.toString());
                return xtVarJ;
            }
        }, "uttie_played");
    }

    public void j(final n nVar, final String str, final JSONObject jSONObject) {
        xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.32
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j(str);
                n nVar2 = nVar;
                if (nVar2 != null) {
                    xtVarJ.m(nVar2.ej()).tl(nVar.os());
                }
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    xtVarJ.xt(jSONObject2.toString());
                }
                return xtVarJ;
            }
        }, str);
    }

    public static void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final boolean z, final long j2, final long j3, final long j4, final int i) {
        j().ae(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.kt.ws.38
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                int i2 = z ? 2 : 1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("available_type", Integer.valueOf(i2));
                jSONObject.putOpt("creative_check_duration", Long.valueOf(j3));
                jSONObject.putOpt("total_duration", Long.valueOf(j4));
                jSONObject.putOpt("ad_slot_type", Integer.valueOf(i));
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j(i).cw(xtVar.r()).xt((int) j2).xt(jSONObject.toString());
            }
        });
    }
}
