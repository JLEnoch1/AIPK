package me.relex.photodraweeview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.widget.ScrollerCompat;
import com.facebook.drawee.view.DraweeView;
import defpackage.qf0;
import defpackage.tb3;
import defpackage.vb3;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class Attacher implements IAttacher, View.OnTouchListener, OnScaleDragGestureListener {
    private tb3 i;
    private GestureDetectorCompat j;
    private c r;
    private WeakReference<DraweeView<com.facebook.drawee.generic.a>> s;
    private OnPhotoTapListener t;
    private OnViewTapListener u;
    private View.OnLongClickListener v;
    private OnScaleChangeListener w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24197a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f24198b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f24199c = new RectF();
    private final Interpolator d = new AccelerateDecelerateInterpolator();
    private float e = 1.0f;
    private float f = 1.75f;
    private float g = 3.0f;
    private long h = 200;
    private boolean k = false;
    private boolean l = true;
    private int m = 2;
    private int n = 2;
    private final Matrix o = new Matrix();
    private int p = -1;
    private int q = -1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface OrientationMode {
    }

    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            super.onLongPress(motionEvent);
            if (Attacher.this.v != null) {
                Attacher.this.v.onLongClick(Attacher.this.n());
            }
        }
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f24201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f24202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f24203c = System.currentTimeMillis();
        private final float d;
        private final float e;

        public b(float f, float f2, float f3, float f4) {
            this.f24201a = f3;
            this.f24202b = f4;
            this.d = f;
            this.e = f2;
        }

        private float a() {
            return Attacher.this.d.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f24203c) * 1.0f) / Attacher.this.h));
        }

        @Override // java.lang.Runnable
        public void run() {
            DraweeView<com.facebook.drawee.generic.a> draweeViewN = Attacher.this.n();
            if (draweeViewN == null) {
                return;
            }
            float fA = a();
            float f = this.d;
            Attacher.this.onScale((f + ((this.e - f) * fA)) / Attacher.this.getScale(), this.f24201a, this.f24202b);
            if (fA < 1.0f) {
                Attacher.this.s(draweeViewN, this);
            }
        }
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ScrollerCompat f24204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f24205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f24206c;

        public c(Context context) {
            this.f24204a = ScrollerCompat.create(context);
        }

        public void a() {
            this.f24204a.abortAnimation();
        }

        public void b(int i, int i2, int i3, int i4) {
            int i5;
            int iRound;
            int i6;
            int iRound2;
            RectF rectFK = Attacher.this.k();
            if (rectFK == null) {
                return;
            }
            int iRound3 = Math.round(-rectFK.left);
            float f = i;
            if (f < rectFK.width()) {
                iRound = Math.round(rectFK.width() - f);
                i5 = 0;
            } else {
                i5 = iRound3;
                iRound = i5;
            }
            int iRound4 = Math.round(-rectFK.top);
            float f2 = i2;
            if (f2 < rectFK.height()) {
                iRound2 = Math.round(rectFK.height() - f2);
                i6 = 0;
            } else {
                i6 = iRound4;
                iRound2 = i6;
            }
            this.f24205b = iRound3;
            this.f24206c = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.f24204a.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            DraweeView<com.facebook.drawee.generic.a> draweeViewN;
            if (this.f24204a.isFinished() || (draweeViewN = Attacher.this.n()) == null || !this.f24204a.computeScrollOffset()) {
                return;
            }
            int currX = this.f24204a.getCurrX();
            int currY = this.f24204a.getCurrY();
            Attacher.this.o.postTranslate(this.f24205b - currX, this.f24206c - currY);
            draweeViewN.invalidate();
            this.f24205b = currX;
            this.f24206c = currY;
            Attacher.this.s(draweeViewN, this);
        }
    }

    public Attacher(DraweeView<com.facebook.drawee.generic.a> draweeView) {
        this.s = new WeakReference<>(draweeView);
        ((com.facebook.drawee.generic.a) draweeView.getHierarchy()).q(vb3.b.f27045c);
        draweeView.setOnTouchListener(this);
        this.i = new tb3(draweeView.getContext(), this);
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(draweeView.getContext(), new a());
        this.j = gestureDetectorCompat;
        gestureDetectorCompat.setOnDoubleTapListener(new qf0(this));
    }

    private void f() {
        c cVar = this.r;
        if (cVar != null) {
            cVar.a();
            this.r = null;
        }
    }

    private void i() {
        RectF rectFK;
        DraweeView<com.facebook.drawee.generic.a> draweeViewN = n();
        if (draweeViewN == null || getScale() >= this.e || (rectFK = k()) == null) {
            return;
        }
        draweeViewN.post(new b(getScale(), this.e, rectFK.centerX(), rectFK.centerY()));
    }

    private static void j(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("MinZoom has to be less than MidZoom");
        }
        if (f2 >= f3) {
            throw new IllegalArgumentException("MidZoom has to be less than MaxZoom");
        }
    }

    private RectF l(Matrix matrix) {
        DraweeView<com.facebook.drawee.generic.a> draweeViewN = n();
        if (draweeViewN == null) {
            return null;
        }
        int i = this.q;
        if (i == -1 && this.p == -1) {
            return null;
        }
        this.f24199c.set(0.0f, 0.0f, i, this.p);
        ((com.facebook.drawee.generic.a) draweeViewN.getHierarchy()).l(this.f24199c);
        matrix.mapRect(this.f24199c);
        return this.f24199c;
    }

    private float o(Matrix matrix, int i) {
        matrix.getValues(this.f24198b);
        return this.f24198b[i];
    }

    private int p() {
        DraweeView<com.facebook.drawee.generic.a> draweeViewN = n();
        if (draweeViewN != null) {
            return (draweeViewN.getHeight() - draweeViewN.getPaddingTop()) - draweeViewN.getPaddingBottom();
        }
        return 0;
    }

    private int q() {
        DraweeView<com.facebook.drawee.generic.a> draweeViewN = n();
        if (draweeViewN != null) {
            return (draweeViewN.getWidth() - draweeViewN.getPaddingLeft()) - draweeViewN.getPaddingRight();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    private void t() {
        this.o.reset();
        h();
        DraweeView<com.facebook.drawee.generic.a> draweeViewN = n();
        if (draweeViewN != null) {
            draweeViewN.invalidate();
        }
    }

    private void u() {
        if (this.q == -1 && this.p == -1) {
            return;
        }
        t();
    }

    public void g() {
        DraweeView<com.facebook.drawee.generic.a> draweeViewN = n();
        if (draweeViewN != null && h()) {
            draweeViewN.invalidate();
        }
    }

    @Override // me.relex.photodraweeview.IAttacher
    public float getMaximumScale() {
        return this.g;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public float getMediumScale() {
        return this.f;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public float getMinimumScale() {
        return this.e;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public OnPhotoTapListener getOnPhotoTapListener() {
        return this.t;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public OnViewTapListener getOnViewTapListener() {
        return this.u;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(o(this.o, 0), 2.0d)) + ((float) Math.pow(o(this.o, 3), 2.0d)));
    }

    public boolean h() {
        float f;
        RectF rectFL = l(m());
        if (rectFL == null) {
            return false;
        }
        float fHeight = rectFL.height();
        float fWidth = rectFL.width();
        float fP = p();
        float f2 = 0.0f;
        if (fHeight <= fP) {
            f = ((fP - fHeight) / 2.0f) - rectFL.top;
            this.n = 2;
        } else {
            float f3 = rectFL.top;
            if (f3 > 0.0f) {
                f = -f3;
                this.n = 0;
            } else {
                float f4 = rectFL.bottom;
                if (f4 < fP) {
                    f = fP - f4;
                    this.n = 1;
                } else {
                    this.n = -1;
                    f = 0.0f;
                }
            }
        }
        float fQ = q();
        if (fWidth <= fQ) {
            f2 = ((fQ - fWidth) / 2.0f) - rectFL.left;
            this.m = 2;
        } else {
            float f5 = rectFL.left;
            if (f5 > 0.0f) {
                f2 = -f5;
                this.m = 0;
            } else {
                float f6 = rectFL.right;
                if (f6 < fQ) {
                    f2 = fQ - f6;
                    this.m = 1;
                } else {
                    this.m = -1;
                }
            }
        }
        this.o.postTranslate(f2, f);
        return true;
    }

    public RectF k() {
        h();
        return l(m());
    }

    public Matrix m() {
        return this.o;
    }

    @Nullable
    public DraweeView<com.facebook.drawee.generic.a> n() {
        return this.s.get();
    }

    @Override // me.relex.photodraweeview.OnScaleDragGestureListener
    public void onDrag(float f, float f2) {
        int i;
        DraweeView<com.facebook.drawee.generic.a> draweeViewN = n();
        if (draweeViewN == null || this.i.d()) {
            return;
        }
        this.o.postTranslate(f, f2);
        g();
        ViewParent parent = draweeViewN.getParent();
        if (parent == null) {
            return;
        }
        if (!this.l || this.i.d() || this.k) {
            parent.requestDisallowInterceptTouchEvent(true);
            return;
        }
        int i2 = this.f24197a;
        if (i2 == 0 && ((i = this.m) == 2 || ((i == 0 && f >= 1.0f) || (i == 1 && f <= -1.0f)))) {
            parent.requestDisallowInterceptTouchEvent(false);
            return;
        }
        if (i2 == 1) {
            int i3 = this.n;
            if (i3 == 2 || ((i3 == 0 && f2 >= 1.0f) || (i3 == 1 && f2 <= -1.0f))) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }
    }

    @Override // me.relex.photodraweeview.OnScaleDragGestureListener
    public void onFling(float f, float f2, float f3, float f4) {
        DraweeView<com.facebook.drawee.generic.a> draweeViewN = n();
        if (draweeViewN == null) {
            return;
        }
        c cVar = new c(draweeViewN.getContext());
        this.r = cVar;
        cVar.b(q(), p(), (int) f3, (int) f4);
        draweeViewN.post(this.r);
    }

    @Override // me.relex.photodraweeview.OnScaleDragGestureListener
    public void onScale(float f, float f2, float f3) {
        if (getScale() < this.g || f < 1.0f) {
            OnScaleChangeListener onScaleChangeListener = this.w;
            if (onScaleChangeListener != null) {
                onScaleChangeListener.onScaleChange(f, f2, f3);
            }
            this.o.postScale(f, f, f2, f3);
            g();
        }
    }

    @Override // me.relex.photodraweeview.OnScaleDragGestureListener
    public void onScaleEnd() {
        i();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ViewParent parent;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        boolean z = false;
        if (actionMasked == 0) {
            ViewParent parent2 = view.getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
            f();
        } else if ((actionMasked == 1 || actionMasked == 3) && (parent = view.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        boolean zD = this.i.d();
        boolean zC = this.i.c();
        boolean zG = this.i.g(motionEvent);
        boolean z2 = (zD || this.i.d()) ? false : true;
        boolean z3 = (zC || this.i.c()) ? false : true;
        if (z2 && z3) {
            z = true;
        }
        this.k = z;
        if (this.j.onTouchEvent(motionEvent)) {
            return true;
        }
        return zG;
    }

    protected void r() {
        f();
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.l = z;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setMaximumScale(float f) {
        j(this.e, this.f, f);
        this.g = f;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setMediumScale(float f) {
        j(this.e, f, this.g);
        this.f = f;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setMinimumScale(float f) {
        j(f, this.f, this.g);
        this.e = f;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        if (onDoubleTapListener != null) {
            this.j.setOnDoubleTapListener(onDoubleTapListener);
        } else {
            this.j.setOnDoubleTapListener(new qf0(this));
        }
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.v = onLongClickListener;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setOnPhotoTapListener(OnPhotoTapListener onPhotoTapListener) {
        this.t = onPhotoTapListener;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setOnScaleChangeListener(OnScaleChangeListener onScaleChangeListener) {
        this.w = onScaleChangeListener;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setOnViewTapListener(OnViewTapListener onViewTapListener) {
        this.u = onViewTapListener;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setOrientation(int i) {
        this.f24197a = i;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setScale(float f) {
        setScale(f, false);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setZoomTransitionDuration(long j) {
        if (j < 0) {
            j = 200;
        }
        this.h = j;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void update(int i, int i2) {
        this.q = i;
        this.p = i2;
        u();
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setScale(float f, boolean z) {
        if (n() != null) {
            setScale(f, r0.getRight() / 2, r0.getBottom() / 2, z);
        }
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setScale(float f, float f2, float f3, boolean z) {
        DraweeView<com.facebook.drawee.generic.a> draweeViewN = n();
        if (draweeViewN == null || f < this.e || f > this.g) {
            return;
        }
        if (z) {
            draweeViewN.post(new b(getScale(), f, f2, f3));
        } else {
            this.o.setScale(f, f, f2, f3);
            g();
        }
    }
}
