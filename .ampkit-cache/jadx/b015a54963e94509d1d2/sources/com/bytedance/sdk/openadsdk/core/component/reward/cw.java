package com.bytedance.sdk.openadsdk.core.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.xt;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoLandscapeActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.j.up;
import com.bytedance.sdk.openadsdk.core.component.reward.r.r;
import com.bytedance.sdk.openadsdk.core.jy.j;
import com.bytedance.sdk.openadsdk.core.qv.tl;
import com.bytedance.sdk.openadsdk.core.qv.xt.j;
import com.bytedance.sdk.openadsdk.core.rn.l;
import com.bytedance.sdk.openadsdk.core.rn.tj;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.rh;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.i.cw.xt.az;
import com.bytedance.sdk.openadsdk.l.ae;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.bytedance.sdk.openadsdk.mediation.MediationRewardManagerDefault;
import com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.m;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends az {
    private String av;
    private final com.bytedance.sdk.openadsdk.i.cw.cw.xt cw;
    private com.bytedance.sdk.openadsdk.a.j.xt.j.j g;
    private String i;
    private final Context j;
    private int jy;
    private long m;
    private boolean mi;
    private com.bytedance.sdk.openadsdk.a.j.xt.j.xt oq;
    private com.bytedance.sdk.openadsdk.core.qv.xt.j qv;
    private com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.cw s;
    private com.bytedance.sdk.openadsdk.a.j.xt.j.j tl;
    private String up;
    private String vl;
    private boolean w;
    private boolean ws;
    private final n xt;
    private final AtomicBoolean ae = new AtomicBoolean(false);
    private int az = 1;
    private int kt = 102;
    private int tj = -1;
    private Double f = null;
    private boolean v = false;
    private boolean x = false;
    private long ch = System.currentTimeMillis();
    private boolean r = false;

    public cw(Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        this.j = context;
        this.xt = nVar;
        this.cw = xtVar;
        this.vl = nVar.hashCode() + nVar.ej() + hashCode();
    }

    private void g() {
        com.bytedance.sdk.openadsdk.a.j.xt.j.j jVar = this.tl;
        if (jVar != null) {
            j.j(this.vl, jVar);
        }
        if (this.g != null) {
            j.j(rh.j(this.vl), this.g);
        }
        if (this.oq != null) {
            cw(true);
            j.j(rh.xt(this.vl), this.oq);
        }
    }

    public void ae() {
        if (this.xt == null || this.cw == null || this.ws || v.xt().mp() != 0) {
            return;
        }
        try {
            if (this.r) {
                up.j().j(this.cw);
            }
        } catch (Throwable unused) {
        }
    }

    public void m() {
        if (this.ae.get()) {
            return;
        }
        this.r = true;
    }

    public void r(int i) {
        this.tj = i;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public m up() {
        return new MediationRewardManagerDefault();
    }

    public void cw(int i) {
        this.kt = i;
    }

    public void j(com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.cw cwVar) {
        this.s = cwVar;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public long r() {
        return this.m;
    }

    public void xt(int i) {
        this.az = i;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public int cw() {
        n nVar = this.xt;
        if (nVar == null) {
            return -1;
        }
        if (tj.cw(nVar)) {
            return 2;
        }
        if (tj.r(this.xt)) {
            return 1;
        }
        return com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.xt) ? 3 : 0;
    }

    public void j(int i) {
        this.jy = i;
    }

    public void xt(String str) {
        this.i = str;
    }

    public void j(String str) {
        this.av = str;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void xt(com.bytedance.sdk.openadsdk.a.j.xt.j.j jVar) {
        if (this.ae.get()) {
            j.j(rh.j(this.vl), jVar);
        } else {
            this.g = jVar;
        }
    }

    public void j(boolean z) {
        this.mi = z;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void j(com.bytedance.sdk.openadsdk.a.j.xt.j.j jVar) {
        if (this.ae.get()) {
            j.j(this.vl, jVar);
        } else {
            this.tl = jVar;
        }
    }

    public void cw(String str) {
        this.vl = str;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public Map<String, Object> xt() {
        n nVar = this.xt;
        if (nVar == null) {
            return null;
        }
        Map<String, Object> mapLg = nVar.lg();
        mapLg.put("expireTimestamp", Long.valueOf(r()));
        mapLg.put("materialMetaIsFromPreload", Boolean.valueOf(this.mi));
        mapLg.put("adSceneType", Integer.valueOf(r.j(this.xt)));
        return mapLg;
    }

    public void cw(boolean z) {
        this.w = z;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void j(com.bytedance.sdk.openadsdk.a.j.xt.j.xt xtVar) {
        if (this.ae.get()) {
            cw(true);
            j.j(rh.xt(this.vl), xtVar);
        } else {
            this.oq = xtVar;
        }
    }

    public void xt(boolean z) {
        this.ws = z;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
        this.qv = j.C0348j.j(cwVar);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void xt(Double d) {
        this.f = d;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public int j() {
        n nVar = this.xt;
        if (nVar == null) {
            return -1;
        }
        return nVar.jl();
    }

    public void j(long j) {
        this.m = j;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void j(Activity activity) {
        Intent intent;
        n nVar = this.xt;
        String strOs = nVar != null ? nVar.os() : "";
        n nVar2 = this.xt;
        new j.C0338j().up(nVar2 != null ? nVar2.fs() : "0").j("rewarded_video").xt("show_start").r(strOs).j((com.bytedance.sdk.openadsdk.m.j.j) null);
        if (activity != null && activity.isFinishing()) {
            vl.r("TTRewardVideoAdImpl", "showRewardVideoAd error1: activity is finishing");
            activity = null;
        }
        if (this.ae.get()) {
            return;
        }
        this.ae.set(true);
        n nVar3 = this.xt;
        if (nVar3 == null || ln.ws(nVar3) == null) {
            return;
        }
        if (j() == 4) {
            ae.j(new g("reward_register_download") { // from class: com.bytedance.sdk.openadsdk.core.component.reward.cw.1
                @Override // java.lang.Runnable
                public void run() {
                    tl.j(cw.this.j, cw.this.xt, "rewarded_video", false).j(cw.this.qv);
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.xt.j().j("reward_video_show_time", System.currentTimeMillis());
        Context context = activity == null ? this.j : activity;
        if (context == null) {
            context = v.getContext();
        }
        g();
        if (this.xt.zw() == 2) {
            intent = new Intent(context, (Class<?>) TTRewardVideoLandscapeActivity.class);
        } else {
            intent = new Intent(context, (Class<?>) TTRewardVideoActivity.class);
        }
        if (activity == null) {
            intent.addFlags(268435456);
        }
        if (this.ws) {
            intent.putExtra("is_play_again", true);
            intent.putExtra("play_again_count", this.az);
        } else {
            this.jy = uf.g(this.xt);
        }
        intent.putExtra("source_rit_id", this.jy);
        intent.putExtra("custom_play_again", this.w);
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar = this.cw;
        if (xtVar != null) {
            intent.putExtra("media_extra", xtVar.jy());
            intent.putExtra("user_id", this.cw.ws());
            intent.putExtra(MediationConstant.REWARD_NAME, this.cw.x());
            intent.putExtra(MediationConstant.REWARD_AMOUNT, this.cw.ch());
            intent.putExtra("is_adm", !TextUtils.isEmpty(this.cw.tj()));
        }
        if (this.ws && !TextUtils.isEmpty(this.av) && !TextUtils.isEmpty(this.i)) {
            intent.putExtra("reward_again_name", this.av);
            intent.putExtra("reward_again_amount", this.i);
        }
        intent.putExtra("is_preload", this.r);
        intent.putExtra("object_create_ts", this.ch);
        Double d = this.f;
        intent.putExtra("_client_bidding_aution_price", d != null ? String.valueOf(d) : "");
        if (!TextUtils.isEmpty(this.up)) {
            intent.putExtra("rit_scene", this.up);
        }
        this.xt.tl(this.mi);
        this.xt.c(this.kt);
        int i = this.tj;
        if (i != -1) {
            intent.putExtra("key_video_cache_callback", i);
        }
        uf.j(intent, this.xt);
        intent.putExtra("multi_process_key", this.vl);
        com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.cw cwVar = this.s;
        if (cwVar != null) {
            intent.putExtra("insert_ad_bundle", cwVar.g().toString());
        }
        j(context, intent);
        com.bytedance.sdk.openadsdk.core.ae.r.j().j(this.xt).j(7);
    }

    private void j(Context context, Intent intent) {
        com.bytedance.sdk.component.utils.xt.j(context, intent, new xt.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.cw.2
            @Override // com.bytedance.sdk.component.utils.xt.j
            public void j() {
            }

            @Override // com.bytedance.sdk.component.utils.xt.j
            public void j(Throwable th) {
                vl.cw("TTRewardVideoAdImpl", "show reward video error: ", th);
            }
        });
        if (this.cw == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.component.reward.j.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.component.reward.j.j.xt.j();
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar = this.cw;
        xtVarJ.j(xtVar, xtVar.r());
        if (rh.j(this.xt)) {
            com.bytedance.sdk.openadsdk.core.component.reward.j.j.xt.j().xt(this.cw, rh.r(this.xt));
        }
        com.bytedance.sdk.openadsdk.core.component.reward.j.r.j(true, this.ws).j(this.cw.r(), this.xt);
        ae();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void j(Activity activity, Object obj, String str) {
        if (obj == null) {
            vl.r("TTRewardVideoAdImpl", "The param ritScenes can not be null!");
            return;
        }
        String strJ = com.bytedance.sdk.openadsdk.core.wq.j.up.j(obj);
        if ("customize_scenes".equalsIgnoreCase(strJ)) {
            this.up = str;
        } else {
            this.up = strJ;
        }
        j(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d) {
        if (this.v) {
            return;
        }
        l.j(this.xt, d);
        this.v = true;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d, String str, String str2) {
        if (this.x) {
            return;
        }
        l.j(this.xt, d, str, str2);
        this.x = true;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
        n nVar = this.xt;
        if (nVar != null) {
            x.j(nVar.uv(), xtVar, com.bytedance.sdk.openadsdk.i.cw.j.xt.class);
        }
    }
}
