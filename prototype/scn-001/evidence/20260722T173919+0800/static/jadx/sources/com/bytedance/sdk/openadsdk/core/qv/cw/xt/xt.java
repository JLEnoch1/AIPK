package com.bytedance.sdk.openadsdk.core.qv.cw.xt;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw;
import com.bytedance.sdk.openadsdk.core.qv.g;
import com.bytedance.sdk.openadsdk.core.rn.ch;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tj;
import com.bytedance.sdk.openadsdk.core.tj.up;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.i.r;
import com.taobao.accs.common.Constants;
import com.taobao.agoo.a.a.b;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(final Map<String, Object> map, n nVar) {
        g.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.3
            @Override // java.lang.Runnable
            public void run() {
                if (oq.i().gx() != null) {
                    oq.i().gx().apply(r.j().j(12).j(Boolean.class).j(0, map).xt());
                }
            }
        }, nVar);
    }

    public static void j(String str, String str2, n nVar, JSONObject jSONObject, int i) {
        Function<SparseArray<Object>, Object> functionGx = oq.i().gx();
        if (functionGx == null) {
            return;
        }
        if (nVar == null) {
            j(true, functionGx, str2, nVar, jSONObject, str, "", null, i);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            j(true, functionGx, str2, nVar, jSONObject, str, "", null, i);
            return;
        }
        String strIj = nVar.ij();
        if (TextUtils.isEmpty(strIj) && nVar.et() != null) {
            strIj = nVar.et().jy();
        }
        j(false, functionGx, str2, nVar, jSONObject, str, "", strIj, i);
    }

    public static void xt(int i, int i2) {
        Function<SparseArray<Object>, Object> functionGx = oq.i().gx();
        if (functionGx == null) {
            return;
        }
        functionGx.apply(r.j().j(30).j(Void.class).j(0, new la().j("hashCode", Integer.valueOf(i2)).j("downloadScene", Integer.valueOf(i))).xt());
    }

    public static void j(String str, n nVar, JSONObject jSONObject, int i) {
        String str2;
        String str3;
        String strR;
        Function<SparseArray<Object>, Object> functionGx = oq.i().gx();
        if (functionGx == null) {
            return;
        }
        if (nVar == null) {
            j(true, functionGx, str, nVar, jSONObject, null, null, null, i);
            return;
        }
        up upVarBy = nVar.by();
        if (upVarBy != null) {
            String strXt = upVarBy.xt();
            String strCw = upVarBy.cw();
            strR = upVarBy.r();
            str2 = strXt;
            str3 = strCw;
        } else {
            str2 = "";
            str3 = str2;
            strR = str3;
        }
        j(false, functionGx, str, nVar, jSONObject, str2, str3, strR, i);
    }

    private static void j(boolean z, Function<SparseArray<Object>, Object> function, String str, n nVar, JSONObject jSONObject, String str2, String str3, String str4, int i) {
        Class<?> cls;
        String strYb;
        String strHw;
        if (function == null) {
            return;
        }
        if (z) {
            function.apply(r.j().j(23).j(Void.class).j(0, new la().j("hashCode", Integer.valueOf(i)).j("mateIsEmpty", Boolean.valueOf(z))).xt());
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            try {
                jSONObject2.put(com.bytedance.sdk.openadsdk.core.qv.j.oq.EXTRA_DOWN_INFO_KEY, j.j().j(str).xt(jSONObject).j(nVar).xt());
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
        long jLongValue = Double.valueOf(nVar.fs()).longValue();
        String strJ = nVar.ig() == null ? null : nVar.ig().j();
        boolean zH = oq.i().h();
        boolean z2 = !oq.i().h();
        String strOs = nVar.os();
        JSONObject jSONObjectXt = g.xt();
        JSONObject jSONObject3 = new JSONObject();
        try {
            int iOptInt = jSONObjectXt.optInt("notification_opt_2", 0);
            int i2 = iOptInt != 1 ? 0 : iOptInt;
            int iMi = tj.mi(nVar);
            if (!h.m()) {
                cls = Void.class;
                try {
                    jSONObject3.put("cancel_pause_optimise_switch", iMi);
                    jSONObject3.put("cancel_pause_optimise_wifi_retain_switch", iMi);
                    jSONObject3.put("cancel_pause_optimise_apk_retain_switch", iMi);
                    jSONObject3.put("cancel_pause_optimise_download_percent_retain_switch", iMi);
                } catch (JSONException unused3) {
                }
            } else {
                cls = Void.class;
            }
            try {
                jSONObject3.put("show_pause_continue_toast", iMi);
                if (iMi == 1) {
                    try {
                        j(true, i);
                        jSONObject3.put("download_start_toast_text", jSONObjectXt.optString("download_start_toast_text", "已开始下载，再次点击可暂停或取消该下载任务。"));
                    } catch (JSONException unused4) {
                    }
                }
                jSONObject3.put("notification_opt_2", i2);
                jSONObject3.put("is_use_obm_convert", tj.xt(nVar));
            } catch (JSONException unused5) {
            }
        } catch (JSONException unused6) {
            cls = Void.class;
        }
        String strYb2 = "";
        if (nVar.m125if() != null) {
            String strXt = nVar.m125if().xt();
            strHw = nVar.hw();
            if (nVar.m125if().up() != 2 || n.xt(nVar)) {
                if (nVar.m125if().up() == 1) {
                    strYb2 = nVar.m125if().r();
                } else {
                    strYb2 = nVar.yb();
                }
            }
            String str5 = strYb2;
            strYb2 = strXt;
            strYb = str5;
        } else {
            strYb = nVar.yb();
            strHw = "";
        }
        function.apply(r.j().j(23).j(cls).j(0, new la().j("mateIsEmpty", Boolean.FALSE).j("id", Long.valueOf(jLongValue)).j("appIcon", strJ).j("isShowNotification", Boolean.valueOf(zH)).j("isAutoInstallWithoutNotification", Boolean.valueOf(z2)).j("logExtra", strOs).j("extraJson", jSONObject2).j("downloadSettings", jSONObject3).j("filePath", oq.i().xt()).j("appName", str3).j("downloadUrl", str2).j(Constants.KEY_PACKAGE_NAME, str4).j("isNeedIndependentProcess", Boolean.valueOf(com.bytedance.sdk.openadsdk.core.multipro.xt.cw())).j("openUrl", strYb2).j("webTitle", strHw).j("hashCode", Integer.valueOf(i)).j("webUrl", strYb)).xt());
    }

    public static void j(n nVar, int i, boolean z) {
        boolean zXt;
        boolean zJ;
        boolean z2;
        Function<SparseArray<Object>, Object> functionGx = oq.i().gx();
        if (functionGx == null) {
            return;
        }
        int iR = tj.r(nVar);
        int iUp = tj.up(nVar);
        if (nVar != null && (!TextUtils.isEmpty(nVar.vm()) || z)) {
            iUp = 2;
        }
        if (nVar == null || nVar.yu() == null) {
            zXt = false;
            zJ = false;
            z2 = false;
        } else {
            zJ = nVar.yu().j();
            zXt = nVar.yu().xt();
            z2 = true;
        }
        functionGx.apply(r.j().j(25).j(Void.class).j(0, new la().j("autoOpen", Integer.valueOf(iR)).j("downloadMode", Integer.valueOf(iUp)).j("isHaveDownloadSdkConfig", Boolean.valueOf(z2)).j("hashCode", Integer.valueOf(i)).j("isEnableAH", Boolean.valueOf(zJ)).j("isEnableAM", Boolean.valueOf(zXt))).xt());
    }

    public static void j(int i, int i2) {
        Function<SparseArray<Object>, Object> functionGx = oq.i().gx();
        if (functionGx == null) {
            return;
        }
        functionGx.apply(r.j().j(26).j(Void.class).j(0, new la().j("hashCode", Integer.valueOf(i2)).j("downloadMode", Integer.valueOf(i))).xt());
    }

    public static void j(boolean z, int i) {
        Function<SparseArray<Object>, Object> functionGx = oq.i().gx();
        if (functionGx == null) {
            return;
        }
        functionGx.apply(r.j().j(31).j(Void.class).j(0, new la().j("hashCode", Integer.valueOf(i)).j("isShowToast", Boolean.valueOf(z))).xt());
    }

    public static int j(Function<SparseArray<Object>, Object> function, int i) {
        if (function == null) {
            return 0;
        }
        Object objApply = function.apply(r.j().j(27).j(Integer.class).j(0, new la().j("hashCode", Integer.valueOf(i))).xt());
        if (objApply != null) {
            return ((Integer) objApply).intValue();
        }
        return 0;
    }

    public static void j(boolean z, com.bytedance.sdk.openadsdk.core.qv.j.r rVar, int i) {
        try {
            Function<SparseArray<Object>, Object> functionGx = oq.i().gx();
            if (functionGx == null) {
                return;
            }
            functionGx.apply(r.j().j(28).j(Void.class).j(0, new la().j("isEnableOppoAutoDownload", Boolean.valueOf(z)).j("hashCode", Integer.valueOf(i)).j("downloadMarketInterceptor", com.bytedance.sdk.openadsdk.i.cw.r.j(rVar))).xt());
        } catch (Throwable th) {
            vl.cw("xgc_dof", "throwable", th);
        }
    }

    public static void j(com.bytedance.sdk.openadsdk.core.qv.j.r rVar, int i) {
        Function<SparseArray<Object>, Object> functionGx = oq.i().gx();
        if (functionGx == null) {
            return;
        }
        functionGx.apply(r.j().j(154).j(Void.class).j(0, new la().j("hashCode", Integer.valueOf(i)).j("downloadMarketInterceptor", com.bytedance.sdk.openadsdk.i.cw.r.j(rVar))).xt());
    }

    public static void j(String str, String str2, String str3, String str4, int i, int i2, Bitmap bitmap, String str5, String str6, String str7) {
        Function<SparseArray<Object>, Object> functionGx = oq.i().gx();
        if (functionGx == null) {
            return;
        }
        functionGx.apply(r.j().j(160).j(Void.class).j(0, new la().j("install_app_name", str).j("install_icon_bitmap", bitmap).j("install_action_type", str4).j("install_click_type", Integer.valueOf(i2)).j("install_enable_target_34", Boolean.valueOf(Build.VERSION.SDK_INT >= 31 && v.xt().zk() > 0)).j("install_package_name", str5).j("install_tag", str6).j("install_value", str7).j("install_log_extra", str3).j("install_download_id", Integer.valueOf(i))).xt());
    }

    public static com.bytedance.sdk.openadsdk.core.qv.j.r j(n nVar, final boolean z) {
        if (nVar == null) {
            return null;
        }
        String strUv = nVar.uv();
        if (!TextUtils.isEmpty(strUv) && h.xt >= 6400) {
            final String strEj = nVar.ej();
            final String strSo = nVar.so();
            final com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar = (com.bytedance.sdk.openadsdk.i.cw.j.xt) x.j(strUv, com.bytedance.sdk.openadsdk.i.cw.j.xt.class);
            if (xtVar != null && !TextUtils.isEmpty(nVar.vm()) && nVar.fx().r() == 1) {
                return new com.bytedance.sdk.openadsdk.core.qv.j.r() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.1
                    @Override // com.bytedance.sdk.openadsdk.core.qv.j.r, defpackage.ph5
                    public Map<String, Object> j(Map<String, Object> map) {
                        if (map != null) {
                            if (!z) {
                                map.put("is_button", Boolean.FALSE);
                            }
                            Object obj = map.get("is_button");
                            xtVar.j(100, map);
                            xt.j(map, obj, strEj, strSo);
                        } else {
                            ws wsVarJ = ws.j();
                            Boolean bool = Boolean.FALSE;
                            wsVarJ.j(bool, bool, "param is null", strEj, strSo);
                        }
                        return map;
                    }
                };
            }
            vl.j("dof", "bridge something invalid");
        }
        return null;
    }

    public static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.startsWith("market") || str.startsWith("mimarket")) {
            return ch.av();
        }
        return false;
    }

    public static boolean j(Uri uri, n nVar, Context context, String str, int i) {
        if (oq.i().gx() == null || nVar == null) {
            return false;
        }
        j(str, nVar, (JSONObject) null, i);
        j(nVar, i, false);
        j(str, i);
        la<String, Object> laVarJ = new la().j("hashCode", Integer.valueOf(i)).j("uri", uri);
        cw cwVar = new cw(context, nVar);
        cwVar.j(new com.bytedance.sdk.openadsdk.core.qv.cw.cw.up());
        if (j(nVar, str, laVarJ, cwVar)) {
            return true;
        }
        xt(laVarJ, nVar);
        return true;
    }

    private static boolean j(final n nVar, String str, final Map<String, Object> map, cw cwVar) {
        if (!cwVar.r(false)) {
            return false;
        }
        cwVar.j(str, new com.bytedance.sdk.openadsdk.core.qv.cw.j.xt() { // from class: com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.2
            @Override // com.bytedance.sdk.openadsdk.core.qv.cw.j.xt
            public void j() {
                xt.xt((Map<String, Object>) map, nVar);
            }
        });
        return true;
    }

    public static void j(Map<String, Object> map, Object obj, String str, String str2) {
        Object obj2 = map.get("convert_result");
        if (obj2 != null) {
            ws.j().j(obj, obj2, b.JSON_SUCCESS, str, str2);
            return;
        }
        ws wsVarJ = ws.j();
        Boolean bool = Boolean.FALSE;
        wsVarJ.j(bool, bool, "no intercept result", str, str2);
    }

    public static void j(String str, int i) {
        Function<SparseArray<Object>, Object> functionGx = oq.i().gx();
        if (functionGx == null) {
            return;
        }
        functionGx.apply(r.j().j(29).j(Void.class).j(0, new la().j("clickButtonTag", str).j("clickItemTag", str).j("hashCode", Integer.valueOf(i)).j("clickStartLabel", "click_start").j("clickContinueLabel", "click_continue").j("clickPauseLabel", "click_pause").j("storageDenyLabel", "download_failed").j("clickInstallLabel", "click_install").j("isEnableClickEvent", Boolean.TRUE).j("isEnableV3Event", Boolean.FALSE)).xt());
    }

    public static void j(String str, String str2, JSONObject jSONObject, int i) {
        Function<SparseArray<Object>, Object> functionGx = oq.i().gx();
        if (functionGx == null || jSONObject == null) {
            return;
        }
        functionGx.apply(r.j().j(29).j(Void.class).j(0, new la().j("clickButtonTag", str).j("clickItemTag", str2).j("clickStartLabel", "click_start").j("clickContinueLabel", "click_continue").j("clickPauseLabel", "click_pause").j("storageDenyLabel", "download_failed").j("clickInstallLabel", "click_install").j("isEnableClickEvent", Boolean.TRUE).j("hashCode", Integer.valueOf(i)).j("isEnableV3Event", Boolean.FALSE).j("extraEventObject", jSONObject)).xt());
    }

    public static void j(Map<String, Object> map, com.bytedance.sdk.openadsdk.core.qv.j.xt xtVar) {
        if (h.xt < 4400 || map == null || xtVar == null || map.get("downloadButtonClickListener") != null) {
            return;
        }
        map.put("downloadButtonClickListener", com.bytedance.sdk.openadsdk.i.cw.r.j(xtVar));
    }
}
