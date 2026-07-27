package i0;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import e0.b0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Interpolator f11052w = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11054b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f11056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f11057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f11058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f11059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f11060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f11061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f11062j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f11064l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f11065m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f11066n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11067o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11068p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private OverScroller f11069q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AbstractC0176c f11070r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f11071s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f11072t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ViewGroup f11073u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11055c = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f11074v = new b();

    static class a implements Interpolator {
        a() {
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
            c.this.E(0);
        }
    }

    /* JADX INFO: renamed from: i0.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0176c {
        public abstract int a(View view, int i6, int i7);

        public abstract int b(View view, int i6, int i7);

        public int c(int i6) {
            return i6;
        }

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public void f(int i6, int i7) {
        }

        public boolean g(int i6) {
            return false;
        }

        public void h(int i6, int i7) {
        }

        public void i(View view, int i6) {
        }

        public abstract void j(int i6);

        public abstract void k(View view, int i6, int i7, int i8, int i9);

        public abstract void l(View view, float f6, float f7);

        public abstract boolean m(View view, int i6);
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0176c abstractC0176c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0176c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f11073u = viewGroup;
        this.f11070r = abstractC0176c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f11067o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f11054b = viewConfiguration.getScaledTouchSlop();
        this.f11065m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f11066n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f11069q = new OverScroller(context, f11052w);
    }

    private void A() {
        this.f11064l.computeCurrentVelocity(1000, this.f11065m);
        n(e(this.f11064l.getXVelocity(this.f11055c), this.f11066n, this.f11065m), e(this.f11064l.getYVelocity(this.f11055c), this.f11066n, this.f11065m));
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
    /* JADX WARN: Type inference failed for: r3v3, types: [i0.c$c] */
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
            int[] iArr = this.f11061i;
            iArr[i6] = iArr[i6] | r04;
            this.f11070r.f(r04, i6);
        }
    }

    private void C(float f6, float f7, int i6) {
        q(i6);
        float[] fArr = this.f11056d;
        this.f11058f[i6] = f6;
        fArr[i6] = f6;
        float[] fArr2 = this.f11057e;
        this.f11059g[i6] = f7;
        fArr2[i6] = f7;
        this.f11060h[i6] = t((int) f6, (int) f7);
        this.f11063k |= 1 << i6;
    }

    private void D(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i6 = 0; i6 < pointerCount; i6++) {
            int pointerId = motionEvent.getPointerId(i6);
            if (x(pointerId)) {
                float x5 = motionEvent.getX(i6);
                float y5 = motionEvent.getY(i6);
                this.f11058f[pointerId] = x5;
                this.f11059g[pointerId] = y5;
            }
        }
    }

    private boolean c(float f6, float f7, int i6, int i7) {
        float fAbs = Math.abs(f6);
        float fAbs2 = Math.abs(f7);
        if ((this.f11060h[i6] & i7) != i7 || (this.f11068p & i7) == 0 || (this.f11062j[i6] & i7) == i7 || (this.f11061i[i6] & i7) == i7) {
            return false;
        }
        int i8 = this.f11054b;
        if (fAbs <= i8 && fAbs2 <= i8) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || !this.f11070r.g(i7)) {
            return (this.f11061i[i6] & i7) == 0 && fAbs > ((float) this.f11054b);
        }
        int[] iArr = this.f11062j;
        iArr[i6] = iArr[i6] | i7;
        return false;
    }

    private boolean d(View view, float f6, float f7) {
        if (view == null) {
            return false;
        }
        boolean z5 = this.f11070r.d(view) > 0;
        boolean z6 = this.f11070r.e(view) > 0;
        if (!z5 || !z6) {
            return z5 ? Math.abs(f6) > ((float) this.f11054b) : z6 && Math.abs(f7) > ((float) this.f11054b);
        }
        float f8 = (f6 * f6) + (f7 * f7);
        int i6 = this.f11054b;
        return f8 > ((float) (i6 * i6));
    }

    private float e(float f6, float f7, float f8) {
        float fAbs = Math.abs(f6);
        if (fAbs < f7) {
            return 0.0f;
        }
        return fAbs > f8 ? f6 > 0.0f ? f8 : -f8 : f6;
    }

    private int f(int i6, int i7, int i8) {
        int iAbs = Math.abs(i6);
        if (iAbs < i7) {
            return 0;
        }
        return iAbs > i8 ? i6 > 0 ? i8 : -i8 : i6;
    }

    private void g() {
        float[] fArr = this.f11056d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f11057e, 0.0f);
        Arrays.fill(this.f11058f, 0.0f);
        Arrays.fill(this.f11059g, 0.0f);
        Arrays.fill(this.f11060h, 0);
        Arrays.fill(this.f11061i, 0);
        Arrays.fill(this.f11062j, 0);
        this.f11063k = 0;
    }

    private void h(int i6) {
        if (this.f11056d == null || !w(i6)) {
            return;
        }
        this.f11056d[i6] = 0.0f;
        this.f11057e[i6] = 0.0f;
        this.f11058f[i6] = 0.0f;
        this.f11059g[i6] = 0.0f;
        this.f11060h[i6] = 0;
        this.f11061i[i6] = 0;
        this.f11062j[i6] = 0;
        this.f11063k = (~(1 << i6)) & this.f11063k;
    }

    private int i(int i6, int i7, int i8) {
        if (i6 == 0) {
            return 0;
        }
        int width = this.f11073u.getWidth();
        float f6 = width / 2;
        float fO = f6 + (o(Math.min(1.0f, Math.abs(i6) / width)) * f6);
        int iAbs = Math.abs(i7);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fO / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i6) / i8) + 1.0f) * 256.0f), 600);
    }

    private int j(View view, int i6, int i7, int i8, int i9) {
        float f6;
        float f7;
        float f8;
        float f9;
        int iF = f(i8, (int) this.f11066n, (int) this.f11065m);
        int iF2 = f(i9, (int) this.f11066n, (int) this.f11065m);
        int iAbs = Math.abs(i6);
        int iAbs2 = Math.abs(i7);
        int iAbs3 = Math.abs(iF);
        int iAbs4 = Math.abs(iF2);
        int i10 = iAbs3 + iAbs4;
        int i11 = iAbs + iAbs2;
        if (iF != 0) {
            f6 = iAbs3;
            f7 = i10;
        } else {
            f6 = iAbs;
            f7 = i11;
        }
        float f10 = f6 / f7;
        if (iF2 != 0) {
            f8 = iAbs4;
            f9 = i10;
        } else {
            f8 = iAbs2;
            f9 = i11;
        }
        return (int) ((i(i6, iF, this.f11070r.d(view)) * f10) + (i(i7, iF2, this.f11070r.e(view)) * (f8 / f9)));
    }

    public static c l(ViewGroup viewGroup, float f6, AbstractC0176c abstractC0176c) {
        c cVarM = m(viewGroup, abstractC0176c);
        cVarM.f11054b = (int) (cVarM.f11054b * (1.0f / f6));
        return cVarM;
    }

    public static c m(ViewGroup viewGroup, AbstractC0176c abstractC0176c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0176c);
    }

    private void n(float f6, float f7) {
        this.f11072t = true;
        this.f11070r.l(this.f11071s, f6, f7);
        this.f11072t = false;
        if (this.f11053a == 1) {
            E(0);
        }
    }

    private float o(float f6) {
        return (float) Math.sin((f6 - 0.5f) * 0.47123894f);
    }

    private void p(int i6, int i7, int i8, int i9) {
        int left = this.f11071s.getLeft();
        int top = this.f11071s.getTop();
        if (i8 != 0) {
            i6 = this.f11070r.a(this.f11071s, i6, i8);
            b0.W(this.f11071s, i6 - left);
        }
        int i10 = i6;
        if (i9 != 0) {
            i7 = this.f11070r.b(this.f11071s, i7, i9);
            b0.X(this.f11071s, i7 - top);
        }
        int i11 = i7;
        if (i8 == 0 && i9 == 0) {
            return;
        }
        this.f11070r.k(this.f11071s, i10, i11, i10 - left, i11 - top);
    }

    private void q(int i6) {
        float[] fArr = this.f11056d;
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
                float[] fArr6 = this.f11057e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f11058f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f11059g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f11060h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f11061i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f11062j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f11056d = fArr2;
            this.f11057e = fArr3;
            this.f11058f = fArr4;
            this.f11059g = fArr5;
            this.f11060h = iArr;
            this.f11061i = iArr2;
            this.f11062j = iArr3;
        }
    }

    private boolean s(int i6, int i7, int i8, int i9) {
        int left = this.f11071s.getLeft();
        int top = this.f11071s.getTop();
        int i10 = i6 - left;
        int i11 = i7 - top;
        if (i10 == 0 && i11 == 0) {
            this.f11069q.abortAnimation();
            E(0);
            return false;
        }
        this.f11069q.startScroll(left, top, i10, i11, j(this.f11071s, i10, i11, i8, i9));
        E(2);
        return true;
    }

    private int t(int i6, int i7) {
        int i8 = i6 < this.f11073u.getLeft() + this.f11067o ? 1 : 0;
        if (i7 < this.f11073u.getTop() + this.f11067o) {
            i8 |= 4;
        }
        if (i6 > this.f11073u.getRight() - this.f11067o) {
            i8 |= 2;
        }
        return i7 > this.f11073u.getBottom() - this.f11067o ? i8 | 8 : i8;
    }

    private boolean x(int i6) {
        if (w(i6)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i6 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    void E(int i6) {
        this.f11073u.removeCallbacks(this.f11074v);
        if (this.f11053a != i6) {
            this.f11053a = i6;
            this.f11070r.j(i6);
            if (this.f11053a == 0) {
                this.f11071s = null;
            }
        }
    }

    public boolean F(int i6, int i7) {
        if (this.f11072t) {
            return s(i6, i7, (int) this.f11064l.getXVelocity(this.f11055c), (int) this.f11064l.getYVelocity(this.f11055c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean G(MotionEvent motionEvent) {
        boolean z5;
        View viewR;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f11064l == null) {
            this.f11064l = VelocityTracker.obtain();
        }
        this.f11064l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            z5 = false;
            int pointerId = motionEvent.getPointerId(0);
            C(x5, y5, pointerId);
            View viewR2 = r((int) x5, (int) y5);
            if (viewR2 == this.f11071s && this.f11053a == 2) {
                I(viewR2, pointerId);
            }
            int i6 = this.f11060h[pointerId];
            int i7 = this.f11068p;
            if ((i6 & i7) != 0) {
                this.f11070r.h(i6 & i7, pointerId);
            }
        } else if (actionMasked == 1) {
            a();
            z5 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        int pointerId2 = motionEvent.getPointerId(actionIndex);
                        float x6 = motionEvent.getX(actionIndex);
                        float y6 = motionEvent.getY(actionIndex);
                        C(x6, y6, pointerId2);
                        int i8 = this.f11053a;
                        if (i8 == 0) {
                            int i9 = this.f11060h[pointerId2];
                            int i10 = this.f11068p;
                            if ((i9 & i10) != 0) {
                                this.f11070r.h(i9 & i10, pointerId2);
                            }
                        } else if (i8 == 2 && (viewR = r((int) x6, (int) y6)) == this.f11071s) {
                            I(viewR, pointerId2);
                        }
                    } else if (actionMasked == 6) {
                        h(motionEvent.getPointerId(actionIndex));
                    }
                }
            } else if (this.f11056d != null && this.f11057e != null) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i11 = 0; i11 < pointerCount; i11++) {
                    int pointerId3 = motionEvent.getPointerId(i11);
                    if (x(pointerId3)) {
                        float x7 = motionEvent.getX(i11);
                        float y7 = motionEvent.getY(i11);
                        float f6 = x7 - this.f11056d[pointerId3];
                        float f7 = y7 - this.f11057e[pointerId3];
                        View viewR3 = r((int) x7, (int) y7);
                        boolean z6 = viewR3 != null && d(viewR3, f6, f7);
                        if (z6) {
                            int left = viewR3.getLeft();
                            int i12 = (int) f6;
                            int iA = this.f11070r.a(viewR3, left + i12, i12);
                            int top = viewR3.getTop();
                            int i13 = (int) f7;
                            int iB = this.f11070r.b(viewR3, top + i13, i13);
                            int iD = this.f11070r.d(viewR3);
                            int iE = this.f11070r.e(viewR3);
                            if ((iD == 0 || (iD > 0 && iA == left)) && (iE == 0 || (iE > 0 && iB == top))) {
                                break;
                            }
                            B(f6, f7, pointerId3);
                            if (this.f11053a == 1 || (z6 && I(viewR3, pointerId3))) {
                                break;
                            }
                        }
                    }
                }
                D(motionEvent);
            }
            z5 = false;
        }
        if (this.f11053a == 1) {
            return true;
        }
        return z5;
    }

    public boolean H(View view, int i6, int i7) {
        this.f11071s = view;
        this.f11055c = -1;
        boolean zS = s(i6, i7, 0, 0);
        if (!zS && this.f11053a == 0 && this.f11071s != null) {
            this.f11071s = null;
        }
        return zS;
    }

    boolean I(View view, int i6) {
        if (view == this.f11071s && this.f11055c == i6) {
            return true;
        }
        if (view == null || !this.f11070r.m(view, i6)) {
            return false;
        }
        this.f11055c = i6;
        b(view, i6);
        return true;
    }

    public void a() {
        this.f11055c = -1;
        g();
        VelocityTracker velocityTracker = this.f11064l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f11064l = null;
        }
    }

    public void b(View view, int i6) {
        if (view.getParent() == this.f11073u) {
            this.f11071s = view;
            this.f11055c = i6;
            this.f11070r.i(view, i6);
            E(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f11073u + ")");
    }

    public boolean k(boolean z5) {
        if (this.f11053a == 2) {
            boolean zComputeScrollOffset = this.f11069q.computeScrollOffset();
            int currX = this.f11069q.getCurrX();
            int currY = this.f11069q.getCurrY();
            int left = currX - this.f11071s.getLeft();
            int top = currY - this.f11071s.getTop();
            if (left != 0) {
                b0.W(this.f11071s, left);
            }
            if (top != 0) {
                b0.X(this.f11071s, top);
            }
            if (left != 0 || top != 0) {
                this.f11070r.k(this.f11071s, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f11069q.getFinalX() && currY == this.f11069q.getFinalY()) {
                this.f11069q.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z5) {
                    this.f11073u.post(this.f11074v);
                } else {
                    E(0);
                }
            }
        }
        return this.f11053a == 2;
    }

    public View r(int i6, int i7) {
        for (int childCount = this.f11073u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f11073u.getChildAt(this.f11070r.c(childCount));
            if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && i7 >= childAt.getTop() && i7 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int u() {
        return this.f11054b;
    }

    public boolean v(int i6, int i7) {
        return y(this.f11071s, i6, i7);
    }

    public boolean w(int i6) {
        return ((1 << i6) & this.f11063k) != 0;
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
        if (this.f11064l == null) {
            this.f11064l = VelocityTracker.obtain();
        }
        this.f11064l.addMovement(motionEvent);
        int i7 = 0;
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewR = r((int) x5, (int) y5);
            C(x5, y5, pointerId);
            I(viewR, pointerId);
            int i8 = this.f11060h[pointerId];
            int i9 = this.f11068p;
            if ((i8 & i9) != 0) {
                this.f11070r.h(i8 & i9, pointerId);
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f11053a != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i7 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i7);
                        if (x(pointerId2)) {
                            float x6 = motionEvent.getX(i7);
                            float y6 = motionEvent.getY(i7);
                            float f6 = x6 - this.f11056d[pointerId2];
                            float f7 = y6 - this.f11057e[pointerId2];
                            B(f6, f7, pointerId2);
                            if (this.f11053a != 1) {
                                View viewR2 = r((int) x6, (int) y6);
                                if (d(viewR2, f6, f7) && I(viewR2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i7++;
                    }
                } else {
                    if (!x(this.f11055c)) {
                        return;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f11055c);
                    float x7 = motionEvent.getX(iFindPointerIndex);
                    float y7 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f11058f;
                    int i10 = this.f11055c;
                    int i11 = (int) (x7 - fArr[i10]);
                    int i12 = (int) (y7 - this.f11059g[i10]);
                    p(this.f11071s.getLeft() + i11, this.f11071s.getTop() + i12, i11, i12);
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
                    if (this.f11053a != 0) {
                        if (v((int) x8, (int) y8)) {
                            I(this.f11071s, pointerId3);
                            return;
                        }
                        return;
                    } else {
                        I(r((int) x8, (int) y8), pointerId3);
                        int i13 = this.f11060h[pointerId3];
                        int i14 = this.f11068p;
                        if ((i13 & i14) != 0) {
                            this.f11070r.h(i13 & i14, pointerId3);
                            return;
                        }
                        return;
                    }
                }
                if (actionMasked != 6) {
                    return;
                }
                int pointerId4 = motionEvent.getPointerId(actionIndex);
                if (this.f11053a == 1 && pointerId4 == this.f11055c) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (true) {
                        if (i7 >= pointerCount2) {
                            i6 = -1;
                            break;
                        }
                        int pointerId5 = motionEvent.getPointerId(i7);
                        if (pointerId5 != this.f11055c) {
                            View viewR3 = r((int) motionEvent.getX(i7), (int) motionEvent.getY(i7));
                            View view = this.f11071s;
                            if (viewR3 == view && I(view, pointerId5)) {
                                i6 = this.f11055c;
                                break;
                            }
                        }
                        i7++;
                    }
                    if (i6 == -1) {
                        A();
                    }
                }
                h(pointerId4);
                return;
            }
            if (this.f11053a == 1) {
                n(0.0f, 0.0f);
            }
        } else if (this.f11053a == 1) {
            A();
        }
        a();
    }
}
