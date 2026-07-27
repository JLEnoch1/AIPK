package com.bytedance.sdk.openadsdk.m.xt;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.ch.jy;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.l.g;
import com.bytedance.sdk.openadsdk.m.cw.ae;
import com.bytedance.sdk.openadsdk.m.cw.av;
import com.bytedance.sdk.openadsdk.m.cw.az;
import com.bytedance.sdk.openadsdk.m.cw.i;
import com.bytedance.sdk.openadsdk.m.cw.m;
import com.bytedance.sdk.openadsdk.m.cw.oq;
import com.bytedance.sdk.openadsdk.m.cw.qv;
import com.bytedance.sdk.openadsdk.m.cw.tl;
import com.bytedance.sdk.openadsdk.m.cw.up;
import com.bytedance.sdk.openadsdk.m.cw.ws;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.cj;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private static final Map<com.bykv.vk.openvk.component.video.api.xt.j, i> j = Collections.synchronizedMap(new WeakHashMap());

    public static void cw(com.bytedance.sdk.openadsdk.m.cw.xt<qv> xtVar) {
        xt(xtVar, "load_video_error");
    }

    public static void r(com.bytedance.sdk.openadsdk.m.cw.xt<oq> xtVar) {
        xt(xtVar, "load_video_cancel");
    }

    public static void up(final com.bykv.vk.openvk.component.video.api.xt.j jVar, final i.j jVar2) {
        cw.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.11
            @Override // java.lang.Runnable
            public void run() {
                i.j jVar3;
                if (jVar == null || (jVar3 = jVar2) == null) {
                    return;
                }
                if (jVar3.vl() <= 0) {
                    vl.j("VideoEventManager", "Cancel log report when buffer count is 0");
                    return;
                }
                i iVar = (i) r.j.get(jVar);
                if (iVar == null) {
                    return;
                }
                com.bykv.vk.openvk.component.video.api.cw.r rVarR = iVar.r();
                n nVarUp = iVar.up();
                if (rVarR == null || nVarUp == null) {
                    return;
                }
                long jR = jVar2.r();
                if (jR <= 0) {
                    return;
                }
                ws wsVar = new ws();
                wsVar.j(jVar2.cw());
                wsVar.xt(jR);
                wsVar.j(jVar2.vl());
                JSONObject jSONObjectJ = r.j(rVarR, iVar.xt(), iVar.cw(), rVarR.w(), nVarUp, SystemClock.elapsedRealtime() - iVar.j());
                r.j(jSONObjectJ, rVarR.up("EXTRA_PLAY_ACTION"));
                com.bytedance.sdk.openadsdk.m.cw.xt xtVar = new com.bytedance.sdk.openadsdk.m.cw.xt(nVarUp, uf.xt(nVarUp), jSONObjectJ, wsVar);
                xtVar.j(jVar2.jy());
                r.xt(xtVar, "play_buffer");
            }
        });
    }

    public static void cw(final com.bykv.vk.openvk.component.video.api.xt.j jVar, final i.j jVar2) {
        cw.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.8
            @Override // java.lang.Runnable
            public void run() {
                i iVar;
                if (jVar == null || jVar2 == null || (iVar = (i) r.j.get(jVar)) == null) {
                    return;
                }
                com.bykv.vk.openvk.component.video.api.cw.r rVarR = iVar.r();
                n nVarUp = iVar.up();
                if (rVarR == null || nVarUp == null) {
                    return;
                }
                long jXt = jVar2.xt();
                long jR = jVar2.r();
                com.bytedance.sdk.openadsdk.m.cw.cw cwVar = new com.bytedance.sdk.openadsdk.m.cw.cw();
                cwVar.cw(jVar2.cw());
                cwVar.r(jR);
                cwVar.xt(jVar2.ae());
                cwVar.cw(jVar2.tl());
                cwVar.xt(g.j(nVarUp.ly()).xt(rVarR));
                cwVar.j(jXt);
                cwVar.j(jVar2.g());
                JSONObject jSONObjectJ = r.j(rVarR, iVar.xt(), iVar.cw(), rVarR.w(), nVarUp, SystemClock.elapsedRealtime() - iVar.j());
                r.j(jSONObjectJ, rVarR.up("EXTRA_PLAY_START"));
                com.bytedance.sdk.openadsdk.m.cw.xt xtVar = new com.bytedance.sdk.openadsdk.m.cw.xt(nVarUp, uf.xt(nVarUp), jSONObjectJ, cwVar);
                xtVar.j(jVar2.jy());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jXt);
                    jSONObject.put("percent", jVar2.g());
                    r.xt(xtVar, "endcard_skip", jSONObject);
                } catch (JSONException e) {
                    vl.j(e);
                }
                cw.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        r.j.remove(jVar);
                    }
                }, 1000L);
            }
        });
    }

    public static void r(final com.bykv.vk.openvk.component.video.api.xt.j jVar, final i.j jVar2) {
        cw.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.10
            @Override // java.lang.Runnable
            public void run() {
                i.j jVar3;
                com.bykv.vk.openvk.component.video.api.xt.j jVar4 = jVar;
                if (jVar4 == null || (jVar3 = jVar2) == null) {
                    return;
                }
                r.up(jVar4, jVar3);
                i iVar = (i) r.j.get(jVar);
                if (iVar == null) {
                    return;
                }
                com.bykv.vk.openvk.component.video.api.cw.r rVarR = iVar.r();
                n nVarUp = iVar.up();
                if (rVarR == null || nVarUp == null) {
                    return;
                }
                long jXt = jVar2.xt();
                long jR = jVar2.r();
                if (jR <= 0) {
                    return;
                }
                ae aeVar = new ae();
                aeVar.xt(jVar2.cw());
                aeVar.j(jR);
                aeVar.j(jVar2.qv());
                JSONObject jSONObjectJ = r.j(rVarR, iVar.xt(), iVar.cw(), rVarR.w(), nVarUp, SystemClock.elapsedRealtime() - iVar.j());
                r.j(jSONObjectJ, rVarR.up("EXTRA_PLAY_ACTION"));
                com.bytedance.sdk.openadsdk.m.cw.xt xtVar = new com.bytedance.sdk.openadsdk.m.cw.xt(nVarUp, uf.xt(nVarUp), jSONObjectJ, aeVar);
                xtVar.j(jVar2.jy());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jXt);
                    jSONObject.put("percent", jVar2.g());
                    jy.j(jXt, nVarUp, rVarR);
                    r.xt(xtVar, r.xt(nVarUp, "feed_over"), jSONObject);
                } catch (JSONException e) {
                    vl.j(e);
                }
                r.j.remove(jVar);
            }
        });
    }

    private static boolean up(com.bytedance.sdk.openadsdk.m.cw.xt xtVar) {
        n nVarJ;
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr;
        if (xtVar == null || !xtVar.up() || (nVarJ = xtVar.j()) == null || (xtVarRr = nVarJ.rr()) == null) {
            return false;
        }
        String strF = xtVarRr.f();
        if (TextUtils.isEmpty(strF)) {
            return false;
        }
        try {
            JSONArray jSONArray = new JSONArray(strF);
            int length = jSONArray.length();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.getJSONObject(i).optString("name");
                if ("content_did".equalsIgnoreCase(strOptString)) {
                    z = true;
                } else if ("content_utmsource".equalsIgnoreCase(strOptString)) {
                    z2 = true;
                } else if ("content_sdk_version".equalsIgnoreCase(strOptString)) {
                    z3 = true;
                }
            }
            return z && z2 && z3;
        } catch (JSONException e) {
            e.getMessage();
            return false;
        }
    }

    public static void xt(com.bytedance.sdk.openadsdk.m.cw.xt<com.bytedance.sdk.openadsdk.m.cw.jy> xtVar) {
        xt(xtVar, "load_video_success");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long cw(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        if (rVar == null) {
            return 0L;
        }
        com.bykv.vk.openvk.component.video.api.cw.cw cwVarX = rVar.ws() ? rVar.x() : rVar.v();
        if (cwVarX != null) {
            return Double.valueOf(cwVarX.m() * 1000.0d).longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String r(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        return new File(rVar.up(), rVar.i()).getAbsolutePath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String xt(n nVar, String str) {
        if (nVar == null || !uf.m(nVar) || !uf.ae(nVar)) {
            return str;
        }
        str.hashCode();
        switch (str) {
        }
        return str;
    }

    public static void xt(final com.bykv.vk.openvk.component.video.api.xt.j jVar, final i.j jVar2) {
        cw.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.6
            @Override // java.lang.Runnable
            public void run() {
                i iVar;
                if (jVar == null || jVar2 == null || (iVar = (i) r.j.get(jVar)) == null) {
                    return;
                }
                com.bykv.vk.openvk.component.video.api.cw.r rVarR = iVar.r();
                n nVarUp = iVar.up();
                if (rVarR == null || nVarUp == null) {
                    return;
                }
                long jXt = jVar2.xt();
                long jR = jVar2.r();
                if (jR <= 0 || jXt <= 0) {
                    return;
                }
                m mVar = new m();
                mVar.j(jVar2.cw());
                mVar.xt(jR);
                JSONObject jSONObjectJ = r.j(rVarR, iVar.xt(), iVar.cw(), rVarR.w(), nVarUp, SystemClock.elapsedRealtime() - iVar.j());
                r.j(jSONObjectJ, rVarR.up("EXTRA_PLAY_ACTION"));
                com.bytedance.sdk.openadsdk.m.cw.xt xtVar = new com.bytedance.sdk.openadsdk.m.cw.xt(nVarUp, uf.xt(nVarUp), jSONObjectJ, mVar);
                xtVar.j(jVar2.jy());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jXt);
                    jSONObject.put("percent", jVar2.g());
                    r.xt(xtVar, "feed_continue", jSONObject);
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
        });
    }

    public static JSONObject j(com.bykv.vk.openvk.component.video.api.cw.r rVar, String str, int i, int i2, n nVar, long j2) {
        com.bykv.vk.openvk.component.video.api.cw.cw cwVarV;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("session_id", str);
            }
            if (i > 0) {
                jSONObject.put("play_type", String.valueOf(i));
            }
            if (com.bytedance.sdk.openadsdk.l.oq.j(nVar)) {
                jSONObject.put("is_audio", 1);
            }
            if (rVar != null) {
                if (rVar.ws()) {
                    cwVarV = rVar.x();
                    jSONObject.put("codec", "h265");
                } else {
                    cwVarV = rVar.v();
                }
                if (cwVarV != null) {
                    jSONObject.put("video_resolution", cwVarV.g());
                    jSONObject.put("video_size", Long.valueOf(cwVarV.up()));
                    String strVl = cwVarV.vl();
                    jSONObject.put("video_url", strVl);
                    jSONObject.put("is_expired", uf.vl(strVl));
                    jSONObject.put("send_duration", Math.floor(System.currentTimeMillis() - (uf.vl(nVar) * 1000.0d)));
                    jSONObject.put("start_duration", j2);
                    jSONObject.put("player_type", i2);
                    jSONObject.put("play_speed_ratio", cwVarV.tl());
                    if (cwVarV.ae() > 0.0d) {
                        jSONObject.put(cj.r, cwVarV.ae());
                    }
                }
            }
            if (nVar != null) {
                jSONObject.put("dynamic_join_type", nVar.to());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(com.bytedance.sdk.openadsdk.m.cw.xt xtVar, String str) {
        xt(xtVar, str, (JSONObject) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(final com.bytedance.sdk.openadsdk.m.cw.xt xtVar, String str, JSONObject jSONObject) {
        if (xtVar == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (xtVar.up() && !TextUtils.isEmpty(xtVar.xt()) && !up(xtVar)) {
            String strXt = xtVar.xt();
            strXt.hashCode();
            switch (strXt) {
                case "stream":
                case "embeded_ad":
                case "draw_ad":
                    str = "customer_".concat(String.valueOf(str));
                    break;
            }
        }
        xt.j(str, xtVar.j());
        com.bytedance.sdk.openadsdk.core.jy.cw.j(xtVar.j(), xtVar.xt(), str, jSONObject, new com.bytedance.sdk.openadsdk.m.j.j() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.2
            @Override // com.bytedance.sdk.openadsdk.m.j.j
            public void j(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObjectCw = xtVar.cw();
                if (xtVar.r() != null) {
                    xtVar.r().a_(jSONObjectCw);
                }
                jSONObject2.put("ad_extra_data", jSONObjectCw.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(final n nVar, final com.bykv.vk.openvk.component.video.api.cw.r rVar, final i.j jVar) {
        com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.3
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", r.cw(rVar));
                jSONObject.put("player_duration", jVar.r());
                jSONObject.put("cache_path_type", g.r());
                jSONObject.put("url", rVar.av());
                jSONObject.put(FileAttachment.KEY_PATH, r.r(rVar));
                jSONObject.put("player_type", rVar.w());
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("pangle_video_play_state").j(uf.tl(nVar)).xt(jSONObject.toString());
            }
        }, "pangle_video_play_state");
    }

    public static synchronized com.bykv.vk.openvk.component.video.api.cw.r xt(com.bykv.vk.openvk.component.video.api.xt.j jVar) {
        if (jVar == null) {
            return null;
        }
        i iVar = j.get(jVar);
        if (iVar == null) {
            return null;
        }
        return iVar.r();
    }

    public static void j(com.bytedance.sdk.openadsdk.m.cw.xt<com.bytedance.sdk.openadsdk.m.cw.vl> xtVar) {
        xt(xtVar, "load_video_start");
    }

    public static boolean j(n nVar, com.bykv.vk.openvk.component.video.api.xt.j jVar, com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        int iLy = nVar.ly();
        com.bykv.vk.openvk.component.video.api.j.xt xtVarJ = g.j(iLy);
        if (iLy != 0) {
            if (iLy == 1) {
                return xtVarJ.j(rVar);
            }
            return false;
        }
        long jXt = xtVarJ.xt(rVar);
        boolean zJy = rVar.jy();
        int iM = rVar.m();
        if (zJy) {
            iM = (int) rVar.vl();
        }
        int iXt = rVar.xt();
        if (iXt > 0) {
            iM = iXt;
        }
        return jXt >= ((long) iM);
    }

    public static void j(final n nVar, final com.bykv.vk.openvk.component.video.api.xt.j jVar, final com.bykv.vk.openvk.component.video.api.cw.r rVar, final boolean z) {
        cw.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.1
            @Override // java.lang.Runnable
            public void run() {
                if (nVar == null || jVar == null || rVar == null) {
                    return;
                }
                String string = UUID.randomUUID().toString();
                com.bykv.vk.openvk.component.video.api.j.xt xtVarJ = g.j(nVar.ly());
                int i = r.j(nVar, jVar, rVar) ? 1 : 2;
                r.j.put(jVar, new i(SystemClock.elapsedRealtime(), string, i, rVar, nVar));
                long jXt = xtVarJ.xt(rVar);
                av avVar = new av();
                if (jXt > 0) {
                    avVar.j(jXt);
                }
                avVar.j(z);
                jy.j(i, jXt, nVar, rVar);
                com.bykv.vk.openvk.component.video.api.cw.r rVar2 = rVar;
                JSONObject jSONObjectJ = r.j(rVar2, string, i, rVar2.w(), nVar, 0L);
                r.j(jSONObjectJ, rVar.up("EXTRA_PLAY_START"));
                com.bytedance.sdk.openadsdk.m.cw.xt xtVar = new com.bytedance.sdk.openadsdk.m.cw.xt(nVar, uf.xt(nVar), jSONObjectJ, avVar);
                xtVar.j(rVar.w() == -1);
                r.xt(xtVar, "play_start");
            }
        });
    }

    public static void j(final com.bykv.vk.openvk.component.video.api.xt.j jVar, final i.j jVar2) {
        cw.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.4
            @Override // java.lang.Runnable
            public void run() {
                i iVar;
                if (jVar == null || jVar2 == null || (iVar = (i) r.j.get(jVar)) == null) {
                    return;
                }
                com.bykv.vk.openvk.component.video.api.cw.r rVarR = iVar.r();
                n nVarUp = iVar.up();
                if (rVarR == null || nVarUp == null) {
                    return;
                }
                if (!com.bytedance.sdk.openadsdk.l.oq.j(nVarUp) || kt.xt(nVarUp)) {
                    if (!jVar2.jy()) {
                        r.xt(nVarUp, rVarR, jVar2);
                    }
                    com.bytedance.sdk.openadsdk.m.cw.g gVar = new com.bytedance.sdk.openadsdk.m.cw.g();
                    gVar.xt(jVar2.ws() ? 1 : 0);
                    gVar.j(jVar2.az() ? 1 : 0);
                    gVar.xt(g.j(nVarUp.ly()).xt(rVarR));
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - iVar.j();
                    gVar.j(jElapsedRealtime);
                    JSONObject jSONObjectJ = r.j(rVarR, iVar.xt(), iVar.cw(), rVarR.w(), nVarUp, jElapsedRealtime);
                    r.j(jSONObjectJ, rVarR.up("EXTRA_PLAY_START"));
                    com.bytedance.sdk.openadsdk.m.cw.xt xtVar = new com.bytedance.sdk.openadsdk.m.cw.xt(nVarUp, uf.xt(nVarUp), jSONObjectJ, gVar);
                    xtVar.j(jVar2.jy());
                    r.xt(xtVar, r.xt(nVarUp, "feed_play"));
                }
            }
        });
    }

    public static String j(com.bykv.vk.openvk.component.video.api.xt.j jVar) {
        i iVar;
        if (jVar == null || (iVar = j.get(jVar)) == null) {
            return "empty";
        }
        String strXt = iVar.xt();
        return TextUtils.isEmpty(strXt) ? "empty" : strXt;
    }

    public static void j(final com.bykv.vk.openvk.component.video.api.xt.j jVar, final i.j jVar2, final int i) {
        cw.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.5
            @Override // java.lang.Runnable
            public void run() {
                i iVar;
                if (jVar == null || jVar2 == null || (iVar = (i) r.j.get(jVar)) == null) {
                    return;
                }
                com.bykv.vk.openvk.component.video.api.cw.r rVarR = iVar.r();
                n nVarUp = iVar.up();
                if (rVarR == null || nVarUp == null) {
                    return;
                }
                long jXt = jVar2.xt();
                long jR = jVar2.r();
                if (jR <= 0 || jXt <= 0) {
                    return;
                }
                tl tlVar = new tl();
                tlVar.j(jVar2.cw());
                tlVar.xt(jR);
                tlVar.j(i);
                tlVar.j(jVar2.av());
                JSONObject jSONObjectJ = r.j(rVarR, iVar.xt(), iVar.cw(), rVarR.w(), nVarUp, SystemClock.elapsedRealtime() - iVar.j());
                r.j(jSONObjectJ, rVarR.up("EXTRA_PLAY_ACTION"));
                com.bytedance.sdk.openadsdk.m.cw.xt xtVar = new com.bytedance.sdk.openadsdk.m.cw.xt(nVarUp, uf.xt(nVarUp), jSONObjectJ, tlVar);
                xtVar.j(jVar2.jy());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jXt);
                    jSONObject.put("percent", jVar2.g());
                    r.xt(xtVar, "feed_pause", jSONObject);
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
        });
    }

    public static void j(final com.bykv.vk.openvk.component.video.api.xt.j jVar, final i.j jVar2, final String str, final int i, final boolean z) {
        cw.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.7
            @Override // java.lang.Runnable
            public void run() {
                i iVar;
                if (jVar == null || jVar2 == null || (iVar = (i) r.j.get(jVar)) == null) {
                    return;
                }
                com.bykv.vk.openvk.component.video.api.cw.r rVarR = iVar.r();
                n nVarUp = iVar.up();
                if (rVarR == null || nVarUp == null) {
                    return;
                }
                long jXt = jVar2.xt();
                long jR = jVar2.r();
                if (jR < 0) {
                    return;
                }
                az azVar = new az();
                azVar.cw(jVar2.cw());
                azVar.r(jR);
                azVar.cw(jVar2.up());
                azVar.r(jVar2.m());
                azVar.xt(i);
                azVar.xt(g.j(nVarUp.ly()).xt(rVarR));
                azVar.j(str);
                JSONArray jSONArrayJ = jVar2.j();
                if (jSONArrayJ != null) {
                    azVar.j(jSONArrayJ);
                }
                azVar.j(jXt);
                azVar.j(jVar2.g());
                azVar.j(z);
                JSONObject jSONObjectJ = r.j(rVarR, iVar.xt(), iVar.cw(), rVarR.w(), nVarUp, SystemClock.elapsedRealtime() - iVar.j());
                r.j(jSONObjectJ, rVarR.up("EXTRA_PLAY_START"));
                com.bytedance.sdk.openadsdk.m.cw.xt xtVar = new com.bytedance.sdk.openadsdk.m.cw.xt(nVarUp, uf.xt(nVarUp), jSONObjectJ, azVar);
                xtVar.j(jVar2.jy());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jXt);
                    jSONObject.put("percent", jVar2.g());
                    r.xt(xtVar, "play_error", jSONObject);
                } catch (JSONException e) {
                    vl.j(e);
                }
                cw.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        r.j.remove(jVar);
                    }
                }, 1000L);
            }
        });
    }

    public static void j(final com.bykv.vk.openvk.component.video.api.xt.j jVar, final i.j jVar2, final Map<String, Object> map, final int i) {
        cw.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.xt.r.9
            @Override // java.lang.Runnable
            public void run() {
                i iVar;
                if (jVar == null || jVar2 == null || (iVar = (i) r.j.get(jVar)) == null) {
                    return;
                }
                com.bykv.vk.openvk.component.video.api.cw.r rVarR = iVar.r();
                n nVarUp = iVar.up();
                if (rVarR == null || nVarUp == null) {
                    return;
                }
                long jXt = jVar2.xt();
                long jR = jVar2.r();
                if (jR <= 0) {
                    return;
                }
                up upVar = new up();
                upVar.xt(jVar2.cw());
                upVar.j(jR);
                upVar.xt(jVar2.oq());
                upVar.cw(jVar2.qv());
                upVar.j(i);
                JSONObject jSONObjectJ = r.j(rVarR, iVar.xt(), iVar.cw(), rVarR.w(), nVarUp, SystemClock.elapsedRealtime() - iVar.j());
                r.j(jSONObjectJ, map);
                com.bytedance.sdk.openadsdk.m.cw.xt xtVar = new com.bytedance.sdk.openadsdk.m.cw.xt(nVarUp, uf.xt(nVarUp), jSONObjectJ, upVar);
                xtVar.j(jVar2.jy());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jXt);
                    jSONObject.put("percent", jVar2.g());
                    jy.j(jXt, nVarUp, rVarR);
                    r.xt(xtVar, r.xt(nVarUp, "feed_break"), jSONObject);
                } catch (JSONException e) {
                    vl.j(e);
                }
                r.j.remove(jVar);
            }
        });
    }

    public static void j(JSONObject jSONObject, Object obj) {
        if (jSONObject == null) {
            return;
        }
        Map map = null;
        try {
            if (obj instanceof Map) {
                map = (Map) obj;
            }
        } catch (Exception unused) {
        }
        if (map != null) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (JSONException e) {
                vl.j(e);
            }
        }
    }
}
