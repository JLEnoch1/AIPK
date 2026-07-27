package com.bytedance.sdk.openadsdk.core.video.r;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bykv.vk.openvk.component.video.api.up.j;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.bytedance.sdk.openadsdk.core.ch.ae;
import com.bytedance.sdk.openadsdk.core.ch.cw;
import com.bytedance.sdk.openadsdk.core.ch.jy;
import com.bytedance.sdk.openadsdk.core.ch.oq;
import com.bytedance.sdk.openadsdk.core.ch.tl;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.wq;
import com.bytedance.sdk.openadsdk.m.cw.qv;
import com.taobao.agoo.a.a.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static volatile com.bykv.vk.openvk.component.video.api.up.j j;
    private static volatile com.bykv.vk.openvk.component.video.api.up.j xt;

    /* JADX INFO: Access modifiers changed from: private */
    public static void cw(final r rVar, final j.InterfaceC0185j interfaceC0185j, final n nVar) {
        try {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            int iTl = nVar != null ? uf.tl(nVar) : 0;
            boolean zJ = oq.j();
            if (!xt(iTl) || !zJ) {
                j(rVar, interfaceC0185j, nVar, jCurrentTimeMillis, zJ);
                return;
            }
            if (v.j(10003) == null) {
                j(rVar, interfaceC0185j, nVar, jCurrentTimeMillis, zJ);
                return;
            }
            cw cwVar = (cw) AutoService.j(cw.class);
            if (cwVar == null || !cwVar.r()) {
                j(rVar, -1000, -8, "not init", (JSONObject) null, System.currentTimeMillis() - jCurrentTimeMillis);
                r(rVar, interfaceC0185j, nVar);
            } else {
                final JSONObject jSONObjectJ = new jy().j(rVar);
                cwVar.j("video_cache", jSONObjectJ, new ae() { // from class: com.bytedance.sdk.openadsdk.core.video.r.xt.2
                    @Override // com.bytedance.sdk.openadsdk.core.ch.ae
                    protected PluginValueSet j(int i, tl tlVar) {
                        ws.j();
                        ws.j(tlVar == null ? null : tlVar.r(), jSONObjectJ);
                        return xt.xt(i, tlVar, rVar, interfaceC0185j, jCurrentTimeMillis, nVar);
                    }
                });
            }
        } catch (Exception e) {
            vl.cw("pit predict error:" + e.getMessage());
        }
    }

    private static boolean j(int i) {
        return i == 3 || i == 4;
    }

    private static void r(final r rVar, final j.InterfaceC0185j interfaceC0185j, final n nVar) {
        rVar.m(6000);
        rVar.ae(6000);
        rVar.tl(6000);
        if (nVar != null) {
            if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
                return;
            }
            if (rVar.cw() == 400) {
                cw(rVar, nVar);
                return;
            }
            xt(rVar, nVar);
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        j.InterfaceC0185j interfaceC0185j2 = new j.InterfaceC0185j() { // from class: com.bytedance.sdk.openadsdk.core.video.r.xt.3
            @Override // com.bykv.vk.openvk.component.video.api.up.j.InterfaceC0185j
            public void j(r rVar2, int i) {
                j.InterfaceC0185j interfaceC0185j3 = interfaceC0185j;
                if (interfaceC0185j3 != null) {
                    interfaceC0185j3.j(rVar2, i);
                }
                if (nVar != null) {
                    xt.j(rVar, nVar, SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                vl.j("VideoPreloadUtils", "pit onVideoPreloadSuccess: ", rVar.i());
            }

            @Override // com.bykv.vk.openvk.component.video.api.up.j.InterfaceC0185j
            public void xt(r rVar2, int i) {
                j.InterfaceC0185j interfaceC0185j3 = interfaceC0185j;
                if (interfaceC0185j3 != null) {
                    interfaceC0185j3.j(rVar2, i);
                }
                n nVar2 = nVar;
                if (nVar2 != null) {
                    xt.cw(rVar, nVar2);
                }
                vl.j("VideoPreloadUtils", "pit cancel: ", rVar.i());
            }

            @Override // com.bykv.vk.openvk.component.video.api.up.j.InterfaceC0185j
            public void j(r rVar2, int i, String str) {
                j.InterfaceC0185j interfaceC0185j3 = interfaceC0185j;
                if (interfaceC0185j3 != null) {
                    interfaceC0185j3.j(rVar2, i, str);
                }
                if (nVar != null) {
                    xt.xt(rVar, nVar, SystemClock.elapsedRealtime() - jElapsedRealtime, i, str);
                }
                vl.j("VideoPreloadUtils", "pit onVideoPreloadFail: ", rVar.i());
            }
        };
        try {
            if (rVar.w() != 0 || Build.VERSION.SDK_INT >= 23) {
                xt(rVar).j(v.getContext(), rVar, interfaceC0185j2);
            } else {
                com.bykv.vk.openvk.component.video.j.xt.m.j.j().j(rVar);
            }
        } catch (Exception e) {
            if (interfaceC0185j != null) {
                vl.j("VideoPreloadUtils", "pit exception onVideoPreloadFail: ", rVar.i());
                interfaceC0185j.j(rVar, -1, e.getMessage());
            }
            if (nVar != null) {
                xt(rVar, nVar, SystemClock.elapsedRealtime() - jElapsedRealtime, -1, e.getMessage());
            }
            vl.j(e);
        }
    }

    private static com.bykv.vk.openvk.component.video.api.up.j xt(r rVar) {
        if (rVar.w() == 1) {
            if (xt == null) {
                synchronized (xt.class) {
                    if (xt == null) {
                        xt = new com.bytedance.sdk.component.vl.xt.xt.j();
                    }
                }
            }
            return xt;
        }
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new com.bykv.vk.openvk.component.video.j.j.xt.j();
                }
            }
        }
        return j;
    }

    private static boolean xt(int i) {
        return i == 8 || i == 7;
    }

    public static void j(final r rVar, final j.InterfaceC0185j interfaceC0185j) {
        if (rVar == null) {
            xt(null, interfaceC0185j, null);
            return;
        }
        rVar.m();
        rVar.jy();
        final n nVarJ = j(rVar);
        if (rVar.m() <= 0 && !rVar.jy()) {
            xt(rVar, interfaceC0185j, nVarJ);
        } else if (com.bytedance.sdk.openadsdk.l.ae.j()) {
            com.bytedance.sdk.openadsdk.l.ae.j(new g("csj_vPreload") { // from class: com.bytedance.sdk.openadsdk.core.video.r.xt.1
                @Override // java.lang.Runnable
                public void run() {
                    xt.cw(rVar, interfaceC0185j, nVarJ);
                }
            });
        } else {
            cw(rVar, interfaceC0185j, nVarJ);
        }
    }

    private static void j(r rVar, j.InterfaceC0185j interfaceC0185j, n nVar, long j2, boolean z) {
        j(rVar, -1000, z ? -6 : -9, "bridge is null", (JSONObject) null, System.currentTimeMillis() - j2);
        r(rVar, interfaceC0185j, nVar);
    }

    private static void xt(r rVar, j.InterfaceC0185j interfaceC0185j, n nVar) {
        if (interfaceC0185j != null) {
            interfaceC0185j.j(rVar, -100);
        }
        if (nVar != null) {
            if (xt(uf.tl(nVar)) || j(uf.tl(nVar))) {
                j(rVar, nVar, 0L);
            }
        }
    }

    private static void j(r rVar, int i, int i2, String str, JSONObject jSONObject, long j2) {
        JSONObject jSONObjectJ = rVar.j();
        try {
            jSONObjectJ.put("pitaya_cache_size", i);
            jSONObjectJ.put("pitaya_code", i2);
            jSONObjectJ.put("pitaya_msg", str);
            jSONObjectJ.put("ext_plugin_code", wq.xt());
            jSONObjectJ.put("package", jSONObject);
            jSONObjectJ.put("run_task_mills", j2);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static boolean cw(r rVar) {
        return Build.VERSION.SDK_INT >= 23 || rVar.w() != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PluginValueSet xt(int i, tl tlVar, r rVar, j.InterfaceC0185j interfaceC0185j, long j2, n nVar) {
        int iOptInt;
        int i2;
        String string;
        try {
        } catch (Exception e) {
            e.getMessage();
        }
        if (tlVar == null) {
            j(rVar, -1000, -2, "resultModel is null", (JSONObject) null, System.currentTimeMillis() - j2);
            r(rVar, interfaceC0185j, nVar);
            return null;
        }
        com.bytedance.sdk.openadsdk.i.j jVarCw = tlVar.cw();
        if (jVarCw == null) {
            j(rVar, -1000, -3, "result is null", (JSONObject) null, System.currentTimeMillis() - j2);
            r(rVar, interfaceC0185j, nVar);
            return null;
        }
        PluginValueSet pluginValueSetR = jVarCw.r();
        if (pluginValueSetR == null) {
            j(rVar, -1000, -4, "value is null", (JSONObject) null, System.currentTimeMillis() - j2);
            r(rVar, interfaceC0185j, nVar);
            return null;
        }
        JSONObject jSONObject = (JSONObject) pluginValueSetR.objectValue(2, JSONObject.class);
        pluginValueSetR.stringValue(5);
        JSONObject jSONObject2 = (JSONObject) pluginValueSetR.objectValue(3, JSONObject.class);
        JSONObject jSONObject3 = (JSONObject) pluginValueSetR.objectValue(4, JSONObject.class);
        if (!jVarCw.j() || jSONObject == null) {
            iOptInt = -1000;
            i2 = -5;
            string = null;
        } else {
            iOptInt = jSONObject.optInt("pitaya_cache_size", -1);
            int iOptInt2 = jSONObject.optInt("pitaya_code", 200);
            string = b.JSON_SUCCESS;
            jy.j(rVar, jSONObject, iOptInt, iOptInt2);
            i2 = iOptInt2;
        }
        if (!jVarCw.j() && jSONObject3 != null) {
            string = jSONObject3.toString();
        }
        j(rVar, iOptInt, i2, string, jSONObject2, System.currentTimeMillis() - j2);
        r(rVar, interfaceC0185j, nVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cw(r rVar, n nVar) {
        if (cw(rVar)) {
            String strXt = uf.xt(nVar);
            JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.m.xt.r.j(rVar, null, -1, rVar.w(), nVar, -1L);
            com.bytedance.sdk.openadsdk.m.cw.oq oqVar = new com.bytedance.sdk.openadsdk.m.cw.oq(rVar.av(), rVar.m());
            oqVar.j(rVar);
            com.bytedance.sdk.openadsdk.m.xt.r.r((com.bytedance.sdk.openadsdk.m.cw.xt<com.bytedance.sdk.openadsdk.m.cw.oq>) new com.bytedance.sdk.openadsdk.m.cw.xt(nVar, strXt, jSONObjectJ, oqVar));
        }
    }

    public static n j(r rVar) {
        if (rVar == null) {
            return null;
        }
        Object objUp = rVar.up("material_meta");
        if (objUp instanceof n) {
            return (n) objUp;
        }
        return null;
    }

    public static void j(r rVar, n nVar, long j2) {
        if (cw(rVar)) {
            String strXt = uf.xt(nVar);
            JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.m.xt.r.j(rVar, null, -1, rVar.w(), nVar, -1L);
            com.bytedance.sdk.openadsdk.m.cw.jy jyVar = new com.bytedance.sdk.openadsdk.m.cw.jy();
            jyVar.j(rVar.av());
            jyVar.j(rVar.m());
            jyVar.xt(j2);
            jyVar.j(rVar);
            if (rVar.f() == 1) {
                jyVar.cw(1L);
            } else {
                jyVar.cw(0L);
            }
            com.bytedance.sdk.openadsdk.m.xt.r.xt((com.bytedance.sdk.openadsdk.m.cw.xt<com.bytedance.sdk.openadsdk.m.cw.jy>) new com.bytedance.sdk.openadsdk.m.cw.xt(nVar, strXt, jSONObjectJ, jyVar));
        }
    }

    private static void xt(r rVar, n nVar) {
        if (cw(rVar)) {
            long jVl = rVar.jy() ? rVar.vl() : rVar.m();
            String strXt = uf.xt(nVar);
            JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.m.xt.r.j(rVar, null, -1, rVar.w(), nVar, -1L);
            com.bytedance.sdk.openadsdk.m.cw.vl vlVar = new com.bytedance.sdk.openadsdk.m.cw.vl(rVar.av(), jVl);
            vlVar.j(rVar);
            com.bytedance.sdk.openadsdk.m.xt.r.j((com.bytedance.sdk.openadsdk.m.cw.xt<com.bytedance.sdk.openadsdk.m.cw.vl>) new com.bytedance.sdk.openadsdk.m.cw.xt(nVar, strXt, jSONObjectJ, vlVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(r rVar, n nVar, long j2, int i, String str) {
        if (cw(rVar)) {
            String strXt = uf.xt(nVar);
            JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.m.xt.r.j(rVar, null, -1, rVar.w(), nVar, -1L);
            qv qvVar = new qv();
            qvVar.j(rVar.av());
            qvVar.j(rVar.m());
            qvVar.xt(j2);
            qvVar.j(i);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            qvVar.xt(str);
            qvVar.cw("");
            qvVar.j(rVar);
            com.bytedance.sdk.openadsdk.m.xt.r.cw((com.bytedance.sdk.openadsdk.m.cw.xt<qv>) new com.bytedance.sdk.openadsdk.m.cw.xt(nVar, strXt, jSONObjectJ, qvVar));
        }
    }
}
