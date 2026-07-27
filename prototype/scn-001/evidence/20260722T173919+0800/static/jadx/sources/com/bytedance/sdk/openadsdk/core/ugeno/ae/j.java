package com.bytedance.sdk.openadsdk.core.ugeno.ae;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.widget.GifView;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.a;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.av.j;
import com.bytedance.sdk.openadsdk.core.nativeexpress.qv;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.i;
import com.bytedance.sdk.openadsdk.core.rn.rn;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.oq;
import com.bytedance.sdk.openadsdk.core.tj.ws;
import com.bytedance.sdk.openadsdk.core.ugeno.ae.up;
import com.bytedance.sdk.openadsdk.core.ugeno.g.cw;
import com.bytedance.sdk.openadsdk.core.ugeno.oq;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.xt.j.xt.cw;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements qv, cw, r, tl {
    protected com.bytedance.adsdk.ugeno.xt.cw<View> ae;
    protected int av;
    protected int az;
    private FrameLayout ch;
    protected ViewGroup cw;
    protected List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> g;
    protected int i;
    protected com.bytedance.sdk.openadsdk.core.ugeno.m.j j;
    protected Map<String, Object> jy;
    protected InterfaceC0355j kt;
    protected com.bytedance.sdk.openadsdk.core.ugeno.r.j m;
    protected xt mi;
    protected com.bytedance.sdk.openadsdk.core.jy.up r;
    private boolean s;
    protected com.bytedance.adsdk.ugeno.xt.cw<View> tl;
    protected n up;
    protected String vl;
    protected int w;
    protected JSONObject ws;
    private m x;
    protected Context xt;
    private boolean f = true;
    private boolean v = true;
    protected AtomicInteger tj = new AtomicInteger(2);
    protected AtomicInteger oq = new AtomicInteger();
    protected Map<Integer, Boolean> qv = new HashMap();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ugeno.ae.j$6, reason: invalid class name */
    class AnonymousClass6 extends g {
        final /* synthetic */ com.bytedance.adsdk.ugeno.xt.cw j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(String str, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
            super(str);
            this.j = cwVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            j jVar = j.this;
            com.bytedance.sdk.openadsdk.core.v.xt.j(jVar.up, jVar.ws, new com.bytedance.sdk.openadsdk.core.w.cw() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.6.1
                @Override // com.bytedance.sdk.openadsdk.core.w.cw
                public void j(boolean z, List<n> list, boolean z2) {
                    if (list == null || list.size() <= 0) {
                        if (j.this.tj.get() > 0) {
                            AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                            j.this.j(anonymousClass6.j);
                            j.this.tj.decrementAndGet();
                            return;
                        } else {
                            InterfaceC0355j interfaceC0355j = j.this.kt;
                            if (interfaceC0355j != null) {
                                interfaceC0355j.j();
                                return;
                            }
                            return;
                        }
                    }
                    j.this.av = list.size();
                    j.this.i += list.size();
                    j jVar2 = j.this;
                    jVar2.w = jVar2.az();
                    n nVar = list.get(0);
                    if (nVar != null) {
                        j.this.ws = nVar.ag();
                    }
                    final List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> listJ = j.this.j(list);
                    tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.6.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.adsdk.ugeno.xt.cw cwVar = AnonymousClass6.this.j;
                            if (cwVar == null || !(cwVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m)) {
                                return;
                            }
                            ((com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m) cwVar).xt(listJ);
                        }
                    });
                }
            }, j.this.up.rr());
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ugeno.ae.j$j, reason: collision with other inner class name */
    public interface InterfaceC0355j {
        void j();
    }

    public j(Context context, ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.jy.up upVar, n nVar, String str, int i) {
        this.xt = context;
        this.cw = viewGroup;
        this.r = upVar;
        this.up = nVar;
        this.vl = str;
        this.j = nVar.p();
        m mVar = new m(this.xt, this.r, nVar, str, i);
        this.x = mVar;
        mVar.j((r) this);
        this.x.j((cw) this);
        if (this.up.hu() != null) {
            this.x.j((tl) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public View i() {
        this.ch = new FrameLayout(this.xt);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(18.0f);
        gradientDrawable.setColor(Color.parseColor("#99000000"));
        gradientDrawable.setShape(0);
        this.ch.setBackground(gradientDrawable);
        final GifView gifView = new GifView(this.xt);
        com.bytedance.sdk.openadsdk.g.xt.j(com.bytedance.sdk.openadsdk.core.tl.cw.j("shop_page_guide_gif.gif")).cw(3).j(Bitmap.Config.RGB_565).j(new av() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.3
            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(2)
            public void j(int i, String str, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(1)
            public void j(com.bytedance.sdk.component.m.qv qvVar) {
                Object objCw = qvVar.cw();
                try {
                    if (objCw instanceof byte[]) {
                        if (qvVar.tl()) {
                            gifView.j((byte[]) objCw, false);
                        } else {
                            gifView.setImageDrawable(i.j((byte[]) objCw, 0));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
        int iCw = ed.cw(this.xt, 120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iCw, iCw);
        layoutParams.gravity = 17;
        layoutParams.bottomMargin = ed.cw(this.xt, 10.0f);
        gifView.setLayoutParams(layoutParams);
        this.ch.addView(gifView);
        TextView textView = new TextView(this.xt);
        textView.setText("需要浏览页面才能领取奖励");
        textView.setTextSize(14.0f);
        textView.setTypeface(Typeface.SERIF, 1);
        textView.setTextColor(Color.parseColor("#ffffff"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.topMargin = ed.cw(this.xt, 70.0f);
        textView.setLayoutParams(layoutParams2);
        this.ch.addView(textView);
        this.ch.setOnTouchListener(new com.bytedance.sdk.openadsdk.core.ugeno.g.cw(this.xt, new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.4
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.g.cw.j
            public void j() {
                com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = j.this.tl;
                if ((cwVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.xt.m) && cwVar.g() != null) {
                    ((RecyclerView) j.this.tl.g()).xt(1);
                }
                j jVar = j.this;
                jVar.j(jVar.tl);
                j.this.ch.setVisibility(8);
                com.bytedance.sdk.openadsdk.core.jy.cw.j(j.this.up, "landingpage", "in_web_click", (com.bytedance.sdk.openadsdk.m.j.j) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.g.cw.j
            public void xt() {
                j.this.ch.setVisibility(8);
            }
        }, 200));
        this.ch.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.5
            @Override // java.lang.Runnable
            public void run() {
                j.this.ch.setVisibility(8);
            }
        }, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
        return this.ch;
    }

    public void av() {
        n nVar = this.up;
        rn.xt(nVar != null ? nVar.ae() : 0);
    }

    protected int az() {
        int i = this.av;
        int i2 = this.az;
        return Math.max(i < i2 ? this.i - i : this.i - i2, 0);
    }

    public void jy() {
        try {
            this.g = vl();
            up.j(this.j, new up.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.1
                @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.up.j
                public void j(JSONObject jSONObject) {
                    if (jSONObject != null) {
                        j jVar = j.this;
                        jVar.j(jSONObject, jVar.g);
                        return;
                    }
                    j.this.r.j(-1, "template info load fail");
                    com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar2 = j.this.m;
                    if (jVar2 != null) {
                        jVar2.j(-1);
                    }
                }
            });
        } catch (Exception e) {
            this.r.j(-3, e.getMessage());
            com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar = this.m;
            if (jVar != null) {
                jVar.j(-3);
            }
        }
    }

    public abstract List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> vl();

    public boolean ws() {
        com.bytedance.adsdk.ugeno.xt.cw<T> cwVarR;
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = this.ae;
        return (cwVar == null || (cwVarR = cwVar.r("interactionWebView")) == 0 || cwVarR.g() == null || cwVarR.g().getVisibility() != 0) ? false : true;
    }

    public void xt(boolean z) {
        this.s = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(n nVar, com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        String strXt = uf.xt(this.up);
        com.bytedance.sdk.openadsdk.core.xt.j jVar = new com.bytedance.sdk.openadsdk.core.xt.j(this.xt, nVar, strXt, uf.xt(strXt));
        Map<String, Object> mapUp = ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).up();
        mapUp.put("click_element_type", cwVar.la());
        Map<String, Object> map = this.jy;
        if (map != null) {
            mapUp.putAll(map);
        }
        final String strFs = nVar.fs();
        com.bytedance.sdk.openadsdk.core.qv.xt.r rVarXt = com.bytedance.sdk.openadsdk.core.qv.tl.xt(this.xt, nVar, strXt, false);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j((com.bytedance.sdk.openadsdk.core.qv.xt.cw) rVarXt);
        jVar.j(null, new com.bytedance.sdk.openadsdk.core.tj.qv());
        if (rVarXt != null) {
            rVarXt.j(new com.bytedance.sdk.openadsdk.core.qv.xt.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.9
                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void cw(long j, long j2, String str, String str2) {
                    if (j > 0) {
                        j.C0308j.j(strFs, 4, (int) ((j2 * 100) / j));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j() {
                    j.C0308j.j(strFs, 1, 0);
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void xt(long j, long j2, String str, String str2) {
                    if (j > 0) {
                        j.C0308j.j(strFs, 2, (int) ((j2 * 100) / j));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j(long j, long j2, String str, String str2) {
                    if (j > 0) {
                        j.C0308j.j(strFs, 3, (int) ((j2 * 100) / j));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j(long j, String str, String str2) {
                    j.C0308j.j(strFs, 5, 100);
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j(String str, String str2) {
                    j.C0308j.j(strFs, 6, 100);
                }
            });
        }
        Object obj = this.xt;
        if (obj instanceof com.bytedance.sdk.openadsdk.core.tl.xt) {
            ((com.bytedance.sdk.openadsdk.core.tl.xt) obj).j(2);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar) {
        this.m = jVar;
    }

    protected void j(JSONObject jSONObject, List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> list) {
        this.r.xt();
        this.x.j((qv) this);
        this.x.j(jSONObject, list, new ae() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.2
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.ae
            public void j(int i, String str) {
                com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar = j.this.m;
                if (jVar != null) {
                    jVar.j(i);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.ae
            public void j(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar) {
                j jVar = j.this;
                jVar.ae = cwVar;
                jVar.tl = jVar.x.j();
                j.this.cw.addView(cwVar.g(), new FrameLayout.LayoutParams(cwVar.rn(), cwVar.wq()));
                if (j.this.s) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ed.cw(j.this.xt, 200.0f), ed.cw(j.this.xt, 200.0f));
                    layoutParams.gravity = 17;
                    j jVar2 = j.this;
                    jVar2.cw.addView(jVar2.i(), layoutParams);
                }
                com.bytedance.sdk.openadsdk.core.ugeno.r.j jVar3 = j.this.m;
                if (jVar3 != null) {
                    jVar3.j(cwVar.g());
                }
                j jVar4 = j.this;
                com.bytedance.sdk.openadsdk.core.jy.cw.j(jVar4.up, jVar4.vl, "ugeno_coin_eCommerce_page_show_success", (com.bytedance.sdk.openadsdk.m.j.j) null);
            }
        });
    }

    public void j(xt xtVar) {
        this.mi = xtVar;
        m mVar = this.x;
        if (mVar != null) {
            mVar.j(xtVar);
        }
    }

    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        com.bytedance.sdk.component.oq.ae.xt(new AnonymousClass6("shop_page", cwVar));
    }

    protected List<com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw> j(List<n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (n nVar : list) {
            com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw cwVar = new com.bytedance.sdk.openadsdk.core.ugeno.component.xt.cw();
            JSONObject jSONObjectTv = nVar.tv();
            try {
                jSONObjectTv.put("voice_btn_position", kt.az(this.up));
            } catch (JSONException unused) {
            }
            cwVar.j(-2134548432);
            cwVar.j(jSONObjectTv);
            arrayList.add(cwVar);
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.ae.tl
    public void xt(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        n nVar = this.up;
        if (nVar == null || nVar.hu() == null) {
            return;
        }
        cwVar.xt(0);
    }

    protected void j(final n nVar, final com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        if (TextUtils.equals(cwVar.la(), MuteMemberAttachment.TAG_MUTE)) {
            com.bytedance.adsdk.ugeno.xt.j jVarH = cwVar.h();
            if (jVarH != null) {
                com.bytedance.adsdk.ugeno.xt.cw cwVarR = jVarH.r("video_" + nVar.ve());
                if (cwVarR instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) {
                    com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt xtVar = (com.bytedance.sdk.openadsdk.core.ugeno.component.video.xt) cwVarR;
                    if (xtVar.tl()) {
                        xtVar.r(false);
                        if (cwVar instanceof com.bytedance.adsdk.ugeno.widget.image.xt) {
                            ((com.bytedance.adsdk.ugeno.widget.image.xt) cwVar).xt(com.bytedance.sdk.component.utils.kt.cw(this.xt, "tt_unmute"));
                            return;
                        }
                        return;
                    }
                    xtVar.r(true);
                    if (cwVar instanceof com.bytedance.adsdk.ugeno.widget.image.xt) {
                        ((com.bytedance.adsdk.ugeno.widget.image.xt) cwVar).xt(com.bytedance.sdk.component.utils.kt.cw(this.xt, "tt_mute"));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (this.f) {
            if (!oq.m(this.up)) {
                j(this.up, this.jy);
            }
            com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar, this.vl, "ugeno_coin_eCommerce_click_content", (com.bytedance.sdk.openadsdk.m.j.j) null);
            com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar, this.vl, "page_click", (com.bytedance.sdk.openadsdk.m.j.j) null);
            this.f = false;
        }
        j(nVar);
        if (this instanceof com.bytedance.sdk.openadsdk.core.ugeno.g.r) {
            nVar.oq(1);
            n nVar2 = this.up;
            if (nVar2 != null) {
                nVar.j(nVar2.p());
            }
        }
        if (com.bytedance.sdk.openadsdk.core.xt.j.xt.cw.j(nVar, true)) {
            com.bytedance.sdk.openadsdk.core.xt.j.xt.cw cwVar2 = new com.bytedance.sdk.openadsdk.core.xt.j.xt.cw(nVar, this.xt);
            cwVar2.j(new cw.xt() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.7
                @Override // com.bytedance.sdk.openadsdk.core.xt.j.xt.cw.xt
                public void j() {
                    tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            n nVar3 = nVar;
                            if (nVar3 == null || nVar3.ml() == null) {
                                return;
                            }
                            AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                            a.j(j.this.xt, nVar.ml().r(), 0);
                        }
                    });
                    j.this.xt(nVar, cwVar);
                }

                @Override // com.bytedance.sdk.openadsdk.core.xt.j.xt.cw.xt
                public void j(final String str, final boolean z) {
                    tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.7.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (z && "has_applied".equals(str)) {
                                a.j(j.this.xt, "你已领券，快去直播间下单吧", 0);
                            } else {
                                a.j(j.this.xt, "领券失败", 0);
                            }
                        }
                    });
                    j.this.xt(nVar, cwVar);
                }
            });
            cwVar2.j(new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.ae.j.8
                @Override // com.bytedance.sdk.openadsdk.core.xt.j.xt.cw.j
                public void j() {
                }
            });
            return;
        }
        xt(nVar, cwVar);
    }

    private void j(n nVar) {
        com.bytedance.sdk.openadsdk.core.ugeno.g.j jVarH;
        JSONObject jSONObjectXt;
        ws wsVarJ;
        if (nVar == null || (jVarH = nVar.h()) == null || (jSONObjectXt = jVarH.xt()) == null || (wsVarJ = ws.j(jSONObjectXt)) == null) {
            return;
        }
        if (wsVarJ.cw() == 0 || wsVarJ.cw() == 5) {
            nVar.j(wsVarJ);
        }
    }

    public void j(JSONObject jSONObject) {
        n nVarJ;
        if (jSONObject == null || (nVarJ = com.bytedance.sdk.openadsdk.core.j.j(jSONObject)) == null) {
            return;
        }
        String strXt = uf.xt(this.up);
        HashMap map = new HashMap();
        map.put("is_slide", this.oq);
        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarJ, strXt, map, (Double) null);
        com.bytedance.sdk.openadsdk.core.a.j.j().r();
        n nVar = this.up;
        rn.j(nVar != null ? nVar.ae() : 0);
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (this.v && this.oq.get() == 0) {
                return;
            }
            jSONObject2.put("is_slide", this.oq);
            jSONObject2.put("timestamp", System.currentTimeMillis());
            com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarJ, strXt, "is_slide", jSONObject2, (com.bytedance.sdk.openadsdk.m.j.j) null);
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    public void j(Map<String, Object> map) {
        this.jy = map;
    }

    public void j(InterfaceC0355j interfaceC0355j) {
        this.kt = interfaceC0355j;
    }

    private void j(n nVar, Map<String, Object> map) {
        if (nVar == null) {
            return;
        }
        String strXt = uf.xt(nVar);
        int iTl = ed.tl(v.getContext());
        com.bytedance.sdk.openadsdk.core.jy.cw.j(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK, nVar, new oq.j().m(-1.0f).up(-1.0f).r(-1.0f).cw(-1.0f).xt(-1L).j(-1L).cw(-1).r(-1).up(-1024).xt(com.bytedance.sdk.openadsdk.core.oq.i().cw() ? 1 : 2).j(iTl).j(ed.m(v.getContext())).xt(ed.ae(v.getContext())).j(), strXt, true, map, -1, false);
    }
}
