package com.bytedance.sdk.openadsdk.core.up.j;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.component.reward.j.j.j;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.jy.j;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.nativeexpress.av;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.tj;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.aq;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.l;
import com.bytedance.sdk.openadsdk.core.tj.la;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.bytedance.sdk.openadsdk.core.tj.qa;
import com.bytedance.sdk.openadsdk.core.tj.rh;
import com.bytedance.sdk.openadsdk.core.tj.z;
import com.bytedance.sdk.openadsdk.core.up.r.r;
import com.bytedance.sdk.openadsdk.core.up.up.up;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.wq.j.m;
import com.umeng.analytics.pro.f;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements xt {
    protected com.bytedance.sdk.openadsdk.core.up.up.xt j;

    public cw(com.bytedance.sdk.openadsdk.core.up.up.xt xtVar) {
        this.j = xtVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean xt(String str, n nVar) {
        if (!v.xt().xt(str) || nVar == null) {
            return false;
        }
        int i = j() ? 7 : 8;
        n nVarXt = com.bytedance.sdk.openadsdk.core.component.reward.j.j.xt.j().xt(j(), str);
        if (nVarXt == null) {
            return false;
        }
        if (nVarXt.c() + nVarXt.ch() < System.currentTimeMillis()) {
            r.j(i).j(str);
            return true;
        }
        if (!TextUtils.equals(nVarXt.wq(), nVar.wq())) {
            if (com.bytedance.sdk.openadsdk.core.j.j(nVar, j() ? 7 : 8) != 200) {
                return true;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(nVar.rn());
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.get(next);
                nVarXt.ot().put(next, jSONObject.get(next));
            }
            nVarXt.tj(nVarXt.ot().toString());
        } catch (Exception e) {
            vl.j(e);
        }
        return false;
    }

    protected boolean j() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.j.xt
    public boolean j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, n nVar) {
        if (!com.bytedance.sdk.openadsdk.core.up.j.j(xtVar, nVar, j())) {
            return false;
        }
        j(xtVar, nVar, j());
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.j.xt
    public com.bytedance.sdk.openadsdk.core.up.up.cw j(final n nVar, final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final up upVar, Bundle bundle) {
        final com.bytedance.sdk.openadsdk.core.component.reward.cw cwVar = new com.bytedance.sdk.openadsdk.core.component.reward.cw(v.getContext(), nVar, xtVar);
        final boolean z = bundle.getBoolean("is_cache", false);
        final boolean z2 = bundle.getBoolean("is_playAgain", false);
        final long j = bundle.getLong(f.p);
        cwVar.j(z);
        cwVar.cw(z ? 101 : 102);
        if (nVar.xj() <= 0) {
            cwVar.j(System.currentTimeMillis() + 10500000);
        } else {
            cwVar.j(nVar.xj() * 1000);
        }
        if (!com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar) && !tj.cw(nVar) && !z.j(nVar) && z) {
            cwVar.m();
        }
        return new com.bytedance.sdk.openadsdk.core.up.up.cw() { // from class: com.bytedance.sdk.openadsdk.core.up.j.cw.1
            private final AtomicBoolean g = new AtomicBoolean(false);

            @Override // com.bytedance.sdk.openadsdk.core.up.up.cw
            public void cw() {
                if (this.g.compareAndSet(false, true)) {
                    if (z) {
                        com.bytedance.sdk.openadsdk.core.up.up.xt xtVar2 = cw.this.j;
                        if (xtVar2 != null) {
                            xtVar2.j().cw(xtVar, nVar);
                            return;
                        }
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.up.up.xt xtVar3 = cw.this.j;
                    if (xtVar3 != null) {
                        xtVar3.j().xt(xtVar, nVar);
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.up.up.cw
            public void j() {
                com.bytedance.sdk.openadsdk.core.up.up.xt xtVar2 = cw.this.j;
                if (xtVar2 != null) {
                    xtVar2.j().j(xtVar, nVar, cwVar, z);
                }
                up upVar2 = upVar;
                if (upVar2 != null) {
                    upVar2.j(cwVar);
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_play_again", z2);
                    jSONObject.put("is_from_cache", z);
                    jSONObject.put("is_adm", !TextUtils.isEmpty(xtVar.tj()));
                    jSONObject.put("cache_strategy", com.bytedance.sdk.openadsdk.core.component.reward.j.r.j(cw.this.j()));
                    jSONObject.put("src_req_id", nVar.hk());
                    jSONObject.put("is_map", nVar.ay());
                    jSONObject.put("load_duration", System.currentTimeMillis() - j);
                } catch (JSONException unused) {
                }
                ws.j().j(nVar, "stats_reward_full_ad_loaded", jSONObject);
                cw.this.j(this, nVar, xtVar);
            }

            @Override // com.bytedance.sdk.openadsdk.core.up.up.cw
            public void xt() {
                if (j != 0) {
                    com.bytedance.sdk.openadsdk.core.jy.cw.xt(nVar, uf.xt(xtVar.kt()), j);
                }
                cwVar.r(1);
                up upVar2 = upVar;
                if (upVar2 != null) {
                    upVar2.xt(cwVar);
                }
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.j.xt
    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, int i, String str, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
        if (xtVar != null) {
            j(xtVar.r(), i, str, xtVar2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.j.xt
    public com.bytedance.sdk.openadsdk.core.up.up.cw j(com.bytedance.sdk.openadsdk.core.tj.j jVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar, nd ndVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar2, up upVar) {
        if (jVar.xt() != null && !jVar.xt().isEmpty()) {
            Bundle bundle = ndVar == null ? null : ndVar.az;
            boolean z = bundle != null && bundle.getBoolean("is_preload", false);
            boolean z2 = bundle != null && bundle.getBoolean("is_playAgain", false);
            long j = bundle != null ? bundle.getLong(f.p, 0L) : 0L;
            jVar.xt().size();
            n nVar = jVar.xt().get(0);
            if (xt(xtVar2.r(), nVar)) {
                return null;
            }
            if (nVar.sj() && !j(jVar, xtVar2)) {
                j(jVar);
                if (z) {
                    com.bytedance.sdk.openadsdk.core.up.up.xt xtVar3 = this.j;
                    if (xtVar3 != null) {
                        xtVar3.j().j(xtVar2, nVar);
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("cache_strategy", com.bytedance.sdk.openadsdk.core.component.reward.j.r.j(j()));
                        jSONObject.put("src_req_id", nVar.hk());
                        jSONObject.put("is_map", nVar.ay());
                    } catch (Exception unused) {
                    }
                    ws.j().j(nVar, "stats_reward_full_preload", jSONObject);
                    return null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong(f.p, j);
                bundle2.putBoolean("is_playAgain", z2);
                bundle2.putBoolean("is_cache", false);
                return j(nVar, xtVar2, upVar, bundle2);
            }
            if (upVar != null) {
                upVar.j(-4, g.j(-4));
            }
            j(xtVar2.r(), -4, g.j(-4), xtVar);
            return null;
        }
        if (upVar != null) {
            upVar.j(-3, g.j(-3));
        }
        j(xtVar2.r(), -3, g.j(-3), xtVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, int i, String str2, com.bytedance.sdk.openadsdk.core.tj.xt xtVar) {
        xtVar.j(i);
        xtVar.xt(str2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cache_strategy", com.bytedance.sdk.openadsdk.core.component.reward.j.r.j(j()));
            jSONObject.put("app_id", oq.i().f());
            jSONObject.put("rit", str);
        } catch (Exception unused) {
        }
        xtVar.j(jSONObject);
        com.bytedance.sdk.openadsdk.core.tj.xt.j(xtVar);
    }

    protected void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, n nVar, boolean z) {
        if (nVar == null) {
            return;
        }
        new j.C0338j().up(nVar.fs()).j(z ? "rewarded_video" : "fullscreen_interstitial_ad").r(nVar.os()).xt("get_preload_ad").j(new com.bytedance.sdk.openadsdk.m.j.j() { // from class: com.bytedance.sdk.openadsdk.core.up.j.cw.2
            @Override // com.bytedance.sdk.openadsdk.m.j.j
            public void j(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                if (xtVar.v() != null) {
                    int iJ = m.j(xtVar.v());
                    if (iJ == 1) {
                        jSONObject2.put("req_type", 1);
                    } else if (iJ != 3) {
                        jSONObject2.put("req_type", -1);
                    } else {
                        jSONObject2.put("req_type", 3);
                    }
                }
                jSONObject2.put("preload_ad_type", 2);
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        });
    }

    protected void j(com.bytedance.sdk.openadsdk.core.up.up.cw cwVar, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        j(nVar, xtVar);
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            com.bytedance.sdk.openadsdk.core.video.cw.j.xt(nVar);
            cwVar.xt();
        } else {
            if (tj.cw(nVar)) {
                if (kt.j(nVar) && com.bytedance.sdk.openadsdk.l.oq.j(nVar)) {
                    j(xtVar, nVar, cwVar);
                }
                cwVar.xt();
                return;
            }
            j(xtVar, nVar, cwVar);
        }
    }

    protected void j(n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        aq aqVarM;
        xtVar.r();
        j(xtVar.r(), nVar);
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.g(nVar) && !com.bytedance.sdk.openadsdk.core.ugeno.oq.qv(nVar) && (aqVarM = hh.m(nVar)) != null) {
            com.bytedance.sdk.openadsdk.core.ugeno.oq.j(aqVarM.oq(), aqVarM.g(), (av) null);
        }
        if (j()) {
            for (qa qaVar : e.kt(nVar)) {
                com.bytedance.sdk.openadsdk.core.ugeno.m.j jVar = new com.bytedance.sdk.openadsdk.core.ugeno.m.j();
                jVar.j(qaVar.r());
                jVar.xt(qaVar.up());
                jVar.cw(qaVar.r());
                com.bytedance.sdk.openadsdk.core.ugeno.oq.j(qaVar.up(), qaVar.r(), (av) null);
            }
            for (qa qaVar2 : rh.up(nVar)) {
                com.bytedance.sdk.openadsdk.core.ugeno.m.j jVar2 = new com.bytedance.sdk.openadsdk.core.ugeno.m.j();
                jVar2.j(qaVar2.r());
                jVar2.xt(qaVar2.up());
                jVar2.cw(qaVar2.r());
                com.bytedance.sdk.openadsdk.core.ugeno.oq.j(qaVar2.up(), qaVar2.r(), (av) null);
            }
        }
    }

    private void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final n nVar, final com.bytedance.sdk.openadsdk.core.up.up.cw cwVar) {
        if (ln.ws(nVar) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            com.bykv.vk.openvk.component.video.api.cw.r rVarJ = ln.j(1, nVar);
            rVarJ.j("material_meta", nVar);
            rVarJ.j("ad_slot", xtVar);
            com.bytedance.sdk.openadsdk.core.video.r.xt.j(rVarJ, new com.bykv.vk.openvk.component.video.api.up.xt() { // from class: com.bytedance.sdk.openadsdk.core.up.j.cw.3
                @Override // com.bykv.vk.openvk.component.video.api.up.j.InterfaceC0185j
                public void j(com.bykv.vk.openvk.component.video.api.cw.r rVar, int i) {
                    vl.j("RewardAdStrategyCacher", "RewardFullLog: Cached ad onVideoPreloadSuccess");
                    com.bytedance.sdk.openadsdk.core.up.up.cw cwVar2 = cwVar;
                    if (cwVar2 != null) {
                        cwVar2.xt();
                    }
                }

                @Override // com.bykv.vk.openvk.component.video.api.up.j.InterfaceC0185j
                public void j(com.bykv.vk.openvk.component.video.api.cw.r rVar, int i, String str) {
                    vl.j("RewardAdStrategyCacher", "RewardFullLog: Cached ad onVideoPreloadFail");
                    if (!ln.vl(nVar)) {
                        vl.j("RewardAdStrategyCacher", "RewardFullLog: Cached ad onVideoPreloadFail and block onCached");
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.up.up.cw cwVar2 = cwVar;
                    if (cwVar2 != null) {
                        cwVar2.xt();
                    }
                }
            });
            return;
        }
        com.bytedance.sdk.openadsdk.core.component.reward.j.j.j.j(j(), nVar, new j.InterfaceC0317j<Object>() { // from class: com.bytedance.sdk.openadsdk.core.up.j.cw.4
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.j.j.j.InterfaceC0317j
            public void j(boolean z, Object obj) {
                com.bytedance.sdk.openadsdk.core.up.up.cw cwVar2 = cwVar;
                if (cwVar2 != null) {
                    cwVar2.xt();
                }
            }
        });
    }

    private void j(String str, n nVar) {
        try {
            h hVarIg = nVar.ig();
            if (hVarIg == null || TextUtils.isEmpty(hVarIg.j())) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.v.cw cwVar = new com.bytedance.sdk.openadsdk.core.v.cw(true);
            cwVar.j(str);
            cwVar.j(8);
            cwVar.cw(nVar.fs());
            cwVar.r(nVar.os());
            cwVar.xt(uf.jy(nVar));
            com.bytedance.sdk.openadsdk.g.xt.j(hVarIg).j(cwVar);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.tj.j jVar) {
        if (jVar.xt().size() <= 1) {
            return;
        }
        List<n> listSubList = jVar.xt().subList(1, jVar.xt().size());
        JSONArray jSONArray = new JSONArray();
        for (n nVar : listSubList) {
            l lVarNg = nVar.ng();
            if (lVarNg != null) {
                lVarNg.j(true);
            }
            jSONArray.put(nVar.tv());
        }
        if (jSONArray.length() > 0) {
            jVar.xt().get(0).uf(jSONArray.toString());
        }
    }

    protected boolean j(com.bytedance.sdk.openadsdk.core.tj.j jVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        List<n> listXt;
        if (jVar != null && (listXt = jVar.xt()) != null) {
            n nVar = listXt.get(0);
            if (la.xt(j(), nVar, false) && la.r(nVar) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.j.xt
    public void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        if (v.xt().xt(xtVar.r())) {
            nd ndVar = new nd();
            ndVar.j = 2;
            if (v.xt().oq(xtVar.r()) || xtVar.tl() > 0.0f) {
                ndVar.m = 2;
            }
            v.j().xt(xtVar, ndVar, j() ? 7 : 8, new s.xt() { // from class: com.bytedance.sdk.openadsdk.core.up.j.cw.5
                @Override // com.bytedance.sdk.openadsdk.core.s.xt
                public void j(int i, String str, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
                    xtVar2.j(i);
                    xtVar2.xt(str);
                    com.bytedance.sdk.openadsdk.core.tj.xt.j(xtVar2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.s.xt
                public void j(com.bytedance.sdk.openadsdk.core.tj.j jVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
                    if (jVar.xt() == null || jVar.xt().isEmpty()) {
                        cw.this.j(xtVar.r(), -3, g.j(-3), xtVar2);
                        return;
                    }
                    n nVar = jVar.xt().get(0);
                    if (cw.this.xt(xtVar.r(), nVar)) {
                        return;
                    }
                    if (nVar.sj() && !cw.this.j(jVar, xtVar)) {
                        cw.this.j(jVar);
                        com.bytedance.sdk.openadsdk.core.up.up.xt xtVar3 = cw.this.j;
                        if (xtVar3 != null) {
                            xtVar3.j().j(xtVar, nVar);
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("cache_strategy", com.bytedance.sdk.openadsdk.core.component.reward.j.r.j(cw.this.j()));
                            jSONObject.put("src_req_id", nVar.hk());
                            jSONObject.put("is_map", nVar.ay());
                        } catch (Exception unused) {
                        }
                        ws.j().j(nVar, "stats_reward_full_preload", jSONObject);
                        return;
                    }
                    cw.this.j(xtVar.r(), -4, g.j(-4), xtVar2);
                }
            });
        }
    }
}
