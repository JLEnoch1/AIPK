package com.bytedance.sdk.openadsdk.core.ugeno.g;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.component.utils.a;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import com.bytedance.sdk.openadsdk.core.jy.up;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.ugeno.ae.up;
import com.bytedance.sdk.openadsdk.core.ugeno.oq;
import com.umeng.analytics.pro.cj;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends com.bytedance.sdk.openadsdk.core.ugeno.ae.j implements l.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8173a;
    private com.bytedance.sdk.openadsdk.core.w.cw ch;
    private com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt f;
    private AtomicBoolean l;
    private long s;
    private boolean v;
    private final Handler x;

    public xt(Context context, ViewGroup viewGroup, up upVar, n nVar, String str, int i) {
        super(context, viewGroup, upVar, nVar, str, i);
        this.v = false;
        this.x = new l(Looper.getMainLooper(), this);
        this.f8173a = true;
        this.l = new AtomicBoolean();
        this.s = System.currentTimeMillis();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void ae() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.j
    public void av() {
        super.av();
        com.bytedance.sdk.openadsdk.core.playable.xt.j().xt(this.up);
        mi();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public int cw() {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void g() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public long getActualPlayDuration() {
        return 0L;
    }

    public void i() {
        ScrollView scrollView = new ScrollView(this.xt);
        LinearLayout linearLayout = new LinearLayout(this.xt);
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(this.xt);
        kt.j(this.xt, "tt_ecomm_page_backup_img", imageView);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = ed.cw(this.xt, 10.0f);
        layoutParams.leftMargin = ed.cw(this.xt, 10.0f);
        layoutParams.rightMargin = ed.cw(this.xt, 10.0f);
        linearLayout.addView(imageView, layoutParams);
        ImageView imageView2 = new ImageView(this.xt);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        kt.j(this.xt, "tt_ecomm_page_backup_img", imageView2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = ed.cw(this.xt, 10.0f);
        layoutParams2.leftMargin = ed.cw(this.xt, 10.0f);
        layoutParams2.rightMargin = ed.cw(this.xt, 10.0f);
        linearLayout.addView(imageView2, layoutParams2);
        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        this.cw.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public long j() {
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(float f) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(float f, float f2, float f3, float f4, int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(int i, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(boolean z) {
    }

    public void kt() {
        this.x.removeMessages(10082);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void m() {
    }

    public void mi() {
        Handler handler = this.x;
        if (handler != null) {
            handler.removeMessages(10081);
            this.x.removeMessages(10082);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void oq() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void qv() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void r() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void r(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void setPauseFromExpressView(boolean z) {
    }

    public void tj() {
        if (oq.xt(this.up)) {
            this.x.sendEmptyMessageDelayed(10081, PushUIConfig.dismissTime);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void tl() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void up() {
    }

    public void w() {
        mi();
        if (this.f8173a) {
            this.f8173a = false;
            final JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(cj.r, this.s);
                jSONObject.put(cj.s, System.currentTimeMillis());
            } catch (JSONException e) {
                vl.j(e);
            }
            com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, "landingpage", "agg_stay_page", new com.bytedance.sdk.openadsdk.m.j.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.g.xt.3
                @Override // com.bytedance.sdk.openadsdk.m.j.j
                public void j(JSONObject jSONObject2) throws JSONException {
                    jSONObject2.put("ad_extra_data", jSONObject);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public int xt() {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void xt(int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(@NonNull List<n> list) {
        this.av = list.size();
        this.i = list.size();
        this.w = az();
        n nVar = list.get(0);
        if (nVar != null) {
            this.ws = nVar.ag();
        }
        this.g = j(list);
        com.bytedance.sdk.openadsdk.core.ugeno.ae.up.j(this.j, new up.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.g.xt.2
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.up.j
            public void j(JSONObject jSONObject) {
                if (jSONObject != null) {
                    xt xtVar = xt.this;
                    xtVar.j(jSONObject, (List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw>) ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xtVar).g);
                } else {
                    ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).r.j(-1, "template info load fail");
                    if (((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).m != null) {
                        ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).m.j(-1);
                    }
                }
            }
        });
    }

    public void cw(boolean z) {
        this.v = z;
        com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar = this.f;
        if (xtVar != null) {
            xtVar.r(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.j
    public void jy() {
        try {
            this.az = oq.j(this.up);
            JSONObject jSONObjectAg = this.up.ag();
            this.ch = new com.bytedance.sdk.openadsdk.core.w.cw() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.g.xt.1
                @Override // com.bytedance.sdk.openadsdk.core.w.cw
                public void j(boolean z, List<n> list, boolean z2) {
                    if (!z) {
                        if (((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).tj.get() > 0) {
                            ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).tj.get();
                            ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).tj.decrementAndGet();
                            xt.this.jy();
                            return;
                        } else {
                            ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).r.j(-3, "ad meta info load fail");
                            if (((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).m != null) {
                                ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).m.j(-3);
                                return;
                            }
                            return;
                        }
                    }
                    if (list != null && list.size() > 0) {
                        xt.this.xt(list);
                        return;
                    }
                    if (((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).tj.get() <= 0) {
                        if (((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).m != null) {
                            ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).m.j(-2);
                        }
                    } else {
                        ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).tj.get();
                        ((com.bytedance.sdk.openadsdk.core.ugeno.ae.j) xt.this).tj.decrementAndGet();
                        xt.this.jy();
                    }
                }
            };
            n nVar = this.up;
            boolean z = false;
            if ((nVar == null || nVar.h() == null || this.up.h().cw() == null || this.up.h().cw().optInt("use_gnd_prefetch", 0) == 1) && com.bytedance.sdk.openadsdk.core.playable.xt.j().j(this.up, this.ch)) {
                z = true;
            }
            if (z) {
                return;
            }
            n nVar2 = this.up;
            com.bytedance.sdk.openadsdk.core.v.xt.j(nVar2, jSONObjectAg, this.ch, nVar2.rr());
        } catch (Exception e) {
            if (this.tj.get() > 0) {
                this.tj.get();
                this.tj.decrementAndGet();
                jy();
            } else {
                this.r.j(-3, e.getMessage());
                com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar = this.m;
                if (jVar != null) {
                    jVar.j(-3);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void m(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
        JSONObject jSONObjectOq;
        if (cwVar == null || (jSONObjectOq = cwVar.oq()) == null) {
            return;
        }
        w.j jVarR = cwVar.r("video_".concat(String.valueOf(jSONObjectOq.optInt("image_mode"))));
        if (jVarR instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) {
            ((com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) jVarR).xq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void up(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
        JSONObject jSONObjectOq;
        if (cwVar == null || (jSONObjectOq = cwVar.oq()) == null) {
            return;
        }
        w.j jVarR = cwVar.r("video_".concat(String.valueOf(jSONObjectOq.optInt("image_mode"))));
        if (jVarR instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) {
            com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar = (com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) jVarR;
            this.f = xtVar;
            xtVar.r(this.v);
            this.f.qb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.j
    public List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> vl() {
        this.g = new ArrayList();
        JSONObject jSONObjectTv = this.up.tv();
        try {
            jSONObjectTv.put("env_info", oq.j());
        } catch (JSONException e) {
            vl.j(e);
        }
        this.g.add(new com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw(jSONObjectTv, -2134548432));
        return this.g;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void j(int i, int i2) {
        if (i2 > 0) {
            this.oq.set(1);
        }
    }

    public void cw(int i) {
        if (i == 0) {
            if (this.l.get()) {
                return;
            }
            this.x.sendEmptyMessageDelayed(10081, PushUIConfig.dismissTime);
            return;
        }
        if (this.l.get()) {
            com.bytedance.sdk.openadsdk.core.ugeno.ae.xt xtVar = this.mi;
            if (xtVar != null) {
                xtVar.xt();
            }
            this.l.set(false);
        }
        this.x.removeMessages(10081);
        this.x.removeMessages(10082);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void j(RecyclerView recyclerView, int i) {
        if (oq.xt(this.up)) {
            cw(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.r
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, int i, View view, com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw cwVar2) {
        if (cwVar2 == null || cwVar2.j() == null) {
            return;
        }
        int iHashCode = cwVar2.j().hashCode();
        if (this.qv.get(Integer.valueOf(iHashCode)) != null && this.qv.containsKey(Integer.valueOf(iHashCode)) && this.qv.get(Integer.valueOf(iHashCode)).booleanValue()) {
            return;
        }
        j(cwVar2.j());
        if (i == this.w) {
            j(cwVar);
        }
        this.qv.put(Integer.valueOf(iHashCode), Boolean.TRUE);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("is_slide", 1);
        } catch (JSONException e) {
            vl.j(e);
        }
        if (this.oq.get() == 1) {
            com.bytedance.sdk.openadsdk.core.jy.cw.j(this.up, this.vl, "ugeno_coin_eCommerce_is_slide", jSONObject);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.cw
    public void cw(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        n nVarJ;
        if (cwVar == null) {
            return;
        }
        if (cwVar.oq().has("ugen_sub_meta")) {
            nVarJ = com.bytedance.sdk.openadsdk.core.j.j(cwVar.oq().optJSONObject("ugen_sub_meta"));
        } else {
            nVarJ = com.bytedance.sdk.openadsdk.core.j.j(cwVar.oq());
        }
        if (nVarJ != null) {
            j(nVarJ, cwVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(int i) {
        com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar = this.f;
        if (xtVar == null) {
            vl.r("BasePageInflater", "onChangeVideoState,mVideoComponent is null !!!!!!!!!!!!");
        } else if (i == 2) {
            xtVar.sm();
        } else if (i == 3) {
            xtVar.ya();
        }
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        int i = message.what;
        if (i != 10081) {
            if (i != 10082) {
                return;
            }
            if (this.l.get()) {
                j(kt.j(this.xt, "tt_ecomm_page_reward_slide_tip"));
                this.x.sendEmptyMessageDelayed(10082, 6000L);
                return;
            } else {
                this.x.removeMessages(10082);
                return;
            }
        }
        com.bytedance.sdk.openadsdk.core.ugeno.ae.xt xtVar = this.mi;
        if (xtVar != null) {
            xtVar.j();
            this.l.set(true);
            j(kt.j(this.xt, "tt_ecomm_page_reward_slide_tip"));
            this.x.sendEmptyMessageDelayed(10082, 6000L);
        }
    }

    public void j(String str) {
        ViewGroup viewGroup = this.cw;
        if (viewGroup == null || !viewGroup.isShown()) {
            return;
        }
        a.xt(this.xt, str, 0, 49, 0, 60);
    }
}
