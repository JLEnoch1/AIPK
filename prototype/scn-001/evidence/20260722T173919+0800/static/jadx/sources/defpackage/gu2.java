package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes4.dex */
public class gu2 implements View.OnTouchListener, View.OnLayoutChangeListener {
    private static float A = 1.75f;
    private static float B = 1.0f;
    private static int C = 200;
    private static float z = 3.0f;
    private ImageView h;
    private GestureDetector i;
    private t60 j;
    private en2 p;
    private View.OnClickListener q;
    private View.OnLongClickListener r;
    private f s;
    private float v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Interpolator f21654a = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21655b = C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f21656c = B;
    private float d = A;
    private float e = z;
    private boolean f = true;
    private boolean g = false;
    private final Matrix k = new Matrix();
    private final Matrix l = new Matrix();
    private final Matrix m = new Matrix();
    private final RectF n = new RectF();
    private final float[] o = new float[9];
    private int t = 2;
    private int u = 2;
    private boolean w = true;
    private ImageView.ScaleType x = ImageView.ScaleType.FIT_CENTER;
    private nm2 y = new a();

    class a implements nm2 {
        a() {
        }

        @Override // defpackage.nm2
        public void onDrag(float f, float f2) {
            if (gu2.this.j.e()) {
                return;
            }
            gu2.b(gu2.this);
            gu2.this.m.postTranslate(f, f2);
            gu2.this.z();
            ViewParent parent = gu2.this.h.getParent();
            if (!gu2.this.f || gu2.this.j.e() || gu2.this.g) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((gu2.this.t == 2 || ((gu2.this.t == 0 && f >= 1.0f) || ((gu2.this.t == 1 && f <= -1.0f) || ((gu2.this.u == 0 && f2 >= 1.0f) || (gu2.this.u == 1 && f2 <= -1.0f))))) && parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // defpackage.nm2
        public void onFling(float f, float f2, float f3, float f4) {
            gu2 gu2Var = gu2.this;
            gu2Var.s = gu2Var.new f(gu2Var.h.getContext());
            f fVar = gu2.this.s;
            gu2 gu2Var2 = gu2.this;
            int iG = gu2Var2.G(gu2Var2.h);
            gu2 gu2Var3 = gu2.this;
            fVar.b(iG, gu2Var3.F(gu2Var3.h), (int) f3, (int) f4);
            gu2.this.h.post(gu2.this.s);
        }

        @Override // defpackage.nm2
        public void onScale(float f, float f2, float f3) {
            if (gu2.this.K() < gu2.this.e || f < 1.0f) {
                gu2.f(gu2.this);
                gu2.this.m.postScale(f, f, f2, f3);
                gu2.this.z();
            }
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            gu2.h(gu2.this);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (gu2.this.r != null) {
                gu2.this.r.onLongClick(gu2.this.h);
            }
        }
    }

    class c implements GestureDetector.OnDoubleTapListener {
        c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float fK = gu2.this.K();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (fK < gu2.this.I()) {
                    gu2 gu2Var = gu2.this;
                    gu2Var.g0(gu2Var.I(), x, y, true);
                } else if (fK < gu2.this.I() || fK >= gu2.this.H()) {
                    gu2 gu2Var2 = gu2.this;
                    gu2Var2.g0(gu2Var2.J(), x, y, true);
                } else {
                    gu2 gu2Var3 = gu2.this;
                    gu2Var3.g0(gu2Var3.H(), x, y, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (gu2.this.q != null) {
                gu2.this.q.onClick(gu2.this.h);
            }
            RectF rectFB = gu2.this.B();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (gu2.this.p != null) {
                gu2.this.p.onViewTap(gu2.this.h, x, y);
            }
            if (rectFB == null) {
                return false;
            }
            if (!rectFB.contains(x, y)) {
                gu2.m(gu2.this);
                return false;
            }
            rectFB.width();
            rectFB.height();
            gu2.l(gu2.this);
            return true;
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21660a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f21660a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21660a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21660a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21660a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f21661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f21662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f21663c = System.currentTimeMillis();
        private final float d;
        private final float e;

        public e(float f, float f2, float f3, float f4) {
            this.f21661a = f3;
            this.f21662b = f4;
            this.d = f;
            this.e = f2;
        }

        private float a() {
            return gu2.this.f21654a.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f21663c) * 1.0f) / gu2.this.f21655b));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fA = a();
            float f = this.d;
            gu2.this.y.onScale((f + ((this.e - f) * fA)) / gu2.this.K(), this.f21661a, this.f21662b);
            if (fA < 1.0f) {
                e00.a(gu2.this.h, this);
            }
        }
    }

    private class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OverScroller f21664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f21666c;

        public f(Context context) {
            this.f21664a = new OverScroller(context);
        }

        public void a() {
            this.f21664a.forceFinished(true);
        }

