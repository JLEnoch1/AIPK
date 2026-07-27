package com.bytedance.sdk.openadsdk.core.f;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.av;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.ch;
import com.bytedance.sdk.openadsdk.core.qv.xt.j;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.l;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.a;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.oq;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import com.bytedance.sdk.openadsdk.core.tj.x;
import com.bytedance.sdk.openadsdk.core.ugeno.component.interact.oq;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.UGenVideoOrImgPanelView;
import com.bytedance.sdk.openadsdk.i.cw.xt.ae;
import com.bytedance.sdk.openadsdk.i.cw.xt.jy;
import com.bytedance.sdk.openadsdk.i.cw.xt.up;
import com.bytedance.sdk.openadsdk.i.cw.xt.vl;
import com.bytedance.sdk.openadsdk.i.cw.xt.ws;
import com.bytedance.sdk.openadsdk.mediation.MediationNativeManagerDefault;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class r extends jy {
    private int ae;
    private float az;
    private final com.bytedance.sdk.openadsdk.core.ugeno.component.interact.r ch;
    private final Context cw;
    private ws g;
    private final f j;
    private TextView kt;
    private int m;
    private com.bytedance.sdk.openadsdk.ch.j.xt.j.j mi;
    private volatile ViewGroup oq;
    private View qv;
    private ae r;
    private UGenVideoOrImgPanelView s;
    private com.bytedance.sdk.openadsdk.i.cw.cw.xt tl;
    private up up;
    private final boolean v;
    private com.bytedance.sdk.openadsdk.ch.j.xt.j.cw w;
    private float ws;
    private final n xt;
    private boolean vl = false;
    private boolean jy = true;
    private AtomicBoolean av = new AtomicBoolean(false);
    private AtomicBoolean i = new AtomicBoolean(false);
    private boolean tj = false;
    private boolean f = false;
    private volatile WeakReference<NativeVideoTsView> x = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.video.nativevideo.j f8144a = new com.bytedance.sdk.openadsdk.core.video.nativevideo.j() { // from class: com.bytedance.sdk.openadsdk.core.f.r.1
        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.j
        public void j() {
            com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.f.r.1.1
                @Override // java.lang.Runnable
                public void run() {
                    r.this.p();
                    r.this.la();
                }
            }, v.xt().jl());
        }
    };
    private volatile boolean l = false;
    private com.bytedance.sdk.openadsdk.ch.j.xt.j.j p = null;

    public r(Context context, final n nVar, int i, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, boolean z) {
        av.j(nVar, "materialMeta不能为null");
        this.v = z;
        this.xt = nVar;
        if (context == null) {
            this.cw = v.getContext();
        } else {
            this.cw = context;
        }
        this.m = i;
        this.tl = xtVar;
        f fVar = new f(this.cw, this, nVar, j(i));
        this.j = fVar;
        fVar.j(i);
        this.g = j(nVar);
        this.ch = new com.bytedance.sdk.openadsdk.core.ugeno.component.interact.r(nVar, true, new com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j() { // from class: com.bytedance.sdk.openadsdk.core.f.r.2
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public int cw() {
                return 0;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public long getActualPlayDuration() {
                return j();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public long j() {
                NativeVideoTsView nativeVideoTsView;
                com.bykv.vk.openvk.component.video.api.r.cw nativeVideoController;
                if (r.this.x == null || (nativeVideoTsView = (NativeVideoTsView) r.this.x.get()) == null || (nativeVideoController = nativeVideoTsView.getNativeVideoController()) == null) {
                    return 0L;
                }
                return ((int) nativeVideoController.qv()) / 1000;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(float f) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(int i2, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void j(ViewGroup viewGroup) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void m() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void r() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void setPauseFromExpressView(boolean z2) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void up() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public int xt() {
                NativeVideoTsView nativeVideoTsView;
                if (r.this.x == null || (nativeVideoTsView = (NativeVideoTsView) r.this.x.get()) == null) {
                    return 0;
                }
                com.bykv.vk.openvk.component.video.api.r.cw nativeVideoController = nativeVideoTsView.getNativeVideoController();
                if (nativeVideoController == null) {
                    return 4;
                }
                if (nativeVideoController.kt()) {
                    return 5;
                }
                if (nativeVideoController.f()) {
                    return 1;
                }
                return ((nativeVideoController instanceof com.bytedance.sdk.openadsdk.core.video.nativevideo.r) && ((com.bytedance.sdk.openadsdk.core.video.nativevideo.r) nativeVideoController).hh()) ? 2 : 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void xt(int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void j(View view) {
                if (r.this.mi != null) {
                    r.this.mi.j(view, r.this);
                }
                n nVar2 = nVar;
                oq.j(nVar2, true, a.cw(nVar2), 2, (JSONObject) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void xt(View view, int i2, com.bytedance.sdk.component.adexpress.cw cwVar) {
                qv qvVar;
                if ((i2 == 1 || i2 == 2) && (cwVar instanceof x)) {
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
                if (i2 == 2) {
                    r.this.j.j(view, qvVar);
                }
                if (i2 == 1) {
                    r.this.j.xt(view, qvVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.j
            public void j(View view, int i2, com.bytedance.sdk.component.adexpress.cw cwVar) {
                qv qvVar;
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
                r.this.j.j(view, qvVar);
                boolean zJ = oq.j(r.this.x == null ? null : (NativeVideoTsView) r.this.x.get(), cwVar);
                n nVar2 = nVar;
                oq.j(nVar2, zJ, a.cw(nVar2), 1, (JSONObject) null);
            }
        });
    }

    private boolean gq() {
        n nVar = this.xt;
        if (nVar == null || nVar.jl() == 5) {
            return false;
        }
        if (this.ae == 0) {
            this.ae = uf.g(this.xt);
        }
        return v.xt().tl(this.ae) == 1;
    }

    private void h() {
        View viewXt;
        if (n.xt(this.xt) || (viewXt = xt(this.oq)) == null) {
            return;
        }
        this.s = new UGenVideoOrImgPanelView(this.cw, this.xt, null, viewXt, this.oq, uf.xt(this.m), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String j(int i) {
        return i != 1 ? i != 2 ? i != 5 ? i != 6 ? i != 9 ? "embeded_ad" : "draw_ad" : "stream" : "embeded_ad" : "interaction" : "banner_ad";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void la() {
        NativeVideoTsView nativeVideoTsView;
        f fVar = this.j;
        if (fVar != null) {
            fVar.j(this.ch.j());
        }
        if (!n.xt(this.xt)) {
            this.ch.j(this.oq, xt(this.oq));
            return;
        }
        if (this.x == null || this.x.get() == null) {
            nativeVideoTsView = null;
        } else {
            nativeVideoTsView = this.x.get();
            nativeVideoTsView.setEasyPlayableEventSender(this.ch.j());
        }
        this.ch.j(this.oq, nativeVideoTsView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        UGenVideoOrImgPanelView uGenVideoOrImgPanelView = this.s;
        if (uGenVideoOrImgPanelView != null) {
            uGenVideoOrImgPanelView.jy();
        }
        if (UGenVideoOrImgPanelView.j(this.xt) || !v.xt().fk().r) {
            if (n.xt(this.xt)) {
                j();
            } else {
                h();
            }
            f fVar = this.j;
            if (fVar != null) {
                fVar.j((NativeExpressView) this.s);
            }
            UGenVideoOrImgPanelView uGenVideoOrImgPanelView2 = this.s;
            if (uGenVideoOrImgPanelView2 != null) {
                uGenVideoOrImgPanelView2.setAdSlot(this.tl);
            }
        }
    }

    private void rn() {
        com.bytedance.sdk.openadsdk.ch.j.xt.j.cw cwVar;
        if (this.g == null) {
            com.bytedance.sdk.openadsdk.ch.j.xt.j.cw cwVar2 = this.w;
            if (cwVar2 != null) {
                cwVar2.j(this.oq, this.tl.tl(), this.tl.g(), false);
                return;
            }
            return;
        }
        if (this.av.get() && (cwVar = this.w) != null) {
            cwVar.j(this.qv, this.ws, this.az, this.i.get());
        } else {
            this.g.j(new com.bytedance.sdk.openadsdk.s.j.xt.j.xt(null) { // from class: com.bytedance.sdk.openadsdk.core.f.r.6
                @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
                public void j(View view, int i) {
                    if (r.this.mi != null) {
                        r.this.mi.j(view, r.this);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
                public void xt(View view, int i) {
                    if (r.this.mi != null) {
                        r.this.mi.j(r.this);
                    }
                    if (r.this.ch != null && r.this.ch.j() != null) {
                        r.this.ch.j().r();
                    }
                    if (!r.this.xt.up() || r.this.xt.m125if() == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.ae.j.j().j(r.this.cw, r.this.xt.m125if().xt());
                }

                @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
                public void j(View view, String str, int i) {
                    r.this.av.set(true);
                    r rVar = r.this;
                    rVar.qv = rVar.oq;
                    r rVar2 = r.this;
                    rVar2.ws = rVar2.tl.tl();
                    r rVar3 = r.this;
                    rVar3.az = rVar3.tl.g();
                    if (r.this.w != null) {
                        r.this.w.j(r.this.oq, r.this.tl.tl(), r.this.tl.g(), false);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
                public void j(View view, float f, float f2) {
                    r.this.av.set(true);
                    r.this.i.set(true);
                    r.this.qv = view;
                    r.this.ws = f;
                    r.this.az = f2;
                    if (r.this.w != null) {
                        r.this.w.j(view, f, f2, true);
                    }
                }
            });
            this.g.r();
        }
    }

    private void wq() {
        if (this.oq == null || this.g == null || this.qv == null) {
            return;
        }
        this.oq.removeAllViews();
        if (this.qv.getParent() != null) {
            ((ViewGroup) this.qv.getParent()).removeAllViews();
        }
        this.oq.addView(this.qv);
    }

    public boolean a() {
        return this.jy;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public int av() {
        n nVar = this.xt;
        if (nVar == null) {
            return -1;
        }
        return nVar.jl();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.up ch() {
        return new MediationNativeManagerDefault();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public Map<String, Object> f() {
        n nVar = this.xt;
        if (nVar != null) {
            return nVar.lg();
        }
        return null;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.l) {
            return;
        }
        x();
    }

    public Context getContext() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public int i() {
        n nVar = this.xt;
        if (nVar == null) {
            return -1;
        }
        List<h> listFp = nVar.fp();
        return (listFp == null || listFp.isEmpty() || listFp.get(0) == null || !listFp.get(0).up() || !com.bytedance.sdk.openadsdk.up.j.tl(this.xt)) ? this.xt.ve() : listFp.get(0).xt() >= listFp.get(0).cw() ? 5 : 15;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar, com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.r rVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public up kt() {
        if (this.g != null && this.av.get()) {
            return null;
        }
        n nVar = this.xt;
        boolean z = nVar != null && nVar.jl() == 4;
        if (this.up == null && this.j != null && z) {
            this.up = new up() { // from class: com.bytedance.sdk.openadsdk.core.f.r.4
                @Override // com.bytedance.sdk.openadsdk.i.cw.xt.up
                public void j() {
                    int iVl;
                    if (r.this.p != null) {
                        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVarJ = r.this.j.j();
                        if ((cwVarJ instanceof com.bytedance.sdk.openadsdk.core.qv.cw.up) && (1 == (iVl = ((com.bytedance.sdk.openadsdk.core.qv.cw.up) cwVarJ).vl()) || 4 == iVl || 6 == iVl || 7 == iVl)) {
                            HashMap map = new HashMap();
                            map.put("downloadstatuscontroller_type", 1);
                            r rVar = r.this;
                            String strJ = rVar.j(rVar.m);
                            oq.j jVar = new oq.j();
                            float fM = ed.m(r.this.cw);
                            com.bytedance.sdk.openadsdk.core.jy.cw.j(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK, r.this.xt, jVar.j(fM).j(ed.tl(r.this.cw)).xt(ed.ae(r.this.cw)).j(), strJ, true, map, 1, false);
                        }
                        if (cwVarJ != null) {
                            cwVarJ.r(true);
                            cwVarJ.j(uf.mi(r.this.xt), false);
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.i.cw.xt.up
                public void xt() {
                    com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVarJ;
                    if (r.this.p == null || (cwVarJ = r.this.j.j()) == null) {
                        return;
                    }
                    cwVarJ.r();
                }
            };
        }
        return this.up;
    }

    public boolean l() {
        return this.vl;
    }

    public n s() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public View tj() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void v() {
        rn();
        com.bytedance.sdk.openadsdk.core.ae.r.j().j(this.xt).j(this.m).xt(this.ae);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public com.bytedance.sdk.openadsdk.i.cw.xt.r w() {
        n nVar = this.xt;
        if (nVar == null || nVar.gs() == null) {
            return null;
        }
        this.xt.gs().xt(j(this.m));
        return new com.bytedance.sdk.openadsdk.core.dislike.cw.j(this.xt.gs());
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void x() {
        this.l = true;
        ws wsVar = this.g;
        if (wsVar != null) {
            wsVar.up();
        }
        n nVar = this.xt;
        if (nVar != null) {
            com.bytedance.sdk.openadsdk.core.x.j(nVar.uv());
        }
        f fVar = this.j;
        if (fVar != null) {
            fVar.xt();
        }
        this.ch.xt();
        UGenVideoOrImgPanelView uGenVideoOrImgPanelView = this.s;
        if (uGenVideoOrImgPanelView != null) {
            uGenVideoOrImgPanelView.jy();
        }
    }

    private NativeVideoTsView cw(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ("ado_tag".equals(childAt.getTag()) && (childAt instanceof NativeVideoTsView)) {
                return (NativeVideoTsView) childAt;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public String ae() {
        n nVar = this.xt;
        if (nVar == null) {
            return "";
        }
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.tj.ed.cw(this.xt))) {
            return com.bytedance.sdk.openadsdk.core.tj.ed.cw(this.xt);
        }
        if (v.xt().qe()) {
            if (!TextUtils.isEmpty(this.xt.hw())) {
                return this.xt.hw();
            }
            if (this.xt.by() != null && !TextUtils.isEmpty(this.xt.by().cw())) {
                return this.xt.by().cw();
            }
            if (!TextUtils.isEmpty(jy())) {
                return jy();
            }
        } else {
            if (this.xt.by() != null && !TextUtils.isEmpty(this.xt.by().cw())) {
                return this.xt.by().cw();
            }
            if (!TextUtils.isEmpty(jy())) {
                return jy();
            }
            if (!TextUtils.isEmpty(this.xt.hw())) {
                return this.xt.hw();
            }
        }
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public List<vl> az() {
        ArrayList arrayList = new ArrayList();
        if (this.xt.fp() != null && !this.xt.fp().isEmpty()) {
            Iterator<h> it = this.xt.fp().iterator();
            while (it.hasNext()) {
                vl vlVarJ = h.j(it.next());
                if (vlVarJ != null) {
                    arrayList.add(vlVarJ);
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public String g() {
        return this.xt.sf();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public String jy() {
        return this.xt.rs();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public Bitmap m() {
        n nVar = this.xt;
        if (nVar == null) {
            return BitmapFactory.decodeResource(this.cw.getResources(), kt.up(v.getContext(), "tt_ad_logo_new"));
        }
        String strEk = nVar.ek();
        if (TextUtils.isEmpty(strEk)) {
            return BitmapFactory.decodeResource(this.cw.getResources(), kt.up(v.getContext(), "tt_ad_logo_new"));
        }
        if (this.kt == null) {
            this.kt = new TextView(v.getContext());
            this.kt.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
        ed.j(this.kt, strEk, v.getContext());
        return ed.ae(this.kt);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public int oq() {
        if (this.xt.by() != null) {
            return this.xt.by().up();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public int qv() {
        if (this.xt.by() != null) {
            return this.xt.by().m();
        }
        return 0;
    }

    public f r() {
        return this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public String tl() {
        n nVar = this.xt;
        if (nVar == null) {
            return "";
        }
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.tj.ed.m(this.xt))) {
            return com.bytedance.sdk.openadsdk.core.tj.ed.m(this.xt);
        }
        if (v.xt().qe()) {
            if (!TextUtils.isEmpty(this.xt.zk())) {
                return this.xt.zk();
            }
            if (!TextUtils.isEmpty(this.xt.hw())) {
                return this.xt.hw();
            }
        } else {
            if (!TextUtils.isEmpty(this.xt.hw())) {
                return this.xt.hw();
            }
            if (!TextUtils.isEmpty(this.xt.zk())) {
                return this.xt.zk();
            }
        }
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public vl up() {
        n nVar = this.xt;
        if (nVar == null) {
            return h.j(0, 0, "", 0.0d);
        }
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            return TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.tj.ed.tl(this.xt)) ? h.j(0, 0, "", 0.0d) : h.j(com.bytedance.sdk.openadsdk.core.tj.ed.jy(this.xt), com.bytedance.sdk.openadsdk.core.tj.ed.vl(this.xt), com.bytedance.sdk.openadsdk.core.tj.ed.tl(this.xt), 0.0d);
        }
        if (ln.ws(this.xt) != null) {
            return h.j(ln.cw(this.xt), ln.r(this.xt), ln.xt(this.xt), 0.0d);
        }
        return h.j(0, 0, "", 0.0d);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public int vl() {
        if (this.xt.by() != null) {
            return this.xt.by().ae();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public vl ws() {
        return com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.xt) ? TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.tj.ed.g(this.xt)) ? h.j(0, 0, "", 0.0d) : h.j(com.bytedance.sdk.openadsdk.core.tj.ed.qv(this.xt), com.bytedance.sdk.openadsdk.core.tj.ed.oq(this.xt), com.bytedance.sdk.openadsdk.core.tj.ed.g(this.xt), 0.0d) : this.xt.ig() == null ? h.j(0, 0, "", 0.0d) : h.j(this.xt.ig());
    }

    private View xt(ViewGroup viewGroup) {
        ImageView imageView = null;
        if (viewGroup != null) {
            ArrayList arrayList = new ArrayList();
            UpieImageView[] upieImageViewArr = {null};
            j(viewGroup, arrayList, upieImageViewArr);
            UpieImageView upieImageView = upieImageViewArr[0];
            if (upieImageView != null) {
                return upieImageView;
            }
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ImageView imageView2 = arrayList.get(i);
                    if (imageView == null || (imageView2.getWidth() > imageView.getWidth() && imageView2.getHeight() > imageView.getHeight())) {
                        imageView = imageView2;
                    }
                }
            }
        }
        return imageView;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(ViewGroup viewGroup, View view, com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar) {
        av.j(viewGroup != null || this.i.get(), "container不能为null");
        av.j(view != null || this.i.get(), "clickView不能为null");
        this.oq = viewGroup;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(view);
        j(viewGroup, arrayList, null, jVar);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    /* JADX INFO: renamed from: cw, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.openadsdk.core.tj.jy mi() {
        n nVar = this.xt;
        if (nVar == null || nVar.jl() != 4) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.core.tj.jy(this.xt);
    }

    private void cw(Activity activity) {
        Context context = this.cw;
        Context context2 = activity;
        if (context instanceof Activity) {
            context2 = activity;
            if (!((Activity) context).isFinishing()) {
                context2 = this.cw;
            }
        }
        com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar = new com.bytedance.sdk.openadsdk.core.dislike.ui.j(context2, this.xt.gs(), j(this.m), false);
        this.r = jVar;
        com.bytedance.sdk.openadsdk.core.dislike.cw.j(context2, this.xt, jVar);
    }

    public void xt() {
        if (this.x == null || this.x.get() == null) {
            return;
        }
        this.x.get().setEasyPlayableEventSender(this.ch.j());
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(ViewGroup viewGroup, List<View> list, List<View> list2, com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar) {
        boolean z = false;
        av.j(viewGroup != null || this.i.get(), "container不能为null");
        av.j(list != null || this.i.get(), "clickView不能为null");
        if (list != null && list.size() > 0) {
            z = true;
        }
        av.j(z, "clickViews数量必须大于等于1");
        this.oq = viewGroup;
        j(viewGroup, list, list2, null, jVar);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void xt(Activity activity) {
        if (activity != null) {
            this.j.j(activity);
        }
    }

    private void cw(boolean z) {
        com.bytedance.sdk.openadsdk.core.kt.ws.j().j(this.m, this.xt, z);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void xt(final Dialog dialog, final Integer[] numArr) {
        ws wsVar = this.g;
        if (wsVar != null) {
            wsVar.j(dialog, numArr);
        }
        try {
            dialog.getWindow().getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.f.r.5
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVarGs = r.this.xt != null ? r.this.xt.gs() : null;
                    if (xtVarGs != null) {
                        com.bytedance.sdk.openadsdk.core.dislike.j.xt.j(xtVarGs, dialog, numArr);
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }
            });
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(ViewGroup viewGroup, List<View> list, List<View> list2, View view, com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar) {
        boolean z = false;
        av.j(viewGroup != null || this.i.get(), "container不能为null");
        av.j(list != null || this.i.get(), "clickView不能为null");
        if (list != null && list.size() > 0) {
            z = true;
        }
        av.j(z, "clickViews数量必须大于等于1");
        this.oq = viewGroup;
        j(viewGroup, null, list, list2, view, jVar);
    }

    public void xt(boolean z) {
        this.vl = z;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void xt(Double d) {
        f fVar = this.j;
        if (fVar != null) {
            fVar.j(d);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar) {
        boolean z = false;
        av.j(viewGroup != null || this.i.get(), "container不能为null");
        av.j(list2 != null || this.i.get(), "clickView不能为null");
        if (list2 != null && list2.size() > 0) {
            z = true;
        }
        av.j(z, "clickViews数量必须大于等于1");
        this.oq = viewGroup;
        j(viewGroup, list, list2, list3, (List<View>) null, view, jVar);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view, com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar) {
        int i;
        List<View> listJ = list3;
        boolean z = false;
        av.j(viewGroup != null || this.i.get(), "container不能为null");
        av.j(list2 != null || this.i.get(), "clickView不能为null");
        av.j(list2 != null && list2.size() > 0, "clickViews数量必须大于等于1");
        this.oq = viewGroup;
        this.mi = jVar;
        if (listJ != null && list3.size() > 0) {
            z = true;
        }
        cw(z);
        if (gq()) {
            listJ = j(list2, list3);
        }
        List<View> list5 = listJ;
        if (this.i.get() && ((i = this.m) == 5 || i == 1 || i == 9)) {
            wq();
        }
        if (!this.i.get()) {
            f fVar = this.j;
            if (fVar != null) {
                fVar.j(this.f8144a);
                this.j.j(viewGroup, list, list2, list5, list4, view, jVar, this.p);
            }
            j(viewGroup);
        }
        ae aeVar = this.r;
        if (aeVar instanceof com.bytedance.sdk.openadsdk.core.dislike.ui.j) {
            ((com.bytedance.sdk.openadsdk.core.dislike.ui.j) aeVar).j(this.oq);
        }
    }

    private void j(ViewGroup viewGroup, List<ImageView> list, UpieImageView[] upieImageViewArr) {
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ImageView) {
                    list.add((ImageView) childAt);
                } else if (childAt instanceof UpieImageView) {
                    upieImageViewArr[0] = (UpieImageView) childAt;
                    return;
                } else if (childAt instanceof ViewGroup) {
                    j((ViewGroup) childAt, list, upieImageViewArr);
                }
            }
        }
    }

    private List<View> j(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                linkedList.add(list.get(i));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                linkedList.add(list2.get(i2));
            }
        }
        return linkedList;
    }

    public void j(WeakReference<NativeVideoTsView> weakReference) {
        this.x = weakReference;
        f fVar = this.j;
        if (fVar != null) {
            fVar.j(weakReference);
        }
    }

    public void j() {
        NativeVideoTsView nativeVideoTsView;
        if (this.x == null || (nativeVideoTsView = this.x.get()) == null || nativeVideoTsView.av()) {
            return;
        }
        this.s = new UGenVideoOrImgPanelView(this.cw, this.xt, nativeVideoTsView, null, this.oq, uf.xt(this.m), true);
    }

    void j(ViewGroup viewGroup) {
        if (viewGroup != null && this.v && com.bytedance.sdk.openadsdk.l.oq.j(this.xt)) {
            NativeVideoTsView nativeVideoTsViewCw = cw(viewGroup);
            if (nativeVideoTsViewCw != null) {
                if (5 == this.m) {
                    nativeVideoTsViewCw.setIsAutoPlay(this.vl ? this.tl.up() : this.jy);
                    return;
                } else {
                    nativeVideoTsViewCw.setIsAutoPlay(this.jy);
                    return;
                }
            }
            NativeVideoTsView nativeVideoTsView = new NativeVideoTsView(this.cw, this.xt, false, false, uf.xt(this.m), false, false);
            if (5 == this.m) {
                nativeVideoTsView.setIsAutoPlay(this.vl ? this.tl.up() : this.jy);
            } else {
                nativeVideoTsView.setIsAutoPlay(this.jy);
            }
            nativeVideoTsView.setTag("ado_tag");
            nativeVideoTsView.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
            viewGroup.addView(nativeVideoTsView);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
        av.j(cwVar, "downloadListener不能为null");
        this.j.j(j.C0348j.j(cwVar, this.xt));
        ws wsVar = this.g;
        if (wsVar != null) {
            wsVar.j(cwVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public ae j(Activity activity) {
        if (this.g != null && this.i.get()) {
            return this.g.j(activity);
        }
        if (this.r == null) {
            cw(activity);
        }
        return this.r;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public ae j(final Dialog dialog, Integer[] numArr) {
        if (dialog != null) {
            com.bytedance.sdk.openadsdk.core.dislike.j.xt.j(this.xt.gs(), dialog, numArr);
            return new ae() { // from class: com.bytedance.sdk.openadsdk.core.f.r.3
                @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
                public boolean cw() {
                    return false;
                }

                @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
                public void j() {
                    if ((dialog.getContext() instanceof Activity) && !((Activity) dialog.getContext()).isFinishing()) {
                        dialog.show();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
                public void j(com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
                }

                @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
                public void j(String str) {
                }

                @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
                public void xt() {
                }
            };
        }
        throw new IllegalArgumentException("dialog is null, please check");
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(com.bytedance.sdk.openadsdk.ch.j.xt.j.cw cwVar) {
        this.w = cwVar;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(com.bytedance.sdk.openadsdk.ch.j.xt.j.xt xtVar) {
        this.ch.j(xtVar);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
        ws wsVar;
        if (jVar == null || activity == null || (wsVar = this.g) == null) {
            return;
        }
        wsVar.j(activity, jVar);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(String str) {
        com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.xt, str);
    }

    private ws j(n nVar) {
        n nVar2 = this.xt;
        if (nVar2 == null || hh.j(nVar2) != 2) {
            return null;
        }
        boolean z = ln.ws(nVar) != null;
        int i = this.m;
        if (i == 1) {
            if (z) {
                return new com.bytedance.sdk.openadsdk.core.bannerexpress.cw(this.cw, nVar, this.tl);
            }
            return new com.bytedance.sdk.openadsdk.core.bannerexpress.xt(this.cw, nVar, this.tl);
        }
        if (i != 5) {
            if (i != 9) {
                return null;
            }
            return new com.bytedance.sdk.openadsdk.core.nativeexpress.x(this.cw, nVar, this.tl);
        }
        if (z) {
            return new ch(this.cw, nVar, this.tl);
        }
        return new com.bytedance.sdk.openadsdk.core.nativeexpress.v(this.cw, nVar, this.tl);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d) {
        if (this.tj) {
            return;
        }
        l.j(this.xt, d);
        this.tj = true;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d, String str, String str2) {
        if (this.f) {
            return;
        }
        l.j(this.xt, d, str, str2);
        this.f = true;
    }

    public void j(boolean z) {
        this.jy = z;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
        n nVar = this.xt;
        if (nVar != null) {
            com.bytedance.sdk.openadsdk.core.x.j(nVar.uv(), xtVar, com.bytedance.sdk.openadsdk.i.cw.j.xt.class);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar) {
        this.p = jVar;
    }
}
