package me.imid.swipebacklayout.lib;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Interpolator f12240w = new InterpolatorC0195a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12242b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f12244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f12245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f12246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f12247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f12248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f12249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f12250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f12251k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f12252l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f12253m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f12254n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12255o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12256p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Scroller f12257q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c f12258r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f12259s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f12260t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ViewGroup f12261u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12243c = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f12262v = new b();

    /* JADX INFO: renamed from: me.imid.swipebacklayout.lib.a$a, reason: collision with other inner class name */
    class InterpolatorC0195a implements Interpolator {
        InterpolatorC0195a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7 = f6 - 1.0f;
            return (f7 * f7 * f7 * f7 * f7) + 1.0f;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.E(0);
        }
    }

    public static abstract class c {
        public abstract int a(View view, int i6, int i7);

        public abstract int b(View view, int i6, int i7);

        public int c(int i6) {
            return i6;
        }

        public abstract int d(View view);

        public abstract int e(View view);

        public void f(int i6, int i7) {
        }

        public boolean g(int i6) {
            return false;
        }

        public void h(int i6, int i7) {
        }

        public void i(View view, int i6) {
        }

        public void j(int i6) {
        }

        public void k(View view, int i6, int i7, int i8, int i9) {
        }

        public abstract void l(View view, float f6, float f7);

        public abstract boolean m(View view, int i6);
    }

    private a(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f12261u = viewGroup;
        this.f12258r = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f12255o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f12242b = viewConfiguration.getScaledTouchSlop();
        this.f12253m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f12254n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f12257q = new Scroller(context, f12240w);
    }

    private void A() {
        this.f12252l.computeCurrentVelocity(1000, this.f12253m);
        n(f(this.f12252l.getXVelocity(this.f12243c), this.f12254n, this.f12253m), f(this.f12252l.getYVelocity(this.f12243c), this.f12254n, this.f12253m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [me.imid.swipebacklayout.lib.a$c] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void B(float f6, float f7, int i6) {
        boolean zC = c(f6, f7, i6, 1);
        ?? r02 = zC;
        if (c(f7, f6, i6, 4)) {
            r02 = (zC ? 1 : 0) | 4;
        }
        ?? r03 = r02;
        if (c(f6, f7, i6, 2)) {
            r03 = (r02 == true ? 1 : 0) | 2;
        }
        ?? r04 = r03;
        if (c(f7, f6, i6, 8)) {
            r04 = (r03 == true ? 1 : 0) | 8;
        }
        if (r04 != 0) {
            int[] iArr = this.f12249i;
            iArr[i6] = iArr[i6] | r04;
            this.f12258r.f(r04, i6);
        }
    }

    private void C(float f6, float f7, int i6) {
        q(i6);
        float[] fArr = this.f12244d;
        this.f12246f[i6] = f6;
        fArr[i6] = f6;
        float[] fArr2 = this.f12245e;
        this.f12247g[i6] = f7;
        fArr2[i6] = f7;
        this.f12248h[i6] = t((int) f6, (int) f7);
        this.f12251k |= 1 << i6;
    }

    private void D(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i6 = 0; i6 < pointerCount; i6++) {
            int pointerId = motionEvent.getPointerId(i6);
            float x5 = motionEvent.getX(i6);
            float y5 = motionEvent.getY(i6);
            this.f12246f[pointerId] = x5;
            this.f12247g[pointerId] = y5;
        }
    }

    private boolean c(float f6, float f7, int i6, int i7) {
        float fAbs = Math.abs(f6);
        float fAbs2 = Math.abs(f7);
        if ((this.f12248h[i6] & i7) != i7 || (this.f12256p & i7) == 0 || (this.f12250j[i6] & i7) == i7 || (this.f12249i[i6] & i7) == i7) {
            return false;
        }
        int i8 = this.f12242b;
        if (fAbs <= i8 && fAbs2 <= i8) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || !this.f12258r.g(i7)) {
            return (this.f12249i[i6] & i7) == 0 && fAbs > ((float) this.f12242b);
        }
        int[] iArr = this.f12250j;
        iArr[i6] = iArr[i6] | i7;
        return false;
    }

    private boolean e(View view, float f6, float f7) {
        if (view == null) {
            return false;
        }
        boolean z5 = this.f12258r.d(view) > 0;
        boolean z6 = this.f12258r.e(view) > 0;
        if (!z5 || !z6) {
            return z5 ? Math.abs(f6) > ((float) this.f12242b) : z6 && Math.abs(f7) > ((float) this.f12242b);
        }
        float f8 = (f6 * f6) + (f7 * f7);
        int i6 = this.f12242b;
        return f8 > ((float) (i6 * i6));
    }

    private float f(float f6, float f7, float f8) {
        float fAbs = Math.abs(f6);
        if (fAbs < f7) {
            return 0.0f;
        }
        return fAbs > f8 ? f6 > 0.0f ? f8 : -f8 : f6;
    }

    private int g(int i6, int i7, int i8) {
        int iAbs = Math.abs(i6);
        if (iAbs < i7) {
            return 0;
        }
        return iAbs > i8 ? i6 > 0 ? i8 : -i8 : i6;
    }

    private void h() {
        float[] fArr = this.f12244d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f12245e, 0.0f);
        Arrays.fill(this.f12246f, 0.0f);
        Arrays.fill(this.f12247g, 0.0f);
        Arrays.fill(this.f12248h, 0);
        Arrays.fill(this.f12249i, 0);
        Arrays.fill(this.f12250j, 0);
        this.f12251k = 0;
    }

    private void i(int i6) {
        float[] fArr = this.f12244d;
        if (fArr == null) {
            return;
        }
        fArr[i6] = 0.0f;
        this.f12245e[i6] = 0.0f;
        this.f12246f[i6] = 0.0f;
        this.f12247g[i6] = 0.0f;
        this.f12248h[i6] = 0;
        this.f12249i[i6] = 0;
        this.f12250j[i6] = 0;
        this.f12251k = (~(1 << i6)) & this.f12251k;
    }

    private int j(int i6, int i7, int i8) {
        if (i6 == 0) {
            return 0;
        }
        int width = this.f12261u.getWidth();
        float f6 = width / 2;
        float fO = f6 + (o(Math.min(1.0f, Math.abs(i6) / width)) * f6);
        int iAbs = Math.abs(i7);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fO / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i6) / i8) + 1.0f) * 256.0f), 600);
    }

    private int k(View view, int i6, int i7, int i8, int i9) {
        float f6;
        float f7;
        float f8;
        float f9;
        int iG = g(i8, (int) this.f12254n, (int) this.f12253m);
        int iG2 = g(i9, (int) this.f12254n, (int) this.f12253m);
        int iAbs = Math.abs(i6);
        int iAbs2 = Math.abs(i7);
        int iAbs3 = Math.abs(iG);
        int iAbs4 = Math.abs(iG2);
        int i10 = iAbs3 + iAbs4;
        int i11 = iAbs + iAbs2;
        if (iG != 0) {
            f6 = iAbs3;
            f7 = i10;
        } else {
            f6 = iAbs;
            f7 = i11;
        }
        float f10 = f6 / f7;
        if (iG2 != 0) {
            f8 = iAbs4;
            f9 = i10;
        } else {
            f8 = iAbs2;
            f9 = i11;
        }
        return (int) ((j(i6, iG, this.f12258r.d(view)) * f10) + (j(i7, iG2, this.f12258r.e(view)) * (f8 / f9)));
    }

    public static a m(ViewGroup viewGroup, c cVar) {
        return new a(viewGroup.getContext(), viewGroup, cVar);
    }

    private void n(float f6, float f7) {
        this.f12260t = true;
        this.f12258r.l(this.f12259s, f6, f7);
        this.f12260t = false;
        if (this.f12241a == 1) {
            E(0);
        }
    }

    private float o(float f6) {
        return (float) Math.sin((float) (((double) (f6 - 0.5f)) * 0.4712389167638204d));
    }

    private void p(int i6, int i7, int i8, int i9) {
        int left = this.f12259s.getLeft();
        int top = this.f12259s.getTop();
        if (i8 != 0) {
            i6 = this.f12258r.a(this.f12259s, i6, i8);
            this.f12259s.offsetLeftAndRight(i6 - left);
        }
        int i10 = i6;
        if (i9 != 0) {
            i7 = this.f12258r.b(this.f12259s, i7, i9);
            this.f12259s.offsetTopAndBottom(i7 - top);
        }
        int i11 = i7;
        if (i8 == 0 && i9 == 0) {
            return;
        }
        this.f12258r.k(this.f12259s, i10, i11, i10 - left, i11 - top);
    }

    private void q(int i6) {
        float[] fArr = this.f12244d;
        if (fArr == null || fArr.length <= i6) {
            int i7 = i6 + 1;
            float[] fArr2 = new float[i7];
            float[] fArr3 = new float[i7];
            float[] fArr4 = new float[i7];
            float[] fArr5 = new float[i7];
            int[] iArr = new int[i7];
            int[] iArr2 = new int[i7];
            int[] iArr3 = new int[i7];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f12245e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f12246f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f12247g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f12248h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f12249i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f12250j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f12244d = fArr2;
            this.f12245e = fArr3;
            this.f12246f = fArr4;
            this.f12247g = fArr5;
            this.f12248h = iArr;
            this.f12249i = iArr2;
            this.f12250j = iArr3;
        }
    }

    private boolean s(int i6, int i7, int i8, int i9) {
        int left = this.f12259s.getLeft();
        int top = this.f12259s.getTop();
        int i10 = i6 - left;
        int i11 = i7 - top;
        if (i10 == 0 && i11 == 0) {
            this.f12257q.abortAnimation();
            E(0);
            return false;
        }
        this.f12257q.startScroll(left, top, i10, i11, k(this.f12259s, i10, i11, i8, i9));
        E(2);
        return true;
    }

    private int t(int i6, int i7) {
        int i8 = i6 < this.f12261u.getLeft() + this.f12255o ? 1 : 0;
        if (i7 < this.f12261u.getTop() + this.f12255o) {
            i8 = 4;
        }
        if (i6 > this.f12261u.getRight() - this.f12255o) {
            i8 = 2;
        }
        if (i7 > this.f12261u.getBottom() - this.f12255o) {
            return 8;
        }
        return i8;
    }

    void E(int i6) {
        if (this.f12241a != i6) {
            this.f12241a = i6;
            this.f12258r.j(i6);
            if (i6 == 0) {
                this.f12259s = null;
            }
        }
    }

    public void F(int i6) {
        this.f12255o = i6;
    }

    public void G(int i6) {
        this.f12256p = i6;
    }

    public void H(float f6) {
        this.f12253m = f6;
    }

    public void I(float f6) {
        this.f12254n = f6;
    }

    public boolean J(int i6, int i7) {
        if (this.f12260t) {
            return s(i6, i7, (int) this.f12252l.getXVelocity(this.f12243c), (int) this.f12252l.getYVelocity(this.f12243c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean K(MotionEvent motionEvent) {
        View viewR;
        View viewR2;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f12252l == null) {
            this.f12252l = VelocityTracker.obtain();
        }
        this.f12252l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            C(x5, y5, pointerId);
            View viewR3 = r((int) x5, (int) y5);
            if (viewR3 == this.f12259s && this.f12241a == 2) {
                L(viewR3, pointerId);
            }
            int i6 = this.f12248h[pointerId];
            int i7 = this.f12256p;
            if ((i6 & i7) != 0) {
                this.f12258r.h(i6 & i7, pointerId);
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i8 = 0; i8 < pointerCount; i8++) {
                int pointerId2 = motionEvent.getPointerId(i8);
                float x6 = motionEvent.getX(i8);
                float y6 = motionEvent.getY(i8);
                float f6 = x6 - this.f12244d[pointerId2];
                float f7 = y6 - this.f12245e[pointerId2];
                B(f6, f7, pointerId2);
                if (this.f12241a == 1 || ((viewR = r((int) x6, (int) y6)) != null && e(viewR, f6, f7) && L(viewR, pointerId2))) {
                    break;
                }
            }
            D(motionEvent);
        } else if (actionMasked != 3) {
            if (actionMasked == 5) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                float x7 = motionEvent.getX(actionIndex);
                float y7 = motionEvent.getY(actionIndex);
                C(x7, y7, pointerId3);
                int i9 = this.f12241a;
                if (i9 == 0) {
                    int i10 = this.f12248h[pointerId3];
                    int i11 = this.f12256p;
                    if ((i10 & i11) != 0) {
                        this.f12258r.h(i10 & i11, pointerId3);
                    }
                } else if (i9 == 2 && (viewR2 = r((int) x7, (int) y7)) == this.f12259s) {
                    L(viewR2, pointerId3);
                }
            } else if (actionMasked == 6) {
                i(motionEvent.getPointerId(actionIndex));
            }
        }
        return this.f12241a == 1;
    }

    boolean L(View view, int i6) {
        if (view == this.f12259s && this.f12243c == i6) {
            return true;
        }
        if (view == null || !this.f12258r.m(view, i6)) {
            return false;
        }
        this.f12243c = i6;
        b(view, i6);
        return true;
    }

    public void a() {
        this.f12243c = -1;
        h();
        VelocityTracker velocityTracker = this.f12252l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f12252l = null;
        }
    }

    public void b(View view, int i6) {
        if (view.getParent() == this.f12261u) {
            this.f12259s = view;
            this.f12243c = i6;
            this.f12258r.i(view, i6);
            E(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f12261u + ")");
    }

    public boolean d(int i6, int i7) {
        if (!x(i7)) {
            return false;
        }
        boolean z5 = (i6 & 1) == 1;
        boolean z6 = (i6 & 2) == 2;
        float f6 = this.f12246f[i7] - this.f12244d[i7];
        float f7 = this.f12247g[i7] - this.f12245e[i7];
        if (!z5 || !z6) {
            return z5 ? Math.abs(f6) > ((float) this.f12242b) : z6 && Math.abs(f7) > ((float) this.f12242b);
        }
        float f8 = (f6 * f6) + (f7 * f7);
        int i8 = this.f12242b;
        return f8 > ((float) (i8 * i8));
    }

    public boolean l(boolean z5) {
        if (this.f12241a == 2) {
            boolean zComputeScrollOffset = this.f12257q.computeScrollOffset();
            int currX = this.f12257q.getCurrX();
            int currY = this.f12257q.getCurrY();
            int left = currX - this.f12259s.getLeft();
            int top = currY - this.f12259s.getTop();
            if (left != 0) {
                this.f12259s.offsetLeftAndRight(left);
            }
            if (top != 0) {
                this.f12259s.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f12258r.k(this.f12259s, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f12257q.getFinalX() && currY == this.f12257q.getFinalY()) {
                this.f12257q.abortAnimation();
                zComputeScrollOffset = this.f12257q.isFinished();
            }
            if (!zComputeScrollOffset) {
                if (z5) {
                    this.f12261u.post(this.f12262v);
                } else {
                    E(0);
                }
            }
        }
        return this.f12241a == 2;
    }

    public View r(int i6, int i7) {
        for (int childCount = this.f12261u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f12261u.getChildAt(this.f12258r.c(childCount));
            if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && i7 >= childAt.getTop() && i7 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int u() {
        return this.f12241a;
    }

    public boolean v(int i6, int i7) {
        return y(this.f12259s, i6, i7);
    }

    public boolean w(int i6, int i7) {
        return x(i7) && (i6 & this.f12248h[i7]) != 0;
    }

    public boolean x(int i6) {
        return ((1 << i6) & this.f12251k) != 0;
    }

    public boolean y(View view, int i6, int i7) {
        return view != null && i6 >= view.getLeft() && i6 < view.getRight() && i7 >= view.getTop() && i7 < view.getBottom();
    }

    public void z(MotionEvent motionEvent) {
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f12252l == null) {
            this.f12252l = VelocityTracker.obtain();
        }
        this.f12252l.addMovement(motionEvent);
        int i7 = 0;
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewR = r((int) x5, (int) y5);
            C(x5, y5, pointerId);
            L(viewR, pointerId);
            int i8 = this.f12248h[pointerId];
            int i9 = this.f12256p;
            if ((i8 & i9) != 0) {
                this.f12258r.h(i8 & i9, pointerId);
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f12241a != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i7 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i7);
                        float x6 = motionEvent.getX(i7);
                        float y6 = motionEvent.getY(i7);
                        float f6 = x6 - this.f12244d[pointerId2];
                        float f7 = y6 - this.f12245e[pointerId2];
                        B(f6, f7, pointerId2);
                        if (this.f12241a != 1) {
                            View viewR2 = r((int) x6, (int) y6);
                            if (e(viewR2, f6, f7) && L(viewR2, pointerId2)) {
                                break;
                            } else {
                                i7++;
                            }
                        } else {
                            break;
                        }
                    }
                } else {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f12243c);
                    float x7 = motionEvent.getX(iFindPointerIndex);
                    float y7 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f12246f;
                    int i10 = this.f12243c;
                    int i11 = (int) (x7 - fArr[i10]);
                    int i12 = (int) (y7 - this.f12247g[i10]);
                    p(this.f12259s.getLeft() + i11, this.f12259s.getTop() + i12, i11, i12);
                }
                D(motionEvent);
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    float x8 = motionEvent.getX(actionIndex);
                    float y8 = motionEvent.getY(actionIndex);
                    C(x8, y8, pointerId3);
                    if (this.f12241a != 0) {
                        if (v((int) x8, (int) y8)) {
                            L(this.f12259s, pointerId3);
                            return;
                        }
                        return;
                    } else {
                        L(r((int) x8, (int) y8), pointerId3);
                        int i13 = this.f12248h[pointerId3];
                        int i14 = this.f12256p;
                        if ((i13 & i14) != 0) {
                            this.f12258r.h(i13 & i14, pointerId3);
                            return;
                        }
                        return;
                    }
                }
                if (actionMasked != 6) {
                    return;
                }
                int pointerId4 = motionEvent.getPointerId(actionIndex);
                if (this.f12241a == 1 && pointerId4 == this.f12243c) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (true) {
                        if (i7 >= pointerCount2) {
                            i6 = -1;
                            break;
                        }
                        int pointerId5 = motionEvent.getPointerId(i7);
                        if (pointerId5 != this.f12243c) {
                            View viewR3 = r((int) motionEvent.getX(i7), (int) motionEvent.getY(i7));
                            View view = this.f12259s;
                            if (viewR3 == view && L(view, pointerId5)) {
                                i6 = this.f12243c;
                                break;
                            }
                        }
                        i7++;
                    }
                    if (i6 == -1) {
                        A();
                    }
                }
                i(pointerId4);
                return;
            }
            if (this.f12241a == 1) {
                n(0.0f, 0.0f);
            }
        } else if (this.f12241a == 1) {
            A();
        }
        a();
    }
}