        public void b(int i, int i2, int i3, int i4) {
            int i5;
            int iRound;
            int i6;
            int iRound2;
            RectF rectFB = gu2.this.B();
            if (rectFB == null) {
                return;
            }
            int iRound3 = Math.round(-rectFB.left);
            float f = i;
            if (f < rectFB.width()) {
                iRound = Math.round(rectFB.width() - f);
                i5 = 0;
            } else {
                i5 = iRound3;
                iRound = i5;
            }
            int iRound4 = Math.round(-rectFB.top);
            float f2 = i2;
            if (f2 < rectFB.height()) {
                iRound2 = Math.round(rectFB.height() - f2);
                i6 = 0;
            } else {
                i6 = iRound4;
                iRound2 = i6;
            }
            this.f21665b = iRound3;
            this.f21666c = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.f21664a.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f21664a.isFinished() && this.f21664a.computeScrollOffset()) {
                int currX = this.f21664a.getCurrX();
                int currY = this.f21664a.getCurrY();
                gu2.this.m.postTranslate(this.f21665b - currX, this.f21666c - currY);
                gu2.this.z();
                this.f21665b = currX;
                this.f21666c = currY;
                e00.a(gu2.this.h, this);
            }
        }
    }

    public gu2(ImageView imageView) {
        this.h = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.v = 0.0f;
        this.j = new t60(imageView.getContext(), this.y);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new b());
        this.i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
    }

    private boolean A() {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        RectF rectFC = C(D());
        if (rectFC == null) {
            return false;
        }
        float fHeight = rectFC.height();
        float fWidth = rectFC.width();
        float F = F(this.h);
        float f7 = 0.0f;
        if (fHeight <= F) {
            int i = d.f21660a[this.x.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f5 = (F - fHeight) / 2.0f;
                    f6 = rectFC.top;
                } else {
                    f5 = F - fHeight;
                    f6 = rectFC.top;
                }
                f2 = f5 - f6;
            } else {
                f2 = -rectFC.top;
            }
            this.u = 2;
        } else {
            float f8 = rectFC.top;
            if (f8 > 0.0f) {
                this.u = 0;
                f2 = -f8;
            } else {
                float f9 = rectFC.bottom;
                if (f9 < F) {
                    this.u = 1;
                    f2 = F - f9;
                } else {
                    this.u = -1;
                    f2 = 0.0f;
                }
            }
        }
        float fG = G(this.h);
        if (fWidth <= fG) {
            int i2 = d.f21660a[this.x.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f3 = (fG - fWidth) / 2.0f;
                    f4 = rectFC.left;
                } else {
                    f3 = fG - fWidth;
                    f4 = rectFC.left;
                }
                f7 = f3 - f4;
            } else {
                f7 = -rectFC.left;
            }
            this.t = 2;
        } else {
            float f10 = rectFC.left;
            if (f10 > 0.0f) {
                this.t = 0;
                f7 = -f10;
            } else {
                float f11 = rectFC.right;
                if (f11 < fG) {
                    f7 = fG - f11;
                    this.t = 1;
                } else {
                    this.t = -1;
                }
            }
        }
        this.m.postTranslate(f7, f2);
        return true;
    }

    private RectF C(Matrix matrix) {
        if (this.h.getDrawable() == null) {
            return null;
        }
        this.n.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        matrix.mapRect(this.n);
        return this.n;
    }

    private Matrix D() {
        this.l.set(this.k);
        this.l.postConcat(this.m);
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int F(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int G(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    private float M(Matrix matrix, int i) {
        matrix.getValues(this.o);
        return this.o[i];
    }

    private void N() {
        this.m.reset();
        d0(this.v);
        P(D());
        A();
    }

    private void P(Matrix matrix) {
        this.h.setImageMatrix(matrix);
    }

    static /* synthetic */ dn2 b(gu2 gu2Var) {
        gu2Var.getClass();
        return null;
    }

    static /* synthetic */ zm2 f(gu2 gu2Var) {
        gu2Var.getClass();
        return null;
    }

    static /* synthetic */ an2 h(gu2 gu2Var) {
        gu2Var.getClass();
        return null;
    }

    static /* synthetic */ tm2 l(gu2 gu2Var) {
        gu2Var.getClass();
        return null;
    }

    private void l0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float fG = G(this.h);
        float F = F(this.h);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.k.reset();
        float f2 = intrinsicWidth;
        float f3 = fG / f2;
        float f4 = intrinsicHeight;
        float f5 = F / f4;
        ImageView.ScaleType scaleType = this.x;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.k.postTranslate((fG - f2) / 2.0f, (F - f4) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f3, f5);
            this.k.postScale(fMax, fMax);
            this.k.postTranslate((fG - (f2 * fMax)) / 2.0f, (F - (f4 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f3, f5));
            this.k.postScale(fMin, fMin);
            this.k.postTranslate((fG - (f2 * fMin)) / 2.0f, (F - (f4 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f2, f4);
            RectF rectF2 = new RectF(0.0f, 0.0f, fG, F);
            if (((int) this.v) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f4, f2);
            }
            int i = d.f21660a[this.x.ordinal()];
            if (i == 1) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i == 2) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i == 3) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i == 4) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        N();
    }

    static /* synthetic */ rm2 m(gu2 gu2Var) {
        gu2Var.getClass();
        return null;
    }

    private void y() {
        f fVar = this.s;
        if (fVar != null) {
            fVar.a();
            this.s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        if (A()) {
            P(D());
        }
    }

    public RectF B() {
        A();
        return C(D());
    }

    public Matrix E() {
        return this.l;
    }

    public float H() {
        return this.e;
    }

    public float I() {
        return this.d;
    }

    public float J() {
        return this.f21656c;
    }

    public float K() {
        return (float) Math.sqrt(((float) Math.pow(M(this.m, 0), 2.0d)) + ((float) Math.pow(M(this.m, 3), 2.0d)));
    }

    public ImageView.ScaleType L() {
        return this.x;
    }

    public void O(boolean z2) {
        this.f = z2;
    }

    public void Q(float f2) {
        r54.a(this.f21656c, this.d, f2);
        this.e = f2;
    }

    public void R(float f2) {
        r54.a(this.f21656c, f2, this.e);
        this.d = f2;
    }

    public void S(float f2) {
        r54.a(f2, this.d, this.e);
        this.f21656c = f2;
    }

    public void T(View.OnClickListener onClickListener) {
        this.q = onClickListener;
    }

    public void U(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.i.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void V(View.OnLongClickListener onLongClickListener) {
        this.r = onLongClickListener;
    }

    public void W(qm2 qm2Var) {
    }

    public void X(rm2 rm2Var) {
    }

    public void Y(tm2 tm2Var) {
    }

    public void Z(zm2 zm2Var) {
    }

    public void a0(an2 an2Var) {
    }

    public void b0(dn2 dn2Var) {
    }

    public void c0(en2 en2Var) {
        this.p = en2Var;
    }

    public void d0(float f2) {
        this.m.postRotate(f2 % 360.0f);
        z();
    }

    public void e0(float f2) {
        this.m.setRotate(f2 % 360.0f);
        z();
    }

    public void f0(float f2) {
        h0(f2, false);
    }

    public void g0(float f2, float f3, float f4, boolean z2) {
        if (f2 < this.f21656c || f2 > this.e) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z2) {
            this.h.post(new e(K(), f2, f3, f4));
        } else {
            this.m.setScale(f2, f2, f3, f4);
            z();
        }
    }

    public void h0(float f2, boolean z2) {
        g0(f2, this.h.getRight() / 2, this.h.getBottom() / 2, z2);
    }

    public void i0(ImageView.ScaleType scaleType) {
        if (!r54.d(scaleType) || scaleType == this.x) {
            return;
        }
        this.x = scaleType;
        update();
    }

    public void j0(int i) {
        this.f21655b = i;
    }

    public void k0(boolean z2) {
        this.w = z2;
        update();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        l0(this.h.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            boolean r0 = r10.w
            r1 = 0
            if (r0 == 0) goto Lbe
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = defpackage.r54.c(r0)
            if (r0 == 0) goto Lbe
            int r0 = r12.getAction()
            r2 = 1
            if (r0 == 0) goto L6e
            if (r0 == r2) goto L1b
            r3 = 3
            if (r0 == r3) goto L1b
            goto L7a
        L1b:
            float r0 = r10.K()
            float r3 = r10.f21656c
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L44
            android.graphics.RectF r0 = r10.B()
            if (r0 == 0) goto L7a
            gu2$e r9 = new gu2$e
            float r5 = r10.K()
            float r6 = r10.f21656c
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
            goto L6c
        L44:
            float r0 = r10.K()
            float r3 = r10.e
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L7a
            android.graphics.RectF r0 = r10.B()
            if (r0 == 0) goto L7a
            gu2$e r9 = new gu2$e
            float r5 = r10.K()
            float r6 = r10.e
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
        L6c:
            r11 = 1
            goto L7b
        L6e:
            android.view.ViewParent r11 = r11.getParent()
            if (r11 == 0) goto L77
            r11.requestDisallowInterceptTouchEvent(r2)
        L77:
            r10.y()
        L7a:
            r11 = 0
        L7b:
            t60 r0 = r10.j
            if (r0 == 0) goto Lb2
            boolean r11 = r0.e()
            t60 r0 = r10.j
            boolean r0 = r0.d()
            t60 r3 = r10.j
            boolean r3 = r3.f(r12)
            if (r11 != 0) goto L9b
            t60 r11 = r10.j
            boolean r11 = r11.e()
            if (r11 != 0) goto L9b
            r11 = 1
            goto L9c
        L9b:
            r11 = 0
        L9c:
            if (r0 != 0) goto La8
            t60 r0 = r10.j
            boolean r0 = r0.d()
            if (r0 != 0) goto La8
            r0 = 1
            goto La9
        La8:
            r0 = 0
        La9:
            if (r11 == 0) goto Lae
            if (r0 == 0) goto Lae
            r1 = 1
        Lae:
            r10.g = r1
            r1 = r3
            goto Lb3
        Lb2:
            r1 = r11
        Lb3:
            android.view.GestureDetector r11 = r10.i
            if (r11 == 0) goto Lbe
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto Lbe
            r1 = 1
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gu2.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void update() {
        if (this.w) {
            l0(this.h.getDrawable());
        } else {
            N();
        }
    }
}
