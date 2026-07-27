package com.bytedance.sdk.openadsdk.core.component.splash;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.g;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.bytedance.sdk.openadsdk.core.tj.ry;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private static volatile boolean j = false;

    public static void cw(ry ryVar, long j2) {
        if (ryVar == null) {
            return;
        }
        ryVar.qv(j2);
    }

    public static void j(Context context, ry ryVar, n nVar, boolean z, long j2) {
        if (context == null || nVar == null || ryVar == null || !v.xt().ry()) {
            return;
        }
        boolean z2 = ryVar.r() == 1;
        boolean z3 = ryVar.tl() == 1;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("splash_load_type", ryVar.j());
            jSONObject.put("server_load_type", ryVar.xt());
            jSONObject.put("tmax_type", ryVar.rn());
            if (z) {
                jSONObject.put("splash_final_type", "cache_ad");
            } else {
                jSONObject.put("splash_final_type", "real_time_ad");
            }
            jSONObject.put("active_type", ryVar.cw());
            jSONObject.put("splash_creative_type", ryVar.r());
            if (ryVar.v() > 0) {
                if (ryVar.v() == 22) {
                    jSONObject.put("check_cloud_error_code", ryVar.l());
                }
                jSONObject.put("splash_get_cache_error_code", ryVar.v());
            }
            if (z2) {
                if (z3) {
                    jSONObject.put("cache_image_duration", ryVar.ae());
                } else {
                    jSONObject.put("download_image_duration", ryVar.m());
                    jSONObject.put("download_client_start_time", ryVar.av());
                    jSONObject.put("download_net_time", ryVar.i());
                    jSONObject.put("download_client_end_time", ryVar.w());
                    jSONObject.put("img_conttype", ryVar.a());
                    jSONObject.put("img_net_bframe_time", ryVar.p());
                    jSONObject.put("img_net_aframe_time", ryVar.h());
                }
                if (!z) {
                    jSONObject.put("client_start_time", ryVar.vl());
                    jSONObject.put("network_time", ryVar.jy());
                    jSONObject.put("sever_time", ryVar.ws());
                    jSONObject.put("client_end_time", ryVar.az());
                }
                jSONObject.put("load_duration", ryVar.up());
                jSONObject.put("image_resolution", ryVar.oq());
                jSONObject.put("image_cachetype", ryVar.tl());
                jSONObject.put("image_size", ryVar.g());
            }
            if (ryVar.x() > 0) {
                jSONObject.put("real_user_duration", j2 - ryVar.x());
            }
            jSONObject.put("sdk_parallel_load", 1);
            jSONObject.put("switch_thread_time", ryVar.ch());
            jSONObject.put("on_call_back_time", ryVar.s());
            jSONObject.put("load_suc_time", ryVar.la());
            jSONObject.put("is_boost", com.bytedance.sdk.openadsdk.core.r.j.r());
        } catch (Exception e) {
            vl.j(e);
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar, "splash_ad", "splash_ad_loadtime", j2 - ryVar.kt(), jSONObject);
    }

    public static void r(ry ryVar, long j2) {
        if (ryVar != null) {
            ryVar.av(System.currentTimeMillis() - j2);
        }
    }

    public static void xt(ry ryVar, long j2) {
        if (ryVar == null) {
            return;
        }
        ryVar.cw(j2);
    }

    public static void xt(n nVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.r rVar) {
        if (nVar == null || rVar == null || !v.xt().ry()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_material_duration", rVar.r());
            jSONObject.put("load_resource_duration", rVar.up());
            jSONObject.put("render_duration", rVar.m());
            jSONObject.put("ren_seq", rVar.xt());
            jSONObject.put("real_ren_seq", rVar.cw());
            jSONObject.put("final_t", rVar.tl() ? "cache_ad" : "real_time_ad");
            jSONObject.put("load_t", rVar.g());
            jSONObject.put("meta_load_Optimization", nVar.u());
            jSONObject.put("serial_render", rVar.oq());
        } catch (Exception e) {
            vl.j(e);
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.cw(nVar, "splash_ad", "splash_total_duration", rVar.ae(), jSONObject);
    }

    public static void j(ry ryVar) {
        if (ryVar == null) {
            return;
        }
        ryVar.j(System.currentTimeMillis() - ryVar.kt());
    }

    public static void j(ry ryVar, ry ryVar2) {
        if (ryVar == null || ryVar2 == null) {
            return;
        }
        ryVar.vl(System.currentTimeMillis());
        ryVar2.vl(System.currentTimeMillis());
        if (tj.cw.get()) {
            ryVar.cw(0);
            ryVar2.cw(0);
            tj.cw.set(false);
        } else {
            ryVar.cw(1);
            ryVar2.cw(1);
        }
    }

    public static void j(ry ryVar, long j2) {
        if (ryVar == null) {
            return;
        }
        ryVar.xt(j2);
    }

    public static void j(ry ryVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar) {
        if (ryVar == null || tlVar == null) {
            return;
        }
        if (tlVar.up()) {
            ryVar.r(2);
        } else {
            ryVar.r(1);
        }
    }

    public static void j(ry ryVar, boolean z) {
        if (ryVar == null) {
            return;
        }
        if (z) {
            ryVar.up(1);
        } else {
            ryVar.up(2);
        }
    }

    public static void j(ry ryVar, com.bytedance.sdk.openadsdk.core.v.j.xt xtVar, Map<String, String> map) {
        if (xtVar == null || ryVar == null) {
            return;
        }
        int iXt = xtVar.xt();
        if (ryVar.g() == 0.0d) {
            ryVar.j(iXt / 1024.0f);
        }
        Bitmap bitmapJ = xtVar.j();
        if (bitmapJ != null && TextUtils.isEmpty(ryVar.oq())) {
            ryVar.j(bitmapJ.getWidth() + "X" + bitmapJ.getHeight());
        }
        if (map == null || map.size() <= 0 || ryVar.qv() != null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    jSONObject.put(str, map.get(str));
                } catch (Exception unused) {
                }
            }
        }
        ryVar.j(jSONObject);
    }

    public static void j(ry ryVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar) {
        if (ryVar == null || mVar == null) {
            return;
        }
        long jM = mVar.m();
        long jTl = mVar.tl();
        long jAe = mVar.ae();
        long jG = mVar.g();
        ryVar.r(jM);
        ryVar.up(jAe);
        ryVar.m(jTl);
        ryVar.ae(jG);
    }

    public static void j(n nVar, ry ryVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar) {
        if (nVar == null || ryVar == null || tlVar == null || tlVar.up() || ryVar.tl() == 1 || !v.xt().ry()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("image_size", ryVar.g());
            jSONObject.put("image_resolution", ryVar.oq());
            jSONObject.put("download_client_start_time", ryVar.av());
            jSONObject.put("download_net_time", ryVar.i());
            jSONObject.put("download_client_end_time", ryVar.w());
        } catch (Exception e) {
            vl.j(e);
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar, "splash_ad", "download_image_duration", System.currentTimeMillis() - ryVar.mi(), jSONObject);
    }

    public static void j(ry ryVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar, long j2) {
        if (ryVar == null || tlVar == null) {
            return;
        }
        long jAe = tlVar.ae();
        ryVar.oq(j2 - jAe);
        ryVar.kt(tlVar.tl() - jAe);
    }

    public static void j(boolean z, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar) {
        if (xtVar == null || aeVar == null) {
            return;
        }
        final com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = j(xtVar, z ? 4 : 3, nVar);
        if (xtVarJ == null) {
            return;
        }
        ws.j().cw(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.up.1
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                int iAe;
                int iR;
                JSONObject jSONObject = new JSONObject();
                com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar2 = aeVar;
                if (aeVar2 != null) {
                    iAe = aeVar2.ae();
                    iR = aeVar.r();
                } else {
                    iAe = 1;
                    iR = -1;
                }
                try {
                    jSONObject.put("if_have_cache", iAe);
                    jSONObject.put("if_have_rt_ads", iR);
                } catch (Throwable unused) {
                }
                return xtVarJ.xt(jSONObject.toString());
            }
        });
    }

    private static com.bytedance.sdk.openadsdk.core.kt.j.xt j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, int i, n nVar) {
        String strFs;
        String strTl;
        String strOs;
        if (nVar != null) {
            strFs = nVar.fs();
            strOs = nVar.os();
            strTl = uf.jy(nVar);
        } else {
            strFs = null;
            strTl = null;
            strOs = null;
        }
        if (TextUtils.isEmpty(strTl)) {
            strTl = uf.tl();
        }
        com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarCw = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().m(strTl).j(i).cw(xtVar.r());
        if (strFs != null) {
            xtVarCw.r(strFs);
        }
        if (strOs != null) {
            xtVarCw.tl(strOs);
        }
        return xtVarCw;
    }

    public static void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final long j2) {
        if (xtVar == null) {
            return;
        }
        ws.j().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.up.2
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("publisher_timeout_control", j2);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j(3).cw(xtVar.r()).m(uf.tl()).xt(jSONObject.toString());
            }
        });
    }

    public static void j(ry ryVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar, long j2, n nVar) {
        if (tlVar == null || ryVar == null || nVar == null) {
            return;
        }
        if (!tlVar.up()) {
            m.j(j2, false, true, nVar, 0L, "loadSuccess");
            if (!tlVar.m()) {
                j(ryVar, SystemClock.elapsedRealtime() - j2);
                com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar, "splash_ad", SystemClock.elapsedRealtime() - j2);
            } else {
                xt(ryVar, SystemClock.elapsedRealtime() - j2);
            }
        }
        j(ryVar, tlVar.m());
        j(ryVar, tlVar.r(), tlVar.g());
        j(ryVar, tlVar, System.currentTimeMillis());
        j(ryVar, tlVar.jy());
    }

    public static void j(ry ryVar, String str) {
        if (ryVar == null) {
            return;
        }
        ryVar.xt(str);
    }

    public static void j(boolean z, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final boolean z2, final boolean z3) {
        if (nVar == null || xtVar == null) {
            return;
        }
        final com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = j(xtVar, z ? 4 : 3, nVar);
        if (xtVarJ == null) {
            return;
        }
        ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.up.3
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (!z3) {
                        jSONObject.put("image_CacheType", z2 ? 1 : 2);
                    }
                } catch (Throwable unused) {
                }
                return xtVarJ.xt(jSONObject.toString());
            }
        });
    }

    public static void j(boolean z, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        if (nVar == null || xtVar == null) {
            return;
        }
        final com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = j(xtVar, z ? 4 : 3, nVar);
        if (xtVarJ == null) {
            return;
        }
        ws.j().r(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.up.4
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                return xtVarJ;
            }
        });
    }

    public static void j(n nVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.r rVar) {
        if (rVar == null || nVar == null || !v.xt().ry()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_control", rVar.j());
            jSONObject.put("render_sequence", rVar.xt());
            jSONObject.put("real_render_sequence", rVar.cw());
        } catch (Exception e) {
            vl.j(e);
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.xt(nVar, "splash_ad", "splash_render_duration", rVar.m(), jSONObject);
    }

    public static void j(n nVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.r rVar, g gVar) {
        if (nVar == null || gVar == null) {
            return;
        }
        if (hh.j(nVar) == 1) {
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "自渲染 ");
            rVar.cw(99);
        } else if (!gVar.xt()) {
            int iXt = hh.xt(nVar);
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "模版渲染 ".concat(String.valueOf(iXt)));
            rVar.cw(iXt);
        } else {
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "模版兜底 ");
            rVar.cw(99);
        }
    }

    public static void j(ry ryVar, ry ryVar2, nd ndVar, int i, int i2) {
        if (ryVar == null || ryVar2 == null) {
            return;
        }
        ryVar.j(i);
        ryVar.xt(i2);
        ryVar.az(ndVar.tl);
        ryVar2.j(i);
        ryVar2.xt(i2);
        ryVar2.az(ndVar.tl);
    }

    public static void j(ry ryVar, int i) {
        if (ryVar == null || ryVar.rn() >= i) {
            return;
        }
        ryVar.ae(i);
    }

    public static void j(int i, n nVar, String str, int i2) {
        if (i == 2) {
            if (j) {
                return;
            } else {
                j = true;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event_type", i);
            if (i == 1) {
                jSONObject.put("show_cnt", i2);
            }
            com.bytedance.sdk.openadsdk.core.jy.cw.cw(nVar, str, jSONObject);
        } catch (JSONException unused) {
        }
    }
}
