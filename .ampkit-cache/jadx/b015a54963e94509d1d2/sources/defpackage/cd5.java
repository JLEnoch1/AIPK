package defpackage;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.jy.j;
import defpackage.dr4;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class cd5 {
    public static void a(cw cwVar, JSONObject jSONObject) {
        if (cwVar != null) {
            try {
                jSONObject.putOpt("total_bytes", Long.valueOf(cwVar.ka()));
                jSONObject.putOpt("cur_bytes", Long.valueOf(cwVar.uq()));
                jSONObject.putOpt("chunk_count", Integer.valueOf(cwVar.kj()));
                jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, cwVar.g());
                jSONObject.putOpt("network_quality", cwVar.wo());
                jSONObject.putOpt("save_path", cwVar.qv());
                jSONObject.putOpt("file_name", cwVar.tl());
                jSONObject.putOpt("download_status", Integer.valueOf(cwVar.v()));
                ml5 ml5VarF = lc5.e().f(cwVar.ae());
                if (ml5VarF != null) {
                    jSONObject.putOpt("click_download_time", Long.valueOf(ml5VarF.k()));
                    jSONObject.putOpt("click_download_size", Long.valueOf(ml5VarF.s()));
                }
            } catch (Exception e) {
                vl.j(e);
                return;
            }
        }
        int i = 1;
        jSONObject.putOpt("permission_notification", Integer.valueOf(if5.e() ? 1 : 2));
        jSONObject.putOpt("network_available", Integer.valueOf(m.cw(ij5.getContext()) ? 1 : 2));
        if (!m.xt(ij5.getContext())) {
            i = 2;
        }
        jSONObject.putOpt("network_is_wifi", Integer.valueOf(i));
    }

    public static JSONObject b(@NonNull JSONObject jSONObject, na5 na5Var) {
        wa5.u(jSONObject, "open_url", wa5.q(na5Var.m(), "open_url_not_exist"));
        return jSONObject;
    }

    public static void c(cw cwVar, JSONObject jSONObject) {
        try {
            a(cwVar, jSONObject);
            ml5 ml5VarG = lc5.e().g(cwVar);
            if (ml5VarG == null) {
                return;
            }
            jSONObject.put("is_update_download", ml5VarG.i0() ? 1 : 2);
            f(ml5VarG, jSONObject);
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static void d(@NonNull JSONObject jSONObject) {
        try {
            jSONObject.putOpt("harmony_api_version", sf5.e());
            jSONObject.putOpt("harmony_release_type", sf5.c());
            jSONObject.putOpt("harmony_build_version", sf5.k());
            int i = 1;
            jSONObject.putOpt("pure_mode", Integer.valueOf(sf5.h(ij5.getContext()) ? 1 : 2));
            jSONObject.putOpt("pure_mode_enable", Integer.valueOf(sf5.l() ? 1 : 2));
            jSONObject.putOpt("harmony_version", sf5.m());
            jSONObject.putOpt("pure_enhanced_mode", Integer.valueOf(sf5.n(ij5.getContext()) ? 1 : 2));
            if (!sf5.i()) {
                i = 2;
            }
            jSONObject.putOpt("pure_enhanced_mode_enable", Integer.valueOf(i));
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public static void e(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArrayUp = j.j(i).up("ah_report_config");
        if (jSONArrayUp != null) {
            for (int i2 = 0; i2 < jSONArrayUp.length(); i2++) {
                try {
                    String string = jSONArrayUp.getString(i2);
                    dr4.a aVarB = fa5.b(string);
                    if (aVarB != null) {
                        jSONObject.put(string.replaceAll("\\.", HXBridgeUtil.UNDERLINE_STR), aVarB.i() + HXBridgeUtil.UNDERLINE_STR + aVarB.a());
                    }
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        }
        try {
            jSONObject.put("is_unknown_source_enabled", uk5.n(com.ss.android.socialbase.downloader.downloader.cw.nd()) ? 1 : 2);
        } catch (Throwable unused) {
        }
    }

    public static void f(ml5 ml5Var, JSONObject jSONObject) {
        if (jSONObject == null || ml5Var == null) {
            return;
        }
        try {
            jSONObject.put("is_patch_apply_handled", ml5Var.a1() ? 1 : 0);
            jSONObject.put("origin_mime_type", ml5Var.k0());
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static JSONObject g(@NonNull JSONObject jSONObject, na5 na5Var) {
        wa5.u(jSONObject, oi5.m().replaceAll("\\.", HXBridgeUtil.UNDERLINE_STR) + " versionCode", Integer.valueOf(wa5.G(ij5.getContext(), oi5.m())));
        wa5.u(jSONObject, oi5.m().replaceAll("\\.", HXBridgeUtil.UNDERLINE_STR) + " versionName", wa5.b(ij5.getContext(), oi5.m()));
        return jSONObject;
    }

    public static void h(cw cwVar, JSONObject jSONObject) {
        ml5 ml5VarG;
        if (jSONObject == null || (ml5VarG = lc5.e().g(cwVar)) == null) {
            return;
        }
        try {
            a(cwVar, jSONObject);
            jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - ml5VarG.k()));
            jSONObject.putOpt("click_download_size", Long.valueOf(ml5VarG.s()));
            jSONObject.putOpt("download_length", Long.valueOf(cwVar.uq()));
            jSONObject.putOpt("download_apk_size", Long.valueOf(cwVar.ka()));
            ml5VarG.a();
            a65.c().f(ml5VarG);
            jSONObject.put("click_pause_times", ml5VarG.x0());
            long jKa = cwVar.ka();
            long jUq = cwVar.uq();
            jSONObject.put("download_percent", (jUq < 0 || jKa <= 0) ? 0.0d : jUq / jKa);
            jSONObject.put("download_status", cwVar.v());
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jQ0 = ml5VarG.Q0();
            if (jQ0 > 0) {
                jSONObject.put("time_from_start_download", jCurrentTimeMillis - jQ0);
            }
            long jS = ml5VarG.S();
            if (jS > 0) {
                jSONObject.put("time_from_download_resume", jCurrentTimeMillis - jS);
            }
            jSONObject.putOpt("fail_status", Integer.valueOf(ml5VarG.T()));
            jSONObject.putOpt("fail_msg", ml5VarG.C());
            jSONObject.put("download_failed_times", ml5VarG.T0());
            jSONObject.put("can_show_notification", if5.e() ? 1 : 2);
            jSONObject.put("first_speed_time", cwVar.ch());
            jSONObject.put("all_connect_time", cwVar.l());
            jSONObject.put("download_prepare_time", cwVar.p());
            jSONObject.put("download_time", cwVar.lx() + cwVar.l() + cwVar.p());
        } catch (Throwable th) {
            vl.j(th);
        }
    }
}
