package com.bytedance.sdk.openadsdk.core.component.reward.activity;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.baidu.location.LocationConst;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.activity.base.BaseThemeActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.cw;
import com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j;
import com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.component.reward.endcard.layout.AbstractEndCardFrameLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.layout.RewardAuthToastLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.layout.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.r.g;
import com.bytedance.sdk.openadsdk.core.component.reward.r.tl;
import com.bytedance.sdk.openadsdk.core.component.reward.view.saas.SaasAuthRewardDialog;
import com.bytedance.sdk.openadsdk.core.component.reward.xt.cw;
import com.bytedance.sdk.openadsdk.core.component.reward.xt.j;
import com.bytedance.sdk.openadsdk.core.component.reward.xt.m;
import com.bytedance.sdk.openadsdk.core.component.reward.xt.r;
import com.bytedance.sdk.openadsdk.core.dislike.ui.j;
import com.bytedance.sdk.openadsdk.core.jy.j;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.multipro.xt.j;
import com.bytedance.sdk.openadsdk.core.nativeexpress.s;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.rn;
import com.bytedance.sdk.openadsdk.core.rn.tj;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.la;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.oq;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import com.bytedance.sdk.openadsdk.core.tj.rh;
import com.bytedance.sdk.openadsdk.core.tj.x;
import com.bytedance.sdk.openadsdk.core.tl.xt;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.xt.j;
import com.bytedance.sdk.openadsdk.core.xt.j.cw.cw;
import com.bytedance.sdk.openadsdk.core.xt.up;
import com.bytedance.sdk.openadsdk.l.oq;
import com.bytedance.sdk.openadsdk.oq.j.xt;
import com.bytedance.sdk.openadsdk.widget.TTProgressBar;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TTBaseVideoActivity extends BaseThemeActivity implements l.j, xt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f8121a;
    protected final ConcurrentHashMap<Integer, Boolean> ae;
    private j.xt aq;
    protected final AtomicBoolean av;
    protected final AtomicBoolean az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected up f8122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    r f8123c;
    protected boolean ch;
    protected final AtomicBoolean cw;
    protected int e;
    m ed;
    protected final AtomicBoolean f;
    protected final com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j ff;
    protected final AtomicBoolean g;
    AbstractEndCardFrameLayout gq;
    protected cw gx;
    com.bytedance.sdk.openadsdk.core.component.reward.layout.xt h;
    protected String hh;
    protected int hl;
    protected final AtomicBoolean i;
    private long im;
    protected final String j;
    protected final AtomicBoolean jy;
    protected final com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j k;
    private com.bytedance.sdk.openadsdk.core.xt.xt kc;
    private AtomicBoolean ki;
    protected final AtomicBoolean kt;
    protected int l;
    com.bytedance.sdk.openadsdk.core.component.reward.layout.up la;
    private Double ln;
    protected final ConcurrentHashMap<Integer, Boolean> m;
    protected final AtomicBoolean mi;
    protected com.bytedance.sdk.openadsdk.core.component.reward.r.j n;
    protected TTBaseVideoActivity nd;
    private com.bytedance.sdk.openadsdk.core.component.reward.up.r nt;
    protected String ol;
    protected final AtomicBoolean oq;
    RewardFullBaseLayout p;
    private int pz;
    protected int q;
    private int qa;
    protected com.bytedance.sdk.openadsdk.core.ugeno.component.interact.r qb;
    protected final AtomicBoolean qv;
    protected final AtomicBoolean r;
    protected int rh;
    private final j.InterfaceC0343j ri;
    com.bytedance.sdk.openadsdk.core.component.reward.xt.up rn;
    private j.InterfaceC0322j rr;
    private final AtomicBoolean ry;
    protected long s;
    protected j.InterfaceC0371j sm;
    private float st;
    protected final AtomicBoolean tj;
    public final AtomicBoolean tl;
    private com.bytedance.sdk.openadsdk.l.j uc;
    com.bytedance.sdk.openadsdk.core.component.reward.xt.j uf;
    protected boolean v;
    protected final AtomicBoolean vl;
    protected final AtomicBoolean w;
    private int wf;
    com.bytedance.sdk.openadsdk.core.component.reward.xt.xt wq;
    protected final AtomicBoolean ws;
    protected boolean x;
    private xt.j xp;
    protected com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j xq;
    protected final l xt;
    private long y;
    protected com.bytedance.sdk.openadsdk.core.playable.xt.xt ya;
    protected com.bytedance.sdk.openadsdk.core.dislike.ui.j z;
    private boolean zz;

    public TTBaseVideoActivity() {
        this.j = ch() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.xt = new l(Looper.getMainLooper(), this);
        this.cw = new AtomicBoolean(false);
        this.r = new AtomicBoolean(false);
        this.m = new ConcurrentHashMap<>();
        this.ae = new ConcurrentHashMap<>();
        this.tl = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.oq = new AtomicBoolean(false);
        this.ry = new AtomicBoolean(false);
        this.qv = new AtomicBoolean(false);
        this.vl = new AtomicBoolean(false);
        this.jy = new AtomicBoolean(false);
        this.ws = new AtomicBoolean(false);
        this.az = new AtomicBoolean(false);
        this.av = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.w = new AtomicBoolean(false);
        this.mi = new AtomicBoolean(false);
        this.kt = new AtomicBoolean(false);
        this.tj = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.l = -1;
        this.pz = 1;
        this.ln = null;
        this.im = 0L;
        this.e = 0;
        this.q = 0;
        this.sm = new j.InterfaceC0371j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
            public void cw() {
                com.bytedance.sdk.openadsdk.core.ugeno.component.interact.r rVar = TTBaseVideoActivity.this.qb;
                if (rVar == null || rVar.j() == null) {
                    return;
                }
                TTBaseVideoActivity.this.qb.j().j();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
            public void j() {
                TTBaseVideoActivity.this.xt.removeMessages(300);
                TTBaseVideoActivity.this.az();
                if (!TTBaseVideoActivity.this.ed.vl()) {
                    if (TTBaseVideoActivity.this.wf()) {
                        m mVar = TTBaseVideoActivity.this.ed;
                        mVar.xt(mVar.la());
                    } else {
                        m mVar2 = TTBaseVideoActivity.this.ed;
                        mVar2.xt(mVar2.h() + 1000);
                    }
                }
                if (TTBaseVideoActivity.this.n.m() && !TTBaseVideoActivity.this.ed.vl()) {
                    TTBaseVideoActivity.this.la.xt(true);
                }
                TTBaseVideoActivity.this.k();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
            public void xt() {
                TTBaseVideoActivity.this.xt.removeMessages(300);
                TTBaseVideoActivity.this.az();
                TTBaseVideoActivity.this.j(false, false);
                TTBaseVideoActivity.this.ed.j(6);
                TTBaseVideoActivity.this.ed.g();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
            public void j(int i, String str) {
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (tTBaseVideoActivity.x) {
                    tTBaseVideoActivity.xt.removeMessages(300);
                    TTBaseVideoActivity.this.vl();
                    TTBaseVideoActivity.this.ed.j(5);
                    TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                    tTBaseVideoActivity2.xt(tTBaseVideoActivity2.ed.xt());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
            public void j(long j, long j2) {
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (!tTBaseVideoActivity.x && tTBaseVideoActivity.ed.xt()) {
                    TTBaseVideoActivity.this.ed.j((Map<String, Object>) null);
                }
                boolean z = true;
                if (TTBaseVideoActivity.this.wq.rn()) {
                    TTBaseVideoActivity.this.ed.cw(true);
                    return;
                }
                TTBaseVideoActivity.this.xt.removeMessages(300);
                if (j != TTBaseVideoActivity.this.ed.h()) {
                    TTBaseVideoActivity.this.az();
                }
                if (TTBaseVideoActivity.this.ed.xt() || j2 == j) {
                    TTBaseVideoActivity.this.ed.xt(j);
                    if (TTBaseVideoActivity.this.ki()) {
                        TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar = tTBaseVideoActivity2.la;
                        String strValueOf = String.valueOf(tTBaseVideoActivity2.ed.p());
                        int iH = (int) (TTBaseVideoActivity.this.ed.h() / 1000);
                        if (j != j2 && !TTBaseVideoActivity.this.ed.rn()) {
                            z = false;
                        }
                        upVar.j(strValueOf, iH, 0, z);
                    }
                    TTBaseVideoActivity.this.cw(0);
                    TTBaseVideoActivity.this.ol();
                    TTBaseVideoActivity.this.n.kt();
                }
            }
        };
        this.xq = new com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.12
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public int cw() {
                return TTBaseVideoActivity.this.n.hh().cw();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public long getActualPlayDuration() {
                return TTBaseVideoActivity.this.n.hh().getActualPlayDuration();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(int i) {
                TTBaseVideoActivity.this.n.hh().j(i);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void j(ViewGroup viewGroup) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void m() {
                TTBaseVideoActivity.this.n.hh().m();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void r() {
                TTBaseVideoActivity.this.n.hh().r();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void setPauseFromExpressView(boolean z) {
                TTBaseVideoActivity.this.n.hh().setPauseFromExpressView(z);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void up() {
                TTBaseVideoActivity.this.n.hh().up();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public int xt() {
                return TTBaseVideoActivity.this.n.hh().xt();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public long j() {
                return TTBaseVideoActivity.this.n.hh().j();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void xt(int i) {
                TTBaseVideoActivity.this.n.hh().xt(i);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(int i, String str) {
                TTBaseVideoActivity.this.n.hh().j(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void xt(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar) {
                qv qvVar;
                if ((i == 1 || i == 2) && (cwVar instanceof x)) {
                    x xVar = (x) cwVar;
                    qvVar = new qv();
                    qvVar.j(xVar.j);
                    qvVar.xt(xVar.xt);
                    qvVar.cw(xVar.cw);
                    qvVar.r(xVar.r);
                    qvVar.j(xVar.up);
                    qvVar.xt(xVar.m);
                    qvVar.j(xVar.az);
                } else {
                    qvVar = null;
                }
                if (i == 2) {
                    TTBaseVideoActivity.this.f8122b.j(view, qvVar);
                }
                if (i == 1) {
                    TTBaseVideoActivity.this.f8122b.j(view, qvVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(float f) {
                TTBaseVideoActivity.this.n.hh().j(f);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void j(View view) {
                TTBaseVideoActivity.this.j(2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar) {
                qv qvVar;
                if (TTBaseVideoActivity.this.f8122b != null) {
                    if (cwVar instanceof x) {
                        x xVar = (x) cwVar;
                        qvVar = new qv();
                        qvVar.j(xVar.j);
                        qvVar.xt(xVar.xt);
                        qvVar.cw(xVar.cw);
                        qvVar.r(xVar.r);
                        qvVar.j(xVar.up);
                        qvVar.xt(xVar.m);
                        qvVar.j(xVar.az);
                    } else {
                        qvVar = null;
                    }
                    TTBaseVideoActivity.this.f8122b.j(view, qvVar);
                }
            }
        };
        this.ri = new j.InterfaceC0343j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.15
            @Override // com.bytedance.sdk.openadsdk.core.multipro.xt.j.InterfaceC0343j
            public com.bytedance.sdk.openadsdk.core.multipro.xt.j la() {
                com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar = new com.bytedance.sdk.openadsdk.core.multipro.xt.j();
                m mVar = TTBaseVideoActivity.this.ed;
                if (mVar != null) {
                    jVar.ae = mVar.av();
                    jVar.j = TTBaseVideoActivity.this.ed.j();
                    jVar.tl = TTBaseVideoActivity.this.v;
                }
                return jVar;
            }

            @Override // com.bytedance.sdk.openadsdk.core.multipro.xt.j.InterfaceC0343j
            public boolean p() {
                return false;
            }
        };
        this.k = new com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.xt(new j.InterfaceC0313j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.16
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public boolean ae() {
                return TTBaseVideoActivity.this.tj.get();
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public n cw() {
                return ((BaseThemeActivity) TTBaseVideoActivity.this).up;
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public boolean g() {
                return TTBaseVideoActivity.this.n.b();
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public TTBaseVideoActivity getActivity() {
                return TTBaseVideoActivity.this.nd;
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public RewardFullBaseLayout j() {
                return TTBaseVideoActivity.this.p;
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public int m() {
                return TTBaseVideoActivity.this.n.m(true);
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public void oq() {
                com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar = TTBaseVideoActivity.this.n;
                if (jVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.r.qv) {
                    ((com.bytedance.sdk.openadsdk.core.component.reward.r.qv) jVar).zz();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public void qv() {
                com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar = TTBaseVideoActivity.this.n;
                if (jVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.r.qv) {
                    ((com.bytedance.sdk.openadsdk.core.component.reward.r.qv) jVar).kc();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public boolean r() {
                return TTBaseVideoActivity.this.zz;
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public boolean tl() {
                return TTBaseVideoActivity.this.q();
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public int up() {
                return TTBaseVideoActivity.this.q;
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public boolean xt() {
                return TTBaseVideoActivity.this.ch();
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public void j(int i, int i2) {
                if (i == 3) {
                    TTBaseVideoActivity.this.jy(2);
                }
                TTBaseVideoActivity.this.j(i, i2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j.InterfaceC0313j
            public void j(int i) {
                if (i == 3) {
                    TTBaseVideoActivity.this.ws(2);
                }
            }
        });
        this.ff = new com.bytedance.sdk.openadsdk.core.component.reward.business.xt.xt(new j.InterfaceC0316j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.17
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.InterfaceC0316j
            public void cw() {
                TTBaseVideoActivity.this.finish();
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.InterfaceC0316j
            public Activity getActivity() {
                return TTBaseVideoActivity.this.nd;
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.InterfaceC0316j
            public n j() {
                return ((BaseThemeActivity) TTBaseVideoActivity.this).up;
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.InterfaceC0316j
            public void r() {
                TTBaseVideoActivity.this.gx();
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.InterfaceC0316j
            public void up() {
                m mVar = TTBaseVideoActivity.this.ed;
                if (mVar != null) {
                    mVar.ae();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.InterfaceC0316j
            public String xt() {
                return TTBaseVideoActivity.this.ol;
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.InterfaceC0316j
            public void j(int i, TTProgressBar tTProgressBar) {
                try {
                    TTBaseVideoActivity.this.p.j(i, tTProgressBar);
                } catch (Exception unused) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.xt.j.InterfaceC0316j
            public void j(boolean z, String str, String str2) {
                if (tj.cw(((BaseThemeActivity) TTBaseVideoActivity.this).up)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_VISI, z);
                    jSONObject.put("entrance_text", rh.j(((BaseThemeActivity) TTBaseVideoActivity.this).up, str, str2));
                } catch (JSONException e) {
                    vl.j(e);
                }
                TTBaseVideoActivity.this.la.j("showPlayAgainEntrance", jSONObject);
                TTBaseVideoActivity.this.wq.j(jSONObject);
                if (TTBaseVideoActivity.this.wq.rn()) {
                    return;
                }
                TTBaseVideoActivity.this.rn.ae(z);
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.rn.j(rh.j(((BaseThemeActivity) tTBaseVideoActivity).up, str, str2));
            }
        });
        this.ki = new AtomicBoolean(true);
    }

    private void aq() {
        n nVar = this.up;
        if (nVar == null || this.p == null) {
            return;
        }
        String strSz = nVar.sz();
        if (TextUtils.isEmpty(strSz)) {
            return;
        }
        try {
            int iOptInt = new JSONObject(strSz).optInt("auth_reward_gold");
            if (iOptInt > 0) {
                this.p.addView(new RewardAuthToastLayout(this.nd, iOptInt));
            }
        } catch (JSONException e) {
            vl.xt("TTBaseVideoActivity", e);
        }
    }

    private boolean im() {
        xt.j jVar = this.xp;
        return jVar != null && jVar.r();
    }

    private void kc() {
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVarJ = com.bytedance.sdk.openadsdk.core.component.reward.r.r.j(this.nd, this.up);
        this.n = jVarJ;
        if (jVarJ == null) {
            vl.r("TTBaseVideoActivity", "initAdType failed , finish activity");
            finish();
            return;
        }
        jVarJ.getClass();
        if (!la.xt(ch(), this.up, true)) {
            this.v = v.xt().j(this.up, this.rh);
        }
        this.n.j(this.rn, this.ed, this.wq, this.f8123c, this.uf);
        this.n.j(this.j, this.v, ch());
        this.n.tl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ki() {
        return (this.up.ve() == 180 && e.i(this.up) && oq.j(this.up) && this.la.g() == 7) ? false : true;
    }

    private int ln() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVarC = hl().c();
        if (cwVarC instanceof com.bytedance.sdk.openadsdk.core.video.xt.j) {
            return ((com.bytedance.sdk.openadsdk.core.video.xt.j) cwVarC).hl();
        }
        return 0;
    }

    private void nt() {
        this.jy.set(true);
    }

    private void pz() {
        final View decorView;
        n nVar = this.up;
        if (nVar == null || !nVar.r()) {
            int iBy = v.xt().by();
            try {
                requestWindowFeature(1);
                getWindow().addFlags(16777216);
                getWindow().addFlags(128);
                v.j(this.nd);
                if (!this.n.ol()) {
                    getWindow().addFlags(1024);
                    if (iBy == 1) {
                        if (Build.VERSION.SDK_INT >= 30) {
                            getWindow().setDecorFitsSystemWindows(true);
                        }
                        getWindow().getDecorView().setFitsSystemWindows(true);
                    }
                }
            } catch (Throwable unused) {
            }
            if (iBy == 1) {
                return;
            }
            try {
                decorView = getWindow().getDecorView();
            } catch (Throwable unused2) {
                decorView = null;
            }
            if (decorView == null) {
                return;
            }
            decorView.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (ed.xt() && TTBaseVideoActivity.this.pz == 1 && TTBaseVideoActivity.this.nd.getResources().getConfiguration().orientation == 1) {
                            Rect rect = new Rect();
                            TTBaseVideoActivity.this.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                            if (Math.abs(ed.g((Context) TTBaseVideoActivity.this.nd) - (rect.bottom - rect.top)) == 0 && decorView.isAttachedToWindow()) {
                                View view = decorView;
                                view.setPadding(view.getPaddingLeft(), (int) (decorView.getPaddingTop() + ed.qv((Context) TTBaseVideoActivity.this.nd)), decorView.getPaddingRight(), decorView.getPaddingBottom());
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                }
            });
        }
    }

    private void qa() {
        if (this.wq.rn() || !this.x || qb() || !this.n.qb() || this.ed.n()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar = this.n;
        if ((jVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.r.cw) || (jVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.r.qv)) {
            return;
        }
        this.xt.removeMessages(300);
        this.xt.sendEmptyMessageDelayed(300, PushUIConfig.dismissTime);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void ri() {
        /*
            r7 = this;
            com.bytedance.sdk.openadsdk.core.tj.n r0 = r7.up
            boolean r0 = com.bytedance.sdk.openadsdk.core.tj.kt.r(r0)
            if (r0 == 0) goto Le
            com.bytedance.sdk.openadsdk.core.component.reward.xt.m r0 = r7.ed
            r0.nd()
            return
        Le:
            r7.qv()
            com.bytedance.sdk.openadsdk.core.tj.n r0 = r7.up
            boolean r0 = com.bytedance.sdk.openadsdk.core.tj.e.i(r0)
            if (r0 != 0) goto L3c
            com.bytedance.sdk.openadsdk.core.component.reward.xt.m r0 = r7.hl()
            com.bykv.vk.openvk.component.video.api.r.cw r0 = r0.c()
            boolean r1 = r0 instanceof com.bytedance.sdk.openadsdk.core.video.j.j
            if (r1 == 0) goto L2d
            com.bytedance.sdk.openadsdk.core.video.j.j r0 = (com.bytedance.sdk.openadsdk.core.video.j.j) r0
            boolean r0 = r0.rn()
            if (r0 != 0) goto L3c
        L2d:
            r0 = 0
            r7.cw(r0)
            com.bytedance.sdk.openadsdk.core.component.reward.xt.up r1 = r7.rn
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 1
            r6 = 1
            r1.j(r2, r3, r4, r5, r6)
            goto L3f
        L3c:
            r7.nt()
        L3f:
            com.bytedance.sdk.openadsdk.core.tj.n r0 = r7.up
            boolean r0 = com.bytedance.sdk.openadsdk.core.tj.e.ae(r0)
            if (r0 == 0) goto L5c
            com.bytedance.sdk.openadsdk.core.component.reward.xt.m r0 = r7.ed
            long r0 = r0.tj()
            com.bytedance.sdk.openadsdk.core.tj.n r2 = r7.up
            int r2 = com.bytedance.sdk.openadsdk.core.tj.e.oq(r2)
            long r2 = (long) r2
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L5c
            r0 = 2
            r7.cw(r0)
        L5c:
            com.bytedance.sdk.openadsdk.core.component.reward.r.j r0 = r7.n
            r0.gq()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.ri():void");
    }

    private void rr() {
        com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, getClass().getName());
        this.rh = uf.g(this.up);
        this.st = this.up.uo();
        this.pz = this.up.zw();
        e.j(this.up, false);
        e.xt(this.up, false);
        com.bytedance.sdk.openadsdk.core.tl.r.cw = false;
        com.bytedance.sdk.openadsdk.core.tl.r.xt = 0;
        com.bytedance.sdk.openadsdk.core.tl.r.j = 0;
        com.bytedance.sdk.openadsdk.core.tl.r.r = false;
    }

    private boolean ry() {
        if (this.up != null && com.bytedance.sdk.openadsdk.core.live.xt.j().xt(this.up)) {
            String strSz = this.up.sz();
            if (TextUtils.isEmpty(strSz)) {
                return false;
            }
            try {
                return new JSONObject(strSz).optInt("saas_play_time_type") == 1;
            } catch (JSONException e) {
                vl.xt("TTBaseVideoActivity", e);
            }
        }
        return false;
    }

    private void st() {
        ws.j().cw(this.up, "stats_reward_full_destroy");
        com.bytedance.sdk.openadsdk.core.tl.r.cw = false;
        com.bytedance.sdk.openadsdk.core.tl.r.xt = 0;
        com.bytedance.sdk.openadsdk.core.tl.r.j = 0;
        com.bytedance.sdk.openadsdk.core.tl.r.r = false;
        this.xt.removeCallbacksAndMessages(null);
        this.ed.ch();
        this.uf.m();
        this.wq.m();
        com.bytedance.sdk.openadsdk.core.ugeno.component.interact.r rVar = this.qb;
        if (rVar != null) {
            rVar.xt();
        }
        cw(true);
        s();
        r("recycleRes");
        n nVar = this.up;
        if (nVar != null) {
            com.bytedance.sdk.openadsdk.core.x.j(nVar.uv());
            rn.xt(this.up.ae());
        }
    }

    private void uc() {
        if (this.ed.gq().qb()) {
            if (this.up.tz() == 9 && this.ed.wq()) {
                this.la.xt(true);
                this.ed.gx();
            } else {
                this.la.xt(false);
            }
            m(1);
            return;
        }
        this.la.xt(true);
        if (this.ed.gq().hl() < 2) {
            ri();
        }
        if (this.up.tz() == 8) {
            m(1);
        } else {
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean wf() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVarC = hl().c();
        if (cwVarC instanceof com.bytedance.sdk.openadsdk.core.video.xt.j) {
            return ((com.bytedance.sdk.openadsdk.core.video.xt.j) cwVarC).rn();
        }
        return false;
    }

    private void xp() {
        final View decorView;
        try {
            decorView = getWindow().getDecorView();
        } catch (Throwable unused) {
            decorView = null;
        }
        if (decorView == null) {
            return;
        }
        decorView.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    decorView.findViewById(R.id.statusBarBackground).setVisibility(8);
                } catch (Exception unused2) {
                }
            }
        });
        decorView.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    decorView.findViewById(R.id.statusBarBackground).setVisibility(8);
                } catch (Exception unused2) {
                }
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        if (x()) {
            qa();
            this.ed.j(false, this, this.r.getAndSet(true));
        }
    }

    private void zz() {
        this.p = new RewardFullBaseLayout(this.nd);
        this.rn = new com.bytedance.sdk.openadsdk.core.component.reward.xt.up(this.nd);
        this.wq = new com.bytedance.sdk.openadsdk.core.component.reward.xt.xt(this.nd);
        this.uf = new com.bytedance.sdk.openadsdk.core.component.reward.xt.j(this.nd);
        this.ed = new m(this.nd);
        this.f8123c = new r(this.nd);
        this.gx = new cw(this.nd);
    }

    public boolean a() {
        return false;
    }

    public cw b() {
        return this.gx;
    }

    public void c() {
        this.xt.removeMessages(600);
    }

    public abstract boolean ch();

    public void cw(int i) {
    }

    protected abstract void cw(boolean z);

    public com.bytedance.sdk.openadsdk.core.component.reward.r.j e() {
        return this.n;
    }

    public int ed() {
        return Math.max(this.n.hl() - (((int) (this.ed.h() / 1000)) + this.n.z()), 0);
    }

    public void ff() {
        this.k.xt(false);
    }

    @Override // android.app.Activity
    public void finish() {
        Map<String, Object> mapNd = nd();
        com.bytedance.sdk.openadsdk.core.component.reward.xt.xt xtVar = this.wq;
        if (xtVar != null) {
            xtVar.j(mapNd);
            this.wq.r();
        }
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar = this.n;
        if (jVar != null) {
            jVar.xt(mapNd);
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.m(this.up, this.j, "click_close", mapNd);
        s();
        super.finish();
    }

    public RewardFullBaseLayout gq() {
        return this.p;
    }

    public void gx() {
        jy(0);
    }

    public String h() {
        return "";
    }

    public void hh() {
        if (this.ws.getAndSet(true)) {
            return;
        }
        m(3);
    }

    public m hl() {
        return this.ed;
    }

    public void k() {
        if (wf()) {
            uc();
            return;
        }
        if (!this.ed.wq() && !this.ed.vl()) {
            ri();
        }
        m(1);
    }

    public int l() {
        return 0;
    }

    public String la() {
        return "";
    }

    public void n() {
        ws(0);
    }

    public Map<String, Object> nd() {
        HashMap map = new HashMap();
        String str = this.hh;
        if (str != null) {
            map.put("rit_scene", str);
        }
        map.put("insert_ad_control", Integer.valueOf(la.j(this.up)));
        map.put("carousel_pos", Integer.valueOf(la.r(this.up)));
        map.put("refresh_ad_control", Integer.valueOf(la.xt(this.up)));
        if (this.k.xt() != 0) {
            map.put("carousel_type", Integer.valueOf(this.k.xt()));
        }
        cw cwVar = this.gx;
        if (cwVar != null) {
            cwVar.j(map);
        }
        return map;
    }

    public void ol() {
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ed.xt((Activity) this.nd);
        try {
            getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.8
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int i) {
                    if (i == 0) {
                        com.bytedance.sdk.openadsdk.core.playable.xt.xt xtVar = TTBaseVideoActivity.this.ya;
                        if (xtVar != null) {
                            xtVar.j();
                        }
                        try {
                            if (TTBaseVideoActivity.this.isFinishing()) {
                                return;
                            }
                            if (TTBaseVideoActivity.this.pz == 2) {
                                TTBaseVideoActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.8.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ed.j((Activity) TTBaseVideoActivity.this.nd);
                                    }
                                }, 2500L);
                            } else {
                                TTBaseVideoActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.8.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ed.xt((Activity) TTBaseVideoActivity.this.nd);
                                    }
                                }, 500L);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        n nVar = this.up;
        if (nVar == null) {
            return;
        }
        if (n.cw(nVar) || this.up.fv() == 1 || (this.n instanceof g)) {
            this.wq.az();
        }
        com.bytedance.sdk.openadsdk.core.playable.xt.xt xtVar = this.ya;
        if ((xtVar == null || !xtVar.xt(this.nd, this.up)) && kt.qv(this.up)) {
            g();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.BaseThemeActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.nd = this;
        zz();
        j(getIntent());
        xt(bundle);
        xt(getIntent());
        if (j(bundle)) {
            rr();
            kc();
            pz();
            tl();
            this.n.j(this.qa, this.wf);
            setContentView(this.p);
            cw();
            this.n.xt();
            com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar = this.la;
            if (upVar != null) {
                upVar.j(this.ri);
            }
            if (ry()) {
                this.nt = new com.bytedance.sdk.openadsdk.core.component.reward.up.r();
            }
            SaasAuthRewardDialog saasAuthRewardDialog = (SaasAuthRewardDialog) findViewById(2114387968);
            if (saasAuthRewardDialog != null) {
                saasAuthRewardDialog.j(this.up, this.j, ch() ? 7 : 5);
            }
            if (la.xt(ch(), this.up, true)) {
                gq().getSceneFrameContainer().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.18
                    @Override // java.lang.Runnable
                    public void run() {
                        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, TTBaseVideoActivity.this.gq().getSceneFrameContainer().getHeight(), 0.0f);
                        translateAnimation.setDuration(300L);
                        translateAnimation.setFillAfter(true);
                        TTBaseVideoActivity.this.gq().getSceneFrameContainer().startAnimation(translateAnimation);
                    }
                });
            }
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar = this.n;
        if (jVar != null) {
            jVar.az();
        }
        com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar2 = this.z;
        if (jVar2 != null) {
            jVar2.xt();
        }
        st();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        com.bytedance.sdk.openadsdk.core.playable.xt.xt xtVar = this.ya;
        if (xtVar != null) {
            xtVar.j(i);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        gx();
        this.x = false;
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar = this.n;
        if (jVar != null) {
            jVar.ws();
        }
        this.uf.up();
        this.wq.r();
        com.bytedance.sdk.openadsdk.core.component.reward.up.r rVar = this.nt;
        if (rVar != null) {
            rVar.cw();
        }
        this.xt.removeMessages(1300);
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        if (ch() && this.ff.xt()) {
            j();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.k.up()) {
            j();
            return;
        }
        com.bytedance.sdk.openadsdk.core.component.reward.up.r rVar = this.nt;
        if (rVar != null) {
            rVar.r();
            int iJ = (int) this.nt.j(TimeUnit.SECONDS);
            j(iJ, false);
            this.nt.up();
            if (this.la != null && !e.i(this.up)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("time", iJ);
                } catch (JSONException e) {
                    vl.j(e);
                }
                this.la.j("reduceTime", jSONObject);
            }
        }
        this.x = true;
        this.wq.xt();
        this.uf.r();
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar = this.n;
        if (jVar != null) {
            jVar.xt(this.m.containsKey(0));
            n();
            this.f8123c.j();
            xp();
            this.xt.sendEmptyMessageDelayed(1300, 1000L);
        }
        com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.r rVar2 = new com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.r();
        rVar2.j = la.j(ch()) > 0;
        rVar2.xt = la.j(ch());
        j(1, rVar2);
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString("multi_process_key", this.ol);
            bundle.putBoolean("is_preload", this.ch);
            bundle.putLong("object_create_ts", this.s);
            bundle.putBoolean("is_adm", this.f8121a);
            bundle.putInt("key_video_cache_callback", this.l);
            bundle.putLong("video_current", this.ed.av());
            bundle.putBoolean("is_mute", this.v);
            bundle.putString("rit_scene", this.hh);
            Double d = this.ln;
            bundle.putString("_client_bidding_aution_price", d == null ? "" : String.valueOf(d));
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    public void onSkipBorderClick(View view) {
        this.n.j(view);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.wq.vl();
        com.bytedance.sdk.openadsdk.l.j jVar = this.uc;
        if (jVar != null) {
            jVar.j();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar = this.n;
        if (jVar != null) {
            jVar.cw(this.tl.get());
        }
        this.wq.up();
        com.bytedance.sdk.openadsdk.l.j jVar2 = this.uc;
        if (jVar2 != null) {
            jVar2.xt();
        }
    }

    public String p() {
        return "";
    }

    public boolean q() {
        return this.m.containsKey(0);
    }

    public boolean qb() {
        return !this.ae.isEmpty();
    }

    public void r(int i) {
    }

    protected abstract void r(String str);

    public Double rh() {
        return this.ln;
    }

    public void rn() {
        boolean z = !this.v;
        this.v = z;
        this.n.up(z);
    }

    protected abstract void s();

    public void sm() {
        this.tj.set(true);
    }

    public void tl(int i) {
    }

    public l uf() {
        return this.xt;
    }

    protected boolean v() {
        return im() || kt() || this.n.h();
    }

    public void wq() {
        this.f8123c.xt();
    }

    public boolean x() {
        if (v() || this.ed.n()) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar = this.n;
        return ((jVar != null && !jVar.qb()) || this.f8123c.r() || this.wq.rn()) ? false : true;
    }

    public void xq() {
        this.k.cw();
    }

    public void ya() {
        this.rn.m();
    }

    public boolean z() {
        return this.f8123c.r() || this.wq.rn();
    }

    public Map<String, Object> ae() {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar;
        Map<String, Object> mapNd = nd();
        if (this.s > 0) {
            mapNd.put("object_media_holder_time", Long.valueOf((System.currentTimeMillis() - this.s) / 1000));
        }
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar = this.n;
        if (jVar != null && jVar.m() && (upVar = this.la) != null) {
            s.j(mapNd, this.up, upVar.vl());
        }
        return mapNd;
    }

    protected void av() {
        if (!wf()) {
            i();
        }
        this.ed.oq();
    }

    protected void az() {
        this.xt.removeMessages(400);
    }

    protected void cw() {
        this.p.j(this.n);
        aq();
        this.h = this.n.j(ch());
        this.la = this.n.vl();
        this.gq = this.n.jy();
        this.h.j();
        m();
        this.h.j(this.f8122b, this.kc);
        this.h.j(this.uf.ae());
        this.rn.j(this.up, this.wq, ch(), this.f8122b);
        this.rn.r(this.v);
        if (this.uf.cw()) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.f8122b.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.uf.xt());
            this.uf.j(this.rr);
        }
        this.uf.j(this.aq);
        this.uf.j(this.ri);
        this.wq.j(this.rn, this.uf, ch(), this.j, this.qa, this.wf);
        this.wq.j(this.up, this.f8122b, this.ri.la(), this.gq);
        this.f8123c.j(this.wq, this.up, this.j, this.rn);
        this.gx.j(this.up, this.j, this.h.jy());
        this.ed.j(this.up);
        this.uc = new com.bytedance.sdk.openadsdk.l.j();
        this.qb = new com.bytedance.sdk.openadsdk.core.ugeno.component.interact.r(this.up, false, this.xq);
        this.ya = new com.bytedance.sdk.openadsdk.core.playable.xt.xt(this.j);
    }

    public void f() {
        this.f8123c.cw();
        this.wq.wq();
        this.rn.j(1);
        this.xt.removeMessages(1200);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, 0);
            if (ch()) {
                jSONObject.put("reduce_duration", this.n.z());
            }
            this.la.j("playableStateChange", jSONObject);
        } catch (Exception e) {
            vl.j(e);
        }
        if (!this.k.j(1)) {
            this.i.set(true);
        }
        j(1, (com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.r) null);
    }

    public void g() {
        if (this.wq.ws()) {
            this.wq.az();
            return;
        }
        if (!this.wq.ch() && !com.bytedance.sdk.openadsdk.core.ugeno.oq.up(this.up) && !com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.up)) {
            j();
            return;
        }
        com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar = new com.bytedance.sdk.openadsdk.core.component.reward.cw.oq() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void j() {
                if (kt.qv(((BaseThemeActivity) TTBaseVideoActivity.this).up)) {
                    new j.C0338j().up(((BaseThemeActivity) TTBaseVideoActivity.this).up.fs()).j("rewarded_video").xt("popup_play").r(((BaseThemeActivity) TTBaseVideoActivity.this).up.os()).j((com.bytedance.sdk.openadsdk.m.j.j) null);
                    if (com.bytedance.sdk.openadsdk.core.ugeno.oq.up(((BaseThemeActivity) TTBaseVideoActivity.this).up) || com.bytedance.sdk.openadsdk.core.ugeno.oq.r(((BaseThemeActivity) TTBaseVideoActivity.this).up)) {
                        return;
                    }
                    TTBaseVideoActivity.this.xt("onClickModalCallback");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void xt() {
                if (kt.qv(((BaseThemeActivity) TTBaseVideoActivity.this).up)) {
                    new j.C0338j().up(((BaseThemeActivity) TTBaseVideoActivity.this).up.fs()).j("rewarded_video").xt("popup_cancel").r(((BaseThemeActivity) TTBaseVideoActivity.this).up.os()).j((com.bytedance.sdk.openadsdk.m.j.j) null);
                    TTBaseVideoActivity.this.jy();
                    TTBaseVideoActivity.this.j();
                }
            }
        };
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.up(this.up) || com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.up)) {
            xt(oqVar);
        } else {
            cw(oqVar);
        }
    }

    public void i() {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar = this.la;
        if (upVar != null) {
            upVar.j("videoLoopBegin", (JSONObject) null);
        }
    }

    public void j() {
        finish();
    }

    public void jy() {
        if (this.vl.get() || this.oq.getAndSet(true)) {
            return;
        }
        r("onSkippedVideo");
    }

    protected boolean kt() {
        com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar = this.z;
        if (jVar != null) {
            return jVar.cw();
        }
        return false;
    }

    void m() {
        up upVar = new up(this.nd, this.up, this.j, ch() ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.19
            @Override // com.bytedance.sdk.openadsdk.core.xt.up
            public void xt(View view, qv qvVar) {
                TTBaseVideoActivity.this.j(2);
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.uf.j(view, tTBaseVideoActivity.rr, qvVar);
            }
        };
        this.f8122b = upVar;
        if (this.n instanceof com.bytedance.sdk.openadsdk.core.component.reward.r.m) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) upVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.ri);
        }
        j((com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) this.f8122b.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class));
        this.f8122b.j(this.h.jy());
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.f8122b.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(nd());
        com.bytedance.sdk.openadsdk.core.xt.xt xtVar = new com.bytedance.sdk.openadsdk.core.xt.xt(this.nd, this.up, this.j, ch() ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.20
            @Override // com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
            public void j(View view, qv qvVar) {
                TTBaseVideoActivity.this.gx.j(view, qvVar);
            }
        };
        this.kc = xtVar;
        j((com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) xtVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class));
        this.rr = new j.InterfaceC0322j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.21
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.j.InterfaceC0322j
            public void j(String str, JSONObject jSONObject) {
                TTBaseVideoActivity.this.gx.j(str, jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.j.InterfaceC0322j
            public void j(View view, qv qvVar) {
                TTBaseVideoActivity.this.gx.j(view, qvVar);
            }
        };
        this.aq = new j.xt() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.2
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.j.xt
            public void cw(boolean z, long j, long j2, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.wq.j(j2, j, 4);
                }
                TTBaseVideoActivity.this.j("下载失败");
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.j.xt
            public void j(boolean z) {
                if (z) {
                    TTBaseVideoActivity.this.wq.j(1, 0);
                }
                TTBaseVideoActivity.this.j("点击开始下载");
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.j.xt
            public void xt(boolean z, long j, long j2, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.wq.j(j2, j, 2);
                }
                TTBaseVideoActivity.this.j("下载暂停");
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.j.xt
            public void j(boolean z, long j, long j2, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.wq.j(j2, j, 3);
                }
                if (j > 0) {
                    int i = (int) ((j2 * 100) / j);
                    TTBaseVideoActivity.this.j("已下载" + i + "%");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.j.xt
            public void j(boolean z, long j, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.wq.j(5, 100);
                }
                TTBaseVideoActivity.this.j("点击安装");
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.j.xt
            public void j(boolean z, String str, String str2) {
                if (z) {
                    TTBaseVideoActivity.this.wq.j(6, 100);
                }
                TTBaseVideoActivity.this.j("点击打开");
            }
        };
        this.n.j(this.f8122b);
    }

    public void mi() {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar;
        if (this.qb == null || (upVar = this.la) == null || upVar.vl() == null) {
            return;
        }
        this.la.vl().setEasyPlayableSender(this.qb.j());
        this.qb.j(gq().getEasyPlayableContainer(), null);
    }

    public void oq() {
        if (this.n.qb()) {
            this.ed.j(3);
            this.ed.mi();
            this.ed.cw(true);
            j(false, false);
        }
    }

    public void qv() {
        ws.j().j(this.up, "stats_reward_full_completed", this.gx.j(new JSONObject()));
        if (this.vl.getAndSet(true)) {
            return;
        }
        r("onVideoComplete");
    }

    protected void r() {
        com.bytedance.sdk.openadsdk.core.component.reward.xt.xt xtVar;
        ws.j().cw(this.up, "stats_reward_full_show_endcard");
        if (isDestroyed() || isFinishing() || (xtVar = this.wq) == null || xtVar.rn()) {
            return;
        }
        if (!kt.r(this.up)) {
            this.wq.r(true);
        }
        this.n.x();
        if (this.n instanceof com.bytedance.sdk.openadsdk.core.component.reward.r.qv) {
            this.k.xt(true);
            this.k.m();
        }
        if (!(this.n instanceof tl) || !this.wq.mi() || (this.n instanceof g)) {
            this.wq.tj();
        }
        this.rn.j(true);
        this.f8123c.j(this.v);
        this.wq.qv();
        if ((this.n instanceof tl) && this.wq.l()) {
            this.wq.tl();
            return;
        }
        this.rn.j(2);
        com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar = this.z;
        if (jVar != null) {
            jVar.xt();
        }
        xt.j jVar2 = this.xp;
        if (jVar2 != null) {
            jVar2.up();
        }
        com.bytedance.sdk.openadsdk.core.component.reward.layout.xt xtVar2 = this.h;
        if (xtVar2 != null) {
            xtVar2.up(8);
        }
        this.wq.cw(false);
        if (!this.wq.av()) {
            if (!ln.oq(this.up)) {
                this.wq.j(false, TTAdConstant.INTERACTION_TYPE_CODE, "end_card_timeout");
            }
            this.wq.up(true);
            this.ed.tl();
            return;
        }
        if (!ln.oq(this.up) && !tj.xt(this.up)) {
            this.wq.j(true, 0, (String) null);
        }
        this.wq.jy();
        this.xt.sendEmptyMessageDelayed(500, 100L);
    }

    public void tj() {
        this.rn.j(1);
        if (!e.i(this.up)) {
            this.rn.j(false, null, null, true, true);
        }
        this.rn.j(true);
        this.rn.up(true);
        this.rn.m(false);
        this.rn.xt(this.up.xa());
        this.f8123c.j(this.v, this.m.containsKey(0));
        this.xt.sendEmptyMessage(1200);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, 1);
            this.la.j("playableStateChange", jSONObject);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    protected void tl() {
        float[] fArrJ = com.bytedance.sdk.openadsdk.core.component.reward.up.xt.j(this.nd.getApplicationContext(), this.st, this.pz);
        float f = fArrJ[0];
        float f2 = fArrJ[1];
        if (this.st == 100.0f) {
            this.qa = (int) f;
            this.wf = (int) f2;
            return;
        }
        int[] iArrJ = com.bytedance.sdk.openadsdk.core.component.reward.up.xt.j(this.nd.getApplicationContext(), this.st, this.up.bh(), this.pz);
        int i = iArrJ[0];
        int i2 = iArrJ[1];
        int i3 = iArrJ[2];
        int i4 = iArrJ[3];
        float f3 = i;
        float f4 = i3;
        this.qa = (int) ((f - f3) - f4);
        float f5 = i2;
        float f6 = i4;
        this.wf = (int) ((f2 - f5) - f6);
        if (!com.bytedance.sdk.openadsdk.core.tj.l.j(this.up) || com.bytedance.sdk.openadsdk.core.ws.r.j(String.valueOf(this.rh))) {
            try {
                this.p.j(ed.cw(this.nd, f3), ed.cw(this.nd, f5), ed.cw(this.nd, f4), ed.cw(this.nd, f6));
            } catch (Throwable unused) {
            }
        }
    }

    public void up() {
        if (this.n.qb()) {
            if (xt(this.ed.m(), false)) {
                return;
            }
            j(true, true);
        } else {
            if (tj.ae(this.up)) {
                return;
            }
            xt(true, true);
        }
    }

    public void vl() {
        if (this.qv.getAndSet(true)) {
            return;
        }
        r("onVideoError");
    }

    public void w() {
        r();
    }

    public void ws() {
        this.xt.removeMessages(700);
        this.xt.removeMessages(600);
    }

    public void xt() {
        this.ed.gx();
        this.ed.j(2);
        this.ed.g();
        jy();
        m(2);
    }

    public void az(int i) {
        if (i == 0) {
            return;
        }
        this.ae.put(Integer.valueOf(i), Boolean.TRUE);
    }

    protected boolean j(Bundle bundle) {
        this.uf.j(this.up, this.j, this.ol);
        if (bundle != null) {
            this.uf.j();
        }
        com.bytedance.sdk.openadsdk.core.r.j().xt(this.up);
        if (this.up != null) {
            return true;
        }
        vl.r("TTBaseVideoActivity", "mMaterialMeta is null , no data to display ,the TTBaseVideoActivity finished !!");
        j();
        return false;
    }

    public void vl(int i) {
        this.h.up(i);
    }

    public void ws(int i) {
        av(i);
        if (this.n instanceof g) {
            this.xt.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.14
                @Override // java.lang.Runnable
                public void run() {
                    TTBaseVideoActivity.this.y();
                }
            }, 500L);
        } else {
            y();
        }
        if (v()) {
            return;
        }
        if (this.wq.p()) {
            this.xt.sendEmptyMessageDelayed(1200, 1000L);
        }
        if (!qb() || this.wq.rn() || this.wq.p()) {
            this.n.f();
        }
        this.wq.cw();
    }

    public void av(int i) {
        if (i == 0) {
            return;
        }
        this.ae.remove(Integer.valueOf(i));
    }

    public void jy(int i) {
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar;
        if (this.ed.xt()) {
            HashMap map = new HashMap();
            map.put("pause_from", Integer.valueOf(i));
            this.ed.j(map);
        }
        this.xt.removeMessages(300);
        this.xt.removeMessages(1200);
        az(i);
        if ((qb() && e.i(this.up) && this.f8123c.r()) || (jVar = this.n) == null) {
            return;
        }
        jVar.tj();
        this.wq.xt(qb());
    }

    public void qv(int i) {
        this.n.r(i);
        cw(0);
    }

    private void xt(com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar) {
        int iUf = this.n.uf();
        TTBaseVideoActivity tTBaseVideoActivity = this.nd;
        if (tTBaseVideoActivity != null && tTBaseVideoActivity.getIntent() != null) {
            this.nd.getIntent().putExtra("remainTime", iUf);
        }
        if (iUf > 0) {
            if (j(oqVar)) {
                return;
            }
            oqVar.xt();
            return;
        }
        j();
    }

    public void oq(int i) {
        if (this.la != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("time", i);
            } catch (JSONException e) {
                vl.j(e);
            }
            this.la.j("reduceTime", jSONObject);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int up(int r7) {
        /*
            r6 = this;
            r0 = 1
            r1 = 2
            if (r7 != r1) goto L6
            r7 = 1
            goto L7
        L6:
            r7 = 0
        L7:
            com.bytedance.sdk.openadsdk.core.component.reward.r.j r2 = r6.n
            boolean r2 = r2.q()
            com.bytedance.sdk.openadsdk.core.tj.n r3 = r6.up
            int r3 = r3.tz()
            r4 = 4
            r5 = 3
            switch(r3) {
                case 1: goto L42;
                case 2: goto L18;
                case 3: goto L40;
                case 4: goto L3b;
                case 5: goto L3b;
                case 6: goto L38;
                case 7: goto L2d;
                case 8: goto L1a;
                case 9: goto L1a;
                default: goto L18;
            }
        L18:
            r4 = 2
            goto L43
        L1a:
            boolean r3 = r6.wf()
            if (r3 == 0) goto L2a
            int r3 = r6.ln()
            if (r7 == 0) goto L27
            goto L42
        L27:
            if (r3 <= 0) goto L43
            goto L18
        L2a:
            if (r7 == 0) goto L18
            goto L42
        L2d:
            if (r7 == 0) goto L18
            java.util.concurrent.atomic.AtomicBoolean r3 = r6.az
            boolean r3 = r3.get()
            if (r3 == 0) goto L18
            goto L42
        L38:
            if (r7 == 0) goto L43
            goto L42
        L3b:
            if (r7 == 0) goto L3e
            goto L42
        L3e:
            r4 = 3
            goto L43
        L40:
            if (r7 == 0) goto L18
        L42:
            r4 = 1
        L43:
            if (r4 != r1) goto L48
            if (r2 != 0) goto L48
            r4 = 1
        L48:
            com.bytedance.sdk.openadsdk.core.component.reward.r.j r1 = r6.n
            boolean r1 = r1 instanceof com.bytedance.sdk.openadsdk.core.component.reward.r.m
            if (r1 == 0) goto L5a
            com.bytedance.sdk.openadsdk.core.tj.n r1 = r6.up
            boolean r1 = com.bytedance.sdk.openadsdk.l.oq.j(r1)
            if (r1 == 0) goto L5a
            if (r7 == 0) goto L59
            return r0
        L59:
            return r5
        L5a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.up(int):int");
    }

    public void ae(int i) {
        this.p.j(i);
    }

    protected boolean j(long j, boolean z) {
        if (!this.ed.v()) {
            return false;
        }
        if (!z || !this.ed.x()) {
            qa();
        }
        boolean zJ = this.ed.j(j, this.v, this.n.v());
        if (zJ && !z) {
            if (tj.ae(this.up)) {
                return true;
            }
            xt(true, true);
        }
        return zJ;
    }

    public void g(int i) {
        com.bytedance.sdk.openadsdk.core.video.xt.xt xtVarRn;
        com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar = this.n;
        if (!(jVar instanceof g) || (xtVarRn = jVar.rn()) == null) {
            return;
        }
        if (xtVarRn.qv() == 1 && i == 1 && this.ki.getAndSet(false)) {
            int iTl = ed.tl(v.getContext());
            float fM = ed.m(v.getContext());
            float fAe = ed.ae(v.getContext());
            Map<String, Object> mapNd = nd();
            mapNd.putAll(xtVarRn.ae());
            com.bytedance.sdk.openadsdk.core.jy.cw.j(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK, this.up, new oq.j().m(-1.0f).up(-1.0f).r(-1.0f).cw(-1.0f).xt(-1L).j(-1L).cw(-1).r(-1).up(-1024).xt(com.bytedance.sdk.openadsdk.core.oq.i().cw() ? 1 : 2).j(iTl).j(fM).xt(fAe).j(), this.j, true, mapNd, -1, false);
        }
    }

    public void xt(String str) {
        com.bytedance.sdk.openadsdk.core.rn rnVarS = this.wq.s();
        if (rnVarS != null && !isFinishing()) {
            try {
                rnVarS.xt(str, (JSONObject) null);
                return;
            } catch (Exception e) {
                j();
                vl.j(e);
                return;
            }
        }
        j();
    }

    public void j(final com.bytedance.sdk.openadsdk.core.xt.j.cw.cw cwVar) {
        cwVar.j(new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.3
            @Override // com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.j
            public boolean j() {
                cwVar.j(TTBaseVideoActivity.this.ae());
                cwVar.j(TTBaseVideoActivity.this.j);
                cwVar.j(TTBaseVideoActivity.this.ln);
                return TTBaseVideoActivity.this.ry.get();
            }
        });
    }

    protected void m(int i) {
        int iUp = up(i);
        if (i != 2) {
            if (this.f8123c.r()) {
                return;
            }
            if (this.ed.vl()) {
                this.ed.oq();
                return;
            }
            if (e.i(this.up)) {
                if (this.jy.get() && !this.ws.get()) {
                    if (iUp == 1 && !this.m.containsKey(0) && ch()) {
                        this.rn.xt((this.up.jl() == 3 && e.w(this.up)) ? "奖励就快来了\n去详情页看看也累计时长哦～" : "奖励还在路上狂奔\n再等一下下哦～");
                    }
                    this.ed.nd();
                }
                if (!this.jy.get() && this.ws.get() && (!wf() || i == 3)) {
                    return;
                }
                if (iUp == 1 && (!this.jy.get() || !this.ws.get())) {
                    return;
                }
            }
        }
        if (iUp == 1) {
            j();
            return;
        }
        if (iUp == 2) {
            if (this.g.get()) {
                this.wq.tj();
            }
            r();
        } else if (iUp == 3) {
            this.ed.nd();
        } else if (iUp == 4 && i != 3) {
            av();
        }
    }

    public void j(String str) {
        this.wq.j(str);
    }

    public boolean j(final com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar) {
        if (!ch() || !v.xt().ae(String.valueOf(this.rh)) || this.m.containsKey(0) || isFinishing()) {
            return false;
        }
        if (System.currentTimeMillis() - this.im < 1000) {
            return true;
        }
        this.im = System.currentTimeMillis();
        xt.j jVarJ = this.n.j(new com.bytedance.sdk.openadsdk.core.component.reward.cw.oq() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void cw() {
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.cw();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void j() {
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.j();
                }
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.gx.j("reward_retain_dialog_cancel", tTBaseVideoActivity.xp.j(), TTBaseVideoActivity.this.xp.xt());
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void xt() {
                TTBaseVideoActivity.this.az.set(true);
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.xt();
                }
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                tTBaseVideoActivity.gx.j("reward_retain_dialog_skip", tTBaseVideoActivity.xp.j(), TTBaseVideoActivity.this.xp.xt());
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void j(int i) {
                TTBaseVideoActivity.this.j(i, true);
                TTBaseVideoActivity.this.rn.xt("恭喜您，可提前" + i + "s获得奖励～");
            }
        });
        this.xp = jVarJ;
        this.gx.j("reward_retain_dialog_show", jVarJ.j(), this.xp.xt());
        return this.xp.cw();
    }

    public void xt(int i) {
        if (i <= 0) {
            this.rn.j(false, null, null, true, true);
        } else {
            this.xt.sendEmptyMessageDelayed(600, i);
        }
    }

    protected void xt(boolean z) {
        Message message = new Message();
        message.what = 400;
        this.xt.sendMessageDelayed(message, z ? 2000L : 0L);
    }

    public void xt(boolean z, boolean z2) {
        Integer numValueOf;
        int iValueOf = 1;
        if (z) {
            Map<String, Object> mapAe = ae();
            this.ry.set(true);
            try {
                String strEj = this.up.ej();
                Integer numRemove = com.bytedance.sdk.openadsdk.core.tl.r.up.remove(strEj);
                if (numRemove == null) {
                    numValueOf = 1;
                } else {
                    numValueOf = Integer.valueOf(numRemove.intValue() + 1);
                }
                com.bytedance.sdk.openadsdk.core.tl.r.up.put(strEj, numValueOf);
                mapAe.put("meta_show_count", numValueOf);
                String strOq = uf.oq(this.up);
                Integer numRemove2 = com.bytedance.sdk.openadsdk.core.tl.r.m.remove(strOq);
                if (numRemove2 != null) {
                    iValueOf = Integer.valueOf(numRemove2.intValue() + 1);
                }
                com.bytedance.sdk.openadsdk.core.tl.r.m.put(strOq, iValueOf);
                mapAe.put("meta_origin_show_count", iValueOf);
            } catch (Throwable unused) {
            }
            mapAe.put("cache_strategy", Integer.valueOf(com.bytedance.sdk.openadsdk.core.component.reward.j.r.j(ch())));
            mapAe.put("is_adm", Boolean.valueOf(this.f8121a));
            mapAe.put("is_play_again", Boolean.valueOf(a()));
            mapAe.put("if_cache_callback", Integer.valueOf(this.l == 1 ? 1 : 0));
            mapAe.put("src_req_id", this.up.hk());
            mapAe.put("is_map", Boolean.valueOf(this.up.ay()));
            mapAe.put("is_repeat", Boolean.valueOf(this.kt.getAndSet(true)));
            com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, this.j, mapAe, this.ln);
            com.bytedance.sdk.openadsdk.core.a.j.j().r();
            rn.j(this.up.ae());
        }
        if (z2) {
            if (!la.xt(ch(), this.up, true)) {
                boolean zRs = v.xt().rs();
                if (this.mi.getAndSet(true) && !zRs) {
                    ws.j().cw(this.up, "stats_callback_repeat");
                } else {
                    r("onAdShow");
                }
            }
            if (this.n.m()) {
                this.la.ae();
            }
            com.bytedance.sdk.openadsdk.core.ugeno.component.interact.r rVar = this.qb;
            if (rVar != null && rVar.j() != null) {
                this.qb.j().r();
            }
            if (this.up.up() && this.up.m125if() != null) {
                com.bytedance.sdk.openadsdk.ae.j.j().j(getApplicationContext(), this.up.m125if().xt());
            }
        }
        cw(false);
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        int i = message.what;
        if (i == 300) {
            oq();
            return;
        }
        if (i == 400) {
            this.ed.g();
            if (this.n.m()) {
                this.la.j(true);
            }
            j(false, true);
            return;
        }
        if (i == 500) {
            this.wq.ae();
            this.ed.tl();
            this.h.cw(false);
            this.la.cw(false);
            this.la.r();
            return;
        }
        if (i == 600) {
            this.rn.j(false, null, null, true, true);
            return;
        }
        if (i == 700) {
            this.wq.la();
            return;
        }
        if (i == 1200) {
            if (e.i(this.up)) {
                return;
            }
            if (this.wq.p()) {
                j(1, false);
                this.f8123c.j(ed(), this.n.uf());
                cw(0);
            }
            this.xt.sendEmptyMessageDelayed(1200, 1000L);
            return;
        }
        if (i != 1300) {
            return;
        }
        this.xt.sendEmptyMessageDelayed(1300, 1000L);
        if (v()) {
            return;
        }
        this.q++;
        if (!qb()) {
            this.e++;
        }
        com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.r rVar = new com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.r();
        if (la.xt(ch()) > 0) {
            int iUp = la.up(this.up) / 1000;
            int iXt = la.xt(ch());
            if (iUp < iXt) {
                iXt = iUp;
            }
            if (iUp - iXt <= this.q) {
                rVar.j = true;
                rVar.xt = iXt;
            }
        }
        j(2, rVar);
        com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.r rVar2 = new com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.r();
        rVar2.j = true;
        j(3, rVar2);
        this.k.ae();
    }

    private void cw(final com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar) {
        final boolean[] zArr = {false};
        com.bytedance.sdk.openadsdk.oq.j.xt.j(new xt.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.oq.j.xt.j
            public void j() {
                zArr[0] = true;
                oqVar.xt();
            }

            @Override // com.bytedance.sdk.openadsdk.oq.j.xt.j
            public void j(int i) {
                zArr[0] = true;
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this.nd;
                if (tTBaseVideoActivity != null && tTBaseVideoActivity.getIntent() != null) {
                    TTBaseVideoActivity.this.nd.getIntent().putExtra("remainTime", i);
                }
                if (i <= 0 || !TTBaseVideoActivity.this.j(oqVar)) {
                    oqVar.xt();
                }
            }
        });
        xt("onClickBrowseClose");
        new CountDownTimer(1000L, 1000L) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.6
            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (zArr[0]) {
                    return;
                }
                TTBaseVideoActivity.this.j();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }
        }.start();
    }

    public void cw(String str) {
        if (isFinishing()) {
            return;
        }
        if (this.z == null) {
            com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar = new com.bytedance.sdk.openadsdk.core.dislike.ui.j(this.nd, this.up.gs(), this.j, true);
            this.z = jVar;
            com.bytedance.sdk.openadsdk.core.dislike.cw.j(this.nd, this.up, jVar);
            this.z.j(new j.InterfaceC0332j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.10
                @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
                public void j() {
                    TTBaseVideoActivity.this.gx();
                }

                @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
                public void xt() {
                    TTBaseVideoActivity.this.n();
                }

                @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
                public void j(int i, String str2, boolean z) {
                    TTBaseVideoActivity.this.xt.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TTBaseVideoActivity.this.n();
                        }
                    });
                }
            });
        }
        this.z.j(str);
        this.z.j();
    }

    public boolean xt(long j, boolean z) {
        this.ed.j(this.f8122b);
        this.ed.j(this.n.w(), this.j, ch());
        this.ed.xt(ae());
        if (this.n.m()) {
            this.la.j(this.ed.c());
        }
        this.ed.j(this.sm);
        boolean zJ = j(j, z);
        if (zJ && !z) {
            this.hl = (int) (System.currentTimeMillis() / 1000);
        }
        return zJ;
    }

    public void j(long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 700;
        this.xt.sendMessageDelayed(messageObtain, j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.tl.xt
    public void j(boolean z) {
        if (z) {
            if (this.la.m()) {
                return;
            }
            this.n.r(true);
            return;
        }
        if (this.la.m() && this.ed.uf() != null) {
            this.ed.uf().j(8);
        }
        this.n.r(false);
        if (this.la.m() || this.pz == 2 || !com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.up)) {
            return;
        }
        this.h.m(8);
    }

    protected void xt(Bundle bundle) {
        if (bundle != null) {
            this.ol = bundle.getString("multi_process_key");
            this.ch = bundle.getBoolean("is_preload");
            this.s = bundle.getLong("object_create_ts");
            this.f8121a = bundle.getBoolean("is_adm");
            this.l = bundle.getInt("key_video_cache_callback", -1);
            this.hh = bundle.getString("rit_scene");
            String string = bundle.getString("_client_bidding_aution_price");
            this.ln = TextUtils.isEmpty(string) ? null : Double.valueOf(Double.parseDouble(string));
            this.v = bundle.getBoolean("is_mute");
            long j = bundle.getLong("video_current");
            if (j > 0) {
                this.ed.j(j);
            }
        }
    }

    protected void j(boolean z, boolean z2) {
        this.ed.xt(z2);
        vl();
        if (z) {
            this.av.set(true);
            if (e.i(this.up)) {
                this.n.l();
            }
            this.rn.j(false, null, null, true, true);
            r();
            return;
        }
        if (e.tj(this.up)) {
            this.wq.ed();
        } else {
            this.rn.j(false, null, null, true, true);
            r(0);
        }
        if (this.ed.n()) {
            return;
        }
        if (e.i(this.up)) {
            this.n.l();
        }
        r();
    }

    protected void xt(Intent intent) {
        if (intent == null || TextUtils.isEmpty(intent.getStringExtra("insert_ad_bundle"))) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.cw cwVar = new com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.cw(intent.getStringExtra("insert_ad_bundle"));
        this.ol = cwVar.j();
        this.q = cwVar.oq();
        this.zz = cwVar.qv();
        this.vl.set(cwVar.r());
        this.m.putAll(cwVar.tl());
        this.k.j(cwVar);
        this.v = cwVar.up();
        this.ff.cw(cwVar.m());
    }

    public void j(int i, com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.r rVar) {
        if (tj.cw(this.up) || this.az.get() || this.qv.get()) {
            return;
        }
        int iOq = 0;
        if (i == 1) {
            if (!this.i.get()) {
                return;
            }
            if (rVar == null || !rVar.j) {
                this.i.set(false);
            }
        }
        int iJ = this.k.j(i, rVar != null && rVar.r);
        if (iJ == 0) {
            return;
        }
        if (iJ == 3 && rVar != null && rVar.cw) {
            iOq = la.oq();
        }
        this.k.j(new cw.j().j(this.ol).j(this.n.uf()).xt(iOq).j(this.vl.get()).j(this.m.keySet()).xt(this.v).j(this.ff).cw(iJ).r(this.q).cw(this.k.r() ? this.zz : n.xt(this.up)).j(), iJ, rVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.tl.xt
    public void j(int i) {
        this.tj.set(true);
        if (System.currentTimeMillis() - this.y > 50) {
            this.y = System.currentTimeMillis();
            r("onAdVideoBarClick");
        }
        if (!isFinishing()) {
            com.bytedance.sdk.openadsdk.core.nativeexpress.tl.j(this.la.vl());
        }
        if (!this.tl.get()) {
            this.tl.set(true);
        }
        if (!this.k.j(1)) {
            this.i.set(true);
        }
        cw(0);
        g(i);
    }

    protected void j(Intent intent) {
        if (intent != null) {
            this.hh = intent.getStringExtra("rit_scene");
            this.ch = intent.getBooleanExtra("is_preload", false);
            this.s = intent.getLongExtra("object_create_ts", 0L);
            this.f8121a = intent.getBooleanExtra("is_adm", false);
            this.ol = intent.getStringExtra("multi_process_key");
            this.l = intent.getIntExtra("key_video_cache_callback", -1);
            String stringExtra = intent.getStringExtra("_client_bidding_aution_price");
            this.ln = TextUtils.isEmpty(stringExtra) ? null : Double.valueOf(Double.parseDouble(stringExtra));
        }
    }

    public void j(int i, boolean z) {
        qv(i);
        if (z) {
            oq(i);
        }
    }

    public void j(float f, float f2, float f3, float f4, int i) {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar = this.la;
        if (upVar == null || upVar.j() == null) {
            return;
        }
        int measuredWidth = this.la.j().getMeasuredWidth();
        int measuredHeight = this.la.j().getMeasuredHeight();
        if (this.ed.c() instanceof com.bytedance.sdk.openadsdk.core.video.xt.j ? ((com.bytedance.sdk.openadsdk.core.video.xt.j) this.ed.c()).q() : false) {
            this.la.j().animate().translationY(-(measuredHeight * (1.0f - f2))).setDuration(i).start();
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f, 1.0f, f2, measuredWidth * f3, measuredHeight * f4);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(i);
        this.la.j().startAnimation(scaleAnimation);
    }

    public void j(n nVar, com.bytedance.sdk.openadsdk.core.xt.xt xtVar) {
        this.wq.j(nVar, xtVar);
        this.f8123c.j(nVar);
    }

    public void j(int i, int i2) {
        this.k.j(i, i2, 0);
    }

    public void j(int i, int i2, int i3) {
        this.k.j(i, i2, i3);
    }
}
