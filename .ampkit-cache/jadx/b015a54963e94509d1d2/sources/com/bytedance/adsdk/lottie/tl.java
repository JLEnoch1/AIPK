package com.bytedance.adsdk.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bytedance.adsdk.lottie.r.f;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.IntRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class tl extends Drawable implements Animatable, Drawable.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f8059a;
    private boolean ae;
    private Map<String, Typeface> av;
    private com.bytedance.adsdk.lottie.xt.j az;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Matrix f8060c;
    private mi ch;
    kt cw;
    private RectF ed;
    private boolean f;
    private xt g;
    private Paint gq;
    private Matrix gx;
    private Rect h;
    private boolean i;
    String j;
    private String jy;
    private com.bytedance.adsdk.lottie.model.layer.r kt;
    private Bitmap l;
    private RectF la;
    private boolean m;
    private boolean mi;
    private tj n;
    private LottieAnimationView nd;
    private final ArrayList<j> oq;
    private Canvas p;
    private final ValueAnimator.AnimatorUpdateListener qv;
    private m r;
    private boolean rh;
    private Rect rn;
    private boolean s;
    private int tj;
    private boolean tl;
    private RectF uf;
    private final com.bytedance.adsdk.lottie.up.m up;
    private boolean v;
    private com.bytedance.adsdk.lottie.xt.xt vl;
    private boolean w;
    private Rect wq;
    private r ws;
    private boolean x;
    cw xt;

    private interface j {
        void j(m mVar);
    }

    private enum xt {
        NONE,
        PLAY,
        RESUME
    }

    public tl(LottieAnimationView lottieAnimationView) {
        com.bytedance.adsdk.lottie.up.m mVar = new com.bytedance.adsdk.lottie.up.m();
        this.up = mVar;
        this.m = true;
        this.ae = false;
        this.tl = false;
        this.g = xt.NONE;
        this.oq = new ArrayList<>();
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.lottie.tl.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (tl.this.kt != null) {
                    tl.this.kt.j(tl.this.up.m());
                }
            }
        };
        this.qv = animatorUpdateListener;
        this.w = false;
        this.mi = true;
        this.tj = 255;
        this.ch = mi.AUTOMATIC;
        this.s = false;
        this.f8059a = new Matrix();
        this.rh = false;
        this.nd = lottieAnimationView;
        mVar.addUpdateListener(animatorUpdateListener);
    }

    private boolean c() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        return (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren();
    }

    private void ed() {
        if (this.p != null) {
            return;
        }
        this.p = new Canvas();
        this.ed = new RectF();
        this.f8060c = new Matrix();
        this.gx = new Matrix();
        this.h = new Rect();
        this.la = new RectF();
        this.gq = new com.bytedance.adsdk.lottie.j.j();
        this.rn = new Rect();
        this.wq = new Rect();
        this.uf = new RectF();
    }

    private Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private void gq() {
        m mVar = this.r;
        if (mVar == null) {
            return;
        }
        this.s = this.ch.j(Build.VERSION.SDK_INT, mVar.j(), mVar.xt());
    }

    private boolean rn() {
        return this.m || this.ae;
    }

    private com.bytedance.adsdk.lottie.xt.j uf() {
        if (getCallback() == null) {
            return null;
        }
        if (this.az == null) {
            com.bytedance.adsdk.lottie.xt.j jVar = new com.bytedance.adsdk.lottie.xt.j(getCallback(), this.xt);
            this.az = jVar;
            String str = this.j;
            if (str != null) {
                jVar.j(str);
            }
        }
        return this.az;
    }

    private com.bytedance.adsdk.lottie.xt.xt wq() {
        com.bytedance.adsdk.lottie.xt.xt xtVar = this.vl;
        if (xtVar != null && !xtVar.j(getContext())) {
            this.vl = null;
        }
        if (this.vl == null) {
            this.vl = new com.bytedance.adsdk.lottie.xt.xt(getCallback(), this.jy, this.ws, this.r.i());
        }
        return this.vl;
    }

    public m a() {
        return this.r;
    }

    public mi ae() {
        return this.s ? mi.SOFTWARE : mi.HARDWARE;
    }

    public float av() {
        return this.up.av();
    }

    public float az() {
        return this.up.az();
    }

    public kt ch() {
        return this.cw;
    }

    public com.bytedance.adsdk.lottie.model.layer.r cw() {
        return this.kt;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        up.j("Drawable#draw");
        try {
            if (this.s) {
                j(canvas, this.kt);
            } else {
                j(canvas);
            }
        } catch (Throwable th) {
            com.bytedance.adsdk.lottie.up.up.xt("Lottie crashed in draw!", th);
        }
        this.rh = false;
        up.xt("Drawable#draw");
    }

    public int f() {
        return this.up.getRepeatCount();
    }

    public w g() {
        m mVar = this.r;
        if (mVar != null) {
            return mVar.cw();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.tj;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        m mVar = this.r;
        if (mVar == null) {
            return -1;
        }
        return mVar.r().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        m mVar = this.r;
        if (mVar == null) {
            return -1;
        }
        return mVar.r().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
    public float h() {
        return this.up.m();
    }

    public float i() {
        return this.up.oq();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.rh) {
            return;
        }
        this.rh = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return v();
    }

    @MainThread
    public void jy() {
        this.oq.clear();
        this.up.vl();
        if (isVisible()) {
            return;
        }
        this.g = xt.NONE;
    }

    public int kt() {
        return (int) this.up.ae();
    }

    public void l() {
        this.oq.clear();
        this.up.cancel();
        if (isVisible()) {
            return;
        }
        this.g = xt.NONE;
    }

    public RectF la() {
        return this.ed;
    }

    public boolean m() {
        return this.w;
    }

    public void mi() {
        this.up.removeAllListeners();
    }

    public boolean oq() {
        return this.x;
    }

    public void p() {
        this.oq.clear();
        this.up.jy();
        if (isVisible()) {
            return;
        }
        this.g = xt.NONE;
    }

    public void qv() {
        if (this.up.isRunning()) {
            this.up.cancel();
            if (!isVisible()) {
                this.g = xt.NONE;
            }
        }
        this.r = null;
        com.bytedance.adsdk.lottie.model.layer.r rVar = this.kt;
        if (rVar != null) {
            j(rVar);
        }
        this.kt = null;
        this.vl = null;
        this.up.tl();
        invalidateSelf();
    }

    public boolean r() {
        return this.mi;
    }

    public boolean s() {
        return this.av == null && this.cw == null && this.r.az().size() > 0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i) {
        this.tj = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        com.bytedance.adsdk.lottie.up.up.xt("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean z3 = !isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            xt xtVar = this.g;
            if (xtVar == xt.PLAY) {
                vl();
            } else if (xtVar == xt.RESUME) {
                ws();
            }
        } else if (this.up.isRunning()) {
            p();
            this.g = xt.RESUME;
        } else if (!z3) {
            this.g = xt.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        vl();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        jy();
    }

    @SuppressLint({"WrongConstant"})
    public int tj() {
        return this.up.getRepeatMode();
    }

    public boolean tl() {
        return this.s;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public String up() {
        return this.jy;
    }

    public boolean v() {
        com.bytedance.adsdk.lottie.up.m mVar = this.up;
        if (mVar == null) {
            return false;
        }
        return mVar.isRunning();
    }

    @MainThread
    public void vl() {
        if (this.kt == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.6
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar) {
                    tl.this.vl();
                }
            });
            return;
        }
        gq();
        if (rn() || f() == 0) {
            if (isVisible()) {
                this.up.qv();
                this.g = xt.NONE;
            } else {
                this.g = xt.PLAY;
            }
        }
        if (rn()) {
            return;
        }
        cw((int) (i() < 0.0f ? az() : av()));
        this.up.vl();
        if (isVisible()) {
            return;
        }
        this.g = xt.NONE;
    }

    public void w() {
        this.up.removeAllUpdateListeners();
        this.up.addUpdateListener(this.qv);
    }

    @MainThread
    public void ws() {
        if (this.kt == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.7
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar) {
                    tl.this.ws();
                }
            });
            return;
        }
        gq();
        if (rn() || f() == 0) {
            if (isVisible()) {
                this.up.ws();
                this.g = xt.NONE;
            } else {
                this.g = xt.RESUME;
            }
        }
        if (rn()) {
            return;
        }
        cw((int) (i() < 0.0f ? az() : av()));
        this.up.vl();
        if (isVisible()) {
            return;
        }
        this.g = xt.NONE;
    }

    boolean x() {
        if (isVisible()) {
            return this.up.isRunning();
        }
        xt xtVar = this.g;
        return xtVar == xt.PLAY || xtVar == xt.RESUME;
    }

    public void ae(boolean z) {
        this.ae = z;
    }

    public void cw(boolean z) {
        this.f = z;
        m mVar = this.r;
        if (mVar != null) {
            mVar.xt(z);
        }
    }

    public void j(tj tjVar) {
        this.n = tjVar;
    }

    public void m(boolean z) {
        this.tl = z;
    }

    public void r(boolean z) {
        if (this.v == z) {
            return;
        }
        this.v = z;
        com.bytedance.adsdk.lottie.model.layer.r rVar = this.kt;
        if (rVar != null) {
            rVar.j(z);
        }
    }

    public void tl(boolean z) {
        this.up.cw(z);
    }

    public void up(boolean z) {
        this.x = z;
    }

    public LottieAnimationView xt() {
        return this.nd;
    }

    public void ae(String str) {
        this.j = str;
        com.bytedance.adsdk.lottie.xt.j jVarUf = uf();
        if (jVarUf != null) {
            jVarUf.j(str);
        }
    }

    public tj j() {
        return this.n;
    }

    public g m(String str) {
        m mVar = this.r;
        if (mVar == null) {
            return null;
        }
        return mVar.i().get(str);
    }

    public void up(int i) {
        this.up.setRepeatCount(i);
    }

    public void xt(boolean z) {
        this.w = z;
    }

    public void j(boolean z, Context context) {
        if (this.i == z) {
            return;
        }
        this.i = z;
        if (this.r != null) {
            j(context);
        }
    }

    public Bitmap up(String str) {
        com.bytedance.adsdk.lottie.xt.xt xtVarWq = wq();
        if (xtVarWq != null) {
            return xtVarWq.j(str);
        }
        return null;
    }

    public void xt(final int i) {
        if (this.r == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.10
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar) {
                    tl.this.xt(i);
                }
            });
        } else {
            this.up.xt(i + 0.99f);
        }
    }

    public void cw(final String str) {
        m mVar = this.r;
        if (mVar == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.13
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar2) {
                    tl.this.cw(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.lottie.model.m mVarCw = mVar.cw(str);
        if (mVarCw != null) {
            xt((int) (mVarCw.j + mVarCw.xt));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void r(final String str) {
        m mVar = this.r;
        if (mVar == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.2
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar2) {
                    tl.this.r(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.lottie.model.m mVarCw = mVar.cw(str);
        if (mVarCw != null) {
            int i = (int) mVarCw.j;
            j(i, ((int) mVarCw.xt) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void xt(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) final float f) {
        m mVar = this.r;
        if (mVar == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.11
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar2) {
                    tl.this.xt(f);
                }
            });
        } else {
            this.up.xt(com.bytedance.adsdk.lottie.up.tl.j(mVar.m(), this.r.ae(), f));
        }
    }

    public void j(boolean z) {
        if (z != this.mi) {
            this.mi = z;
            com.bytedance.adsdk.lottie.model.layer.r rVar = this.kt;
            if (rVar != null) {
                rVar.xt(z);
            }
            invalidateSelf();
        }
    }

    public void cw(float f) {
        this.up.cw(f);
    }

    public void xt(final String str) {
        m mVar = this.r;
        if (mVar == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.12
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar2) {
                    tl.this.xt(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.lottie.model.m mVarCw = mVar.cw(str);
        if (mVarCw != null) {
            j((int) mVarCw.j);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void cw(final int i) {
        if (this.r == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.4
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar) {
                    tl.this.cw(i);
                }
            });
        } else {
            this.up.j(i);
        }
    }

    public void r(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) final float f) {
        if (this.r == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.5
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar) {
                    tl.this.r(f);
                }
            });
            return;
        }
        up.j("Drawable#setProgress");
        this.up.j(this.r.j(f));
        up.xt("Drawable#setProgress");
    }

    public void j(String str) {
        this.jy = str;
    }

    public boolean j(m mVar, Context context) {
        if (this.r == mVar) {
            return false;
        }
        this.rh = true;
        qv();
        this.r = mVar;
        j(context);
        this.up.j(mVar);
        r(this.up.getAnimatedFraction());
        Iterator it = new ArrayList(this.oq).iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            if (jVar != null) {
                jVar.j(mVar);
            }
            it.remove();
        }
        this.oq.clear();
        mVar.xt(this.f);
        gq();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void xt(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.up.removeUpdateListener(animatorUpdateListener);
    }

    public void xt(Animator.AnimatorListener animatorListener) {
        this.up.removeListener(animatorListener);
    }

    private void xt(int i, int i2) {
        Bitmap bitmap = this.l;
        if (bitmap != null && bitmap.getWidth() >= i && this.l.getHeight() >= i2) {
            if (this.l.getWidth() > i || this.l.getHeight() > i2) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.l, 0, 0, i, i2);
                this.l = bitmapCreateBitmap;
                this.p.setBitmap(bitmapCreateBitmap);
                this.rh = true;
                return;
            }
            return;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.l = bitmapCreateBitmap2;
        this.p.setBitmap(bitmapCreateBitmap2);
        this.rh = true;
    }

    public void r(int i) {
        this.up.setRepeatMode(i);
    }

    public void j(mi miVar) {
        this.ch = miVar;
        gq();
    }

    private void j(Context context) {
        m mVar = this.r;
        if (mVar == null) {
            return;
        }
        com.bytedance.adsdk.lottie.model.layer.r rVar = this.kt;
        if (rVar != null) {
            j(rVar);
        }
        com.bytedance.adsdk.lottie.model.layer.r rVar2 = new com.bytedance.adsdk.lottie.model.layer.r(this, f.j(mVar), mVar.ws(), mVar, context);
        this.kt = rVar2;
        if (this.v) {
            rVar2.j(true);
        }
        this.kt.xt(this.mi);
    }

    private void j(com.bytedance.adsdk.lottie.model.layer.r rVar) {
        if (rVar != null) {
            rVar.cw();
            List<com.bytedance.adsdk.lottie.model.layer.cw> listWs = rVar.ws();
            if (listWs != null) {
                for (com.bytedance.adsdk.lottie.model.layer.cw cwVar : listWs) {
                    if (cwVar instanceof com.bytedance.adsdk.lottie.model.layer.r) {
                        j((com.bytedance.adsdk.lottie.model.layer.r) cwVar);
                    } else if (cwVar != null) {
                        cwVar.cw();
                    }
                }
            }
        }
    }

    public void j(final int i) {
        if (this.r == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.8
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar) {
                    tl.this.j(i);
                }
            });
        } else {
            this.up.j(i);
        }
    }

    public void j(final float f) {
        m mVar = this.r;
        if (mVar == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.9
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar2) {
                    tl.this.j(f);
                }
            });
        } else {
            j((int) com.bytedance.adsdk.lottie.up.tl.j(mVar.m(), this.r.ae(), f));
        }
    }

    public void j(final int i, final int i2) {
        if (this.r == null) {
            this.oq.add(new j() { // from class: com.bytedance.adsdk.lottie.tl.3
                @Override // com.bytedance.adsdk.lottie.tl.j
                public void j(m mVar) {
                    tl.this.j(i, i2);
                }
            });
        } else {
            this.up.j(i, i2 + 0.99f);
        }
    }

    public void j(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.up.addUpdateListener(animatorUpdateListener);
    }

    public void j(Animator.AnimatorListener animatorListener) {
        this.up.addListener(animatorListener);
    }

    public void j(Boolean bool) {
        this.m = bool.booleanValue();
    }

    public void j(r rVar) {
        this.ws = rVar;
        com.bytedance.adsdk.lottie.xt.xt xtVar = this.vl;
        if (xtVar != null) {
            xtVar.j(rVar);
        }
    }

    public void j(cw cwVar) {
        this.xt = cwVar;
        com.bytedance.adsdk.lottie.xt.j jVar = this.az;
        if (jVar != null) {
            jVar.j(cwVar);
        }
    }

    public void j(Map<String, Typeface> map) {
        if (map == this.av) {
            return;
        }
        this.av = map;
        invalidateSelf();
    }

    public void j(kt ktVar) {
        this.cw = ktVar;
    }

    public Bitmap j(String str, Bitmap bitmap) {
        com.bytedance.adsdk.lottie.xt.xt xtVarWq = wq();
        if (xtVarWq == null) {
            com.bytedance.adsdk.lottie.up.up.xt("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap bitmapJ = xtVarWq.j(str, bitmap);
        invalidateSelf();
        return bitmapJ;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Typeface j(com.bytedance.adsdk.lottie.model.cw cwVar) {
        Map<String, Typeface> map = this.av;
        if (map != null) {
            String strJ = cwVar.j();
            if (map.containsKey(strJ)) {
                return map.get(strJ);
            }
            String strXt = cwVar.xt();
            if (map.containsKey(strXt)) {
                return map.get(strXt);
            }
            String str = cwVar.j() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + cwVar.cw();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.bytedance.adsdk.lottie.xt.j jVarUf = uf();
        if (jVarUf != null) {
            return jVarUf.j(cwVar);
        }
        return null;
    }

    private void j(Canvas canvas) {
        com.bytedance.adsdk.lottie.model.layer.r rVar = this.kt;
        m mVar = this.r;
        if (rVar == null || mVar == null) {
            return;
        }
        this.f8059a.reset();
        if (!getBounds().isEmpty()) {
            this.f8059a.preScale(r2.width() / mVar.r().width(), r2.height() / mVar.r().height());
            this.f8059a.preTranslate(r2.left, r2.top);
        }
        rVar.j(canvas, this.f8059a, this.tj);
    }

    private void j(Canvas canvas, com.bytedance.adsdk.lottie.model.layer.r rVar) {
        if (this.r == null || rVar == null) {
            return;
        }
        ed();
        canvas.getMatrix(this.f8060c);
        canvas.getClipBounds(this.h);
        j(this.h, this.la);
        this.f8060c.mapRect(this.la);
        j(this.la, this.h);
        if (this.mi) {
            this.ed.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            rVar.j(this.ed, (Matrix) null, false);
        }
        this.f8060c.mapRect(this.ed);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        j(this.ed, fWidth, fHeight);
        if (!c()) {
            RectF rectF = this.ed;
            Rect rect = this.h;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.ed.width());
        int iCeil2 = (int) Math.ceil(this.ed.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        xt(iCeil, iCeil2);
        if (this.rh) {
            this.f8059a.set(this.f8060c);
            this.f8059a.preScale(fWidth, fHeight);
            Matrix matrix = this.f8059a;
            RectF rectF2 = this.ed;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.l.eraseColor(0);
            rVar.j(this.p, this.f8059a, this.tj);
            this.f8060c.invert(this.gx);
            this.gx.mapRect(this.uf, this.ed);
            j(this.uf, this.wq);
        }
        this.rn.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.l, this.rn, this.wq, this.gq);
    }

    private void j(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void j(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void j(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }
}
