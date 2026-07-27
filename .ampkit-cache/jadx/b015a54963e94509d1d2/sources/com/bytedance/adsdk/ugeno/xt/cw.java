package com.bytedance.adsdk.ugeno.xt;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.adsdk.ugeno.cw.ae;
import com.bytedance.adsdk.ugeno.cw.av;
import com.bytedance.adsdk.ugeno.cw.f;
import com.bytedance.adsdk.ugeno.cw.g;
import com.bytedance.adsdk.ugeno.cw.i;
import com.bytedance.adsdk.ugeno.cw.jy;
import com.bytedance.adsdk.ugeno.cw.kt;
import com.bytedance.adsdk.ugeno.cw.oq;
import com.bytedance.adsdk.ugeno.cw.w;
import com.bytedance.adsdk.ugeno.cw.ws;
import com.bytedance.adsdk.ugeno.cw.xt.m;
import com.bytedance.adsdk.ugeno.cw.xt.r;
import com.bytedance.adsdk.ugeno.cw.xt.up;
import com.bytedance.adsdk.ugeno.j;
import com.bytedance.adsdk.ugeno.m.j;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.adsdk.ugeno.up.g;
import com.bytedance.adsdk.ugeno.xt.j;
import com.bytedance.sdk.component.utils.vl;
import com.facebook.stetho.dumpapp.Framer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.agoo.a.a.b;
import com.umeng.analytics.pro.ei;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cw<T extends View> implements View.OnTouchListener, com.bytedance.adsdk.ugeno.cw, w.j, w.xt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected float f8066a;
    protected j<ViewGroup> ae;
    protected com.bytedance.adsdk.ugeno.j.j aq;
    protected float av;
    protected float az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected float f8067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f8068c;
    protected boolean ch;
    protected JSONObject cw;
    private boolean d;
    private boolean dj;
    protected boolean e;
    protected int ed;
    private boolean el;

    @Deprecated
    private m et;
    protected boolean f;
    protected int ff;
    private boolean fp;
    private GradientDrawable fx;
    protected ws g;
    protected boolean gq;
    private com.bytedance.adsdk.ugeno.cw.j gr;
    protected ImageView.ScaleType gx;
    protected float h;
    protected float hh;
    protected float hl;
    private boolean hu;
    private com.bytedance.adsdk.ugeno.up.j.j hw;
    protected float i;
    private boolean ig;
    protected ae ik;
    protected float im;
    private boolean j;
    private boolean ja;
    private boolean jl;
    protected float jy;
    protected String k;
    protected Map<Integer, av> ka;
    protected ViewGroup.LayoutParams kc;
    protected oq ki;
    private boolean kk;
    protected float kt;
    protected float l;
    protected boolean la;
    private boolean ll;
    protected float ln;
    private boolean lx;
    protected j<ViewGroup> m;
    protected float mi;
    protected float n;
    private String na;
    protected boolean nd;
    protected float nt;

    @Deprecated
    private com.bytedance.adsdk.ugeno.cw.xt.cw nu;
    private boolean o;
    protected float ol;

    @Deprecated
    private up om;
    protected boolean oq;

    @Deprecated
    private com.bytedance.adsdk.ugeno.cw.xt.xt ov;
    private boolean oy;
    protected float p;
    private boolean px;
    protected float pz;
    protected boolean q;
    protected float qa;
    protected boolean qb;
    private boolean qe;
    private jy qg;
    protected g qo;
    protected String qv;
    protected JSONObject r;
    protected boolean rh;
    protected float ri;
    protected boolean rn;
    protected com.bytedance.adsdk.ugeno.j.m rr;
    private String rs;
    protected float ry;
    protected float s;
    private float sf;
    protected float sm;
    protected float st;
    protected w t;
    protected float tj;
    private boolean tk;
    protected g.j tl;
    protected boolean u;
    protected float uc;
    protected boolean uf;
    protected T up;
    protected kt uq;
    protected boolean v;
    protected String vl;
    protected float w;
    protected float wf;
    private boolean wi;
    protected j.C0200j wo;
    protected boolean wq;
    protected float ws;
    protected boolean x;
    protected float xp;
    protected int xq;
    protected Context xt;
    private boolean xw;
    protected float y;
    protected boolean ya;
    private f yb;
    private boolean yl;
    private JSONObject ym;
    protected float z;
    private long zk;

    @Deprecated
    private r.j zs;
    protected boolean zz;

    public cw(Context context) {
        this(context, null);
    }

    private void ae() {
        if (this.j) {
            this.up.setTranslationX(this.pz);
        }
        if (this.ll) {
            this.up.setTranslationY(this.qa);
        }
        if (this.oy) {
            this.up.setScaleX(this.ln);
        }
        if (this.yl) {
            this.up.setScaleY(this.xp);
        }
        if (this.qe) {
            this.up.setRotation(this.im);
        }
        if (this.px) {
            this.up.setRotationX(this.y);
        }
        if (this.xw) {
            this.up.setRotationY(-this.nt);
        }
        if (this.d) {
            this.up.setAlpha(this.ri);
        }
        float f = this.uc;
        if (f != 0.0f) {
            this.up.setRotation(f);
        }
        if (this.qe || this.px || this.xw) {
            this.up.setCameraDistance(10000.0f);
        }
    }

    private void qb() {
        av avVar;
        if (this.t == null || !j(18) || (avVar = this.ka.get(18)) == null) {
            return;
        }
        JSONObject jSONObjectCw = avVar.cw();
        if (jSONObjectCw != null) {
            try {
                jSONObjectCw.put("rotateZ", com.bytedance.adsdk.ugeno.r.xt.j(jSONObjectCw.optString("rotateZ"), this.r));
            } catch (JSONException unused) {
            }
        }
        this.t.j(avVar, this, this);
    }

    private void sm() {
        if (TextUtils.equals("dashed", this.k)) {
            GradientDrawable gradientDrawable = this.fx;
            float f = this.sm;
            gradientDrawable.setStroke((int) f, this.xq, 3.0f * f, f);
        } else {
            if (!TextUtils.equals("dotted", this.k)) {
                this.fx.setStroke((int) this.sm, this.xq);
                return;
            }
            GradientDrawable gradientDrawable2 = this.fx;
            float f2 = this.sm;
            gradientDrawable2.setStroke((int) f2, this.xq, f2 / 2.0f, f2);
        }
    }

    @Deprecated
    private void tl() {
        r rVarR;
        this.up.setVisibility(this.ff);
        float f = this.uc;
        if (f != 0.0f) {
            this.up.setRotation(f);
        }
        g.j jVar = this.tl;
        if (jVar != null && TextUtils.isEmpty(jVar.xt())) {
            this.up.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.xt.cw.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    cw cwVar = cw.this;
                    if (cwVar.ki == null || !cwVar.fp) {
                        return;
                    }
                    cw cwVar2 = cw.this;
                    cwVar2.ki.j(cwVar2);
                }
            });
        } else if (j(1) && !this.jl) {
            this.up.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.xt.cw.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    cw cwVar = cw.this;
                    if (cwVar.t == null || !cwVar.fp) {
                        return;
                    }
                    cw cwVar2 = cw.this;
                    w wVar = cwVar2.t;
                    av avVar = cwVar2.ka.get(1);
                    cw cwVar3 = cw.this;
                    wVar.j(avVar, cwVar3, cwVar3);
                }
            });
        }
        if (this.t != null && j(4)) {
            if (j(1)) {
                this.ig = true;
                this.om = new up(this.xt, this.ka.get(4), this.ka.get(1), this.ig, q());
            } else {
                this.om = new up(this.xt, this.ka.get(4), this.ig, q());
            }
        }
        if (this.t != null && j(1) && this.jl) {
            this.nu = new com.bytedance.adsdk.ugeno.cw.xt.cw(this.xt, this.ka.get(1));
        }
        qb();
        if (this.t != null && j(3) && (rVarR = com.bytedance.adsdk.ugeno.r.j().r()) != null) {
            r.j jVar2 = this.zs;
            if (jVar2 != null) {
                jVar2.xt();
            }
            r.j jVarJ = rVarR.j(this.xt, this);
            this.zs = jVarJ;
            jVarJ.j(this.sf);
            this.zs.j();
            this.zs.j(new r.xt() { // from class: com.bytedance.adsdk.ugeno.xt.cw.3
                @Override // com.bytedance.adsdk.ugeno.cw.xt.r.xt
                public void j(int i) {
                    cw cwVar;
                    w wVar;
                    cw.this.zs.xt();
                    if (cw.this.up.isShown() && (wVar = (cwVar = cw.this).t) != null && i == 1) {
                        av avVar = cwVar.ka.get(3);
                        cw cwVar2 = cw.this;
                        wVar.j(avVar, cwVar2, cwVar2);
                    }
                }
            });
        }
        if (this.t != null && j(9)) {
            m mVar = new m(this.xt, this.ka.get(9), this);
            this.et = mVar;
            mVar.j(this.t);
        }
        if (j(10)) {
            com.bytedance.adsdk.ugeno.cw.xt.xt xtVar = new com.bytedance.adsdk.ugeno.cw.xt.xt(this.xt, this.ka.get(10), this);
            this.ov = xtVar;
            xtVar.j(this.t);
        }
    }

    private void xq() {
        float f = this.e ? this.hh : this.ol;
        float f2 = this.q ? this.hl : this.ol;
        float f3 = this.qb ? this.z : this.ol;
        float f4 = this.ya ? this.f8067b : this.ol;
        this.fx.setCornerRadii(new float[]{f, f, f2, f2, f4, f4, f3, f3});
    }

    private void ya() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.qv);
        this.up.setContentDescription(sb);
    }

    public ViewGroup.LayoutParams a() {
        return this.kc;
    }

    public float av() {
        return this.xp;
    }

    public float az() {
        return this.ln;
    }

    public float b() {
        T t = this.up;
        if (t instanceof com.bytedance.adsdk.ugeno.j.ae) {
            return ((com.bytedance.adsdk.ugeno.j.ae) t).getRubIn();
        }
        return 0.0f;
    }

    public int c() {
        return this.ed;
    }

    protected void ch() {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmapJ;
        if (TextUtils.isEmpty(this.f8068c)) {
            if (this.u) {
                j(this.wo);
                return;
            } else {
                this.fx.setColor(this.ed);
                cw(this.ed);
                return;
            }
        }
        if (!this.f8068c.startsWith("local://")) {
            s();
            return;
        }
        String strReplace = this.f8068c.replace("local://", "");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = this.nd ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565;
            options.inPurgeable = true;
            options.inInputShareable = true;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.xt.getResources().openRawResource(com.bytedance.adsdk.ugeno.m.r.xt(this.xt, strReplace)), null, options);
            if (this.nd && (bitmapJ = tl.j(this.xt, bitmapDecodeStream, (int) this.n)) != null) {
                bitmapDrawable = new BitmapDrawable(this.xt.getResources(), bitmapJ);
                j(bitmapDrawable);
            } else {
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable(this.xt.getResources(), bitmapDecodeStream);
                bitmapDrawable = bitmapDrawable2;
                j(bitmapDrawable);
            }
        } catch (Throwable unused) {
        }
    }

    public boolean e() {
        return this.tk;
    }

    public boolean ed() {
        return this.zz;
    }

    public w f() {
        return this.t;
    }

    public T g() {
        return this.up;
    }

    public String gq() {
        return this.vl;
    }

    public com.bytedance.adsdk.ugeno.up.j.j gx() {
        return this.hw;
    }

    public j h() {
        return this.m;
    }

    public float hh() {
        T t = this.up;
        if (t instanceof com.bytedance.adsdk.ugeno.j.ae) {
            return ((com.bytedance.adsdk.ugeno.j.ae) t).getRipple();
        }
        return 0.0f;
    }

    public float hl() {
        T t = this.up;
        if (t instanceof com.bytedance.adsdk.ugeno.j.ae) {
            return ((com.bytedance.adsdk.ugeno.j.ae) t).getStretch();
        }
        return 0.0f;
    }

    public float i() {
        return this.y;
    }

    public T j() {
        return null;
    }

    public void j(JSONObject jSONObject) {
        this.r = jSONObject;
        qv();
        JSONObject jSONObject2 = this.cw;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        j<ViewGroup> jVar = this.m;
        j.C0206j c0206jTl = jVar instanceof j ? jVar.tl() : null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strJ = com.bytedance.adsdk.ugeno.r.xt.j(this.cw.optString(next), jSONObject);
            j(next, strJ);
            if (c0206jTl != null) {
                c0206jTl.j(this.xt, next, strJ);
            }
        }
        if (c0206jTl != null) {
            j(c0206jTl.j());
        }
        if (this.ym == null || this.r == null) {
            return;
        }
        try {
            if (!p()) {
                this.r.put("i18n", this.ym);
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("i18n", this.ym);
            this.r.put("xNode", jSONObject3);
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    public float jy() {
        return this.pz;
    }

    public float kt() {
        return this.ri;
    }

    public g.j l() {
        return this.tl;
    }

    public String la() {
        return this.qv;
    }

    public void m() {
        jy jyVar = this.qg;
        if (jyVar != null) {
            jyVar.xt();
        }
        com.bytedance.adsdk.ugeno.j.j jVar = this.aq;
        if (jVar != null) {
            jVar.cw();
        }
        com.bytedance.adsdk.ugeno.j.m mVar = this.rr;
        if (mVar != null) {
            mVar.cw();
        }
        f fVar = this.yb;
        if (fVar != null) {
            fVar.up();
        }
        r.j jVar2 = this.zs;
        if (jVar2 != null) {
            jVar2.xt();
        }
    }

    public float mi() {
        return this.uc;
    }

    protected void n() {
    }

    protected void nd() {
    }

    public boolean ol() {
        return this.ry > 0.0f;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        up upVar;
        w wVar;
        com.bytedance.adsdk.ugeno.cw.xt.cw cwVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            n();
        } else if (action == 1 || action == 3) {
            nd();
        }
        kt ktVar = this.uq;
        if (ktVar != null) {
            ktVar.j(this, motionEvent);
        }
        if (j(17) && motionEvent.getAction() == 0) {
            this.t.j(this.ka.get(17), this, this);
        }
        if (j(1) && this.jl && (wVar = this.t) != null && (cwVar = this.nu) != null) {
            return cwVar.j(wVar, this, motionEvent);
        }
        w wVar2 = this.t;
        if (wVar2 != null && (upVar = this.om) != null) {
            return upVar.j(wVar2, this, motionEvent, q());
        }
        com.bytedance.adsdk.ugeno.up.g gVar = this.qo;
        if (gVar != null) {
            return gVar.j(motionEvent);
        }
        return false;
    }

    public JSONObject oq() {
        return this.r;
    }

    public boolean p() {
        return this.oq;
    }

    public boolean q() {
        return this.ja;
    }

    public void qv() {
        this.ja = this.r.optBoolean("gesture_through_enable", false);
    }

    public void rh() {
        up upVar = this.om;
        if (upVar != null) {
            upVar.xt();
        }
    }

    public int rn() {
        return (int) this.jy;
    }

    protected void s() {
        ae aeVar = this.ik;
        if (aeVar != null) {
            aeVar.j();
        }
        com.bytedance.adsdk.ugeno.r.j().xt().j(this.g, this.f8068c, new j.InterfaceC0198j() { // from class: com.bytedance.adsdk.ugeno.xt.cw.4
            @Override // com.bytedance.adsdk.ugeno.j.InterfaceC0198j
            public void j(final Bitmap bitmap) {
                if (bitmap == null) {
                    cw cwVar = cw.this;
                    ae aeVar2 = cwVar.ik;
                    if (aeVar2 != null) {
                        aeVar2.xt(cwVar, cwVar.f8068c);
                        return;
                    }
                    return;
                }
                cw cwVar2 = cw.this;
                ae aeVar3 = cwVar2.ik;
                if (aeVar3 != null) {
                    aeVar3.j(cwVar2, cwVar2.f8068c);
                }
                cw cwVar3 = cw.this;
                if (!cwVar3.nd) {
                    tl.j(new Runnable() { // from class: com.bytedance.adsdk.ugeno.xt.cw.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            cw.this.j(new BitmapDrawable(bitmap));
                        }
                    });
                    return;
                }
                final Bitmap bitmapJ = tl.j(cwVar3.xt, bitmap, (int) cwVar3.n);
                if (bitmapJ != null) {
                    tl.j(new Runnable() { // from class: com.bytedance.adsdk.ugeno.xt.cw.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            cw.this.j(new BitmapDrawable(bitmapJ));
                        }
                    });
                }
            }
        });
    }

    public float tj() {
        return this.ol;
    }

    public ws uf() {
        return this.g;
    }

    public void up() {
        com.bytedance.adsdk.ugeno.cw.j jVar = this.gr;
        if (jVar != null) {
            jy jyVar = new jy(this.up, jVar);
            this.qg = jyVar;
            jyVar.j();
        }
        com.bytedance.adsdk.ugeno.j.j jVar2 = this.aq;
        if (jVar2 != null) {
            jVar2.j();
        }
        com.bytedance.adsdk.ugeno.j.m mVar = this.rr;
        if (mVar != null) {
            mVar.xt();
        }
        f fVar = this.yb;
        if (fVar != null) {
            fVar.r();
        }
        com.bytedance.adsdk.ugeno.up.g gVar = this.qo;
        if (gVar != null) {
            gVar.up();
        }
        if (this.ov != null && j(10)) {
            this.ov.j();
        }
        if (this.et != null && j(9)) {
            this.et.j();
        }
        up upVar = this.om;
        if (upVar != null) {
            upVar.j();
        }
        this.zk = System.currentTimeMillis();
    }

    public long v() {
        return this.zk;
    }

    protected void vl() {
        this.up.setPadding((int) (this.gq ? this.f8066a : this.s), (int) (this.wq ? this.p : this.s), (int) (this.rn ? this.l : this.s), (int) (this.uf ? this.h : this.s));
    }

    public float w() {
        return this.nt;
    }

    public int wq() {
        return (int) this.ws;
    }

    public float ws() {
        return this.qa;
    }

    public JSONObject x() {
        return this.cw;
    }

    public void xt(JSONObject jSONObject) {
        this.r = jSONObject;
        qv();
    }

    public float z() {
        T t = this.up;
        if (t instanceof com.bytedance.adsdk.ugeno.j.ae) {
            return ((com.bytedance.adsdk.ugeno.j.ae) t).getShine();
        }
        return 0.0f;
    }

    public cw(Context context, j<ViewGroup> jVar) {
        this.jy = -2.0f;
        this.ws = -2.0f;
        this.k = "solid";
        this.ff = 0;
        this.zz = true;
        this.st = 0.0f;
        this.pz = 0.0f;
        this.qa = 0.0f;
        this.wf = 1.0f;
        this.ln = 1.0f;
        this.xp = 1.0f;
        this.im = 0.0f;
        this.y = 0.0f;
        this.nt = 0.0f;
        this.uc = 0.0f;
        this.ri = 1.0f;
        this.wi = true;
        this.fp = true;
        this.dj = false;
        this.kk = false;
        this.ja = false;
        this.sf = 12.0f;
        this.xt = context;
        this.m = jVar;
        this.ka = new HashMap();
        this.fx = new GradientDrawable();
        this.up = (T) j();
    }

    private ImageView.ScaleType qv(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                this.gx = ImageView.ScaleType.CENTER;
                break;
            case "fit":
                this.gx = ImageView.ScaleType.FIT_CENTER;
                break;
            case "crop":
                this.gx = ImageView.ScaleType.CENTER_CROP;
                break;
            default:
                this.gx = ImageView.ScaleType.FIT_XY;
                break;
        }
        return this.gx;
    }

    public void cw(JSONObject jSONObject) {
        this.cw = jSONObject;
    }

    public List<com.bytedance.adsdk.ugeno.up.cw.xt> g(String str) {
        com.bytedance.adsdk.ugeno.up.g gVar;
        if (TextUtils.isEmpty(str) || (gVar = this.qo) == null) {
            return null;
        }
        return gVar.j(str);
    }

    public com.bytedance.adsdk.ugeno.j.j oq(String str) {
        com.bytedance.adsdk.ugeno.j.j jVar = this.aq;
        if (jVar != null && TextUtils.equals(str, jVar.up())) {
            return this.aq;
        }
        com.bytedance.adsdk.ugeno.j.m mVar = this.rr;
        if (mVar != null) {
            return mVar.j(str);
        }
        return null;
    }

    public cw<T> r(String str) {
        return j(str);
    }

    protected void cw(int i) {
        this.fx.setShape(0);
        this.fx.setColor(i);
        xq();
        sm();
        this.up.setBackground(this.fx);
    }

    @Override // com.bytedance.adsdk.ugeno.cw
    public void r() {
        if (this.yb == null || this.hu) {
            return;
        }
        this.hu = true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void xt() {
        ch();
        vl();
        xt(this.ff);
        ae();
        tl();
        com.bytedance.adsdk.ugeno.up.g gVar = this.qo;
        if (gVar != null) {
            gVar.j();
            this.qo.xt();
            this.qo.cw();
        }
        this.up.setOnTouchListener(this);
        ya();
        ViewGroup viewGroup = (ViewGroup) this.up.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.wi);
        }
        com.bytedance.adsdk.ugeno.j.j jVar = this.aq;
        if (jVar != null) {
            jVar.r();
        }
        com.bytedance.adsdk.ugeno.j.m mVar = this.rr;
        if (mVar != null) {
            mVar.j();
        }
        com.bytedance.adsdk.ugeno.up.g gVar2 = this.qo;
        if (gVar2 != null) {
            gVar2.r();
        }
        if (this.t == null || !j(22)) {
            return;
        }
        this.t.j(this.ka.get(22), this, this);
    }

    private boolean vl(String str) {
        return TextUtils.isEmpty(str) || !TextUtils.equals(str, "hidden");
    }

    public void r(int i) {
        if (p()) {
            T t = this.up;
            if (t instanceof xt) {
                ((xt) t).j(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof xt) {
                ((xt) viewParent).j(this.up, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.up.getLayoutParams();
        layoutParams.width = i;
        this.up.setLayoutParams(layoutParams);
    }

    protected cw<T> cw(String str) {
        if (oq(str) != null) {
            return this;
        }
        return null;
    }

    public void cw(boolean z) {
        this.oq = z;
    }

    @Override // com.bytedance.adsdk.ugeno.cw
    public void cw() {
        if (this.yb == null || this.o) {
            return;
        }
        this.o = true;
    }

    public cw<T> m(String str) {
        return cw(str);
    }

    public cw<T> up(String str) {
        return xt(str);
    }

    public void j(f fVar) {
        this.yb = fVar;
    }

    public void up(int i) {
        if (p()) {
            T t = this.up;
            if (t instanceof xt) {
                ((xt) t).xt(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof xt) {
                ((xt) viewParent).xt(this.up, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.up.getLayoutParams();
        layoutParams.height = i;
        this.up.setLayoutParams(layoutParams);
    }

    public void ae(String str) {
        this.qv = str;
    }

    @Override // com.bytedance.adsdk.ugeno.cw
    public void j(boolean z) {
        f fVar = this.yb;
        if (fVar != null) {
            fVar.j(z);
        }
    }

    public boolean j(int i) {
        Map<Integer, av> map = this.ka;
        return map != null && map.containsKey(Integer.valueOf(i));
    }

    public void j(kt ktVar) {
        this.uq = ktVar;
    }

    public void j(w wVar) {
        this.t = wVar;
    }

    public void xt(boolean z) {
        this.jl = z;
    }

    protected void j(j.C0200j c0200j) {
        if (c0200j == null) {
            return;
        }
        this.fx.setShape(0);
        this.fx.setOrientation(c0200j.j);
        if (Build.VERSION.SDK_INT >= 29) {
            this.fx.setColors(c0200j.xt, c0200j.cw);
        } else {
            this.fx.setColors(c0200j.xt);
        }
        xq();
        sm();
        this.up.setBackground(this.fx);
    }

    public void xt(int i) {
        ViewParent viewParent = (ViewGroup) this.up.getParent();
        if (viewParent instanceof xt) {
            ((xt) viewParent).cw(this.up, i);
        } else {
            this.up.setVisibility(i);
        }
    }

    protected cw<T> xt(String str) {
        if (TextUtils.isEmpty(this.vl) || !TextUtils.equals(this.vl, str)) {
            return null;
        }
        return this;
    }

    public void tl(String str) {
        this.vl = str;
    }

    protected void xt(String str, String str2) {
        if (TextUtils.isEmpty(str2) || this.ka == null) {
            return;
        }
        try {
            int type = i.j(str).getType();
            av avVar = new av();
            avVar.j(type);
            avVar.j(this);
            JSONObject jSONObject = new JSONObject(str2);
            if (type == 3) {
                try {
                    this.sf = Float.parseFloat(com.bytedance.adsdk.ugeno.r.xt.j(jSONObject.optString("shakeAmplitude"), this.r));
                } catch (NumberFormatException unused) {
                    this.sf = 12.0f;
                }
            }
            w wVar = this.t;
            if (!(wVar instanceof com.bytedance.adsdk.ugeno.cw.j.xt)) {
                j(type, jSONObject, avVar);
            } else if (!((com.bytedance.adsdk.ugeno.cw.j.xt) wVar).j()) {
                j(type, jSONObject, avVar);
            } else {
                avVar.j(jSONObject);
                this.ka.put(Integer.valueOf(type), avVar);
            }
        } catch (JSONException unused2) {
        }
    }

    protected void j(Drawable drawable) {
        this.up.setBackground(drawable);
    }

    public void j(ViewGroup.LayoutParams layoutParams) {
        T t = this.up;
        if (t != null) {
            t.setLayoutParams(layoutParams);
        }
        this.kc = layoutParams;
    }

    public void j(boolean z, boolean z2) {
        if (this.up != null) {
            j(this.kc);
            if (z) {
                r((int) this.jy);
            }
            if (z2) {
                up((int) this.ws);
            }
        }
    }

    public void j(g.j jVar) {
        this.tl = jVar;
    }

    protected cw<T> j(String str) {
        if (TextUtils.isEmpty(this.qv) || !TextUtils.equals(this.qv, str)) {
            return null;
        }
        return this;
    }

    public void j(j jVar) {
        this.m = jVar;
    }

    public void j(ws wsVar) {
        this.g = wsVar;
    }

    public void j(oq oqVar) {
        this.ki = oqVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1964681502:
                if (str.equals("clickable")) {
                    b2 = 0;
                }
                break;
            case -1901681170:
                if (str.equals("onRenderSuccess")) {
                    b2 = 1;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    b2 = 2;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    b2 = 3;
                }
                break;
            case -1501175880:
                if (str.equals("paddingLeft")) {
                    b2 = 4;
                }
                break;
            case -1375815020:
                if (str.equals("minWidth")) {
                    b2 = 5;
                }
                break;
            case -1351184668:
                if (str.equals("onDelay")) {
                    b2 = 6;
                }
                break;
            case -1337252761:
                if (str.equals("onShake")) {
                    b2 = 7;
                }
                break;
            case -1337126126:
                if (str.equals("onSlide")) {
                    b2 = 8;
                }
                break;
            case -1336288090:
                if (str.equals("onTimer")) {
                    b2 = 9;
                }
                break;
            case -1335874424:
                if (str.equals("onTwist")) {
                    b2 = 10;
                }
                break;
            case -1332194002:
                if (str.equals("background")) {
                    b2 = 11;
                }
                break;
            case -1291329255:
                if (str.equals(com.umeng.analytics.pro.f.ax)) {
                    b2 = 12;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b2 = ei.k;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    b2 = ei.l;
                }
                break;
            case -1221029593:
                if (str.equals(MediaFormat.KEY_HEIGHT)) {
                    b2 = ei.m;
                }
                break;
            case -1081309778:
                if (str.equals("margin")) {
                    b2 = 16;
                }
                break;
            case -1044792121:
                if (str.equals("marginTop")) {
                    b2 = 17;
                }
                break;
            case -1013407967:
                if (str.equals("onDown")) {
                    b2 = 18;
                }
                break;
            case -933876756:
                if (str.equals("backgroundDrawable")) {
                    b2 = 19;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    b2 = 20;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b2 = 21;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b2 = 22;
                }
                break;
            case -806339567:
                if (str.equals("padding")) {
                    b2 = 23;
                }
                break;
            case -681357156:
                if (str.equals("triggerFunc")) {
                    b2 = 24;
                }
                break;
            case -289173127:
                if (str.equals("marginBottom")) {
                    b2 = 25;
                }
                break;
            case -133587431:
                if (str.equals("minHeight")) {
                    b2 = 26;
                }
                break;
            case 3355:
                if (str.equals("id")) {
                    b2 = 27;
                }
                break;
            case 3176990:
                if (str.equals("i18n")) {
                    b2 = 28;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b2 = 29;
                }
                break;
            case 87811796:
                if (str.equals("backgroundImageBlur")) {
                    b2 = 30;
                }
                break;
            case 90130308:
                if (str.equals("paddingTop")) {
                    b2 = 31;
                }
                break;
            case 94750088:
                if (str.equals(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK)) {
                    b2 = 32;
                }
                break;
            case 105871684:
                if (str.equals("onTap")) {
                    b2 = Framer.ENTER_FRAME_PREFIX;
                }
                break;
            case 108285963:
                if (str.equals(MapBundleKey.OfflineMapKey.OFFLINE_RATION)) {
                    b2 = 34;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    b2 = 35;
                }
                break;
            case 113126854:
                if (str.equals(MediaFormat.KEY_WIDTH)) {
                    b2 = 36;
                }
                break;
            case 202355100:
                if (str.equals("paddingBottom")) {
                    b2 = 37;
                }
                break;
            case 314070383:
                if (str.equals("animations")) {
                    b2 = 38;
                }
                break;
            case 320386138:
                if (str.equals("onLoadMore")) {
                    b2 = 39;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    b2 = 40;
                }
                break;
            case 529642498:
                if (str.equals("overflow")) {
                    b2 = 41;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    b2 = 42;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    b2 = 43;
                }
                break;
            case 713848971:
                if (str.equals("paddingRight")) {
                    b2 = 44;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    b2 = Framer.STDIN_FRAME_PREFIX;
                }
                break;
            case 737768677:
                if (str.equals("borderStyle")) {
                    b2 = 46;
                }
                break;
            case 741115130:
                if (str.equals("borderWidth")) {
                    b2 = 47;
                }
                break;
            case 843948038:
                if (str.equals("onExposure")) {
                    b2 = 48;
                }
                break;
            case 975087886:
                if (str.equals("marginRight")) {
                    b2 = Framer.STDOUT_FRAME_PREFIX;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    b2 = Framer.STDERR_FRAME_PREFIX;
                }
                break;
            case 1087723621:
                if (str.equals("onAnimation")) {
                    b2 = 51;
                }
                break;
            case 1118509956:
                if (str.equals("animation")) {
                    b2 = 52;
                }
                break;
            case 1151851515:
                if (str.equals("animatorSet")) {
                    b2 = 53;
                }
                break;
            case 1158381436:
                if (str.equals("onPullToRefresh")) {
                    b2 = 54;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    b2 = 55;
                }
                break;
            case 1292595405:
                if (str.equals("backgroundImage")) {
                    b2 = 56;
                }
                break;
            case 1301532860:
                if (str.equals("backgroundScale")) {
                    b2 = 57;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    b2 = 58;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    b2 = 59;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    b2 = 60;
                }
                break;
            case 1384173151:
                if (str.equals("rotateZ")) {
                    b2 = 61;
                }
                break;
            case 1490730380:
                if (str.equals("onScroll")) {
                    b2 = 62;
                }
                break;
            case 1671308008:
                if (str.equals("disable")) {
                    b2 = 63;
                }
                break;
            case 1685004456:
                if (str.equals("onLongTap")) {
                    b2 = 64;
                }
                break;
            case 1941332754:
                if (str.equals(RemoteMessageConst.Notification.VISIBILITY)) {
                    b2 = 65;
                }
                break;
            case 1970934485:
                if (str.equals("marginLeft")) {
                    b2 = 66;
                }
                break;
            case 1997542747:
                if (str.equals("availability")) {
                    b2 = 67;
                }
                break;
        }
        switch (b2) {
            case 0:
                this.fp = com.bytedance.adsdk.ugeno.m.cw.j(str2, true);
                break;
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 18:
            case 33:
            case 39:
            case 48:
            case 51:
            case 54:
            case 62:
            case 64:
                xt(str, str2);
                break;
            case 2:
                this.j = true;
                this.pz = tl.j(this.xt, com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f));
                break;
            case 3:
                this.ll = true;
                this.qa = tl.j(this.xt, com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f));
                break;
            case 4:
                this.f8066a = tl.j(this.xt, str2);
                this.gq = true;
                break;
            case 5:
                this.kt = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 11:
            case 55:
                if (com.bytedance.adsdk.ugeno.m.j.cw(str2)) {
                    this.u = true;
                    this.wo = com.bytedance.adsdk.ugeno.m.j.xt(str2);
                } else {
                    this.ed = com.bytedance.adsdk.ugeno.m.j.j(str2, 0);
                    this.u = false;
                }
                break;
            case 12:
                this.qo = com.bytedance.adsdk.ugeno.up.g.j(this, str2);
                break;
            case 13:
                this.d = true;
                this.ri = com.bytedance.adsdk.ugeno.m.cw.j(str2, 1.0f);
                break;
            case 14:
                this.hh = tl.j(this.xt, str2);
                this.e = true;
                break;
            case 15:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.ws = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.ws = -2.0f;
                } else {
                    this.ws = tl.j(this.xt, str2);
                }
                this.kk = true;
                break;
            case 16:
                this.az = tl.j(this.xt, str2);
                break;
            case 17:
                this.w = tl.j(this.xt, str2);
                this.x = true;
                break;
            case 19:
            case 56:
                this.f8068c = str2;
                break;
            case 20:
                this.qe = true;
                this.im = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 21:
                this.oy = true;
                this.ln = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 22:
                this.yl = true;
                this.xp = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 23:
                this.s = tl.j(this.xt, str2);
                this.la = true;
                break;
            case 24:
                this.rs = str2;
                break;
            case 25:
                this.mi = tl.j(this.xt, str2);
                this.ch = true;
                break;
            case 26:
                this.tj = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 27:
                this.qv = str2;
                break;
            case 28:
                this.ym = com.bytedance.adsdk.ugeno.m.xt.j(str2, (JSONObject) null);
                break;
            case 29:
                this.vl = str2;
                break;
            case 30:
                float fJ = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                this.n = fJ;
                if (fJ > 0.0f) {
                    this.nd = true;
                }
                break;
            case 31:
                this.p = tl.j(this.xt, str2);
                this.wq = true;
                break;
            case 32:
                this.na = str2;
                break;
            case 34:
                this.ry = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 35:
                this.oy = true;
                this.yl = true;
                float[] fArrCw = com.bytedance.adsdk.ugeno.j.r.cw(str2);
                this.ln = fArrCw[0];
                this.xp = fArrCw[1];
                break;
            case 36:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.jy = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.jy = -2.0f;
                } else {
                    this.jy = tl.j(this.xt, str2);
                }
                this.dj = true;
                break;
            case 37:
                this.h = tl.j(this.xt, str2);
                this.uf = true;
                break;
            case 38:
                List<com.bytedance.adsdk.ugeno.j.cw> listJ = com.bytedance.adsdk.ugeno.j.r.j(str2, this.r);
                if (listJ != null && !listJ.isEmpty()) {
                    this.rr = new com.bytedance.adsdk.ugeno.j.m(this.xt, this, listJ);
                    break;
                }
                break;
            case 40:
                this.hl = tl.j(this.xt, str2);
                this.q = true;
                break;
            case 41:
                this.wi = vl(str2);
                break;
            case 42:
                this.z = tl.j(this.xt, str2);
                this.qb = true;
                break;
            case 43:
                this.f8067b = tl.j(this.xt, str2);
                this.ya = true;
                break;
            case 44:
                this.l = tl.j(this.xt, str2);
                this.rn = true;
                break;
            case 45:
                this.xq = com.bytedance.adsdk.ugeno.m.j.j(str2);
                break;
            case 46:
                this.k = str2;
                break;
            case 47:
                this.sm = tl.j(this.xt, str2);
                break;
            case 49:
                this.i = tl.j(this.xt, str2);
                this.v = true;
                break;
            case 50:
                this.j = true;
                this.ll = true;
                float[] fArrCw2 = com.bytedance.adsdk.ugeno.j.r.cw(str2);
                this.pz = tl.j(this.xt, fArrCw2[0]);
                this.qa = tl.j(this.xt, fArrCw2[1]);
                break;
            case 52:
                try {
                    this.aq = new com.bytedance.adsdk.ugeno.j.j(this.xt, this, com.bytedance.adsdk.ugeno.j.r.j(new JSONObject(str2), this.r));
                } catch (JSONException e) {
                    vl.j(e);
                    return;
                }
                break;
            case 53:
                this.gr = com.bytedance.adsdk.ugeno.cw.j.j(str2, this);
                break;
            case 57:
                this.rh = true;
                this.gx = qv(str2);
                break;
            case 58:
                this.ol = tl.j(this.xt, str2);
                break;
            case 59:
                this.px = true;
                this.y = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 60:
                this.xw = true;
                this.nt = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 61:
                this.uc = com.bytedance.adsdk.ugeno.m.cw.j(str2, 0.0f);
                break;
            case 63:
                this.tk = com.bytedance.adsdk.ugeno.m.cw.j(str2, false);
                break;
            case 65:
                if (TextUtils.equals(MapBundleKey.MapObjKey.OBJ_SL_VISI, str2)) {
                    this.ff = 0;
                } else if (TextUtils.equals("invisible", str2)) {
                    this.ff = 4;
                } else if (TextUtils.equals("gone", str2) || TextUtils.equals("hidden", str2)) {
                    this.ff = 8;
                }
                this.up.setVisibility(this.ff);
                break;
            case 66:
                this.av = tl.j(this.xt, str2);
                this.f = true;
                break;
            case 67:
                this.zz = !TextUtils.equals(str2, "unavailable");
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw
    public void xt(int i, int i2, int i3, int i4) {
        jy jyVar = this.qg;
        if (jyVar != null) {
            jyVar.j(i, i2);
        }
        com.bytedance.adsdk.ugeno.j.j jVar = this.aq;
        if (jVar != null) {
            jVar.j(i, i2);
        }
        com.bytedance.adsdk.ugeno.j.m mVar = this.rr;
        if (mVar != null) {
            mVar.j(i, i2);
        }
    }

    public cw xt(cw cwVar) {
        return (cwVar.h() == null && (cwVar instanceof j)) ? cwVar : xt(cwVar.h());
    }

    @Deprecated
    protected void j(int i, JSONObject jSONObject, av avVar) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(b.JSON_SUCCESS);
        if (jSONObjectOptJSONObject != null) {
            av avVar2 = new av();
            avVar2.j(jSONObjectOptJSONObject);
            avVar2.j(this);
            avVar.j(avVar2);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fail");
        if (jSONObjectOptJSONObject2 != null) {
            av avVar3 = new av();
            avVar3.j(jSONObjectOptJSONObject2);
            avVar3.j(this);
            avVar.xt(avVar3);
        }
        avVar.j(jSONObject);
        this.ka.put(Integer.valueOf(i), avVar);
    }

    @Override // com.bytedance.adsdk.ugeno.cw
    public int[] j(int i, int i2) {
        if (this.ry > 0.0f) {
            if (this.dj) {
                int size = View.MeasureSpec.getSize(i);
                float f = this.ry;
                if (f != 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size / f), 1073741824);
                }
            } else if (this.kk) {
                int size2 = View.MeasureSpec.getSize(i2);
                float f2 = this.ry;
                if (f2 != 0.0f) {
                    i = View.MeasureSpec.makeMeasureSpec((int) (size2 * f2), 1073741824);
                }
            }
        }
        if (this.yb != null && !this.el) {
            this.el = true;
        }
        return new int[]{i, i2};
    }

    @Override // com.bytedance.adsdk.ugeno.cw
    public void j(int i, int i2, int i3, int i4) {
        if (this.yb == null || this.lx) {
            return;
        }
        this.lx = true;
    }

    @Override // com.bytedance.adsdk.ugeno.cw
    public void j(Canvas canvas, com.bytedance.adsdk.ugeno.cw.up upVar) {
        jy jyVar = this.qg;
        if (jyVar != null) {
            jyVar.j(canvas, upVar);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw
    public void j(Canvas canvas) {
        com.bytedance.adsdk.ugeno.j.j jVar = this.aq;
        if (jVar != null) {
            jVar.j(canvas);
        }
        com.bytedance.adsdk.ugeno.j.m mVar = this.rr;
        if (mVar != null) {
            mVar.j(canvas);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.cw.w.xt
    public void j(av avVar) {
        j<ViewGroup> jVar;
        cw<T> cwVarR;
        if (avVar == null || avVar.cw() == null) {
            return;
        }
        r.j jVar2 = this.zs;
        if (jVar2 != null) {
            jVar2.xt();
        }
        if (TextUtils.equals(avVar.cw().optString("type"), "onDismiss")) {
            String strOptString = avVar.cw().optString("nodeId");
            xt(8);
            this.ae = (j) xt(this);
            if (TextUtils.isEmpty(strOptString) || (jVar = this.ae) == null || (cwVarR = jVar.r(strOptString)) == null) {
                return;
            }
            cwVarR.xt(8);
        }
    }

    public void j(com.bytedance.adsdk.ugeno.up.j.j jVar) {
        this.hw = jVar;
    }

    public void j(String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.up.cw.xt> listG = g(str);
        if (listG == null || listG.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.up.cw.xt xtVar : listG) {
            xtVar.j(this.qo);
            xtVar.j(objArr);
        }
    }

    public void j(com.bytedance.adsdk.ugeno.cw.m mVar) {
        com.bytedance.adsdk.ugeno.up.g gVar = this.qo;
        if (gVar != null) {
            gVar.j(mVar);
        }
    }

    public void j(ae aeVar) {
        this.ik = aeVar;
    }
}
