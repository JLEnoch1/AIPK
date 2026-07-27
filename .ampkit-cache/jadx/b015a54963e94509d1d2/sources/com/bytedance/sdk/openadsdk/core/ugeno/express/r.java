package com.bytedance.sdk.openadsdk.core.ugeno.express;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import anetwork.channel.util.RequestConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.az;
import com.bytedance.adsdk.ugeno.cw.g;
import com.bytedance.adsdk.ugeno.cw.kt;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.up.m;
import com.bytedance.sdk.component.adexpress.xt.ae;
import com.bytedance.sdk.component.adexpress.xt.tl;
import com.bytedance.sdk.component.adexpress.xt.ws;
import com.bytedance.sdk.component.utils.f;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.gq;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import com.bytedance.sdk.openadsdk.core.tj.x;
import com.bytedance.sdk.openadsdk.core.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r implements kt, w, com.bytedance.sdk.component.adexpress.dynamic.r, com.bytedance.sdk.component.adexpress.xt.r<View> {
    protected xt ae;
    protected com.bytedance.adsdk.ugeno.xt.cw az;
    protected com.bytedance.adsdk.ugeno.xt.cw<View> cw;
    private boolean f;
    protected tl g;
    protected f i;
    protected az j;
    protected WeakReference<ViewGroup> jy;
    private String kt;
    protected n m;
    private List<com.bytedance.adsdk.ugeno.xt.cw<View>> mi;
    protected com.bytedance.sdk.openadsdk.core.ugeno.component.interact.tl oq;
    protected ws qv;
    protected JSONObject r;
    private String tj;
    protected UGTimerContainer tl;
    protected JSONObject up;
    protected com.bytedance.sdk.openadsdk.core.ugeno.oq.j w;
    protected com.bytedance.adsdk.ugeno.xt.cw ws;
    protected Context xt;
    protected qv vl = new qv();
    protected AtomicBoolean av = new AtomicBoolean(false);

    public r(Context context, n nVar, xt xtVar, ViewGroup viewGroup) {
        JSONObject jSONObjectOptJSONObject;
        this.f = false;
        this.xt = context;
        this.j = new az(context);
        this.m = nVar;
        this.ae = xtVar;
        this.tl = new UGTimerContainer(context);
        this.jy = new WeakReference<>(viewGroup);
        JSONObject jSONObjectJ = j();
        this.r = jSONObjectJ;
        if (nVar != null && jSONObjectJ != null && (jSONObjectOptJSONObject = jSONObjectJ.optJSONObject("event_template")) != null) {
            this.f = true;
            com.bytedance.sdk.component.qv.cw.xt.INSTANCE.j(jSONObjectOptJSONObject);
        }
        if (com.bytedance.sdk.openadsdk.up.j.r(nVar)) {
            this.j.j(new com.bytedance.adsdk.ugeno.cw.tl() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.express.r.1
                @Override // com.bytedance.adsdk.ugeno.cw.tl
                public void j(g.j jVar) {
                    com.bytedance.sdk.openadsdk.up.j.j(true, jVar);
                }

                @Override // com.bytedance.adsdk.ugeno.cw.tl
                public void xt(g.j jVar) {
                    com.bytedance.sdk.openadsdk.up.j.j(false, jVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ws() {
        n nVar = this.m;
        if (nVar != null) {
            return nVar.ae();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.r
    public View ae() {
        return this.tl;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.r
    public int cw() {
        return hh.xt(this.m);
    }

    public boolean g() {
        return this.f;
    }

    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, m.j jVar) {
    }

    public void jy() {
        com.bytedance.adsdk.ugeno.xt.cw<T> cwVarR;
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = this.cw;
        if (cwVar == null || (cwVarR = cwVar.r("corver_container")) == 0 || cwVarR.g() == null) {
            return;
        }
        cwVarR.g().setVisibility(8);
    }

    protected com.bytedance.adsdk.ugeno.xt.cw m() {
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = this.cw;
        if (cwVar == null) {
            return null;
        }
        return cwVar.up("PlayableComponent");
    }

    protected JSONObject oq() {
        return this.ae.gq();
    }

    public void qv() {
        this.av.set(false);
        f fVar = this.i;
        if (fVar != null) {
            fVar.xt(ws());
        }
        com.bytedance.sdk.openadsdk.core.ugeno.oq.j jVar = this.w;
        if (jVar != null) {
            jVar.xt();
        }
    }

    public float[] r() {
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = this.cw;
        if (cwVar == null) {
            return null;
        }
        w.j jVarUp = cwVar.up("InteractContainerView");
        if (jVarUp instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.interact.qv) {
            return ((com.bytedance.sdk.openadsdk.core.ugeno.component.interact.qv) jVarUp).ya();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.r
    public void setSoundMute(boolean z) {
        com.bytedance.adsdk.ugeno.xt.cw<T> cwVarR;
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = this.cw;
        if (cwVar == null || (cwVarR = cwVar.r("mute_image")) == 0) {
            return;
        }
        if (z) {
            if (!TextUtils.isEmpty(this.kt)) {
                ((com.bytedance.adsdk.ugeno.widget.image.xt) cwVarR).vl(this.kt);
            }
        } else if (!TextUtils.isEmpty(this.tj)) {
            ((com.bytedance.adsdk.ugeno.widget.image.xt) cwVarR).vl(this.tj);
        }
        cwVarR.xt();
    }

    public List<com.bytedance.adsdk.ugeno.xt.cw<View>> tl() {
        return this.mi;
    }

    protected com.bytedance.adsdk.ugeno.xt.cw up() {
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = this.cw;
        if (cwVar == null) {
            return null;
        }
        return cwVar.up("VideoPlaceholder");
    }

    public void vl() {
        com.bytedance.adsdk.ugeno.xt.cw<T> cwVarR;
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = this.cw;
        if (cwVar == null || (cwVarR = cwVar.r("corver_container")) == 0 || cwVarR.g() == null) {
            return;
        }
        cwVarR.g().setVisibility(0);
    }

    public void xt() {
        List<com.bytedance.adsdk.ugeno.xt.cw<View>> list = this.mi;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<com.bytedance.adsdk.ugeno.xt.cw<View>> it = this.mi.iterator();
        while (it.hasNext()) {
            it.next().rh();
        }
    }

    private void cw(av avVar) {
        JSONObject jSONObjectCw;
        if (avVar == null || (jSONObjectCw = avVar.cw()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.kt.ws.j().j(this.m, jSONObjectCw.optString("uttieUrl"), jSONObjectCw.optLong("duration"));
    }

    public void j(tl tlVar) {
        this.g = tlVar;
    }

    public void j(com.bytedance.sdk.openadsdk.core.ugeno.component.interact.tl tlVar) {
        this.oq = tlVar;
    }

    protected void xt(ae aeVar) {
        this.j.j((w) this);
        this.j.j((kt) this);
        this.cw = this.j.j(this.r);
        this.ae.rn().xt();
        this.ae.rn().cw();
        this.j.xt(this.up);
    }

    private void j(com.bytedance.adsdk.ugeno.xt.cw<View> cwVar, List<com.bytedance.adsdk.ugeno.xt.cw<View>> list) {
        if (cwVar instanceof com.bytedance.adsdk.ugeno.xt.j) {
            if (cwVar.j(4)) {
                list.add(cwVar);
            }
            List<com.bytedance.adsdk.ugeno.xt.cw<View>> listAe = ((com.bytedance.adsdk.ugeno.xt.j) cwVar).ae();
            if (listAe == null || listAe.size() == 0) {
                return;
            }
            Iterator<com.bytedance.adsdk.ugeno.xt.cw<View>> it = listAe.iterator();
            while (it.hasNext()) {
                j(it.next(), list);
            }
            return;
        }
        if (cwVar == null || !cwVar.j(4)) {
            return;
        }
        list.add(cwVar);
    }

    private void cw(final av avVar, final w.xt xtVar, final w.j jVar) {
        if (this.i == null) {
            f fVar = new f(v.getContext(), 2, this.ae.g());
            this.i = fVar;
            fVar.j(this.m.si());
            this.i.cw(this.m.ho());
            this.i.xt(this.m.km());
            this.i.j(this.m.mt());
            this.i.m(this.m.qo());
            this.i.up(this.m.wo());
            this.i.xt(this.m.lr());
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        final float[] fArr = {0.0f};
        this.i.j(new f.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.express.r.2
            @Override // com.bytedance.sdk.component.utils.f.j
            public void j(int i) {
                if (i != 2) {
                    return;
                }
                r rVar = r.this;
                rVar.i.xt(rVar.ws());
                fArr[0] = 0.0f;
                View viewG = ((com.bytedance.adsdk.ugeno.xt.cw) xtVar).g();
                if (viewG != null) {
                    viewG.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.express.r.2.1
                        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                        public void onWindowFocusChanged(boolean z) {
                            if (z) {
                                r rVar2 = r.this;
                                rVar2.i.j(rVar2.ws());
                            } else {
                                r rVar3 = r.this;
                                rVar3.i.xt(rVar3.ws());
                                fArr[0] = 0.0f;
                            }
                        }
                    });
                }
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                if (atomicBoolean2 != null) {
                    atomicBoolean2.set(true);
                }
                r.this.j(avVar, xtVar, jVar, 2);
            }
        });
        this.i.j(new f.xt() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.express.r.3
            float j = 0.0f;
            float xt = 0.0f;
            float cw = 0.0f;
            float r = 0.0f;
            float up = 0.0f;
            float m = 0.0f;
            long ae = System.currentTimeMillis();

            @Override // com.bytedance.sdk.component.utils.f.xt
            public void j(float f, float f2, float f3) {
                JSONObject jSONObjectCw;
                View viewG;
                boolean z;
                float f4;
                float fCeil;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.ae < 100) {
                    return;
                }
                this.ae = jCurrentTimeMillis;
                av avVar2 = avVar;
                if (avVar2 == null || (jSONObjectCw = avVar2.cw()) == null) {
                    return;
                }
                double dOptDouble = jSONObjectCw.optDouble("rotateZ", -1.0d);
                if (dOptDouble == -1.0d) {
                    return;
                }
                w.xt xtVar2 = xtVar;
                if ((xtVar2 instanceof com.bytedance.adsdk.ugeno.xt.cw) && (viewG = ((com.bytedance.adsdk.ugeno.xt.cw) xtVar2).g()) != null && viewG.isShown()) {
                    float fAbs = Math.abs(f);
                    float fAbs2 = Math.abs(f2);
                    float fAbs3 = Math.abs(f3);
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    if (atomicBoolean2 != null && atomicBoolean2.get()) {
                        if (f != 0.0f && f2 != 0.0f && f3 != 0.0f) {
                            atomicBoolean.set(false);
                        }
                        this.j = fAbs;
                        this.xt = fAbs2;
                        this.cw = fAbs3;
                        this.r = f;
                        this.up = f2;
                        this.m = f3;
                        return;
                    }
                    float fMax = Math.max(Math.abs(fAbs - this.j), Math.max(Math.abs(fAbs2 - this.xt), Math.abs(fAbs3 - this.cw)));
                    int iKm = r.this.m.km();
                    if (iKm <= 0) {
                        iKm = 50;
                    }
                    if (Math.abs(fAbs - this.j) == fMax) {
                        f4 = f >= this.r ? fMax : -fMax;
                        z = true;
                    } else {
                        z = false;
                        f4 = 0.0f;
                    }
                    if (Math.abs(fAbs2 - this.xt) == fMax) {
                        f4 = f2 >= this.up ? fMax : -fMax;
                        z = true;
                    }
                    if (Math.abs(fAbs3 - this.cw) != fMax) {
                        fMax = f4;
                    } else if (f3 < this.m) {
                        fMax = -fMax;
                    }
                    if (r.this.m.qo() == 0) {
                        fCeil = (float) Math.ceil(((double) (fMax * 180.0f)) / dOptDouble);
                    } else {
                        double degrees = Math.toDegrees(fMax);
                        float fCeil2 = (float) Math.ceil(degrees / dOptDouble);
                        if (z && Math.abs(degrees) < iKm - 8) {
                            return;
                        } else {
                            fCeil = z ? -Math.abs(fCeil2) : fCeil2;
                        }
                    }
                    if (Math.abs(fCeil - fArr[0]) < 1.3d) {
                        return;
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewG, MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, fArr[0], fCeil);
                    objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    objectAnimatorOfFloat.setDuration(100L);
                    objectAnimatorOfFloat.start();
                    fArr[0] = fCeil;
                }
            }
        });
        this.i.j(ws());
    }

    private boolean r(av avVar) {
        JSONObject jSONObjectCw;
        return avVar != null && avVar.xt() == 1 && (jSONObjectCw = avVar.cw()) != null && jSONObjectCw.optBoolean("lottieEvent", false);
    }

    private void r(final av avVar, final w.xt xtVar, final w.j jVar) {
        WeakReference<ViewGroup> weakReference = this.jy;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        gq.j(this.jy, new com.bytedance.sdk.openadsdk.core.xt.cw() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.express.r.4
            @Override // com.bytedance.sdk.openadsdk.core.xt.cw
            public void j() {
                WeakReference<ViewGroup> weakReference2 = r.this.jy;
                if (weakReference2 == null || weakReference2.get() == null || !gq.j(r.this.jy.get())) {
                    return;
                }
                r.this.j(avVar, xtVar, jVar, 1);
            }
        });
    }

    private void xt(av avVar) {
        JSONObject jSONObjectCw;
        if (avVar == null || (jSONObjectCw = avVar.cw()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.kt.ws.j().j(this.m, jSONObjectCw.optString("uttieUrl"));
    }

    private void xt(av avVar, w.xt xtVar, w.j jVar) {
        JSONObject jSONObjectCw = avVar.cw();
        if (jSONObjectCw == null) {
            return;
        }
        String strOptString = jSONObjectCw.optString("type", null);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        strOptString.hashCode();
        if (strOptString.equals("clickEvent")) {
            j(avVar, xtVar, jVar, 0);
            return;
        }
        if (strOptString.equals("close")) {
            com.bytedance.sdk.openadsdk.core.ugeno.component.interact.tl tlVar = this.oq;
            if (tlVar != null) {
                tlVar.j();
            }
            com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(this.m, jSONObjectCw.optString("uttieUrl"));
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.r
    public void j(ae aeVar) {
        this.ae.rn().j();
        this.r = j();
        JSONObject jSONObjectOq = oq();
        this.up = jSONObjectOq;
        if (this.r != null && jSONObjectOq != null) {
            xt(aeVar);
            if (this.cw != null) {
                cw cwVar = new cw();
                this.qv = cwVar;
                cwVar.j(true);
                this.qv.j(cw());
                com.bytedance.adsdk.ugeno.xt.cw cwVarUp = up();
                this.ws = cwVarUp;
                if (cwVarUp != null && (cwVarUp instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.r.j)) {
                    ((cw) this.qv).j((FrameLayout) cwVarUp.g());
                }
                com.bytedance.adsdk.ugeno.xt.cw cwVarM = m();
                this.az = cwVarM;
                if (cwVarM != null && (cwVarM instanceof com.bytedance.adsdk.ugeno.widget.frame.j)) {
                    ((cw) this.qv).xt((FrameLayout) cwVarM.g());
                }
                ws wsVar = this.qv;
                if (wsVar instanceof cw) {
                    ((cw) wsVar).j(this.w);
                }
                this.tl.setTimerHolder(this.w);
                int iRn = this.cw.rn();
                int iWq = this.cw.wq();
                ArrayList arrayList = new ArrayList();
                this.mi = arrayList;
                j(this.cw, arrayList);
                View viewG = this.cw.g();
                ViewGroup viewGroup = (ViewGroup) viewG.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewG);
                }
                this.tl.addView(this.cw.g(), new FrameLayout.LayoutParams(iRn, iWq));
                float fH = this.ae.h();
                float fLa = this.ae.la();
                float fCw = ed.cw(this.xt, fH);
                float fCw2 = ed.cw(this.xt, fLa);
                int iR = ed.r(this.xt);
                int iG = (int) (ed.g(this.xt) + ed.qv(this.xt));
                float f = iR;
                if (fCw > f) {
                    fCw = f;
                }
                float f2 = iG;
                if (fCw2 > f2) {
                    fCw2 = f2;
                }
                if (fLa <= 0.0f) {
                    this.tl.setLayoutParams(new FrameLayout.LayoutParams((int) fCw, -2));
                } else {
                    this.tl.setLayoutParams(new FrameLayout.LayoutParams((int) fCw, (int) fCw2));
                }
                if (fLa <= 0.0f) {
                    this.tl.measure(View.MeasureSpec.makeMeasureSpec((int) fCw, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                    int iR2 = ed.r(this.xt, this.tl.getMeasuredWidth());
                    int iR3 = ed.r(this.xt, this.tl.getMeasuredHeight());
                    this.qv.j(iR2);
                    this.qv.xt(iR3);
                } else {
                    this.qv.j(ed.r(this.xt, fCw));
                    this.qv.xt(ed.r(this.xt, fCw2));
                }
                if (this.av.get()) {
                    aeVar.j(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, (String) null);
                    return;
                } else {
                    aeVar.j(this.tl, this.qv);
                    return;
                }
            }
            aeVar.j(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, (String) null);
            return;
        }
        aeVar.j(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, (String) null);
    }

    private void xt(JSONObject jSONObject) {
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar;
        com.bytedance.adsdk.ugeno.xt.cw cwVarR;
        if (jSONObject == null) {
            return;
        }
        String strJ = com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("type"), oq());
        String strJ2 = com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("nodeId"), oq());
        if (TextUtils.isEmpty(strJ2) || (cwVar = this.cw) == null || (cwVarR = cwVar.xt(cwVar).r(strJ2)) == null) {
            return;
        }
        if (TextUtils.equals(strJ, "onDismiss")) {
            cwVarR.xt(8);
        } else if (TextUtils.equals(strJ, "onShow")) {
            cwVarR.xt(0);
        }
    }

    protected JSONObject j() {
        return this.ae.up();
    }

    public void j(boolean z) {
        this.av.set(z);
    }

    @Override // com.bytedance.adsdk.ugeno.cw.w
    public void j(av avVar, w.xt xtVar, w.j jVar) {
        if (avVar == null) {
            return;
        }
        if (avVar.xt() == 18) {
            cw(avVar, xtVar, jVar);
        } else if (avVar.xt() == 3) {
            r(avVar, xtVar, jVar);
        } else if (avVar.xt() == 9) {
            xt(avVar.cw());
        } else if (avVar.xt() == 10) {
            j(avVar.cw());
        } else if (avVar.xt() == 21) {
            xt(avVar);
        } else if (avVar.xt() == 19) {
            cw(avVar);
        } else if (avVar.xt() != 20) {
            if (r(avVar)) {
                xt(avVar, xtVar, jVar);
            } else if (avVar.xt() == 22) {
                j(avVar);
            } else {
                j(avVar, xtVar, jVar, 0);
            }
        }
        if (avVar.cw() != null) {
            String strOptString = avVar.cw().optString("next");
            try {
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                av avVar2 = new av();
                avVar2.j(1);
                avVar2.j(new JSONObject(strOptString));
                avVar2.j(this.cw);
                j(avVar2, (w.xt) null, (w.j) null);
            } catch (JSONException unused) {
            }
        }
    }

    private void j(av avVar) {
        JSONObject jSONObjectCw;
        if (avVar == null || (jSONObjectCw = avVar.cw()) == null) {
            return;
        }
        String strOptString = jSONObjectCw.optString("type");
        String strOptString2 = jSONObjectCw.optString("uchain");
        JSONObject jSONObjectOptJSONObject = jSONObjectCw.optJSONObject("params");
        JSONObject jSONObject = new JSONObject();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject.put(next, com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectOptJSONObject.optString(next), oq()));
                } catch (Throwable unused) {
                }
            }
        }
        if (RequestConstant.TRUE.equals(strOptString2)) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map2.put("material_meta", this.m);
            HashMap map3 = new HashMap();
            map3.put("ugen_event_params", jSONObject);
            String strXt = uf.xt(this.m);
            uf.a();
            com.bytedance.sdk.openadsdk.core.g.j.r.j.j(this.m, map, strOptString, map2, strXt, map3);
        }
    }

    private void j(JSONObject jSONObject) {
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar;
        com.bytedance.adsdk.ugeno.xt.cw cwVarR;
        if (jSONObject == null) {
            return;
        }
        String strJ = com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("type"), oq());
        String strJ2 = com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("nodeId"), oq());
        if (TextUtils.isEmpty(strJ2) || (cwVar = this.cw) == null || (cwVarR = cwVar.xt(cwVar).r(strJ2)) == null) {
            return;
        }
        if (TextUtils.equals(strJ, "onShow")) {
            cwVarR.xt(0);
        } else if (TextUtils.equals(strJ, "onDismiss")) {
            cwVarR.xt(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(av avVar, w.xt xtVar, w.j jVar, int i) {
        com.bytedance.adsdk.ugeno.xt.cw cwVarJ;
        int i2;
        String strOptString;
        JSONObject jSONObjectGq;
        CharSequence text;
        if (avVar == null || (cwVarJ = avVar.j()) == null) {
            return;
        }
        JSONObject jSONObjectCw = avVar.cw();
        String strJ = com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectCw.optString("nodeId"), oq());
        String strJ2 = com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectCw.optString("type"), oq());
        int iOptInt = -1;
        if (TextUtils.equals(strJ2, "clickEvent")) {
            strOptString = jSONObjectCw.optString("subConvertLinkTag");
            iOptInt = jSONObjectCw.optInt("dpaPosition", -1);
            i2 = 2;
        } else {
            if (TextUtils.equals(strJ2, "muteVideo")) {
                this.kt = jSONObjectCw.optString("muteSrc");
                this.tj = jSONObjectCw.optString("unmuteSrc");
                i2 = 5;
            } else if (TextUtils.equals(strJ2, "dislike")) {
                i2 = 3;
            } else if (TextUtils.equals(strJ2, "skip")) {
                i2 = 6;
            } else if (TextUtils.equals(strJ2, "openPolicy")) {
                i2 = 7;
            } else if (TextUtils.equals(strJ2, "openAppPolicy")) {
                i2 = 9;
            } else if (TextUtils.equals(strJ2, "openAppPermission")) {
                i2 = 10;
            } else if (TextUtils.equals(strJ2, "close")) {
                strOptString = "";
                i2 = 8;
            } else if (TextUtils.equals(strJ2, "openAppFunctionDesc")) {
                i2 = 12;
            } else if (TextUtils.equals(strJ2, "videoControl") || TextUtils.equals(strJ2, "pauseVideo")) {
                i2 = 4;
            } else if (TextUtils.equals(strJ2, "openCommonUrl")) {
                i2 = 13;
            } else {
                if (TextUtils.equals(strJ2, "onDismiss")) {
                    com.bytedance.adsdk.ugeno.xt.cw cwVarR = avVar.j().xt(avVar.j()).r(strJ);
                    if (cwVarR != null) {
                        cwVarR.xt(8);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(strJ2, "onShow")) {
                    com.bytedance.adsdk.ugeno.xt.cw cwVarR2 = avVar.j().xt(avVar.j()).r(strJ);
                    if (cwVarR2 != null) {
                        cwVarR2.xt(0);
                        return;
                    }
                    return;
                }
                strOptString = "";
                i2 = 0;
            }
            strOptString = "";
        }
        x.j jVarUp = new x.j().r(this.vl.ws()).cw(this.vl.az()).xt(this.vl.av()).j(this.vl.i()).j(cwVarJ.la()).xt(this.vl.vl()).j(this.vl.jy()).up(strOptString).up(iOptInt);
        JSONObject jSONObject = new JSONObject();
        if (i > 0) {
            try {
                jSONObject.put("convertActionType", i);
            } catch (Throwable unused) {
            }
        }
        View viewG = cwVarJ.g();
        try {
            if ((viewG instanceof TextView) && (text = ((TextView) viewG).getText()) != null && text.toString().contains("下载")) {
                jSONObject.put("is_compliant_download", true);
            }
        } catch (JSONException unused2) {
        }
        try {
            if (this.m != null && this.f && jSONObjectCw.optBoolean("uchain", false)) {
                jSONObject.put("uchain_event_name", strJ2);
            }
        } catch (JSONException unused3) {
        }
        try {
            xt xtVar2 = this.ae;
            if (xtVar2 != null && (jSONObjectGq = xtVar2.gq()) != null) {
                jSONObject.put("ugen_id", jSONObjectGq.optString("ugen_id"));
            }
        } catch (JSONException unused4) {
        }
        try {
            String strJ3 = com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectCw.optString("webUrl"), oq());
            String strJ4 = com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectCw.optString("webTitle"), oq());
            jSONObject.put("openCommonWebUrl", strJ3);
            jSONObject.put("openCommonWebTitle", strJ4);
        } catch (JSONException unused5) {
        }
        jVarUp.j(jSONObject);
        x xVarJ = jVarUp.j();
        tl tlVar = this.g;
        if (tlVar != null) {
            tlVar.j(viewG, i2, xVarJ);
        }
        if (xtVar == null || avVar.r() == null) {
            return;
        }
        xtVar.j(avVar.r());
    }

    public void j(long j, long j2) {
        com.bytedance.adsdk.ugeno.xt.cw cwVar = this.ws;
        if (cwVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.r.j) {
            ((com.bytedance.sdk.openadsdk.core.ugeno.component.r.j) cwVar).j(j, j2);
        }
    }

    public void j(CharSequence charSequence, int i, int i2, boolean z) {
        com.bytedance.adsdk.ugeno.xt.cw<View> cwVar = this.cw;
        if (cwVar == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.xt.cw<T> cwVarR = cwVar.r("count_down_skip_container");
        if (cwVarR != 0 && cwVarR.g() != null) {
            cwVarR.g().setVisibility(0);
        }
        w.j jVarR = this.cw.r("count_down");
        w.j jVarR2 = this.cw.r("skip");
        if ((jVarR instanceof com.bytedance.adsdk.ugeno.widget.text.xt) && (jVarR2 instanceof com.bytedance.adsdk.ugeno.widget.text.xt)) {
            if (i2 == 0) {
                if (!TextUtils.equals(charSequence, "0") && !z) {
                    ((com.bytedance.adsdk.ugeno.widget.text.xt) jVarR).qv(((Object) charSequence) + "s ");
                    com.bytedance.adsdk.ugeno.widget.text.xt xtVar = (com.bytedance.adsdk.ugeno.widget.text.xt) jVarR2;
                    xtVar.qv("| 跳过");
                    xtVar.g().setVisibility(0);
                    return;
                }
                ((com.bytedance.adsdk.ugeno.widget.text.xt) jVarR).g().setVisibility(8);
                ((com.bytedance.adsdk.ugeno.widget.text.xt) jVarR2).qv("跳过");
                return;
            }
            ((com.bytedance.adsdk.ugeno.widget.text.xt) jVarR).qv(((Object) charSequence) + "s ");
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw.kt
    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                return;
            }
            this.vl.cw(motionEvent.getRawX());
            this.vl.r(motionEvent.getRawY());
            this.vl.xt(System.currentTimeMillis());
            return;
        }
        this.vl.up((int) motionEvent.getRawX());
        this.vl.m((int) motionEvent.getRawY());
        this.vl.j(motionEvent.getRawX());
        this.vl.xt(motionEvent.getRawY());
        this.vl.j(System.currentTimeMillis());
        this.vl.xt(motionEvent.getToolType(0));
        this.vl.cw(motionEvent.getDeviceId());
        this.vl.r(motionEvent.getSource());
    }
}
