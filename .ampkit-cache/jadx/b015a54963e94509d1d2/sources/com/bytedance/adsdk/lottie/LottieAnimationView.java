package com.bytedance.adsdk.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bytedance.adsdk.lottie.m;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RawRes;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class LottieAnimationView extends ImageView {
    private static final String j = "LottieAnimationView";
    private static final oq<Throwable> xt = new oq<Throwable>() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.1
        @Override // com.bytedance.adsdk.lottie.oq
        public void j(Throwable th) {
            if (com.bytedance.adsdk.lottie.up.g.j(th)) {
                com.bytedance.adsdk.lottie.up.up.j("Unable to load composition.", th);
            } else {
                com.bytedance.adsdk.lottie.up.up.j("Unable to parse composition:", th);
            }
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONArray f8056a;
    private final tl ae;
    private m av;
    private jy<m> az;
    private int ch;
    private final oq<m> cw;
    private int f;

    @RawRes
    private int g;
    private j h;
    private final Handler i;
    private final Set<r> jy;
    private long kt;
    private final Runnable l;
    private int m;
    private Handler mi;
    private boolean oq;
    private xt p;
    private boolean qv;
    private final oq<Throwable> r;
    private String s;
    private com.bytedance.adsdk.lottie.model.layer.m tj;
    private String tl;
    private oq<Throwable> up;
    private int v;
    private boolean vl;
    private int w;
    private final Set<Object> ws;
    private int x;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.LottieAnimationView$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            j = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                j[ImageView.ScaleType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                j[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class cw extends View.BaseSavedState {
        public static final Parcelable.Creator<cw> CREATOR = new Parcelable.Creator<cw>() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.cw.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public cw createFromParcel(Parcel parcel) {
                return new cw(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public cw[] newArray(int i) {
                return new cw[i];
            }
        };
        int ae;
        float cw;
        String j;
        int m;
        boolean r;
        String up;
        int xt;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.j);
            parcel.writeFloat(this.cw);
            parcel.writeInt(this.r ? 1 : 0);
            parcel.writeString(this.up);
            parcel.writeInt(this.m);
            parcel.writeInt(this.ae);
        }

        cw(Parcelable parcelable) {
            super(parcelable);
        }

        private cw(Parcel parcel) {
            super(parcel);
            this.j = parcel.readString();
            this.cw = parcel.readFloat();
            this.r = parcel.readInt() == 1;
            this.up = parcel.readString();
            this.m = parcel.readInt();
            this.ae = parcel.readInt();
        }
    }

    public interface j {
        void j(Map<String, Object> map);

        void xt(Map<String, Object> map);
    }

    private enum r {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public interface xt {
        void j(String str, JSONArray jSONArray);
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.cw = new oq<m>() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.6
            @Override // com.bytedance.adsdk.lottie.oq
            public void j(m mVar) {
                LottieAnimationView.this.setComposition(mVar);
            }
        };
        this.r = new oq<Throwable>() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.7
            @Override // com.bytedance.adsdk.lottie.oq
            public void j(Throwable th) {
                if (LottieAnimationView.this.m != 0) {
                    LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                    lottieAnimationView.setImageResource(lottieAnimationView.m);
                }
                (LottieAnimationView.this.up == null ? LottieAnimationView.xt : LottieAnimationView.this.up).j(th);
            }
        };
        this.m = 0;
        this.ae = new tl(this);
        this.oq = false;
        this.qv = false;
        this.vl = true;
        this.jy = new HashSet();
        this.ws = new HashSet();
        this.i = new Handler(Looper.getMainLooper());
        this.w = 0;
        this.kt = 0L;
        this.l = new Runnable() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- timer callback, timer: " + LottieAnimationView.this.f + ", " + LottieAnimationView.this.v);
                if (LottieAnimationView.this.f > LottieAnimationView.this.v) {
                    LottieAnimationView.w(LottieAnimationView.this);
                    com.bytedance.adsdk.lottie.model.layer.m mVar = LottieAnimationView.this.tj;
                    StringBuilder sb = new StringBuilder();
                    sb.append(LottieAnimationView.this.f);
                    mVar.j(sb.toString());
                    LottieAnimationView.this.invalidate();
                    LottieAnimationView.this.av();
                    return;
                }
                if (LottieAnimationView.this.x < 0 || LottieAnimationView.this.ch < 0) {
                    com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- timer end, frame invalid: " + LottieAnimationView.this.x + Constants.ACCEPT_TIME_SEPARATOR_SP + LottieAnimationView.this.ch);
                } else {
                    com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- timer end, play anim, startframe: " + LottieAnimationView.this.x);
                    LottieAnimationView.this.xt();
                    LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                    lottieAnimationView.setFrame(lottieAnimationView.x);
                    LottieAnimationView.this.j(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.4.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (LottieAnimationView.this.getFrame() < LottieAnimationView.this.ch - 1 || LottieAnimationView.this.getFrame() >= LottieAnimationView.this.ch + 2) {
                                return;
                            }
                            com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- timer end, play anim, endframe: " + LottieAnimationView.this.ch);
                            LottieAnimationView.this.xt(this);
                            LottieAnimationView.this.ae();
                        }
                    });
                }
                if ((!TextUtils.isEmpty(LottieAnimationView.this.s) || (LottieAnimationView.this.f8056a != null && LottieAnimationView.this.f8056a.length() > 0)) && LottieAnimationView.this.p != null) {
                    LottieAnimationView.this.p.j(LottieAnimationView.this.s, LottieAnimationView.this.f8056a);
                }
            }
        };
        g();
    }

    private m.j getArea() {
        m mVarA;
        tl tlVar = this.ae;
        if (tlVar == null || (mVarA = tlVar.a()) == null) {
            return null;
        }
        return mVarA.oq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m.xt getGlobalConfig() {
        m mVarA;
        tl tlVar = this.ae;
        if (tlVar == null || (mVarA = tlVar.a()) == null) {
            return null;
        }
        return mVarA.vl();
    }

    private m.cw getGlobalEvent() {
        m mVarA;
        tl tlVar = this.ae;
        if (tlVar == null || (mVarA = tlVar.a()) == null) {
            return null;
        }
        return mVarA.qv();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPlayDelayedELExpressTimeS() {
        m mVarA;
        tl tlVar = this.ae;
        if (tlVar == null || (mVarA = tlVar.a()) == null) {
            return null;
        }
        return mVarA.g();
    }

    private void setCompositionTask(jy<m> jyVar) {
        this.jy.add(r.SET_ANIMATION);
        w();
        ws();
        this.az = jyVar.j(this.cw).cw(this.r);
    }

    static /* synthetic */ int up(LottieAnimationView lottieAnimationView) {
        int i = lottieAnimationView.w;
        lottieAnimationView.w = i + 1;
        return i;
    }

    static /* synthetic */ int w(LottieAnimationView lottieAnimationView) {
        int i = lottieAnimationView.f;
        lottieAnimationView.f = i - 1;
        return i;
    }

    public boolean getClipToCompositionBounds() {
        return this.ae.r();
    }

    public m getComposition() {
        return this.av;
    }

    public long getDuration() {
        m mVar = this.av;
        if (mVar != null) {
            return (long) mVar.up();
        }
        return 0L;
    }

    public int getFrame() {
        return this.ae.kt();
    }

    public String getImageAssetsFolder() {
        return this.ae.up();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.ae.m();
    }

    public float getMaxFrame() {
        return this.ae.av();
    }

    public float getMinFrame() {
        return this.ae.az();
    }

    public w getPerformanceTracker() {
        return this.ae.g();
    }

    @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
    public float getProgress() {
        return this.ae.h();
    }

    public mi getRenderMode() {
        return this.ae.ae();
    }

    public int getRepeatCount() {
        return this.ae.f();
    }

    public int getRepeatMode() {
        return this.ae.tj();
    }

    public float getSpeed() {
        return this.ae.i();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof tl) && ((tl) drawable).ae() == mi.SOFTWARE) {
            this.ae.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        tl tlVar = this.ae;
        if (drawable2 == tlVar) {
            super.invalidateDrawable(tlVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.qv) {
            return;
        }
        this.ae.vl();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        Handler handler = this.mi;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        r();
        cw();
        m();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof cw)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        cw cwVar = (cw) parcelable;
        super.onRestoreInstanceState(cwVar.getSuperState());
        this.tl = cwVar.j;
        Set<r> set = this.jy;
        r rVar = r.SET_ANIMATION;
        if (!set.contains(rVar) && !TextUtils.isEmpty(this.tl)) {
            setAnimation(this.tl);
        }
        this.g = cwVar.xt;
        if (!this.jy.contains(rVar) && (i = this.g) != 0) {
            setAnimation(i);
        }
        if (!this.jy.contains(r.SET_PROGRESS)) {
            j(cwVar.cw, false);
        }
        if (!this.jy.contains(r.PLAY_OPTION) && cwVar.r) {
            j();
        }
        if (!this.jy.contains(r.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(cwVar.up);
        }
        if (!this.jy.contains(r.SET_REPEAT_MODE)) {
            setRepeatMode(cwVar.m);
        }
        if (this.jy.contains(r.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(cwVar.ae);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        cw cwVar = new cw(super.onSaveInstanceState());
        cwVar.j = this.tl;
        cwVar.xt = this.g;
        cwVar.cw = this.ae.h();
        cwVar.r = this.ae.x();
        cwVar.up = this.ae.up();
        cwVar.m = this.ae.tj();
        cwVar.ae = this.ae.f();
        return cwVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r3 <= (r4 + r0.tl)) goto L17;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int[][] iArr;
        m.j area = getArea();
        if (area != null) {
            if (area.up == -1.0f) {
                j(area);
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float f = area.up;
            if (x >= f && x <= f + area.ae) {
                float f2 = area.m;
                if (y >= f2) {
                }
            }
            com.bytedance.sdk.component.utils.vl.j("TMe", "--==--:width: " + getWidth() + ", height: " + getHeight());
            com.bytedance.sdk.component.utils.vl.j("TMe", "--==--:".concat(String.valueOf(area)));
            com.bytedance.sdk.component.utils.vl.j("TMe", "--==--:pintx: " + x + ", pointY: " + y);
            return false;
        }
        com.bytedance.adsdk.lottie.model.layer.cw cwVarJ = j(motionEvent);
        if (cwVarJ == null) {
            if (getGlobalConfig() == null || getGlobalConfig().j != 1) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        String strQv = cwVarJ.qv();
        if (cwVarJ instanceof com.bytedance.adsdk.lottie.model.layer.r) {
            if (getGlobalConfig() == null || getGlobalConfig().j != 1) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        if (strQv != null && strQv.startsWith("CSJCLOSE")) {
            i();
        }
        g gVarJ = j(cwVarJ.ae());
        if (gVarJ != null && motionEvent.getAction() == 1) {
            j(strQv, gVarJ.ae(), gVarJ.g());
            int[][] iArrTl = gVarJ.tl();
            if (iArrTl != null) {
                j(iArrTl);
            } else if (getGlobalEvent() != null && (iArr = getGlobalEvent().xt) != null) {
                j(iArr);
            }
        }
        if (strQv != null && strQv.startsWith("CSJNTP")) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAnimation(@RawRes int i) {
        this.g = i;
        this.tl = null;
        setCompositionTask(j(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        j(str, (String) null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.vl ? ae.j(getContext(), str) : ae.j(getContext(), str, (String) null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.ae.up(z);
    }

    public void setCacheComposition(boolean z) {
        this.vl = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.ae.j(z);
    }

    public void setComposition(m mVar) {
        boolean z = up.j;
        this.ae.setCallback(this);
        this.av = mVar;
        this.oq = true;
        boolean zJ = this.ae.j(mVar, getContext().getApplicationContext());
        this.oq = false;
        if (getDrawable() != this.ae || zJ) {
            if (!zJ) {
                mi();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<Object> it = this.ws.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.ae.ae(str);
    }

    public void setFailureListener(oq<Throwable> oqVar) {
        this.up = oqVar;
    }

    public void setFallbackResource(int i) {
        this.m = i;
    }

    public void setFontAssetDelegate(com.bytedance.adsdk.lottie.cw cwVar) {
        this.ae.j(cwVar);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.ae.j(map);
    }

    public void setFrame(int i) {
        this.ae.cw(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.ae.ae(z);
    }

    public void setImageAssetDelegate(com.bytedance.adsdk.lottie.r rVar) {
        this.ae.j(rVar);
    }

    public void setImageAssetsFolder(String str) {
        this.ae.j(str);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        ws();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        ws();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        ws();
        super.setImageResource(i);
    }

    public void setLottieAnimListener(j jVar) {
        this.h = jVar;
    }

    public void setLottieClicklistener(xt xtVar) {
        this.p = xtVar;
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.ae.xt(z);
    }

    public void setMaxFrame(int i) {
        this.ae.xt(i);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f) {
        this.ae.xt(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.ae.r(str);
    }

    public void setMinFrame(int i) {
        this.ae.j(i);
    }

    public void setMinProgress(float f) {
        this.ae.j(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.ae.r(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.ae.cw(z);
    }

    public void setProgress(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f) {
        j(f, true);
    }

    public void setRenderMode(mi miVar) {
        this.ae.j(miVar);
    }

    public void setRepeatCount(int i) {
        this.jy.add(r.SET_REPEAT_COUNT);
        this.ae.up(i);
    }

    public void setRepeatMode(int i) {
        this.jy.add(r.SET_REPEAT_MODE);
        this.ae.r(i);
    }

    public void setSafeMode(boolean z) {
        this.ae.m(z);
    }

    public void setSpeed(float f) {
        this.ae.cw(f);
    }

    public void setTextDelegate(kt ktVar) {
        this.ae.j(ktVar);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.ae.tl(z);
    }

    public void setViewDelegate(tj tjVar) {
        this.ae.j(tjVar);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        tl tlVar;
        if (!this.oq && drawable == (tlVar = this.ae) && tlVar.v()) {
            ae();
        } else if (!this.oq && (drawable instanceof tl)) {
            tl tlVar2 = (tl) drawable;
            if (tlVar2.v()) {
                tlVar2.p();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av() {
        this.i.postDelayed(this.l, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void az() {
        tl tlVar;
        int i;
        int i2;
        final int i3;
        if (this.av == null || (tlVar = this.ae) == null) {
            return;
        }
        kt ktVarCh = tlVar.ch();
        m.r rVarTl = this.av.tl();
        if (rVarTl == null || ktVarCh == null) {
            return;
        }
        final int i4 = rVarTl.j;
        if (i4 < 0) {
            com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- timer fail, ke is invalid: ".concat(String.valueOf(i4)));
            return;
        }
        int[] iArr = rVarTl.up;
        final int i5 = -1;
        if (iArr == null || iArr.length < 2) {
            i = -1;
            i2 = -1;
        } else {
            i2 = iArr[0];
            i = iArr[1];
        }
        String strJ = ktVarCh.j(rVarTl.cw);
        String strJ2 = ktVarCh.j(rVarTl.r);
        try {
            i3 = Integer.parseInt(strJ);
            try {
                i5 = Integer.parseInt(strJ2);
            } catch (NumberFormatException e) {
                e = e;
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        } catch (NumberFormatException e2) {
            e = e2;
            i3 = -1;
        }
        com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- prepare timer, startS: " + i3 + ", lenS: " + i5);
        if (TextUtils.isEmpty(rVarTl.xt)) {
            com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- timer fail, id is invalid: " + rVarTl.xt);
            return;
        }
        com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- timer, id:" + rVarTl.xt);
        com.bytedance.adsdk.lottie.model.layer.m mVarCw = cw(rVarTl.xt);
        if (mVarCw != null) {
            com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- timer success");
            this.s = rVarTl.m;
            this.f8056a = rVarTl.ae;
            this.tj = mVarCw;
            this.f = i3;
            this.v = i3 - i5;
            this.x = i2;
            this.ch = i;
            StringBuilder sb = new StringBuilder();
            sb.append(this.f);
            mVarCw.j(sb.toString());
            j(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (LottieAnimationView.this.getFrame() < i4 - 1 || LottieAnimationView.this.getFrame() >= i4 + 2) {
                        return;
                    }
                    com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- enter timer point, frame: " + LottieAnimationView.this.getFrame());
                    LottieAnimationView.this.xt(this);
                    if (i3 < 0 || i5 < 0) {
                        com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- enter timer callback, NOT start timer");
                    } else {
                        com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- enter timer callback, start timer");
                        LottieAnimationView.this.av();
                    }
                    LottieAnimationView.this.ae();
                }
            });
        }
    }

    private void cw(Matrix matrix, float f, float f2, float f3, float f4) {
        matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
    }

    private void g() {
        setSaveEnabled(false);
        this.vl = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        j(0.0f, false);
        j(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        this.ae.j(Boolean.valueOf(com.bytedance.adsdk.lottie.up.g.j(getContext()) != 0.0f));
        oq();
        qv();
        jy();
    }

    private void i() {
        this.i.removeCallbacksAndMessages(null);
    }

    private void jy() {
        j(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.11
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                kt ktVarCh;
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - LottieAnimationView.this.kt;
                LottieAnimationView.this.xt(this);
                String playDelayedELExpressTimeS = LottieAnimationView.this.getPlayDelayedELExpressTimeS();
                if (!TextUtils.isEmpty(playDelayedELExpressTimeS) && (ktVarCh = LottieAnimationView.this.ae.ch()) != null) {
                    try {
                        int i = Integer.parseInt(ktVarCh.j(playDelayedELExpressTimeS)) * 1000;
                        if (LottieAnimationView.this.kt > 0) {
                            long jElapsedRealtime2 = (LottieAnimationView.this.kt + ((long) i)) - SystemClock.elapsedRealtime();
                            com.bytedance.sdk.component.utils.vl.j("TMe", "--==-- lottie delayed time: ".concat(String.valueOf(jElapsedRealtime2)));
                            if (jElapsedRealtime2 > 0) {
                                LottieAnimationView.this.ae();
                                LottieAnimationView.this.setVisibility(8);
                                if (LottieAnimationView.this.mi == null) {
                                    LottieAnimationView.this.mi = new Handler(Looper.getMainLooper());
                                }
                                LottieAnimationView.this.mi.removeCallbacksAndMessages(null);
                                LottieAnimationView.this.mi.postDelayed(new Runnable() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.11.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        com.bytedance.sdk.component.utils.vl.j("TMe", "--==-- lottie real start play");
                                        LottieAnimationView.this.setVisibility(0);
                                        LottieAnimationView.this.j();
                                        LottieAnimationView.this.j(jElapsedRealtime);
                                    }
                                }, jElapsedRealtime2);
                                return;
                            }
                        }
                    } catch (NumberFormatException e) {
                        com.bytedance.sdk.component.utils.vl.j(e);
                    }
                }
                LottieAnimationView.this.j(jElapsedRealtime);
            }
        });
    }

    private void mi() {
        boolean zUp = up();
        setImageDrawable(null);
        setImageDrawable(this.ae);
        if (zUp) {
            this.ae.ws();
        }
    }

    private void oq() {
        j(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.8
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                LottieAnimationView.this.xt(this);
                LottieAnimationView.this.az();
                LottieAnimationView.this.vl();
            }
        });
    }

    private void qv() {
        j(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Map<String, Object> map;
                int i;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float) || ((Float) animatedValue).floatValue() < 0.98f) {
                    return;
                }
                LottieAnimationView.up(LottieAnimationView.this);
                m.xt globalConfig = LottieAnimationView.this.getGlobalConfig();
                if (globalConfig != null && (i = globalConfig.r) > 0 && i > LottieAnimationView.this.w) {
                    LottieAnimationView.this.az();
                    LottieAnimationView.this.j();
                    LottieAnimationView.this.setProgress(0.0f);
                    return;
                }
                LottieAnimationView.this.xt(this);
                if (LottieAnimationView.this.h != null) {
                    if (globalConfig == null || (map = globalConfig.cw) == null) {
                        map = null;
                    }
                    LottieAnimationView.this.h.xt(map);
                }
            }
        });
    }

    private void r(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 >= f || f4 >= f2) {
            if (f3 / f4 >= f / f2) {
                float f5 = f / f3;
                matrix.preScale(f5, f5);
                matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
                return;
            } else {
                float f6 = f2 / f4;
                matrix.preScale(f6, f6);
                matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
                return;
            }
        }
        if (f3 / f4 >= f / f2) {
            float f7 = f / f3;
            matrix.preScale(f7, f7);
            matrix.postTranslate(0.0f, (f2 - (f4 * f7)) / 2.0f);
        } else {
            float f8 = f2 / f4;
            matrix.preScale(f8, f8);
            matrix.postTranslate((f - (f3 * f8)) / 2.0f, 0.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vl() {
        final m.xt globalConfig = getGlobalConfig();
        if (globalConfig == null || globalConfig.up <= 0) {
            return;
        }
        if (TextUtils.isEmpty(globalConfig.m) && globalConfig.ae == null) {
            return;
        }
        int maxFrame = globalConfig.up;
        if (maxFrame > getMaxFrame()) {
            maxFrame = (int) getMaxFrame();
        }
        final float maxFrame2 = maxFrame / getMaxFrame();
        j(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float) || ((Float) animatedValue).floatValue() < maxFrame2) {
                    return;
                }
                LottieAnimationView.this.xt(this);
                if (LottieAnimationView.this.p != null) {
                    xt xtVar = LottieAnimationView.this.p;
                    m.xt xtVar2 = globalConfig;
                    xtVar.j(xtVar2.m, xtVar2.ae);
                }
            }
        });
    }

    private void w() {
        this.av = null;
        this.ae.qv();
    }

    private void ws() {
        jy<m> jyVar = this.az;
        if (jyVar != null) {
            jyVar.xt(this.cw);
            this.az.r(this.r);
        }
    }

    private void xt(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = this.ae.getBounds().width();
        float fHeight = this.ae.getBounds().height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = AnonymousClass5.j[getScaleType().ordinal()];
        if (i == 1) {
            j(matrix, width, height, fWidth, fHeight);
        } else if (i == 2) {
            xt(matrix, width, height, fWidth, fHeight);
        } else if (i == 3) {
            cw(matrix, width, height, fWidth, fHeight);
        } else if (i == 4) {
            r(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF, rectF2);
    }

    @MainThread
    public void ae() {
        this.qv = false;
        this.ae.p();
    }

    @MainThread
    public void m() {
        this.jy.add(r.PLAY_OPTION);
        this.ae.l();
    }

    public void setMaxFrame(String str) {
        this.ae.cw(str);
    }

    public void setMinFrame(String str) {
        this.ae.xt(str);
    }

    public boolean up() {
        return this.ae.v();
    }

    private com.bytedance.adsdk.lottie.model.layer.m cw(String str) {
        com.bytedance.adsdk.lottie.model.layer.r rVarCw;
        tl tlVar = this.ae;
        if (tlVar == null || (rVarCw = tlVar.cw()) == null) {
            return null;
        }
        return j(rVarCw, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j2) {
        Map<String, Object> map;
        m.xt globalConfig = getGlobalConfig();
        if (this.h != null) {
            HashMap map2 = new HashMap();
            map2.put("duration", Long.valueOf(j2));
            if (globalConfig != null && (map = globalConfig.xt) != null && !map.isEmpty()) {
                map2.putAll(globalConfig.xt);
            }
            this.h.j(map2);
        }
    }

    public void setAnimation(String str) {
        this.tl = str;
        this.g = 0;
        setCompositionTask(xt(str));
    }

    public void cw() {
        this.ae.w();
    }

    public void r() {
        this.ae.mi();
    }

    private g j(String str) {
        tl tlVar;
        m mVarA;
        Map<String, g> mapI;
        if (TextUtils.isEmpty(str) || (tlVar = this.ae) == null || (mVarA = tlVar.a()) == null || (mapI = mVarA.i()) == null) {
            return null;
        }
        return mapI.get(str);
    }

    private void xt(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 < f && f4 < f2) {
            matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
            return;
        }
        if (f3 / f4 >= f / f2) {
            float f5 = f / f3;
            matrix.preScale(f5, f5);
            matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
        } else {
            float f6 = f2 / f4;
            matrix.preScale(f6, f6);
            matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
        }
    }

    private void j(int[][] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        try {
            int[] iArr2 = iArr[0];
            int i = iArr2[0];
            final int i2 = iArr2[1];
            if (i < 0 || i2 < 0) {
                return;
            }
            com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- inel enter, play anim, startframe: ".concat(String.valueOf(i)));
            i();
            j();
            setFrame(i);
            j(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.12
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (LottieAnimationView.this.getFrame() < i2 - 1 || LottieAnimationView.this.getFrame() >= i2 + 2) {
                        return;
                    }
                    com.bytedance.sdk.component.utils.vl.j("TMe", "--==--- inel enter, play anim end, endframe: " + i2 + ", realFrame: " + LottieAnimationView.this.getFrame());
                    LottieAnimationView.this.xt(this);
                    LottieAnimationView.this.ae();
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    private jy<m> xt(final String str) {
        if (isInEditMode()) {
            return new jy<>(new Callable<vl<m>>() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public vl<m> call() throws Exception {
                    return LottieAnimationView.this.vl ? ae.cw(LottieAnimationView.this.getContext(), str) : ae.cw(LottieAnimationView.this.getContext(), str, null);
                }
            }, true);
        }
        return this.vl ? ae.xt(getContext(), str) : ae.xt(getContext(), str, (String) null);
    }

    @MainThread
    public void xt() {
        this.jy.add(r.PLAY_OPTION);
        this.ae.ws();
    }

    public void xt(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.ae.xt(animatorUpdateListener);
    }

    private void j(String str, String str2, JSONArray jSONArray) {
        xt xtVar;
        m.cw globalEvent = getGlobalEvent();
        if (globalEvent != null && str != null) {
            if (TextUtils.isEmpty(str2) && !str.contains("CSJNO")) {
                str2 = globalEvent.j;
            }
            if ((jSONArray == null || jSONArray.length() <= 0) && !str.contains("CSJLELNO")) {
                jSONArray = globalEvent.cw;
            }
        }
        if ((!TextUtils.isEmpty(str2) || (jSONArray != null && jSONArray.length() > 0)) && (xtVar = this.p) != null) {
            xtVar.j(str2, jSONArray);
        }
    }

    public void xt(Animator.AnimatorListener animatorListener) {
        this.ae.xt(animatorListener);
    }

    private void j(m.j jVar) {
        jVar.up = com.bytedance.adsdk.lottie.up.g.j("x", jVar.j, getWidth());
        jVar.m = com.bytedance.adsdk.lottie.up.g.j("y", jVar.xt, getHeight());
        jVar.ae = com.bytedance.adsdk.lottie.up.g.j((String) null, jVar.cw, getWidth());
        jVar.tl = com.bytedance.adsdk.lottie.up.g.j((String) null, jVar.r, getHeight());
    }

    private com.bytedance.adsdk.lottie.model.layer.cw j(MotionEvent motionEvent) {
        com.bytedance.adsdk.lottie.model.layer.r rVarCw;
        tl tlVar = this.ae;
        if (tlVar == null || (rVarCw = tlVar.cw()) == null) {
            return null;
        }
        return j(rVarCw, motionEvent);
    }

    private com.bytedance.adsdk.lottie.model.layer.cw j(com.bytedance.adsdk.lottie.model.layer.r rVar, MotionEvent motionEvent) {
        com.bytedance.adsdk.lottie.model.layer.cw cwVarJ;
        for (com.bytedance.adsdk.lottie.model.layer.cw cwVar : rVar.ws()) {
            if (cwVar instanceof com.bytedance.adsdk.lottie.model.layer.r) {
                if (cwVar.oq() && cwVar.tl() > 0.0f) {
                    RectF rectF = new RectF();
                    cwVar.j(rectF, cwVar.m(), true);
                    if (rectF.width() >= 3.0f && rectF.height() >= 3.0f && (cwVarJ = j((com.bytedance.adsdk.lottie.model.layer.r) cwVar, motionEvent)) != null) {
                        return cwVarJ;
                    }
                }
            } else if (cwVar.oq() && cwVar.tl() > 0.0f) {
                RectF rectF2 = new RectF();
                tl tlVar = this.ae;
                if (tlVar != null && tlVar.tl()) {
                    cwVar.j(rectF2, cwVar.m(), true);
                    RectF rectFLa = this.ae.la();
                    if (rectFLa != null) {
                        j(rectF2, rectFLa);
                    }
                } else {
                    RectF rectF3 = new RectF();
                    cwVar.j(rectF3, cwVar.m(), true);
                    xt(rectF2, rectF3);
                }
                if (j(motionEvent, rectF2)) {
                    return cwVar;
                }
            }
        }
        return null;
    }

    private boolean j(MotionEvent motionEvent, RectF rectF) {
        if (motionEvent != null && rectF != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x >= rectF.left && x <= rectF.right && y >= rectF.top && y <= rectF.bottom) {
                return true;
            }
        }
        return false;
    }

    private void j(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = rectF2.width();
        float fHeight = rectF2.height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = AnonymousClass5.j[getScaleType().ordinal()];
        if (i == 1) {
            j(matrix, width, height, fWidth, fHeight);
        } else if (i == 2) {
            xt(matrix, width, height, fWidth, fHeight);
        } else if (i == 3) {
            cw(matrix, width, height, fWidth, fHeight);
        } else if (i == 4) {
            r(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF);
    }

    private void j(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 / f4 >= f / f2) {
            float f5 = f2 / f4;
            matrix.preScale(f5, f5);
            matrix.postTranslate(-(((f3 * f5) - f) / 2.0f), 0.0f);
        } else {
            float f6 = f / f3;
            matrix.preScale(f6, f6);
            matrix.postTranslate(0.0f, -(((f4 * f6) - f2) / 2.0f));
        }
    }

    public void j(boolean z, Context context) {
        this.ae.j(z, context);
    }

    private jy<m> j(@RawRes final int i) {
        if (isInEditMode()) {
            return new jy<>(new Callable<vl<m>>() { // from class: com.bytedance.adsdk.lottie.LottieAnimationView.13
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public vl<m> call() throws Exception {
                    return LottieAnimationView.this.vl ? ae.xt(LottieAnimationView.this.getContext(), i) : ae.xt(LottieAnimationView.this.getContext(), i, (String) null);
                }
            }, true);
        }
        return this.vl ? ae.j(getContext(), i) : ae.j(getContext(), i, (String) null);
    }

    public void j(String str, String str2) {
        j(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void j(InputStream inputStream, String str) {
        setCompositionTask(ae.j(inputStream, str));
    }

    private com.bytedance.adsdk.lottie.model.layer.m j(com.bytedance.adsdk.lottie.model.layer.r rVar, String str) {
        for (com.bytedance.adsdk.lottie.model.layer.cw cwVar : rVar.ws()) {
            if (cwVar instanceof com.bytedance.adsdk.lottie.model.layer.r) {
                com.bytedance.adsdk.lottie.model.layer.m mVarJ = j((com.bytedance.adsdk.lottie.model.layer.r) cwVar, str);
                if (mVarJ != null) {
                    return mVarJ;
                }
            } else if (TextUtils.equals(str, cwVar.qv()) && (cwVar instanceof com.bytedance.adsdk.lottie.model.layer.m)) {
                return (com.bytedance.adsdk.lottie.model.layer.m) cwVar;
            }
        }
        return null;
    }

    @MainThread
    public void j() {
        if (this.kt == 0) {
            this.kt = SystemClock.elapsedRealtime();
        }
        this.jy.add(r.PLAY_OPTION);
        this.ae.vl();
    }

    public void j(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.ae.j(animatorUpdateListener);
    }

    public void j(Animator.AnimatorListener animatorListener) {
        this.ae.j(animatorListener);
    }

    @Deprecated
    public void j(boolean z) {
        this.ae.up(z ? -1 : 0);
    }

    public Bitmap j(String str, Bitmap bitmap) {
        return this.ae.j(str, bitmap);
    }

    private void j(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f, boolean z) {
        if (z) {
            this.jy.add(r.SET_PROGRESS);
        }
        this.ae.r(f);
    }
}
