package w0;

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

/* JADX INFO: loaded from: classes.dex */
public class m implements View.OnTouchListener, View.OnLayoutChangeListener {
    private static float A = 3.0f;
    private static float B = 1.75f;
    private static float C = 1.0f;
    private static int D = 200;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f14152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private GestureDetector f14153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private w0.b f14154k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f14160q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f14161r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnLongClickListener f14162s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private f f14163t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f14166w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Interpolator f14145b = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14146c = D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f14147d = C;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f14148e = B;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f14149f = A;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14150g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14151h = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Matrix f14155l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Matrix f14156m = new Matrix();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Matrix f14157n = new Matrix();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final RectF f14158o = new RectF();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float[] f14159p = new float[9];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f14164u = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f14165v = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14167x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ImageView.ScaleType f14168y = ImageView.ScaleType.FIT_CENTER;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private w0.d f14169z = new a();

    class a implements w0.d {
        a() {
        }

        @Override // w0.d
        public void a(float f6, float f7, float f8) {
            if (m.this.K() < m.this.f14149f || f6 < 1.0f) {
                m.f(m.this);
                m.this.f14157n.postScale(f6, f6, f7, f8);
                m.this.z();
            }
        }

        @Override // w0.d
        public void b(float f6, float f7) {
            if (m.this.f14154k.e()) {
                return;
            }
            m.b(m.this);
            m.this.f14157n.postTranslate(f6, f7);
            m.this.z();
            ViewParent parent = m.this.f14152i.getParent();
            if (!m.this.f14150g || m.this.f14154k.e() || m.this.f14151h) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((m.this.f14164u == 2 || ((m.this.f14164u == 0 && f6 >= 1.0f) || ((m.this.f14164u == 1 && f6 <= -1.0f) || ((m.this.f14165v == 0 && f7 >= 1.0f) || (m.this.f14165v == 1 && f7 <= -1.0f))))) && parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // w0.d
        public void c(float f6, float f7, float f8, float f9) {
            m mVar = m.this;
            mVar.f14163t = mVar.new f(mVar.f14152i.getContext());
            f fVar = m.this.f14163t;
            m mVar2 = m.this;
            int iG = mVar2.G(mVar2.f14152i);
            m mVar3 = m.this;
            fVar.b(iG, mVar3.F(mVar3.f14152i), (int) f8, (int) f9);
            m.this.f14152i.post(m.this.f14163t);
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
            m.h(m.this);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (m.this.f14162s != null) {
                m.this.f14162s.onLongClick(m.this.f14152i);
            }
        }
    }

    class c implements GestureDetector.OnDoubleTapListener {
        c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            m mVar;
            float fJ;
            try {
                float fK = m.this.K();
                float x5 = motionEvent.getX();
                float y5 = motionEvent.getY();
                if (fK < m.this.I()) {
                    mVar = m.this;
                    fJ = mVar.I();
                } else if (fK < m.this.I() || fK >= m.this.H()) {
                    mVar = m.this;
                    fJ = mVar.J();
                } else {
                    mVar = m.this;
                    fJ = mVar.H();
                }
                mVar.g0(fJ, x5, y5, true);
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
            if (m.this.f14161r != null) {
                m.this.f14161r.onClick(m.this.f14152i);
            }
            RectF rectFB = m.this.B();
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            m.j(m.this);
            if (rectFB == null) {
                return false;
            }
            if (!rectFB.contains(x5, y5)) {
                m.m(m.this);
                return false;
            }
            float fWidth = (x5 - rectFB.left) / rectFB.width();
            float fHeight = (y5 - rectFB.top) / rectFB.height();
            if (m.this.f14160q == null) {
                return true;
            }
            m.this.f14160q.a(m.this.f14152i, fWidth, fHeight);
            return true;
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14173a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f14173a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14173a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14173a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14173a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f14174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f14175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f14176c = System.currentTimeMillis();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f14177d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f14178e;

        public e(float f6, float f7, float f8, float f9) {
            this.f14174a = f8;
            this.f14175b = f9;
            this.f14177d = f6;
            this.f14178e = f7;
        }

        private float a() {
            return m.this.f14145b.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f14176c) * 1.0f) / m.this.f14146c));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fA = a();
            float f6 = this.f14177d;
            m.this.f14169z.a((f6 + ((this.f14178e - f6) * fA)) / m.this.K(), this.f14174a, this.f14175b);
            if (fA < 1.0f) {
                w0.a.a(m.this.f14152i, this);
            }
        }
    }

    private class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OverScroller f14180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14182c;

        public f(Context context) {
            this.f14180a = new OverScroller(context);
        }

        public void a() {
            this.f14180a.forceFinished(true);
        }

        public void b(int i6, int i7, int i8, int i9) {
            int i10;
            int iRound;
            int i11;
            int iRound2;
            RectF rectFB = m.this.B();
            if (rectFB == null) {
                return;
            }
            int iRound3 = Math.round(-rectFB.left);
            float f6 = i6;
            if (f6 < rectFB.width()) {
                iRound = Math.round(rectFB.width() - f6);
                i10 = 0;
            } else {
                i10 = iRound3;
                iRound = i10;
            }
            int iRound4 = Math.round(-rectFB.top);
            float f7 = i7;
            if (f7 < rectFB.height()) {
                iRound2 = Math.round(rectFB.height() - f7);
                i11 = 0;
            } else {
                i11 = iRound4;
                iRound2 = i11;
            }
            this.f14181b = iRound3;
            this.f14182c = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.f14180a.fling(iRound3, iRound4, i8, i9, i10, iRound, i11, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f14180a.isFinished() && this.f14180a.computeScrollOffset()) {
                int currX = this.f14180a.getCurrX();
                int currY = this.f14180a.getCurrY();
                m.this.f14157n.postTranslate(this.f14181b - currX, this.f14182c - currY);
                m.this.z();
                this.f14181b = currX;
                this.f14182c = currY;
                w0.a.a(m.this.f14152i, this);
            }
        }
    }

    public m(ImageView imageView) {
        this.f14152i = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f14166w = 0.0f;
        this.f14154k = new w0.b(imageView.getContext(), this.f14169z);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new b());
        this.f14153j = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
    }

    private boolean A() {
        float f6;
        RectF rectFC = C(D());
        if (rectFC == null) {
            return false;
        }
        float fHeight = rectFC.height();
        float fWidth = rectFC.width();
        float F = F(this.f14152i);
        float f7 = 0.0f;
        if (fHeight <= F) {
            int i6 = d.f14173a[this.f14168y.ordinal()];
            if (i6 != 2) {
                float f8 = F - fHeight;
                if (i6 != 3) {
                    f8 /= 2.0f;
                }
                f6 = f8 - rectFC.top;
            } else {
                f6 = -rectFC.top;
            }
            this.f14165v = 2;
        } else {
            float f9 = rectFC.top;
            if (f9 > 0.0f) {
                this.f14165v = 0;
                f6 = -f9;
            } else {
                float f10 = rectFC.bottom;
                if (f10 < F) {
                    this.f14165v = 1;
                    f6 = F - f10;
                } else {
                    this.f14165v = -1;
                    f6 = 0.0f;
                }
            }
        }
        float fG = G(this.f14152i);
        if (fWidth <= fG) {
            int i7 = d.f14173a[this.f14168y.ordinal()];
            if (i7 != 2) {
                float f11 = fG - fWidth;
                if (i7 != 3) {
                    f11 /= 2.0f;
                }
                f7 = f11 - rectFC.left;
            } else {
                f7 = -rectFC.left;
            }
            this.f14164u = 2;
        } else {
            float f12 = rectFC.left;
            if (f12 > 0.0f) {
                this.f14164u = 0;
                f7 = -f12;
            } else {
                float f13 = rectFC.right;
                if (f13 < fG) {
                    f7 = fG - f13;
                    this.f14164u = 1;
                } else {
                    this.f14164u = -1;
                }
            }
        }
        this.f14157n.postTranslate(f7, f6);
        return true;
    }

    private RectF C(Matrix matrix) {
        if (this.f14152i.getDrawable() == null) {
            return null;
        }
        this.f14158o.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        matrix.mapRect(this.f14158o);
        return this.f14158o;
    }

    private Matrix D() {
        this.f14156m.set(this.f14155l);
        this.f14156m.postConcat(this.f14157n);
        return this.f14156m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int F(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int G(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    private float M(Matrix matrix, int i6) {
        matrix.getValues(this.f14159p);
        return this.f14159p[i6];
    }

    private void N() {
        this.f14157n.reset();
        d0(this.f14166w);
        P(D());
        A();
    }

    private void P(Matrix matrix) {
        this.f14152i.setImageMatrix(matrix);
    }

    static /* synthetic */ j b(m mVar) {
        mVar.getClass();
        return null;
    }

    static /* synthetic */ h f(m mVar) {
        mVar.getClass();
        return null;
    }

    static /* synthetic */ i h(m mVar) {
        mVar.getClass();
        return null;
    }

    static /* synthetic */ k j(m mVar) {
        mVar.getClass();
        return null;
    }

    static /* synthetic */ w0.f m(m mVar) {
        mVar.getClass();
        return null;
    }

    private void m0(Drawable drawable) {
        Matrix matrix;
        Matrix.ScaleToFit scaleToFit;
        float fMin;
        if (drawable == null) {
            return;
        }
        float fG = G(this.f14152i);
        float F = F(this.f14152i);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f14155l.reset();
        float f6 = intrinsicWidth;
        float f7 = fG / f6;
        float f8 = intrinsicHeight;
        float f9 = F / f8;
        ImageView.ScaleType scaleType = this.f14168y;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.f14155l.postTranslate((fG - f6) / 2.0f, (F - f8) / 2.0f);
        } else {
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                fMin = Math.max(f7, f9);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                fMin = Math.min(1.0f, Math.min(f7, f9));
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f6, f8);
                RectF rectF2 = new RectF(0.0f, 0.0f, fG, F);
                if (((int) this.f14166w) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f8, f6);
                }
                int i6 = d.f14173a[this.f14168y.ordinal()];
                if (i6 == 1) {
                    matrix = this.f14155l;
                    scaleToFit = Matrix.ScaleToFit.CENTER;
                } else if (i6 == 2) {
                    matrix = this.f14155l;
                    scaleToFit = Matrix.ScaleToFit.START;
                } else if (i6 == 3) {
                    matrix = this.f14155l;
                    scaleToFit = Matrix.ScaleToFit.END;
                } else if (i6 == 4) {
                    matrix = this.f14155l;
                    scaleToFit = Matrix.ScaleToFit.FILL;
                }
                matrix.setRectToRect(rectF, rectF2, scaleToFit);
            }
            this.f14155l.postScale(fMin, fMin);
            this.f14155l.postTranslate((fG - (f6 * fMin)) / 2.0f, (F - (f8 * fMin)) / 2.0f);
        }
        N();
    }

    private void y() {
        f fVar = this.f14163t;
        if (fVar != null) {
            fVar.a();
            this.f14163t = null;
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
        return this.f14156m;
    }

    public float H() {
        return this.f14149f;
    }

    public float I() {
        return this.f14148e;
    }

    public float J() {
        return this.f14147d;
    }

    public float K() {
        return (float) Math.sqrt(((float) Math.pow(M(this.f14157n, 0), 2.0d)) + ((float) Math.pow(M(this.f14157n, 3), 2.0d)));
    }

    public ImageView.ScaleType L() {
        return this.f14168y;
    }

    public void O(boolean z5) {
        this.f14150g = z5;
    }

    public void Q(float f6) {
        n.a(this.f14147d, this.f14148e, f6);
        this.f14149f = f6;
    }

    public void R(float f6) {
        n.a(this.f14147d, f6, this.f14149f);
        this.f14148e = f6;
    }

    public void S(float f6) {
        n.a(f6, this.f14148e, this.f14149f);
        this.f14147d = f6;
    }

    public void T(View.OnClickListener onClickListener) {
        this.f14161r = onClickListener;
    }

    public void U(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f14153j.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void V(View.OnLongClickListener onLongClickListener) {
        this.f14162s = onLongClickListener;
    }

    public void W(w0.e eVar) {
    }

    public void X(w0.f fVar) {
    }

    public void Y(g gVar) {
        this.f14160q = gVar;
    }

    public void Z(h hVar) {
    }

    public void a0(i iVar) {
    }

    public void b0(j jVar) {
    }

    public void c0(k kVar) {
    }

    public void d0(float f6) {
        this.f14157n.postRotate(f6 % 360.0f);
        z();
    }

    public void e0(float f6) {
        this.f14157n.setRotate(f6 % 360.0f);
        z();
    }

    public void f0(float f6) {
        h0(f6, false);
    }

    public void g0(float f6, float f7, float f8, boolean z5) {
        if (f6 < this.f14147d || f6 > this.f14149f) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z5) {
            this.f14152i.post(new e(K(), f6, f7, f8));
        } else {
            this.f14157n.setScale(f6, f6, f7, f8);
            z();
        }
    }

    public void h0(float f6, boolean z5) {
        g0(f6, this.f14152i.getRight() / 2, this.f14152i.getBottom() / 2, z5);
    }

    public void i0(ImageView.ScaleType scaleType) {
        if (!n.d(scaleType) || scaleType == this.f14168y) {
            return;
        }
        this.f14168y = scaleType;
        l0();
    }

    public void j0(int i6) {
        this.f14146c = i6;
    }

    public void k0(boolean z5) {
        this.f14167x = z5;
        l0();
    }

    public void l0() {
        if (this.f14167x) {
            m0(this.f14152i.getDrawable());
        } else {
            N();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        if (i6 == i10 && i7 == i11 && i8 == i12 && i9 == i13) {
            return;
        }
        m0(this.f14152i.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00af  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z5;
        w0.b bVar;
        boolean z6;
        GestureDetector gestureDetector;
        RectF rectFB;
        e eVar;
        boolean z7 = false;
        if (!this.f14167x || !n.c((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (K() < this.f14147d) {
                    RectF rectFB2 = B();
                    if (rectFB2 != null) {
                        eVar = new e(K(), this.f14147d, rectFB2.centerX(), rectFB2.centerY());
                        view.post(eVar);
                        z5 = true;
                    }
                } else if (K() > this.f14149f && (rectFB = B()) != null) {
                    eVar = new e(K(), this.f14149f, rectFB.centerX(), rectFB.centerY());
                    view.post(eVar);
                    z5 = true;
                }
            }
            bVar = this.f14154k;
            if (bVar == null) {
                boolean zE = bVar.e();
                boolean zD = this.f14154k.d();
                boolean zF = this.f14154k.f(motionEvent);
                boolean z8 = (zE || this.f14154k.e()) ? false : true;
                boolean z9 = (zD || this.f14154k.d()) ? false : true;
                if (z8 && z9) {
                    z7 = true;
                }
                this.f14151h = z7;
                z6 = zF;
            } else {
                z6 = z5;
            }
            gestureDetector = this.f14153j;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        y();
        z5 = false;
        bVar = this.f14154k;
        if (bVar == null) {
        }
        gestureDetector = this.f14153j;
        return gestureDetector == null ? z6 : z6;
    }
}
