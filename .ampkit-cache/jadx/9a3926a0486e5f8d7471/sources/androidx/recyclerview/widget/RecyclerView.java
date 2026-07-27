package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.b;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.k;
import androidx.recyclerview.widget.o;
import androidx.recyclerview.widget.p;
import e0.o0;
import f0.y;
import io.jsonwebtoken.JwtParser;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.HttpUrl;
import okio.Segment;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements e0.p {
    static final boolean A0;
    static final boolean B0;
    private static final boolean C0;
    private static final boolean D0;
    private static final Class[] E0;
    static final Interpolator F0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final int[] f2160x0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    static final boolean f2161y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    static final boolean f2162z0;
    boolean A;
    private final AccessibilityManager B;
    private List C;
    boolean D;
    boolean E;
    private int F;
    private int G;
    private k H;
    private EdgeEffect I;
    private EdgeEffect J;
    private EdgeEffect K;
    private EdgeEffect L;
    l M;
    private int N;
    private int O;
    private VelocityTracker P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private q V;
    private final int W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final int f2163a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f2164b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f2165b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final u f2166c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f2167c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private x f2168d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f2169d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    androidx.recyclerview.widget.a f2170e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    final b0 f2171e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    androidx.recyclerview.widget.b f2172f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    androidx.recyclerview.widget.e f2173f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final androidx.recyclerview.widget.p f2174g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    e.b f2175g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f2176h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    final z f2177h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Runnable f2178i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private s f2179i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Rect f2180j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private List f2181j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Rect f2182k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    boolean f2183k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final RectF f2184l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    boolean f2185l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    g f2186m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private l.a f2187m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    o f2188n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    boolean f2189n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final ArrayList f2190o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    androidx.recyclerview.widget.k f2191o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList f2192p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final int[] f2193p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private r f2194q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private e0.q f2195q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f2196r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final int[] f2197r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f2198s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final int[] f2199s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f2200t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    final int[] f2201t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f2202u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    final List f2203u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f2204v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private Runnable f2205v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f2206w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final p.b f2207w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f2208x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f2209y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f2210z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f2202u || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f2196r) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f2208x) {
                recyclerView2.f2206w = true;
            } else {
                recyclerView2.u();
            }
        }
    }

    public static abstract class a0 {
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = RecyclerView.this.M;
            if (lVar != null) {
                lVar.u();
            }
            RecyclerView.this.f2189n0 = false;
        }
    }

    class b0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f2213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        OverScroller f2215c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Interpolator f2216d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f2217e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f2218f;

        b0() {
            Interpolator interpolator = RecyclerView.F0;
            this.f2216d = interpolator;
            this.f2217e = false;
            this.f2218f = false;
            this.f2215c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i6, int i7, int i8, int i9) {
            int iRound;
            int iAbs = Math.abs(i6);
            int iAbs2 = Math.abs(i7);
            boolean z5 = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt((i8 * i8) + (i9 * i9));
            int iSqrt2 = (int) Math.sqrt((i6 * i6) + (i7 * i7));
            RecyclerView recyclerView = RecyclerView.this;
            int width = z5 ? recyclerView.getWidth() : recyclerView.getHeight();
            int i10 = width / 2;
            float f6 = width;
            float f7 = i10;
            float fB = f7 + (b(Math.min(1.0f, (iSqrt2 * 1.0f) / f6)) * f7);
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fB / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z5) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f6) + 1.0f) * 300.0f);
            }
            return Math.min(iRound, 2000);
        }

        private float b(float f6) {
            return (float) Math.sin((f6 - 0.5f) * 0.47123894f);
        }

        private void d() {
            RecyclerView.this.removeCallbacks(this);
            e0.b0.d0(RecyclerView.this, this);
        }

        public void c(int i6, int i7) {
            RecyclerView.this.setScrollState(2);
            this.f2214b = 0;
            this.f2213a = 0;
            Interpolator interpolator = this.f2216d;
            Interpolator interpolator2 = RecyclerView.F0;
            if (interpolator != interpolator2) {
                this.f2216d = interpolator2;
                this.f2215c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f2215c.fling(0, 0, i6, i7, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            e();
        }

        void e() {
            if (this.f2217e) {
                this.f2218f = true;
            } else {
                d();
            }
        }

        public void f(int i6, int i7, int i8, Interpolator interpolator) {
            if (i8 == Integer.MIN_VALUE) {
                i8 = a(i6, i7, 0, 0);
            }
            int i9 = i8;
            if (interpolator == null) {
                interpolator = RecyclerView.F0;
            }
            if (this.f2216d != interpolator) {
                this.f2216d = interpolator;
                this.f2215c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f2214b = 0;
            this.f2213a = 0;
            RecyclerView.this.setScrollState(2);
            this.f2215c.startScroll(0, 0, i6, i7, i9);
            if (Build.VERSION.SDK_INT < 23) {
                this.f2215c.computeScrollOffset();
            }
            e();
        }

        public void g() {
            RecyclerView.this.removeCallbacks(this);
            this.f2215c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6;
            int i7;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f2188n == null) {
                g();
                return;
            }
            this.f2218f = false;
            this.f2217e = true;
            recyclerView.u();
            OverScroller overScroller = this.f2215c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i8 = currX - this.f2213a;
                int i9 = currY - this.f2214b;
                this.f2213a = currX;
                this.f2214b = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f2201t0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.F(i8, i9, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f2201t0;
                    i8 -= iArr2[0];
                    i9 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.t(i8, i9);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f2186m != null) {
                    int[] iArr3 = recyclerView3.f2201t0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.f1(i8, i9, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f2201t0;
                    i7 = iArr4[0];
                    i6 = iArr4[1];
                    i8 -= i7;
                    i9 -= i6;
                    y yVar = recyclerView4.f2188n.f2261g;
                    if (yVar != null && !yVar.g() && yVar.h()) {
                        int iB = RecyclerView.this.f2177h0.b();
                        if (iB == 0) {
                            yVar.r();
                        } else {
                            if (yVar.f() >= iB) {
                                yVar.p(iB - 1);
                            }
                            yVar.j(i7, i6);
                        }
                    }
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (!RecyclerView.this.f2190o.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f2201t0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.G(i7, i6, i8, i9, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f2201t0;
                int i10 = i8 - iArr6[0];
                int i11 = i9 - iArr6[1];
                if (i7 != 0 || i6 != 0) {
                    recyclerView6.I(i7, i6);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z5 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i10 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i11 != 0));
                y yVar2 = RecyclerView.this.f2188n.f2261g;
                if ((yVar2 != null && yVar2.g()) || !z5) {
                    e();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.e eVar = recyclerView7.f2173f0;
                    if (eVar != null) {
                        eVar.f(recyclerView7, i7, i6);
                    }
                } else {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i12 = i10 < 0 ? -currVelocity : i10 > 0 ? currVelocity : 0;
                        if (i11 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i11 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.a(i12, currVelocity);
                    }
                    if (RecyclerView.B0) {
                        RecyclerView.this.f2175g0.b();
                    }
                }
            }
            y yVar3 = RecyclerView.this.f2188n.f2261g;
            if (yVar3 != null && yVar3.g()) {
                yVar3.j(0, 0);
            }
            this.f2217e = false;
            if (this.f2218f) {
                d();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.s1(1);
            }
        }
    }

    static class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7 = f6 - 1.0f;
            return (f7 * f7 * f7 * f7 * f7) + 1.0f;
        }
    }

    public static abstract class c0 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final List f2220s = Collections.emptyList();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f2221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        WeakReference f2222b;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2230j;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        RecyclerView f2238r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2223c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2224d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f2225e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f2226f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f2227g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        c0 f2228h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        c0 f2229i = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        List f2231k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List f2232l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f2233m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        u f2234n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f2235o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f2236p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f2237q = -1;

        public c0(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f2221a = view;
        }

        private void g() {
            if (this.f2231k == null) {
                ArrayList arrayList = new ArrayList();
                this.f2231k = arrayList;
                this.f2232l = Collections.unmodifiableList(arrayList);
            }
        }

        void A(int i6, boolean z5) {
            if (this.f2224d == -1) {
                this.f2224d = this.f2223c;
            }
            if (this.f2227g == -1) {
                this.f2227g = this.f2223c;
            }
            if (z5) {
                this.f2227g += i6;
            }
            this.f2223c += i6;
            if (this.f2221a.getLayoutParams() != null) {
                ((p) this.f2221a.getLayoutParams()).f2281c = true;
            }
        }

        void B(RecyclerView recyclerView) {
            int iZ = this.f2237q;
            if (iZ == -1) {
                iZ = e0.b0.z(this.f2221a);
            }
            this.f2236p = iZ;
            recyclerView.i1(this, 4);
        }

        void C(RecyclerView recyclerView) {
            recyclerView.i1(this, this.f2236p);
            this.f2236p = 0;
        }

        void D() {
            this.f2230j = 0;
            this.f2223c = -1;
            this.f2224d = -1;
            this.f2225e = -1L;
            this.f2227g = -1;
            this.f2233m = 0;
            this.f2228h = null;
            this.f2229i = null;
            d();
            this.f2236p = 0;
            this.f2237q = -1;
            RecyclerView.r(this);
        }

        void E() {
            if (this.f2224d == -1) {
                this.f2224d = this.f2223c;
            }
        }

        void F(int i6, int i7) {
            this.f2230j = (i6 & i7) | (this.f2230j & (~i7));
        }

        public final void G(boolean z5) {
            int i6;
            int i7 = this.f2233m;
            int i8 = z5 ? i7 - 1 : i7 + 1;
            this.f2233m = i8;
            if (i8 < 0) {
                this.f2233m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z5 && i8 == 1) {
                i6 = this.f2230j | 16;
            } else if (!z5 || i8 != 0) {
                return;
            } else {
                i6 = this.f2230j & (-17);
            }
            this.f2230j = i6;
        }

        void H(u uVar, boolean z5) {
            this.f2234n = uVar;
            this.f2235o = z5;
        }

        boolean I() {
            return (this.f2230j & 16) != 0;
        }

        boolean J() {
            return (this.f2230j & 128) != 0;
        }

        void K() {
            this.f2234n.J(this);
        }

        boolean L() {
            return (this.f2230j & 32) != 0;
        }

        void a(Object obj) {
            if (obj == null) {
                b(Segment.SHARE_MINIMUM);
            } else if ((1024 & this.f2230j) == 0) {
                g();
                this.f2231k.add(obj);
            }
        }

        void b(int i6) {
            this.f2230j = i6 | this.f2230j;
        }

        void c() {
            this.f2224d = -1;
            this.f2227g = -1;
        }

        void d() {
            List list = this.f2231k;
            if (list != null) {
                list.clear();
            }
            this.f2230j &= -1025;
        }

        void e() {
            this.f2230j &= -33;
        }

        void f() {
            this.f2230j &= -257;
        }

        boolean h() {
            return (this.f2230j & 16) == 0 && e0.b0.O(this.f2221a);
        }

        void i(int i6, int i7, boolean z5) {
            b(8);
            A(i7, z5);
            this.f2223c = i6;
        }

        public final int j() {
            RecyclerView recyclerView = this.f2238r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.b0(this);
        }

        public final long k() {
            return this.f2225e;
        }

        public final int l() {
            return this.f2226f;
        }

        public final int m() {
            int i6 = this.f2227g;
            return i6 == -1 ? this.f2223c : i6;
        }

        public final int n() {
            return this.f2224d;
        }

        List o() {
            if ((this.f2230j & Segment.SHARE_MINIMUM) != 0) {
                return f2220s;
            }
            List list = this.f2231k;
            return (list == null || list.size() == 0) ? f2220s : this.f2232l;
        }

        boolean p(int i6) {
            return (i6 & this.f2230j) != 0;
        }

        boolean q() {
            return (this.f2230j & 512) != 0 || t();
        }

        boolean r() {
            return (this.f2221a.getParent() == null || this.f2221a.getParent() == this.f2238r) ? false : true;
        }

        boolean s() {
            return (this.f2230j & 1) != 0;
        }

        boolean t() {
            return (this.f2230j & 4) != 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f2223c + " id=" + this.f2225e + ", oldPos=" + this.f2224d + ", pLpos:" + this.f2227g);
            if (w()) {
                sb.append(" scrap ");
                sb.append(this.f2235o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (t()) {
                sb.append(" invalid");
            }
            if (!s()) {
                sb.append(" unbound");
            }
            if (z()) {
                sb.append(" update");
            }
            if (v()) {
                sb.append(" removed");
            }
            if (J()) {
                sb.append(" ignored");
            }
            if (x()) {
                sb.append(" tmpDetached");
            }
            if (!u()) {
                sb.append(" not recyclable(" + this.f2233m + ")");
            }
            if (q()) {
                sb.append(" undefined adapter position");
            }
            if (this.f2221a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public final boolean u() {
            return (this.f2230j & 16) == 0 && !e0.b0.O(this.f2221a);
        }

        boolean v() {
            return (this.f2230j & 8) != 0;
        }

        boolean w() {
            return this.f2234n != null;
        }

        boolean x() {
            return (this.f2230j & 256) != 0;
        }

        boolean y() {
            return (this.f2230j & 2) != 0;
        }

        boolean z() {
            return (this.f2230j & 2) != 0;
        }
    }

    class d implements p.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.p.b
        public void a(c0 c0Var) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f2188n.m1(c0Var.f2221a, recyclerView.f2166c);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void b(c0 c0Var, l.b bVar, l.b bVar2) {
            RecyclerView.this.l(c0Var, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void c(c0 c0Var, l.b bVar, l.b bVar2) {
            RecyclerView.this.f2166c.J(c0Var);
            RecyclerView.this.n(c0Var, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void d(c0 c0Var, l.b bVar, l.b bVar2) {
            c0Var.G(false);
            RecyclerView recyclerView = RecyclerView.this;
            boolean z5 = recyclerView.D;
            l lVar = recyclerView.M;
            if (z5) {
                if (!lVar.b(c0Var, c0Var, bVar, bVar2)) {
                    return;
                }
            } else if (!lVar.d(c0Var, bVar, bVar2)) {
                return;
            }
            RecyclerView.this.L0();
        }
    }

    class e implements b.InterfaceC0022b {
        e() {
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0022b
        public View a(int i6) {
            return RecyclerView.this.getChildAt(i6);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0022b
        public void b(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 != null) {
                c0VarF0.B(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0022b
        public c0 c(View view) {
            return RecyclerView.f0(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0022b
        public void d(int i6) {
            c0 c0VarF0;
            View viewA = a(i6);
            if (viewA != null && (c0VarF0 = RecyclerView.f0(viewA)) != null) {
                if (c0VarF0.x() && !c0VarF0.J()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + c0VarF0 + RecyclerView.this.P());
                }
                c0VarF0.b(256);
            }
            RecyclerView.this.detachViewFromParent(i6);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0022b
        public void e(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 != null) {
                c0VarF0.C(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0022b
        public void f(View view, int i6) {
            RecyclerView.this.addView(view, i6);
            RecyclerView.this.y(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0022b
        public int g() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0022b
        public void h(int i6) {
            View childAt = RecyclerView.this.getChildAt(i6);
            if (childAt != null) {
                RecyclerView.this.z(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i6);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0022b
        public void i() {
            int iG = g();
            for (int i6 = 0; i6 < iG; i6++) {
                View viewA = a(i6);
                RecyclerView.this.z(viewA);
                viewA.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0022b
        public void j(View view, int i6, ViewGroup.LayoutParams layoutParams) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 != null) {
                if (!c0VarF0.x() && !c0VarF0.J()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + c0VarF0 + RecyclerView.this.P());
                }
                c0VarF0.f();
            }
            RecyclerView.this.attachViewToParent(view, i6, layoutParams);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0022b
        public int k(View view) {
            return RecyclerView.this.indexOfChild(view);
        }
    }

    class f implements a.InterfaceC0021a {
        f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0021a
        public void a(int i6, int i7) {
            RecyclerView.this.B0(i6, i7);
            RecyclerView.this.f2183k0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0021a
        public void b(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0021a
        public c0 c(int i6) {
            c0 c0VarZ = RecyclerView.this.Z(i6, true);
            if (c0VarZ == null || RecyclerView.this.f2172f.n(c0VarZ.f2221a)) {
                return null;
            }
            return c0VarZ;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0021a
        public void d(int i6, int i7) {
            RecyclerView.this.C0(i6, i7, false);
            RecyclerView.this.f2183k0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0021a
        public void e(int i6, int i7) {
            RecyclerView.this.A0(i6, i7);
            RecyclerView.this.f2183k0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0021a
        public void f(int i6, int i7) {
            RecyclerView.this.C0(i6, i7, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f2183k0 = true;
            recyclerView.f2177h0.f2317d += i7;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0021a
        public void g(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0021a
        public void h(int i6, int i7, Object obj) {
            RecyclerView.this.v1(i6, i7, obj);
            RecyclerView.this.f2185l0 = true;
        }

        void i(a.b bVar) {
            int i6 = bVar.f2379a;
            if (i6 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f2188n.R0(recyclerView, bVar.f2380b, bVar.f2382d);
                return;
            }
            if (i6 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f2188n.U0(recyclerView2, bVar.f2380b, bVar.f2382d);
            } else if (i6 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f2188n.W0(recyclerView3, bVar.f2380b, bVar.f2382d, bVar.f2381c);
            } else {
                if (i6 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f2188n.T0(recyclerView4, bVar.f2380b, bVar.f2382d, 1);
            }
        }
    }

    public static abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f2242a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2243b = false;

        public final void a(c0 c0Var, int i6) {
            c0Var.f2223c = i6;
            if (g()) {
                c0Var.f2225e = d(i6);
            }
            c0Var.F(1, 519);
            a0.b.a("RV OnBindView");
            j(c0Var, i6, c0Var.o());
            c0Var.d();
            ViewGroup.LayoutParams layoutParams = c0Var.f2221a.getLayoutParams();
            if (layoutParams instanceof p) {
                ((p) layoutParams).f2281c = true;
            }
            a0.b.b();
        }

        public final c0 b(ViewGroup viewGroup, int i6) {
            try {
                a0.b.a("RV CreateView");
                c0 c0VarK = k(viewGroup, i6);
                if (c0VarK.f2221a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                c0VarK.f2226f = i6;
                return c0VarK;
            } finally {
                a0.b.b();
            }
        }

        public abstract int c();

        public long d(int i6) {
            return -1L;
        }

        public int e(int i6) {
            return 0;
        }

        public final boolean f() {
            return this.f2242a.a();
        }

        public final boolean g() {
            return this.f2243b;
        }

        public void h(RecyclerView recyclerView) {
        }

        public abstract void i(c0 c0Var, int i6);

        public void j(c0 c0Var, int i6, List list) {
            i(c0Var, i6);
        }

        public abstract c0 k(ViewGroup viewGroup, int i6);

        public void l(RecyclerView recyclerView) {
        }

        public boolean m(c0 c0Var) {
            return false;
        }

        public void n(c0 c0Var) {
        }

        public void o(c0 c0Var) {
        }

        public void p(c0 c0Var) {
        }

        public void q(i iVar) {
            this.f2242a.registerObserver(iVar);
        }

        public void r(boolean z5) {
            if (f()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f2243b = z5;
        }

        public void s(i iVar) {
            this.f2242a.unregisterObserver(iVar);
        }
    }

    static class h extends Observable {
        h() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }
    }

    public static abstract class i {
    }

    public interface j {
    }

    public static class k {
        protected EdgeEffect a(RecyclerView recyclerView, int i6) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f2244a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList f2245b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f2246c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f2247d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f2248e = 250;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f2249f = 250;

        interface a {
            void a(c0 c0Var);
        }

        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f2250a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f2251b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f2252c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f2253d;

            public b a(c0 c0Var) {
                return b(c0Var, 0);
            }

            public b b(c0 c0Var, int i6) {
                View view = c0Var.f2221a;
                this.f2250a = view.getLeft();
                this.f2251b = view.getTop();
                this.f2252c = view.getRight();
                this.f2253d = view.getBottom();
                return this;
            }
        }

        static int e(c0 c0Var) {
            int i6 = c0Var.f2230j & 14;
            if (c0Var.t()) {
                return 4;
            }
            if ((i6 & 4) != 0) {
                return i6;
            }
            int iN = c0Var.n();
            int iJ = c0Var.j();
            return (iN == -1 || iJ == -1 || iN == iJ) ? i6 : i6 | 2048;
        }

        public abstract boolean a(c0 c0Var, b bVar, b bVar2);

        public abstract boolean b(c0 c0Var, c0 c0Var2, b bVar, b bVar2);

        public abstract boolean c(c0 c0Var, b bVar, b bVar2);

        public abstract boolean d(c0 c0Var, b bVar, b bVar2);

        public abstract boolean f(c0 c0Var);

        public boolean g(c0 c0Var, List list) {
            return f(c0Var);
        }

        public final void h(c0 c0Var) {
            r(c0Var);
            a aVar = this.f2244a;
            if (aVar != null) {
                aVar.a(c0Var);
            }
        }

        public final void i() {
            if (this.f2245b.size() <= 0) {
                this.f2245b.clear();
            } else {
                android.support.v4.media.a.a(this.f2245b.get(0));
                throw null;
            }
        }

        public abstract void j(c0 c0Var);

        public abstract void k();

        public long l() {
            return this.f2246c;
        }

        public long m() {
            return this.f2249f;
        }

        public long n() {
            return this.f2248e;
        }

        public long o() {
            return this.f2247d;
        }

        public abstract boolean p();

        public b q() {
            return new b();
        }

        public void r(c0 c0Var) {
        }

        public b s(z zVar, c0 c0Var) {
            return q().a(c0Var);
        }

        public b t(z zVar, c0 c0Var, int i6, List list) {
            return q().a(c0Var);
        }

        public abstract void u();

        void v(a aVar) {
            this.f2244a = aVar;
        }
    }

    private class m implements l.a {
        m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l.a
        public void a(c0 c0Var) {
            c0Var.G(true);
            if (c0Var.f2228h != null && c0Var.f2229i == null) {
                c0Var.f2228h = null;
            }
            c0Var.f2229i = null;
            if (c0Var.I() || RecyclerView.this.U0(c0Var.f2221a) || !c0Var.x()) {
                return;
            }
            RecyclerView.this.removeDetachedView(c0Var.f2221a, false);
        }
    }

    public static abstract class n {
        public void d(Rect rect, int i6, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(Rect rect, View view, RecyclerView recyclerView, z zVar) {
            d(rect, ((p) view.getLayoutParams()).a(), recyclerView);
        }

        public void f(Canvas canvas, RecyclerView recyclerView) {
        }

        public void g(Canvas canvas, RecyclerView recyclerView, z zVar) {
            f(canvas, recyclerView);
        }

        public void h(Canvas canvas, RecyclerView recyclerView) {
        }

        public void i(Canvas canvas, RecyclerView recyclerView, z zVar) {
            h(canvas, recyclerView);
        }
    }

    public static abstract class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.b f2255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView f2256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o.b f2257c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final o.b f2258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.recyclerview.widget.o f2259e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.recyclerview.widget.o f2260f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        y f2261g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f2262h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f2263i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f2264j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f2265k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f2266l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f2267m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f2268n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f2269o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f2270p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f2271q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f2272r;

        class a implements o.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.o.b
            public View a(int i6) {
                return o.this.I(i6);
            }

            @Override // androidx.recyclerview.widget.o.b
            public int b() {
                return o.this.o0() - o.this.f0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int c(View view) {
                return o.this.Q(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public int d() {
                return o.this.e0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int e(View view) {
                return o.this.T(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).rightMargin;
            }
        }

        class b implements o.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.o.b
            public View a(int i6) {
                return o.this.I(i6);
            }

            @Override // androidx.recyclerview.widget.o.b
            public int b() {
                return o.this.W() - o.this.d0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int c(View view) {
                return o.this.U(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public int d() {
                return o.this.g0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int e(View view) {
                return o.this.O(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).bottomMargin;
            }
        }

        public interface c {
            void a(int i6, int i7);
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f2275a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f2276b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f2277c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f2278d;
        }

        public o() {
            a aVar = new a();
            this.f2257c = aVar;
            b bVar = new b();
            this.f2258d = bVar;
            this.f2259e = new androidx.recyclerview.widget.o(aVar);
            this.f2260f = new androidx.recyclerview.widget.o(bVar);
            this.f2262h = false;
            this.f2263i = false;
            this.f2264j = false;
            this.f2265k = true;
            this.f2266l = true;
        }

        public static int K(int i6, int i7, int i8, int i9, boolean z5) {
            int iMax = Math.max(0, i6 - i8);
            if (z5) {
                if (i9 < 0) {
                    if (i9 != -1 || (i7 != Integer.MIN_VALUE && (i7 == 0 || i7 != 1073741824))) {
                        i7 = 0;
                        i9 = 0;
                    } else {
                        i9 = iMax;
                    }
                }
                i7 = 1073741824;
            } else {
                if (i9 < 0) {
                    if (i9 != -1) {
                        if (i9 == -2) {
                            i7 = (i7 == Integer.MIN_VALUE || i7 == 1073741824) ? Integer.MIN_VALUE : 0;
                        }
                        i7 = 0;
                        i9 = 0;
                    }
                    i9 = iMax;
                }
                i7 = 1073741824;
            }
            return View.MeasureSpec.makeMeasureSpec(i9, i7);
        }

        private int[] L(View view, Rect rect) {
            int[] iArr = new int[2];
            int iE0 = e0();
            int iG0 = g0();
            int iO0 = o0() - f0();
            int iW = W() - d0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i6 = left - iE0;
            int iMin = Math.min(0, i6);
            int i7 = top - iG0;
            int iMin2 = Math.min(0, i7);
            int i8 = iWidth - iO0;
            int iMax = Math.max(0, i8);
            int iMax2 = Math.max(0, iHeight - iW);
            if (Z() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i6, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i8);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i7, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            return iArr;
        }

        private void f(View view, int i6, boolean z5) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (z5 || c0VarF0.v()) {
                this.f2256b.f2174g.b(c0VarF0);
            } else {
                this.f2256b.f2174g.p(c0VarF0);
            }
            p pVar = (p) view.getLayoutParams();
            if (c0VarF0.L() || c0VarF0.w()) {
                if (c0VarF0.w()) {
                    c0VarF0.K();
                } else {
                    c0VarF0.e();
                }
                this.f2255a.c(view, i6, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f2256b) {
                int iM = this.f2255a.m(view);
                if (i6 == -1) {
                    i6 = this.f2255a.g();
                }
                if (iM == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f2256b.indexOfChild(view) + this.f2256b.P());
                }
                if (iM != i6) {
                    this.f2256b.f2188n.B0(iM, i6);
                }
            } else {
                this.f2255a.a(view, i6, false);
                pVar.f2281c = true;
                y yVar = this.f2261g;
                if (yVar != null && yVar.h()) {
                    this.f2261g.k(view);
                }
            }
            if (pVar.f2282d) {
                c0VarF0.f2221a.invalidate();
                pVar.f2282d = false;
            }
        }

        public static d i0(Context context, AttributeSet attributeSet, int i6, int i7) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m0.c.f12154f, i6, i7);
            dVar.f2275a = typedArrayObtainStyledAttributes.getInt(m0.c.f12155g, 1);
            dVar.f2276b = typedArrayObtainStyledAttributes.getInt(m0.c.f12165q, 1);
            dVar.f2277c = typedArrayObtainStyledAttributes.getBoolean(m0.c.f12164p, false);
            dVar.f2278d = typedArrayObtainStyledAttributes.getBoolean(m0.c.f12166r, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static int n(int i6, int i7, int i8) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i7, i8) : size : Math.min(size, Math.max(i7, i8));
        }

        private boolean t0(RecyclerView recyclerView, int i6, int i7) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iE0 = e0();
            int iG0 = g0();
            int iO0 = o0() - f0();
            int iW = W() - d0();
            Rect rect = this.f2256b.f2180j;
            P(focusedChild, rect);
            return rect.left - i6 < iO0 && rect.right - i6 > iE0 && rect.top - i7 < iW && rect.bottom - i7 > iG0;
        }

        private void v1(u uVar, int i6, View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0.J()) {
                return;
            }
            if (c0VarF0.t() && !c0VarF0.v() && !this.f2256b.f2186m.g()) {
                q1(i6);
                uVar.C(c0VarF0);
            } else {
                x(i6);
                uVar.D(view);
                this.f2256b.f2174g.k(c0VarF0);
            }
        }

        private static boolean w0(int i6, int i7, int i8) {
            int mode = View.MeasureSpec.getMode(i7);
            int size = View.MeasureSpec.getSize(i7);
            if (i8 > 0 && i6 != i8) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i6;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i6;
            }
            return true;
        }

        private void y(int i6, View view) {
            this.f2255a.d(i6);
        }

        void A(RecyclerView recyclerView, u uVar) {
            this.f2263i = false;
            I0(recyclerView, uVar);
        }

        public void A0(View view, int i6, int i7) {
            p pVar = (p) view.getLayoutParams();
            Rect rectJ0 = this.f2256b.j0(view);
            int i8 = i6 + rectJ0.left + rectJ0.right;
            int i9 = i7 + rectJ0.top + rectJ0.bottom;
            int iK = K(o0(), p0(), e0() + f0() + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin + i8, ((ViewGroup.MarginLayoutParams) pVar).width, k());
            int iK2 = K(W(), X(), g0() + d0() + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin + i9, ((ViewGroup.MarginLayoutParams) pVar).height, l());
            if (F1(view, iK, iK2, pVar)) {
                view.measure(iK, iK2);
            }
        }

        void A1(int i6, int i7) {
            this.f2271q = View.MeasureSpec.getSize(i6);
            int mode = View.MeasureSpec.getMode(i6);
            this.f2269o = mode;
            if (mode == 0 && !RecyclerView.f2162z0) {
                this.f2271q = 0;
            }
            this.f2272r = View.MeasureSpec.getSize(i7);
            int mode2 = View.MeasureSpec.getMode(i7);
            this.f2270p = mode2;
            if (mode2 != 0 || RecyclerView.f2162z0) {
                return;
            }
            this.f2272r = 0;
        }

        public View B(View view) {
            View viewR;
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView == null || (viewR = recyclerView.R(view)) == null || this.f2255a.n(viewR)) {
                return null;
            }
            return viewR;
        }

        public void B0(int i6, int i7) {
            View viewI = I(i6);
            if (viewI != null) {
                x(i6);
                h(viewI, i7);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i6 + this.f2256b.toString());
            }
        }

        public void B1(int i6, int i7) {
            this.f2256b.setMeasuredDimension(i6, i7);
        }

        public View C(int i6) {
            int iJ = J();
            for (int i7 = 0; i7 < iJ; i7++) {
                View viewI = I(i7);
                c0 c0VarF0 = RecyclerView.f0(viewI);
                if (c0VarF0 != null && c0VarF0.m() == i6 && !c0VarF0.J() && (this.f2256b.f2177h0.e() || !c0VarF0.v())) {
                    return viewI;
                }
            }
            return null;
        }

        public void C0(int i6) {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView != null) {
                recyclerView.y0(i6);
            }
        }

        public void C1(Rect rect, int i6, int i7) {
            B1(n(i6, rect.width() + e0() + f0(), c0()), n(i7, rect.height() + g0() + d0(), b0()));
        }

        public abstract p D();

        public void D0(int i6) {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView != null) {
                recyclerView.z0(i6);
            }
        }

        void D1(int i6, int i7) {
            int iJ = J();
            if (iJ == 0) {
                this.f2256b.w(i6, i7);
                return;
            }
            int i8 = Integer.MIN_VALUE;
            int i9 = Integer.MIN_VALUE;
            int i10 = Integer.MAX_VALUE;
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < iJ; i12++) {
                View viewI = I(i12);
                Rect rect = this.f2256b.f2180j;
                P(viewI, rect);
                int i13 = rect.left;
                if (i13 < i10) {
                    i10 = i13;
                }
                int i14 = rect.right;
                if (i14 > i8) {
                    i8 = i14;
                }
                int i15 = rect.top;
                if (i15 < i11) {
                    i11 = i15;
                }
                int i16 = rect.bottom;
                if (i16 > i9) {
                    i9 = i16;
                }
            }
            this.f2256b.f2180j.set(i10, i11, i8, i9);
            C1(this.f2256b.f2180j, i6, i7);
        }

        public p E(Context context, AttributeSet attributeSet) {
            return new p(context, attributeSet);
        }

        public void E0(g gVar, g gVar2) {
        }

        void E1(RecyclerView recyclerView) {
            int height;
            if (recyclerView == null) {
                this.f2256b = null;
                this.f2255a = null;
                height = 0;
                this.f2271q = 0;
            } else {
                this.f2256b = recyclerView;
                this.f2255a = recyclerView.f2172f;
                this.f2271q = recyclerView.getWidth();
                height = recyclerView.getHeight();
            }
            this.f2272r = height;
            this.f2269o = 1073741824;
            this.f2270p = 1073741824;
        }

        public p F(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof p ? new p((p) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new p((ViewGroup.MarginLayoutParams) layoutParams) : new p(layoutParams);
        }

        public boolean F0(RecyclerView recyclerView, ArrayList arrayList, int i6, int i7) {
            return false;
        }

        boolean F1(View view, int i6, int i7, p pVar) {
            return (!view.isLayoutRequested() && this.f2265k && w0(view.getWidth(), i6, ((ViewGroup.MarginLayoutParams) pVar).width) && w0(view.getHeight(), i7, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public int G() {
            return -1;
        }

        public void G0(RecyclerView recyclerView) {
        }

        boolean G1() {
            return false;
        }

        public int H(View view) {
            return ((p) view.getLayoutParams()).f2280b.bottom;
        }

        public void H0(RecyclerView recyclerView) {
        }

        boolean H1(View view, int i6, int i7, p pVar) {
            return (this.f2265k && w0(view.getMeasuredWidth(), i6, ((ViewGroup.MarginLayoutParams) pVar).width) && w0(view.getMeasuredHeight(), i7, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public View I(int i6) {
            androidx.recyclerview.widget.b bVar = this.f2255a;
            if (bVar != null) {
                return bVar.f(i6);
            }
            return null;
        }

        public void I0(RecyclerView recyclerView, u uVar) {
            H0(recyclerView);
        }

        public abstract void I1(RecyclerView recyclerView, z zVar, int i6);

        public int J() {
            androidx.recyclerview.widget.b bVar = this.f2255a;
            if (bVar != null) {
                return bVar.g();
            }
            return 0;
        }

        public abstract View J0(View view, int i6, u uVar, z zVar);

        public void J1(y yVar) {
            y yVar2 = this.f2261g;
            if (yVar2 != null && yVar != yVar2 && yVar2.h()) {
                this.f2261g.r();
            }
            this.f2261g = yVar;
            yVar.q(this.f2256b, this);
        }

        public void K0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f2256b;
            L0(recyclerView.f2166c, recyclerView.f2177h0, accessibilityEvent);
        }

        void K1() {
            y yVar = this.f2261g;
            if (yVar != null) {
                yVar.r();
            }
        }

        public void L0(u uVar, z zVar, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z5 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f2256b.canScrollVertically(-1) && !this.f2256b.canScrollHorizontally(-1) && !this.f2256b.canScrollHorizontally(1)) {
                z5 = false;
            }
            accessibilityEvent.setScrollable(z5);
            g gVar = this.f2256b.f2186m;
            if (gVar != null) {
                accessibilityEvent.setItemCount(gVar.c());
            }
        }

        public abstract boolean L1();

        public boolean M() {
            RecyclerView recyclerView = this.f2256b;
            return recyclerView != null && recyclerView.f2176h;
        }

        public void M0(u uVar, z zVar, f0.y yVar) {
            if (this.f2256b.canScrollVertically(-1) || this.f2256b.canScrollHorizontally(-1)) {
                yVar.a(Segment.SIZE);
                yVar.o0(true);
            }
            if (this.f2256b.canScrollVertically(1) || this.f2256b.canScrollHorizontally(1)) {
                yVar.a(_BufferKt.SEGMENTING_THRESHOLD);
                yVar.o0(true);
            }
            yVar.Y(y.b.a(k0(uVar, zVar), N(uVar, zVar), v0(uVar, zVar), l0(uVar, zVar)));
        }

        public int N(u uVar, z zVar) {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView == null || recyclerView.f2186m == null || !k()) {
                return 1;
            }
            return this.f2256b.f2186m.c();
        }

        void N0(f0.y yVar) {
            RecyclerView recyclerView = this.f2256b;
            M0(recyclerView.f2166c, recyclerView.f2177h0, yVar);
        }

        public int O(View view) {
            return view.getBottom() + H(view);
        }

        void O0(View view, f0.y yVar) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 == null || c0VarF0.v() || this.f2255a.n(c0VarF0.f2221a)) {
                return;
            }
            RecyclerView recyclerView = this.f2256b;
            P0(recyclerView.f2166c, recyclerView.f2177h0, view, yVar);
        }

        public void P(View view, Rect rect) {
            RecyclerView.g0(view, rect);
        }

        public void P0(u uVar, z zVar, View view, f0.y yVar) {
            yVar.Z(y.c.a(l() ? h0(view) : 0, 1, k() ? h0(view) : 0, 1, false, false));
        }

        public int Q(View view) {
            return view.getLeft() - a0(view);
        }

        public View Q0(View view, int i6) {
            return null;
        }

        public int R(View view) {
            Rect rect = ((p) view.getLayoutParams()).f2280b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void R0(RecyclerView recyclerView, int i6, int i7) {
        }

        public int S(View view) {
            Rect rect = ((p) view.getLayoutParams()).f2280b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void S0(RecyclerView recyclerView) {
        }

        public int T(View view) {
            return view.getRight() + j0(view);
        }

        public void T0(RecyclerView recyclerView, int i6, int i7, int i8) {
        }

        public int U(View view) {
            return view.getTop() - m0(view);
        }

        public void U0(RecyclerView recyclerView, int i6, int i7) {
        }

        public View V() {
            View focusedChild;
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f2255a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void V0(RecyclerView recyclerView, int i6, int i7) {
        }

        public int W() {
            return this.f2272r;
        }

        public void W0(RecyclerView recyclerView, int i6, int i7, Object obj) {
            V0(recyclerView, i6, i7);
        }

        public int X() {
            return this.f2270p;
        }

        public abstract void X0(u uVar, z zVar);

        public int Y() {
            RecyclerView recyclerView = this.f2256b;
            g adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.c();
            }
            return 0;
        }

        public void Y0(z zVar) {
        }

        public int Z() {
            return e0.b0.B(this.f2256b);
        }

        public void Z0(u uVar, z zVar, int i6, int i7) {
            this.f2256b.w(i6, i7);
        }

        public int a0(View view) {
            return ((p) view.getLayoutParams()).f2280b.left;
        }

        public boolean a1(RecyclerView recyclerView, View view, View view2) {
            return x0() || recyclerView.t0();
        }

        public void b(View view) {
            c(view, -1);
        }

        public int b0() {
            return e0.b0.C(this.f2256b);
        }

        public boolean b1(RecyclerView recyclerView, z zVar, View view, View view2) {
            return a1(recyclerView, view, view2);
        }

        public void c(View view, int i6) {
            f(view, i6, true);
        }

        public int c0() {
            return e0.b0.D(this.f2256b);
        }

        public abstract void c1(Parcelable parcelable);

        public void d(View view) {
            e(view, -1);
        }

        public int d0() {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public abstract Parcelable d1();

        public void e(View view, int i6) {
            f(view, i6, false);
        }

        public int e0() {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public void e1(int i6) {
        }

        public int f0() {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        void f1(y yVar) {
            if (this.f2261g == yVar) {
                this.f2261g = null;
            }
        }

        public void g(String str) {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView != null) {
                recyclerView.o(str);
            }
        }

        public int g0() {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        boolean g1(int i6, Bundle bundle) {
            RecyclerView recyclerView = this.f2256b;
            return h1(recyclerView.f2166c, recyclerView.f2177h0, i6, bundle);
        }

        public void h(View view, int i6) {
            i(view, i6, (p) view.getLayoutParams());
        }

        public int h0(View view) {
            return ((p) view.getLayoutParams()).a();
        }

        public boolean h1(u uVar, z zVar, int i6, Bundle bundle) {
            int iW;
            int iO0;
            int i7;
            int i8;
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView == null) {
                return false;
            }
            if (i6 == 4096) {
                iW = recyclerView.canScrollVertically(1) ? (W() - g0()) - d0() : 0;
                if (this.f2256b.canScrollHorizontally(1)) {
                    iO0 = (o0() - e0()) - f0();
                    i7 = iW;
                    i8 = iO0;
                }
                i7 = iW;
                i8 = 0;
            } else if (i6 != 8192) {
                i8 = 0;
                i7 = 0;
            } else {
                iW = recyclerView.canScrollVertically(-1) ? -((W() - g0()) - d0()) : 0;
                if (this.f2256b.canScrollHorizontally(-1)) {
                    iO0 = -((o0() - e0()) - f0());
                    i7 = iW;
                    i8 = iO0;
                }
                i7 = iW;
                i8 = 0;
            }
            if (i7 == 0 && i8 == 0) {
                return false;
            }
            this.f2256b.n1(i8, i7, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void i(View view, int i6, p pVar) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0.v()) {
                this.f2256b.f2174g.b(c0VarF0);
            } else {
                this.f2256b.f2174g.p(c0VarF0);
            }
            this.f2255a.c(view, i6, pVar, c0VarF0.v());
        }

        boolean i1(View view, int i6, Bundle bundle) {
            RecyclerView recyclerView = this.f2256b;
            return j1(recyclerView.f2166c, recyclerView.f2177h0, view, i6, bundle);
        }

        public void j(View view, Rect rect) {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.j0(view));
            }
        }

        public int j0(View view) {
            return ((p) view.getLayoutParams()).f2280b.right;
        }

        public boolean j1(u uVar, z zVar, View view, int i6, Bundle bundle) {
            return false;
        }

        public abstract boolean k();

        public int k0(u uVar, z zVar) {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView == null || recyclerView.f2186m == null || !l()) {
                return 1;
            }
            return this.f2256b.f2186m.c();
        }

        public void k1(u uVar) {
            for (int iJ = J() - 1; iJ >= 0; iJ--) {
                if (!RecyclerView.f0(I(iJ)).J()) {
                    n1(iJ, uVar);
                }
            }
        }

        public abstract boolean l();

        public int l0(u uVar, z zVar) {
            return 0;
        }

        void l1(u uVar) {
            int iJ = uVar.j();
            for (int i6 = iJ - 1; i6 >= 0; i6--) {
                View viewN = uVar.n(i6);
                c0 c0VarF0 = RecyclerView.f0(viewN);
                if (!c0VarF0.J()) {
                    c0VarF0.G(false);
                    if (c0VarF0.x()) {
                        this.f2256b.removeDetachedView(viewN, false);
                    }
                    l lVar = this.f2256b.M;
                    if (lVar != null) {
                        lVar.j(c0VarF0);
                    }
                    c0VarF0.G(true);
                    uVar.y(viewN);
                }
            }
            uVar.e();
            if (iJ > 0) {
                this.f2256b.invalidate();
            }
        }

        public boolean m(p pVar) {
            return pVar != null;
        }

        public int m0(View view) {
            return ((p) view.getLayoutParams()).f2280b.top;
        }

        public void m1(View view, u uVar) {
            p1(view);
            uVar.B(view);
        }

        public void n0(View view, boolean z5, Rect rect) {
            Matrix matrix;
            if (z5) {
                Rect rect2 = ((p) view.getLayoutParams()).f2280b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f2256b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f2256b.f2184l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void n1(int i6, u uVar) {
            View viewI = I(i6);
            q1(i6);
            uVar.B(viewI);
        }

        public abstract void o(int i6, int i7, z zVar, c cVar);

        public int o0() {
            return this.f2271q;
        }

        public boolean o1(Runnable runnable) {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void p(int i6, c cVar) {
        }

        public int p0() {
            return this.f2269o;
        }

        public void p1(View view) {
            this.f2255a.p(view);
        }

        public abstract int q(z zVar);

        boolean q0() {
            int iJ = J();
            for (int i6 = 0; i6 < iJ; i6++) {
                ViewGroup.LayoutParams layoutParams = I(i6).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void q1(int i6) {
            if (I(i6) != null) {
                this.f2255a.q(i6);
            }
        }

        public abstract int r(z zVar);

        public boolean r0() {
            return this.f2263i;
        }

        public boolean r1(RecyclerView recyclerView, View view, Rect rect, boolean z5) {
            return s1(recyclerView, view, rect, z5, false);
        }

        public abstract int s(z zVar);

        public abstract boolean s0();

        public boolean s1(RecyclerView recyclerView, View view, Rect rect, boolean z5, boolean z6) {
            int[] iArrL = L(view, rect);
            int i6 = iArrL[0];
            int i7 = iArrL[1];
            if ((z6 && !t0(recyclerView, i6, i7)) || (i6 == 0 && i7 == 0)) {
                return false;
            }
            if (z5) {
                recyclerView.scrollBy(i6, i7);
            } else {
                recyclerView.k1(i6, i7);
            }
            return true;
        }

        public abstract int t(z zVar);

        public void t1() {
            RecyclerView recyclerView = this.f2256b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public abstract int u(z zVar);

        public final boolean u0() {
            return this.f2266l;
        }

        public void u1() {
            this.f2262h = true;
        }

        public abstract int v(z zVar);

        public boolean v0(u uVar, z zVar) {
            return false;
        }

        public void w(u uVar) {
            for (int iJ = J() - 1; iJ >= 0; iJ--) {
                v1(uVar, iJ, I(iJ));
            }
        }

        public abstract int w1(int i6, u uVar, z zVar);

        public void x(int i6) {
            y(i6, I(i6));
        }

        public boolean x0() {
            y yVar = this.f2261g;
            return yVar != null && yVar.h();
        }

        public abstract void x1(int i6);

        public boolean y0(View view, boolean z5, boolean z6) {
            boolean z7 = this.f2259e.b(view, 24579) && this.f2260f.b(view, 24579);
            return z5 ? z7 : !z7;
        }

        public abstract int y1(int i6, u uVar, z zVar);

        void z(RecyclerView recyclerView) {
            this.f2263i = true;
            G0(recyclerView);
        }

        public void z0(View view, int i6, int i7, int i8, int i9) {
            p pVar = (p) view.getLayoutParams();
            Rect rect = pVar.f2280b;
            view.layout(i6 + rect.left + ((ViewGroup.MarginLayoutParams) pVar).leftMargin, i7 + rect.top + ((ViewGroup.MarginLayoutParams) pVar).topMargin, (i8 - rect.right) - ((ViewGroup.MarginLayoutParams) pVar).rightMargin, (i9 - rect.bottom) - ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
        }

        void z1(RecyclerView recyclerView) {
            A1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }
    }

    public static class p extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c0 f2279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Rect f2280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f2281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f2282d;

        public p(int i6, int i7) {
            super(i6, i7);
            this.f2280b = new Rect();
            this.f2281c = true;
            this.f2282d = false;
        }

        public int a() {
            return this.f2279a.m();
        }

        public boolean b() {
            return this.f2279a.y();
        }

        public boolean c() {
            return this.f2279a.v();
        }

        public boolean d() {
            return this.f2279a.t();
        }

        public p(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2280b = new Rect();
            this.f2281c = true;
            this.f2282d = false;
        }

        public p(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2280b = new Rect();
            this.f2281c = true;
            this.f2282d = false;
        }

        public p(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2280b = new Rect();
            this.f2281c = true;
            this.f2282d = false;
        }

        public p(p pVar) {
            super((ViewGroup.LayoutParams) pVar);
            this.f2280b = new Rect();
            this.f2281c = true;
            this.f2282d = false;
        }
    }

    public static abstract class q {
        public abstract boolean a(int i6, int i7);
    }

    public interface r {
        boolean a(RecyclerView recyclerView, MotionEvent motionEvent);

        void b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z5);
    }

    public static abstract class s {
        public void a(RecyclerView recyclerView, int i6) {
        }

        public abstract void b(RecyclerView recyclerView, int i6, int i7);
    }

    public static class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray f2283a = new SparseArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2284b = 0;

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ArrayList f2285a = new ArrayList();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f2286b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f2287c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f2288d = 0;

            a() {
            }
        }

        private a g(int i6) {
            a aVar = (a) this.f2283a.get(i6);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f2283a.put(i6, aVar2);
            return aVar2;
        }

        void a() {
            this.f2284b++;
        }

        public void b() {
            for (int i6 = 0; i6 < this.f2283a.size(); i6++) {
                ((a) this.f2283a.valueAt(i6)).f2285a.clear();
            }
        }

        void c() {
            this.f2284b--;
        }

        void d(int i6, long j6) {
            a aVarG = g(i6);
            aVarG.f2288d = j(aVarG.f2288d, j6);
        }

        void e(int i6, long j6) {
            a aVarG = g(i6);
            aVarG.f2287c = j(aVarG.f2287c, j6);
        }

        public c0 f(int i6) {
            a aVar = (a) this.f2283a.get(i6);
            if (aVar == null || aVar.f2285a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = aVar.f2285a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((c0) arrayList.get(size)).r()) {
                    return (c0) arrayList.remove(size);
                }
            }
            return null;
        }

        void h(g gVar, g gVar2, boolean z5) {
            if (gVar != null) {
                c();
            }
            if (!z5 && this.f2284b == 0) {
                b();
            }
            if (gVar2 != null) {
                a();
            }
        }

        public void i(c0 c0Var) {
            int iL = c0Var.l();
            ArrayList arrayList = g(iL).f2285a;
            if (((a) this.f2283a.get(iL)).f2286b <= arrayList.size()) {
                return;
            }
            c0Var.D();
            arrayList.add(c0Var);
        }

        long j(long j6, long j7) {
            return j6 == 0 ? j7 : ((j6 / 4) * 3) + (j7 / 4);
        }

        boolean k(int i6, long j6, long j7) {
            long j8 = g(i6).f2288d;
            return j8 == 0 || j6 + j8 < j7;
        }

        boolean l(int i6, long j6, long j7) {
            long j8 = g(i6).f2287c;
            return j8 == 0 || j6 + j8 < j7;
        }
    }

    public final class u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList f2289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList f2290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList f2291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f2292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f2293e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f2294f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        t f2295g;

        public u() {
            ArrayList arrayList = new ArrayList();
            this.f2289a = arrayList;
            this.f2290b = null;
            this.f2291c = new ArrayList();
            this.f2292d = Collections.unmodifiableList(arrayList);
            this.f2293e = 2;
            this.f2294f = 2;
        }

        private boolean H(c0 c0Var, int i6, int i7, long j6) {
            c0Var.f2238r = RecyclerView.this;
            int iL = c0Var.l();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j6 != Long.MAX_VALUE && !this.f2295g.k(iL, nanoTime, j6)) {
                return false;
            }
            RecyclerView.this.f2186m.a(c0Var, i6);
            this.f2295g.d(c0Var.l(), RecyclerView.this.getNanoTime() - nanoTime);
            b(c0Var);
            if (!RecyclerView.this.f2177h0.e()) {
                return true;
            }
            c0Var.f2227g = i7;
            return true;
        }

        private void b(c0 c0Var) {
            if (RecyclerView.this.s0()) {
                View view = c0Var.f2221a;
                if (e0.b0.z(view) == 0) {
                    e0.b0.u0(view, 1);
                }
                androidx.recyclerview.widget.k kVar = RecyclerView.this.f2191o0;
                if (kVar == null) {
                    return;
                }
                e0.a aVarN = kVar.n();
                if (aVarN instanceof k.a) {
                    ((k.a) aVarN).o(view);
                }
                e0.b0.l0(view, aVarN);
            }
        }

        private void q(ViewGroup viewGroup, boolean z5) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z5) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void r(c0 c0Var) {
            View view = c0Var.f2221a;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        void A(int i6) {
            a((c0) this.f2291c.get(i6), true);
            this.f2291c.remove(i6);
        }

        public void B(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0.x()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (c0VarF0.w()) {
                c0VarF0.K();
            } else if (c0VarF0.L()) {
                c0VarF0.e();
            }
            C(c0VarF0);
            if (RecyclerView.this.M == null || c0VarF0.u()) {
                return;
            }
            RecyclerView.this.M.j(c0VarF0);
        }

        void C(c0 c0Var) {
            boolean z5;
            boolean z6 = true;
            if (c0Var.w() || c0Var.f2221a.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(c0Var.w());
                sb.append(" isAttached:");
                sb.append(c0Var.f2221a.getParent() != null);
                sb.append(RecyclerView.this.P());
                throw new IllegalArgumentException(sb.toString());
            }
            if (c0Var.x()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + c0Var + RecyclerView.this.P());
            }
            if (c0Var.J()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.P());
            }
            boolean zH = c0Var.h();
            g gVar = RecyclerView.this.f2186m;
            if ((gVar != null && zH && gVar.m(c0Var)) || c0Var.u()) {
                if (this.f2294f <= 0 || c0Var.p(526)) {
                    z5 = false;
                } else {
                    int size = this.f2291c.size();
                    if (size >= this.f2294f && size > 0) {
                        A(0);
                        size--;
                    }
                    if (RecyclerView.B0 && size > 0 && !RecyclerView.this.f2175g0.d(c0Var.f2223c)) {
                        int i6 = size - 1;
                        while (i6 >= 0) {
                            if (!RecyclerView.this.f2175g0.d(((c0) this.f2291c.get(i6)).f2223c)) {
                                break;
                            } else {
                                i6--;
                            }
                        }
                        size = i6 + 1;
                    }
                    this.f2291c.add(size, c0Var);
                    z5 = true;
                }
                if (z5) {
                    z = z5;
                    z6 = false;
                } else {
                    a(c0Var, true);
                    z = z5;
                }
            } else {
                z6 = false;
            }
            RecyclerView.this.f2174g.q(c0Var);
            if (z || z6 || !zH) {
                return;
            }
            c0Var.f2238r = null;
        }

        void D(View view) {
            ArrayList arrayList;
            c0 c0VarF0 = RecyclerView.f0(view);
            if (!c0VarF0.p(12) && c0VarF0.y() && !RecyclerView.this.p(c0VarF0)) {
                if (this.f2290b == null) {
                    this.f2290b = new ArrayList();
                }
                c0VarF0.H(this, true);
                arrayList = this.f2290b;
            } else {
                if (c0VarF0.t() && !c0VarF0.v() && !RecyclerView.this.f2186m.g()) {
                    throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.P());
                }
                c0VarF0.H(this, false);
                arrayList = this.f2289a;
            }
            arrayList.add(c0VarF0);
        }

        void E(t tVar) {
            t tVar2 = this.f2295g;
            if (tVar2 != null) {
                tVar2.c();
            }
            this.f2295g = tVar;
            if (tVar == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f2295g.a();
        }

        void F(a0 a0Var) {
        }

        public void G(int i6) {
            this.f2293e = i6;
            K();
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x012c A[PHI: r1 r4
          0x012c: PHI (r1v12 androidx.recyclerview.widget.RecyclerView$c0) = (r1v11 androidx.recyclerview.widget.RecyclerView$c0), (r1v30 androidx.recyclerview.widget.RecyclerView$c0) binds: [B:28:0x005d, B:45:0x00ad] A[DONT_GENERATE, DONT_INLINE]
          0x012c: PHI (r4v3 boolean) = (r4v2 boolean), (r4v7 boolean) binds: [B:28:0x005d, B:45:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01b7  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x01cc A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:95:0x01cf  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        c0 I(int i6, boolean z5, long j6) {
            c0 c0VarL;
            c0 c0Var;
            boolean z6;
            ViewGroup.LayoutParams layoutParams;
            p pVar;
            ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
            RecyclerView recyclerViewV;
            if (i6 < 0 || i6 >= RecyclerView.this.f2177h0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i6 + "(" + i6 + "). Item count:" + RecyclerView.this.f2177h0.b() + RecyclerView.this.P());
            }
            if (RecyclerView.this.f2177h0.e()) {
                c0VarL = h(i6);
                boolean z7 = c0VarL != null;
                if (c0VarL == null && (c0VarL = m(i6, z5)) != null) {
                    if (L(c0VarL)) {
                        if (!z5) {
                            c0VarL.b(4);
                            if (c0VarL.w()) {
                                RecyclerView.this.removeDetachedView(c0VarL.f2221a, false);
                                c0VarL.K();
                            } else if (c0VarL.L()) {
                                c0VarL.e();
                            }
                            C(c0VarL);
                        }
                        c0VarL = null;
                    } else {
                        z7 = true;
                    }
                }
                if (c0VarL != null) {
                    c0Var = c0VarL;
                } else {
                    int iM = RecyclerView.this.f2170e.m(i6);
                    if (iM < 0 || iM >= RecyclerView.this.f2186m.c()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i6 + "(offset:" + iM + ").state:" + RecyclerView.this.f2177h0.b() + RecyclerView.this.P());
                    }
                    int iE = RecyclerView.this.f2186m.e(iM);
                    if (RecyclerView.this.f2186m.g() && (c0VarL = l(RecyclerView.this.f2186m.d(iM), iE, z5)) != null) {
                        c0VarL.f2223c = iM;
                        z7 = true;
                    }
                    if (c0VarL == null) {
                        c0 c0VarF = i().f(iE);
                        if (c0VarF != null) {
                            c0VarF.D();
                            if (RecyclerView.f2161y0) {
                                r(c0VarF);
                            }
                        }
                        c0VarL = c0VarF;
                    }
                    if (c0VarL == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j6 != Long.MAX_VALUE && !this.f2295g.l(iE, nanoTime, j6)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        c0 c0VarB = recyclerView.f2186m.b(recyclerView, iE);
                        if (RecyclerView.B0 && (recyclerViewV = RecyclerView.V(c0VarB.f2221a)) != null) {
                            c0VarB.f2222b = new WeakReference(recyclerViewV);
                        }
                        this.f2295g.e(iE, RecyclerView.this.getNanoTime() - nanoTime);
                        c0Var = c0VarB;
                    }
                }
                z6 = z7;
                if (z6 && !RecyclerView.this.f2177h0.e() && c0Var.p(Segment.SIZE)) {
                    c0Var.F(0, Segment.SIZE);
                    if (RecyclerView.this.f2177h0.f2324k) {
                        int iE2 = l.e(c0Var) | _BufferKt.SEGMENTING_THRESHOLD;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.Q0(c0Var, recyclerView2.M.t(recyclerView2.f2177h0, c0Var, iE2, c0Var.o()));
                    }
                }
                if (RecyclerView.this.f2177h0.e() || !c0Var.s()) {
                    boolean zH = (c0Var.s() || c0Var.z() || c0Var.t()) ? H(c0Var, RecyclerView.this.f2170e.m(i6), i6, j6) : false;
                    layoutParams = c0Var.f2221a.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
                    } else {
                        if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                            pVar = (p) layoutParams;
                            pVar.f2279a = c0Var;
                            pVar.f2282d = !z6 && zH;
                            return c0Var;
                        }
                        layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams);
                    }
                    pVar = (p) layoutParamsGenerateLayoutParams;
                    c0Var.f2221a.setLayoutParams(pVar);
                    pVar.f2279a = c0Var;
                    pVar.f2282d = !z6 && zH;
                    return c0Var;
                }
                c0Var.f2227g = i6;
                layoutParams = c0Var.f2221a.getLayoutParams();
                if (layoutParams == null) {
                }
                pVar = (p) layoutParamsGenerateLayoutParams;
                c0Var.f2221a.setLayoutParams(pVar);
                pVar.f2279a = c0Var;
                pVar.f2282d = !z6 && zH;
                return c0Var;
            }
            c0VarL = null;
            if (c0VarL == null) {
                if (L(c0VarL)) {
                }
            }
            if (c0VarL != null) {
            }
            z6 = z7;
            if (z6) {
                c0Var.F(0, Segment.SIZE);
                if (RecyclerView.this.f2177h0.f2324k) {
                }
            }
            if (RecyclerView.this.f2177h0.e()) {
                if (c0Var.s()) {
                }
            }
            layoutParams = c0Var.f2221a.getLayoutParams();
            if (layoutParams == null) {
            }
            pVar = (p) layoutParamsGenerateLayoutParams;
            c0Var.f2221a.setLayoutParams(pVar);
            pVar.f2279a = c0Var;
            pVar.f2282d = !z6 && zH;
            return c0Var;
        }

        void J(c0 c0Var) {
            (c0Var.f2235o ? this.f2290b : this.f2289a).remove(c0Var);
            c0Var.f2234n = null;
            c0Var.f2235o = false;
            c0Var.e();
        }

        void K() {
            o oVar = RecyclerView.this.f2188n;
            this.f2294f = this.f2293e + (oVar != null ? oVar.f2267m : 0);
            for (int size = this.f2291c.size() - 1; size >= 0 && this.f2291c.size() > this.f2294f; size--) {
                A(size);
            }
        }

        boolean L(c0 c0Var) {
            if (c0Var.v()) {
                return RecyclerView.this.f2177h0.e();
            }
            int i6 = c0Var.f2223c;
            if (i6 >= 0 && i6 < RecyclerView.this.f2186m.c()) {
                if (RecyclerView.this.f2177h0.e() || RecyclerView.this.f2186m.e(c0Var.f2223c) == c0Var.l()) {
                    return !RecyclerView.this.f2186m.g() || c0Var.k() == RecyclerView.this.f2186m.d(c0Var.f2223c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + c0Var + RecyclerView.this.P());
        }

        void M(int i6, int i7) {
            int i8;
            int i9 = i7 + i6;
            for (int size = this.f2291c.size() - 1; size >= 0; size--) {
                c0 c0Var = (c0) this.f2291c.get(size);
                if (c0Var != null && (i8 = c0Var.f2223c) >= i6 && i8 < i9) {
                    c0Var.b(2);
                    A(size);
                }
            }
        }

        void a(c0 c0Var, boolean z5) {
            RecyclerView.r(c0Var);
            View view = c0Var.f2221a;
            androidx.recyclerview.widget.k kVar = RecyclerView.this.f2191o0;
            if (kVar != null) {
                e0.a aVarN = kVar.n();
                e0.b0.l0(view, aVarN instanceof k.a ? ((k.a) aVarN).n(view) : null);
            }
            if (z5) {
                g(c0Var);
            }
            c0Var.f2238r = null;
            i().i(c0Var);
        }

        public void c() {
            this.f2289a.clear();
            z();
        }

        void d() {
            int size = this.f2291c.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((c0) this.f2291c.get(i6)).c();
            }
            int size2 = this.f2289a.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((c0) this.f2289a.get(i7)).c();
            }
            ArrayList arrayList = this.f2290b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    ((c0) this.f2290b.get(i8)).c();
                }
            }
        }

        void e() {
            this.f2289a.clear();
            ArrayList arrayList = this.f2290b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i6) {
            if (i6 >= 0 && i6 < RecyclerView.this.f2177h0.b()) {
                return !RecyclerView.this.f2177h0.e() ? i6 : RecyclerView.this.f2170e.m(i6);
            }
            throw new IndexOutOfBoundsException("invalid position " + i6 + ". State item count is " + RecyclerView.this.f2177h0.b() + RecyclerView.this.P());
        }

        void g(c0 c0Var) {
            RecyclerView.this.getClass();
            g gVar = RecyclerView.this.f2186m;
            if (gVar != null) {
                gVar.p(c0Var);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f2177h0 != null) {
                recyclerView.f2174g.q(c0Var);
            }
        }

        c0 h(int i6) {
            int size;
            int iM;
            ArrayList arrayList = this.f2290b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i7 = 0; i7 < size; i7++) {
                    c0 c0Var = (c0) this.f2290b.get(i7);
                    if (!c0Var.L() && c0Var.m() == i6) {
                        c0Var.b(32);
                        return c0Var;
                    }
                }
                if (RecyclerView.this.f2186m.g() && (iM = RecyclerView.this.f2170e.m(i6)) > 0 && iM < RecyclerView.this.f2186m.c()) {
                    long jD = RecyclerView.this.f2186m.d(iM);
                    for (int i8 = 0; i8 < size; i8++) {
                        c0 c0Var2 = (c0) this.f2290b.get(i8);
                        if (!c0Var2.L() && c0Var2.k() == jD) {
                            c0Var2.b(32);
                            return c0Var2;
                        }
                    }
                }
            }
            return null;
        }

        t i() {
            if (this.f2295g == null) {
                this.f2295g = new t();
            }
            return this.f2295g;
        }

        int j() {
            return this.f2289a.size();
        }

        public List k() {
            return this.f2292d;
        }

        c0 l(long j6, int i6, boolean z5) {
            for (int size = this.f2289a.size() - 1; size >= 0; size--) {
                c0 c0Var = (c0) this.f2289a.get(size);
                if (c0Var.k() == j6 && !c0Var.L()) {
                    if (i6 == c0Var.l()) {
                        c0Var.b(32);
                        if (c0Var.v() && !RecyclerView.this.f2177h0.e()) {
                            c0Var.F(2, 14);
                        }
                        return c0Var;
                    }
                    if (!z5) {
                        this.f2289a.remove(size);
                        RecyclerView.this.removeDetachedView(c0Var.f2221a, false);
                        y(c0Var.f2221a);
                    }
                }
            }
            int size2 = this.f2291c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                c0 c0Var2 = (c0) this.f2291c.get(size2);
                if (c0Var2.k() == j6 && !c0Var2.r()) {
                    if (i6 == c0Var2.l()) {
                        if (!z5) {
                            this.f2291c.remove(size2);
                        }
                        return c0Var2;
                    }
                    if (!z5) {
                        A(size2);
                        return null;
                    }
                }
            }
        }

        c0 m(int i6, boolean z5) {
            View viewE;
            int size = this.f2289a.size();
            for (int i7 = 0; i7 < size; i7++) {
                c0 c0Var = (c0) this.f2289a.get(i7);
                if (!c0Var.L() && c0Var.m() == i6 && !c0Var.t() && (RecyclerView.this.f2177h0.f2321h || !c0Var.v())) {
                    c0Var.b(32);
                    return c0Var;
                }
            }
            if (z5 || (viewE = RecyclerView.this.f2172f.e(i6)) == null) {
                int size2 = this.f2291c.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    c0 c0Var2 = (c0) this.f2291c.get(i8);
                    if (!c0Var2.t() && c0Var2.m() == i6 && !c0Var2.r()) {
                        if (!z5) {
                            this.f2291c.remove(i8);
                        }
                        return c0Var2;
                    }
                }
                return null;
            }
            c0 c0VarF0 = RecyclerView.f0(viewE);
            RecyclerView.this.f2172f.s(viewE);
            int iM = RecyclerView.this.f2172f.m(viewE);
            if (iM != -1) {
                RecyclerView.this.f2172f.d(iM);
                D(viewE);
                c0VarF0.b(8224);
                return c0VarF0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + c0VarF0 + RecyclerView.this.P());
        }

        View n(int i6) {
            return ((c0) this.f2289a.get(i6)).f2221a;
        }

        public View o(int i6) {
            return p(i6, false);
        }

        View p(int i6, boolean z5) {
            return I(i6, z5, Long.MAX_VALUE).f2221a;
        }

        void s() {
            int size = this.f2291c.size();
            for (int i6 = 0; i6 < size; i6++) {
                p pVar = (p) ((c0) this.f2291c.get(i6)).f2221a.getLayoutParams();
                if (pVar != null) {
                    pVar.f2281c = true;
                }
            }
        }

        void t() {
            int size = this.f2291c.size();
            for (int i6 = 0; i6 < size; i6++) {
                c0 c0Var = (c0) this.f2291c.get(i6);
                if (c0Var != null) {
                    c0Var.b(6);
                    c0Var.a(null);
                }
            }
            g gVar = RecyclerView.this.f2186m;
            if (gVar == null || !gVar.g()) {
                z();
            }
        }

        void u(int i6, int i7) {
            int size = this.f2291c.size();
            for (int i8 = 0; i8 < size; i8++) {
                c0 c0Var = (c0) this.f2291c.get(i8);
                if (c0Var != null && c0Var.f2223c >= i6) {
                    c0Var.A(i7, true);
                }
            }
        }

        void v(int i6, int i7) {
            int i8;
            int i9;
            int i10;
            int i11;
            if (i6 < i7) {
                i8 = -1;
                i10 = i6;
                i9 = i7;
            } else {
                i8 = 1;
                i9 = i6;
                i10 = i7;
            }
            int size = this.f2291c.size();
            for (int i12 = 0; i12 < size; i12++) {
                c0 c0Var = (c0) this.f2291c.get(i12);
                if (c0Var != null && (i11 = c0Var.f2223c) >= i10 && i11 <= i9) {
                    if (i11 == i6) {
                        c0Var.A(i7 - i6, false);
                    } else {
                        c0Var.A(i8, false);
                    }
                }
            }
        }

        void w(int i6, int i7, boolean z5) {
            int i8 = i6 + i7;
            for (int size = this.f2291c.size() - 1; size >= 0; size--) {
                c0 c0Var = (c0) this.f2291c.get(size);
                if (c0Var != null) {
                    int i9 = c0Var.f2223c;
                    if (i9 >= i8) {
                        c0Var.A(-i7, z5);
                    } else if (i9 >= i6) {
                        c0Var.b(8);
                        A(size);
                    }
                }
            }
        }

        void x(g gVar, g gVar2, boolean z5) {
            c();
            i().h(gVar, gVar2, z5);
        }

        void y(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            c0VarF0.f2234n = null;
            c0VarF0.f2235o = false;
            c0VarF0.e();
            C(c0VarF0);
        }

        void z() {
            for (int size = this.f2291c.size() - 1; size >= 0; size--) {
                A(size);
            }
            this.f2291c.clear();
            if (RecyclerView.B0) {
                RecyclerView.this.f2175g0.b();
            }
        }
    }

    public interface v {
    }

    private class w extends i {
        w() {
        }
    }

    public static class x extends h0.a {
        public static final Parcelable.Creator<x> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Parcelable f2298c;

        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public x createFromParcel(Parcel parcel) {
                return new x(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public x createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new x(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public x[] newArray(int i6) {
                return new x[i6];
            }
        }

        x(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2298c = parcel.readParcelable(classLoader == null ? o.class.getClassLoader() : classLoader);
        }

        void f(x xVar) {
            this.f2298c = xVar.f2298c;
        }

        @Override // h0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeParcelable(this.f2298c, 0);
        }

        x(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static abstract class y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView f2300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o f2301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2302d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f2303e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f2304f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f2306h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f2299a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final a f2305g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f2307a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f2308b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f2309c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f2310d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Interpolator f2311e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f2312f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f2313g;

            public a(int i6, int i7) {
                this(i6, i7, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.f2311e != null && this.f2309c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f2309c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f2310d >= 0;
            }

            public void b(int i6) {
                this.f2310d = i6;
            }

            void c(RecyclerView recyclerView) {
                int i6 = this.f2310d;
                if (i6 >= 0) {
                    this.f2310d = -1;
                    recyclerView.v0(i6);
                    this.f2312f = false;
                } else {
                    if (!this.f2312f) {
                        this.f2313g = 0;
                        return;
                    }
                    e();
                    recyclerView.f2171e0.f(this.f2307a, this.f2308b, this.f2309c, this.f2311e);
                    int i7 = this.f2313g + 1;
                    this.f2313g = i7;
                    if (i7 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f2312f = false;
                }
            }

            public void d(int i6, int i7, int i8, Interpolator interpolator) {
                this.f2307a = i6;
                this.f2308b = i7;
                this.f2309c = i8;
                this.f2311e = interpolator;
                this.f2312f = true;
            }

            public a(int i6, int i7, int i8, Interpolator interpolator) {
                this.f2310d = -1;
                this.f2312f = false;
                this.f2313g = 0;
                this.f2307a = i6;
                this.f2308b = i7;
                this.f2309c = i8;
                this.f2311e = interpolator;
            }
        }

        public interface b {
            PointF a(int i6);
        }

        public PointF a(int i6) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).a(i6);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i6) {
            return this.f2300b.f2188n.C(i6);
        }

        public int c() {
            return this.f2300b.f2188n.J();
        }

        public int d(View view) {
            return this.f2300b.d0(view);
        }

        public o e() {
            return this.f2301c;
        }

        public int f() {
            return this.f2299a;
        }

        public boolean g() {
            return this.f2302d;
        }

        public boolean h() {
            return this.f2303e;
        }

        protected void i(PointF pointF) {
            float f6 = pointF.x;
            float f7 = pointF.y;
            float fSqrt = (float) Math.sqrt((f6 * f6) + (f7 * f7));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        void j(int i6, int i7) {
            PointF pointFA;
            RecyclerView recyclerView = this.f2300b;
            if (this.f2299a == -1 || recyclerView == null) {
                r();
            }
            if (this.f2302d && this.f2304f == null && this.f2301c != null && (pointFA = a(this.f2299a)) != null) {
                float f6 = pointFA.x;
                if (f6 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.f1((int) Math.signum(f6), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f2302d = false;
            View view = this.f2304f;
            if (view != null) {
                if (d(view) == this.f2299a) {
                    o(this.f2304f, recyclerView.f2177h0, this.f2305g);
                    this.f2305g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f2304f = null;
                }
            }
            if (this.f2303e) {
                l(i6, i7, recyclerView.f2177h0, this.f2305g);
                boolean zA = this.f2305g.a();
                this.f2305g.c(recyclerView);
                if (zA && this.f2303e) {
                    this.f2302d = true;
                    recyclerView.f2171e0.e();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f2304f = view;
            }
        }

        protected abstract void l(int i6, int i7, z zVar, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, z zVar, a aVar);

        public void p(int i6) {
            this.f2299a = i6;
        }

        void q(RecyclerView recyclerView, o oVar) {
            recyclerView.f2171e0.g();
            if (this.f2306h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f2300b = recyclerView;
            this.f2301c = oVar;
            int i6 = this.f2299a;
            if (i6 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f2177h0.f2314a = i6;
            this.f2303e = true;
            this.f2302d = true;
            this.f2304f = b(f());
            m();
            this.f2300b.f2171e0.e();
            this.f2306h = true;
        }

        protected final void r() {
            if (this.f2303e) {
                this.f2303e = false;
                n();
                this.f2300b.f2177h0.f2314a = -1;
                this.f2304f = null;
                this.f2299a = -1;
                this.f2302d = false;
                this.f2301c.f1(this);
                this.f2301c = null;
                this.f2300b = null;
            }
        }
    }

    public static class z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray f2315b;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f2326m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f2327n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f2328o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f2329p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f2330q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2314a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2316c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2317d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2318e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f2319f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f2320g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f2321h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f2322i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f2323j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f2324k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f2325l = false;

        void a(int i6) {
            if ((this.f2318e & i6) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i6) + " but it is " + Integer.toBinaryString(this.f2318e));
        }

        public int b() {
            return this.f2321h ? this.f2316c - this.f2317d : this.f2319f;
        }

        public int c() {
            return this.f2314a;
        }

        public boolean d() {
            return this.f2314a != -1;
        }

        public boolean e() {
            return this.f2321h;
        }

        void f(g gVar) {
            this.f2318e = 1;
            this.f2319f = gVar.c();
            this.f2321h = false;
            this.f2322i = false;
            this.f2323j = false;
        }

        public boolean g() {
            return this.f2325l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f2314a + ", mData=" + this.f2315b + ", mItemCount=" + this.f2319f + ", mIsMeasuring=" + this.f2323j + ", mPreviousLayoutItemCount=" + this.f2316c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f2317d + ", mStructureChanged=" + this.f2320g + ", mInPreLayout=" + this.f2321h + ", mRunSimpleAnimations=" + this.f2324k + ", mRunPredictiveAnimations=" + this.f2325l + '}';
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        f2161y0 = false;
        f2162z0 = i6 >= 23;
        A0 = true;
        B0 = true;
        C0 = false;
        D0 = false;
        Class cls = Integer.TYPE;
        E0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        F0 = new c();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m0.a.f12145a);
    }

    private void A() {
        int i6 = this.f2210z;
        this.f2210z = 0;
        if (i6 == 0 || !s0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        f0.b.b(accessibilityEventObtain, i6);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void C() {
        this.f2177h0.a(1);
        Q(this.f2177h0);
        this.f2177h0.f2323j = false;
        p1();
        this.f2174g.f();
        F0();
        N0();
        c1();
        z zVar = this.f2177h0;
        zVar.f2322i = zVar.f2324k && this.f2185l0;
        this.f2185l0 = false;
        this.f2183k0 = false;
        zVar.f2321h = zVar.f2325l;
        zVar.f2319f = this.f2186m.c();
        U(this.f2193p0);
        if (this.f2177h0.f2324k) {
            int iG = this.f2172f.g();
            for (int i6 = 0; i6 < iG; i6++) {
                c0 c0VarF0 = f0(this.f2172f.f(i6));
                if (!c0VarF0.J() && (!c0VarF0.t() || this.f2186m.g())) {
                    this.f2174g.e(c0VarF0, this.M.t(this.f2177h0, c0VarF0, l.e(c0VarF0), c0VarF0.o()));
                    if (this.f2177h0.f2322i && c0VarF0.y() && !c0VarF0.v() && !c0VarF0.J() && !c0VarF0.t()) {
                        this.f2174g.c(c0(c0VarF0), c0VarF0);
                    }
                }
            }
        }
        if (this.f2177h0.f2325l) {
            d1();
            z zVar2 = this.f2177h0;
            boolean z5 = zVar2.f2320g;
            zVar2.f2320g = false;
            this.f2188n.X0(this.f2166c, zVar2);
            this.f2177h0.f2320g = z5;
            for (int i7 = 0; i7 < this.f2172f.g(); i7++) {
                c0 c0VarF02 = f0(this.f2172f.f(i7));
                if (!c0VarF02.J() && !this.f2174g.i(c0VarF02)) {
                    int iE = l.e(c0VarF02);
                    boolean zP = c0VarF02.p(Segment.SIZE);
                    if (!zP) {
                        iE |= _BufferKt.SEGMENTING_THRESHOLD;
                    }
                    l.b bVarT = this.M.t(this.f2177h0, c0VarF02, iE, c0VarF02.o());
                    if (zP) {
                        Q0(c0VarF02, bVarT);
                    } else {
                        this.f2174g.a(c0VarF02, bVarT);
                    }
                }
            }
        }
        s();
        G0();
        r1(false);
        this.f2177h0.f2318e = 2;
    }

    private void D() {
        p1();
        F0();
        this.f2177h0.a(6);
        this.f2170e.j();
        this.f2177h0.f2319f = this.f2186m.c();
        z zVar = this.f2177h0;
        zVar.f2317d = 0;
        zVar.f2321h = false;
        this.f2188n.X0(this.f2166c, zVar);
        z zVar2 = this.f2177h0;
        zVar2.f2320g = false;
        this.f2168d = null;
        zVar2.f2324k = zVar2.f2324k && this.M != null;
        zVar2.f2318e = 4;
        G0();
        r1(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void E() {
        this.f2177h0.a(4);
        p1();
        F0();
        z zVar = this.f2177h0;
        zVar.f2318e = 1;
        if (zVar.f2324k) {
            for (int iG = this.f2172f.g() - 1; iG >= 0; iG--) {
                c0 c0VarF0 = f0(this.f2172f.f(iG));
                if (!c0VarF0.J()) {
                    long jC0 = c0(c0VarF0);
                    l.b bVarS = this.M.s(this.f2177h0, c0VarF0);
                    c0 c0VarG = this.f2174g.g(jC0);
                    if (c0VarG == null || c0VarG.J()) {
                        this.f2174g.d(c0VarF0, bVarS);
                    } else {
                        boolean zH = this.f2174g.h(c0VarG);
                        boolean zH2 = this.f2174g.h(c0VarF0);
                        if (!zH || c0VarG != c0VarF0) {
                            l.b bVarN = this.f2174g.n(c0VarG);
                            this.f2174g.d(c0VarF0, bVarS);
                            l.b bVarM = this.f2174g.m(c0VarF0);
                            if (bVarN == null) {
                                k0(jC0, c0VarF0, c0VarG);
                            } else {
                                m(c0VarG, c0VarF0, bVarN, bVarM, zH, zH2);
                            }
                        }
                    }
                }
            }
            this.f2174g.o(this.f2207w0);
        }
        this.f2188n.l1(this.f2166c);
        z zVar2 = this.f2177h0;
        zVar2.f2316c = zVar2.f2319f;
        this.D = false;
        this.E = false;
        zVar2.f2324k = false;
        zVar2.f2325l = false;
        this.f2188n.f2262h = false;
        ArrayList arrayList = this.f2166c.f2290b;
        if (arrayList != null) {
            arrayList.clear();
        }
        o oVar = this.f2188n;
        if (oVar.f2268n) {
            oVar.f2267m = 0;
            oVar.f2268n = false;
            this.f2166c.K();
        }
        this.f2188n.Y0(this.f2177h0);
        G0();
        r1(false);
        this.f2174g.f();
        int[] iArr = this.f2193p0;
        if (x(iArr[0], iArr[1])) {
            I(0, 0);
        }
        R0();
        a1();
    }

    private void I0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.O) {
            int i6 = actionIndex == 0 ? 1 : 0;
            this.O = motionEvent.getPointerId(i6);
            int x5 = (int) (motionEvent.getX(i6) + 0.5f);
            this.S = x5;
            this.Q = x5;
            int y5 = (int) (motionEvent.getY(i6) + 0.5f);
            this.T = y5;
            this.R = y5;
        }
    }

    private boolean K(MotionEvent motionEvent) {
        r rVar = this.f2194q;
        if (rVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return T(motionEvent);
        }
        rVar.b(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f2194q = null;
        }
        return true;
    }

    private boolean M0() {
        return this.M != null && this.f2188n.L1();
    }

    private void N0() {
        boolean z5;
        if (this.D) {
            this.f2170e.u();
            if (this.E) {
                this.f2188n.S0(this);
            }
        }
        if (M0()) {
            this.f2170e.s();
        } else {
            this.f2170e.j();
        }
        boolean z6 = false;
        boolean z7 = this.f2183k0 || this.f2185l0;
        this.f2177h0.f2324k = this.f2202u && this.M != null && ((z5 = this.D) || z7 || this.f2188n.f2262h) && (!z5 || this.f2186m.g());
        z zVar = this.f2177h0;
        if (zVar.f2324k && z7 && !this.D && M0()) {
            z6 = true;
        }
        zVar.f2325l = z6;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void P0(float f6, float f7, float f8, float f9) {
        boolean z5;
        EdgeEffect edgeEffect;
        float width;
        float height;
        boolean z6 = true;
        if (f7 < 0.0f) {
            M();
            edgeEffect = this.I;
            width = (-f7) / getWidth();
            height = 1.0f - (f8 / getHeight());
        } else {
            if (f7 <= 0.0f) {
                z5 = false;
                if (f9 >= 0.0f) {
                    O();
                    androidx.core.widget.e.a(this.J, (-f9) / getHeight(), f6 / getWidth());
                } else if (f9 > 0.0f) {
                    L();
                    androidx.core.widget.e.a(this.L, f9 / getHeight(), 1.0f - (f6 / getWidth()));
                } else {
                    z6 = z5;
                }
                if (z6 && f7 == 0.0f && f9 == 0.0f) {
                    return;
                }
                e0.b0.c0(this);
            }
            N();
            edgeEffect = this.K;
            width = f7 / getWidth();
            height = f8 / getHeight();
        }
        androidx.core.widget.e.a(edgeEffect, width, height);
        z5 = true;
        if (f9 >= 0.0f) {
        }
        if (z6) {
        }
        e0.b0.c0(this);
    }

    private void R0() {
        View viewFindViewById;
        if (!this.f2169d0 || this.f2186m == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!D0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f2172f.n(focusedChild)) {
                    return;
                }
            } else if (this.f2172f.g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewW = null;
        c0 c0VarY = (this.f2177h0.f2327n == -1 || !this.f2186m.g()) ? null : Y(this.f2177h0.f2327n);
        if (c0VarY != null && !this.f2172f.n(c0VarY.f2221a) && c0VarY.f2221a.hasFocusable()) {
            viewW = c0VarY.f2221a;
        } else if (this.f2172f.g() > 0) {
            viewW = W();
        }
        if (viewW != null) {
            int i6 = this.f2177h0.f2328o;
            if (i6 != -1 && (viewFindViewById = viewW.findViewById(i6)) != null && viewFindViewById.isFocusable()) {
                viewW = viewFindViewById;
            }
            viewW.requestFocus();
        }
    }

    private void S0() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.I.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.J;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.L;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        if (zIsFinished) {
            e0.b0.c0(this);
        }
    }

    private boolean T(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f2192p.size();
        for (int i6 = 0; i6 < size; i6++) {
            r rVar = (r) this.f2192p.get(i6);
            if (rVar.a(this, motionEvent) && action != 3) {
                this.f2194q = rVar;
                return true;
            }
        }
        return false;
    }

    private void U(int[] iArr) {
        int iG = this.f2172f.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i6 = Integer.MAX_VALUE;
        int i7 = Integer.MIN_VALUE;
        for (int i8 = 0; i8 < iG; i8++) {
            c0 c0VarF0 = f0(this.f2172f.f(i8));
            if (!c0VarF0.J()) {
                int iM = c0VarF0.m();
                if (iM < i6) {
                    i6 = iM;
                }
                if (iM > i7) {
                    i7 = iM;
                }
            }
        }
        iArr[0] = i6;
        iArr[1] = i7;
    }

    static RecyclerView V(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            RecyclerView recyclerViewV = V(viewGroup.getChildAt(i6));
            if (recyclerViewV != null) {
                return recyclerViewV;
            }
        }
        return null;
    }

    private View W() {
        c0 c0VarX;
        z zVar = this.f2177h0;
        int i6 = zVar.f2326m;
        if (i6 == -1) {
            i6 = 0;
        }
        int iB = zVar.b();
        for (int i7 = i6; i7 < iB; i7++) {
            c0 c0VarX2 = X(i7);
            if (c0VarX2 == null) {
                break;
            }
            if (c0VarX2.f2221a.hasFocusable()) {
                return c0VarX2.f2221a;
            }
        }
        int iMin = Math.min(iB, i6);
        do {
            iMin--;
            if (iMin < 0 || (c0VarX = X(iMin)) == null) {
                return null;
            }
        } while (!c0VarX.f2221a.hasFocusable());
        return c0VarX.f2221a;
    }

    private void Z0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f2180j.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof p) {
            p pVar = (p) layoutParams;
            if (!pVar.f2281c) {
                Rect rect = pVar.f2280b;
                Rect rect2 = this.f2180j;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f2180j);
            offsetRectIntoDescendantCoords(view, this.f2180j);
        }
        this.f2188n.s1(this, view, this.f2180j, !this.f2202u, view2 == null);
    }

    private void a1() {
        z zVar = this.f2177h0;
        zVar.f2327n = -1L;
        zVar.f2326m = -1;
        zVar.f2328o = -1;
    }

    private void b1() {
        VelocityTracker velocityTracker = this.P;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        s1(0);
        S0();
    }

    private void c1() {
        View focusedChild = (this.f2169d0 && hasFocus() && this.f2186m != null) ? getFocusedChild() : null;
        c0 c0VarS = focusedChild != null ? S(focusedChild) : null;
        if (c0VarS == null) {
            a1();
            return;
        }
        this.f2177h0.f2327n = this.f2186m.g() ? c0VarS.k() : -1L;
        this.f2177h0.f2326m = this.D ? -1 : c0VarS.v() ? c0VarS.f2224d : c0VarS.j();
        this.f2177h0.f2328o = h0(c0VarS.f2221a);
    }

    static c0 f0(View view) {
        if (view == null) {
            return null;
        }
        return ((p) view.getLayoutParams()).f2279a;
    }

    private void g(c0 c0Var) {
        View view = c0Var.f2221a;
        boolean z5 = view.getParent() == this;
        this.f2166c.J(e0(view));
        if (c0Var.x()) {
            this.f2172f.c(view, -1, view.getLayoutParams(), true);
            return;
        }
        androidx.recyclerview.widget.b bVar = this.f2172f;
        if (z5) {
            bVar.k(view);
        } else {
            bVar.b(view, true);
        }
    }

    static void g0(View view, Rect rect) {
        p pVar = (p) view.getLayoutParams();
        Rect rect2 = pVar.f2280b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
    }

    private e0.q getScrollingChildHelper() {
        if (this.f2195q0 == null) {
            this.f2195q0 = new e0.q(this);
        }
        return this.f2195q0;
    }

    private int h0(View view) {
        int id;
        loop0: while (true) {
            id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    break;
                }
            }
        }
        return id;
    }

    private void h1(g gVar, boolean z5, boolean z6) {
        g gVar2 = this.f2186m;
        if (gVar2 != null) {
            gVar2.s(this.f2164b);
            this.f2186m.l(this);
        }
        if (!z5 || z6) {
            T0();
        }
        this.f2170e.u();
        g gVar3 = this.f2186m;
        this.f2186m = gVar;
        if (gVar != null) {
            gVar.q(this.f2164b);
            gVar.h(this);
        }
        o oVar = this.f2188n;
        if (oVar != null) {
            oVar.E0(gVar3, this.f2186m);
        }
        this.f2166c.x(gVar3, this.f2186m, z5);
        this.f2177h0.f2320g = true;
    }

    private String i0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + JwtParser.SEPARATOR_CHAR + str;
    }

    private void k0(long j6, c0 c0Var, c0 c0Var2) {
        int iG = this.f2172f.g();
        for (int i6 = 0; i6 < iG; i6++) {
            c0 c0VarF0 = f0(this.f2172f.f(i6));
            if (c0VarF0 != c0Var && c0(c0VarF0) == j6) {
                g gVar = this.f2186m;
                if (gVar == null || !gVar.g()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + c0VarF0 + " \n View Holder 2:" + c0Var + P());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + c0VarF0 + " \n View Holder 2:" + c0Var + P());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + c0Var2 + " cannot be found but it is necessary for " + c0Var + P());
    }

    private void m(c0 c0Var, c0 c0Var2, l.b bVar, l.b bVar2, boolean z5, boolean z6) {
        c0Var.G(false);
        if (z5) {
            g(c0Var);
        }
        if (c0Var != c0Var2) {
            if (z6) {
                g(c0Var2);
            }
            c0Var.f2228h = c0Var2;
            g(c0Var);
            this.f2166c.J(c0Var);
            c0Var2.G(false);
            c0Var2.f2229i = c0Var;
        }
        if (this.M.b(c0Var, c0Var2, bVar, bVar2)) {
            L0();
        }
    }

    private boolean m0() {
        int iG = this.f2172f.g();
        for (int i6 = 0; i6 < iG; i6++) {
            c0 c0VarF0 = f0(this.f2172f.f(i6));
            if (c0VarF0 != null && !c0VarF0.J() && c0VarF0.y()) {
                return true;
            }
        }
        return false;
    }

    private void o0() {
        if (e0.b0.A(this) == 0) {
            e0.b0.v0(this, 8);
        }
    }

    private void p0() {
        this.f2172f = new androidx.recyclerview.widget.b(new e());
    }

    private void q() {
        b1();
        setScrollState(0);
    }

    static void r(c0 c0Var) {
        WeakReference weakReference = c0Var.f2222b;
        if (weakReference != null) {
            Object parent = weakReference.get();
            while (true) {
                for (View view = (View) parent; view != null; view = null) {
                    if (view == c0Var.f2221a) {
                        return;
                    }
                    parent = view.getParent();
                    if (parent instanceof View) {
                        break;
                    }
                }
                c0Var.f2222b = null;
                return;
            }
        }
    }

    private boolean u0(View view, View view2, int i6) {
        int i7;
        if (view2 == null || view2 == this || R(view2) == null) {
            return false;
        }
        if (view == null || R(view) == null) {
            return true;
        }
        this.f2180j.set(0, 0, view.getWidth(), view.getHeight());
        this.f2182k.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f2180j);
        offsetDescendantRectToMyCoords(view2, this.f2182k);
        byte b6 = -1;
        int i8 = this.f2188n.Z() == 1 ? -1 : 1;
        Rect rect = this.f2180j;
        int i9 = rect.left;
        Rect rect2 = this.f2182k;
        int i10 = rect2.left;
        if ((i9 < i10 || rect.right <= i10) && rect.right < rect2.right) {
            i7 = 1;
        } else {
            int i11 = rect.right;
            int i12 = rect2.right;
            i7 = ((i11 > i12 || i9 >= i12) && i9 > i10) ? -1 : 0;
        }
        int i13 = rect.top;
        int i14 = rect2.top;
        if ((i13 < i14 || rect.bottom <= i14) && rect.bottom < rect2.bottom) {
            b6 = 1;
        } else {
            int i15 = rect.bottom;
            int i16 = rect2.bottom;
            if ((i15 <= i16 && i13 < i16) || i13 <= i14) {
                b6 = 0;
            }
        }
        if (i6 == 1) {
            return b6 < 0 || (b6 == 0 && i7 * i8 <= 0);
        }
        if (i6 == 2) {
            return b6 > 0 || (b6 == 0 && i7 * i8 >= 0);
        }
        if (i6 == 17) {
            return i7 < 0;
        }
        if (i6 == 33) {
            return b6 < 0;
        }
        if (i6 == 66) {
            return i7 > 0;
        }
        if (i6 == 130) {
            return b6 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i6 + P());
    }

    private void u1() {
        this.f2171e0.g();
        o oVar = this.f2188n;
        if (oVar != null) {
            oVar.K1();
        }
    }

    private void v(Context context, String str, AttributeSet attributeSet, int i6, int i7) {
        Constructor constructor;
        Object[] objArr;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strI0 = i0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strI0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(o.class);
                try {
                    constructor = clsAsSubclass.getConstructor(E0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i6), Integer.valueOf(i7)};
                } catch (NoSuchMethodException e6) {
                    try {
                        constructor = clsAsSubclass.getConstructor(new Class[0]);
                        objArr = null;
                    } catch (NoSuchMethodException e7) {
                        e7.initCause(e6);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strI0, e7);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((o) constructor.newInstance(objArr));
            } catch (ClassCastException e8) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strI0, e8);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strI0, e9);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strI0, e10);
            } catch (InstantiationException e11) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strI0, e11);
            } catch (InvocationTargetException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strI0, e12);
            }
        }
    }

    private boolean x(int i6, int i7) {
        U(this.f2193p0);
        int[] iArr = this.f2193p0;
        return (iArr[0] == i6 && iArr[1] == i7) ? false : true;
    }

    void A0(int i6, int i7) {
        int iJ = this.f2172f.j();
        for (int i8 = 0; i8 < iJ; i8++) {
            c0 c0VarF0 = f0(this.f2172f.i(i8));
            if (c0VarF0 != null && !c0VarF0.J() && c0VarF0.f2223c >= i6) {
                c0VarF0.A(i7, false);
                this.f2177h0.f2320g = true;
            }
        }
        this.f2166c.u(i6, i7);
        requestLayout();
    }

    void B() {
        String str;
        if (this.f2186m == null) {
            str = "No adapter attached; skipping layout";
        } else {
            if (this.f2188n != null) {
                z zVar = this.f2177h0;
                zVar.f2323j = false;
                if (zVar.f2318e != 1) {
                    if (!this.f2170e.q() && this.f2188n.o0() == getWidth() && this.f2188n.W() == getHeight()) {
                        this.f2188n.z1(this);
                    }
                    E();
                    return;
                }
                C();
                this.f2188n.z1(this);
                D();
                E();
                return;
            }
            str = "No layout manager attached; skipping layout";
        }
        Log.e("RecyclerView", str);
    }

    void B0(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int iJ = this.f2172f.j();
        if (i6 < i7) {
            i10 = -1;
            i9 = i6;
            i8 = i7;
        } else {
            i8 = i6;
            i9 = i7;
            i10 = 1;
        }
        for (int i12 = 0; i12 < iJ; i12++) {
            c0 c0VarF0 = f0(this.f2172f.i(i12));
            if (c0VarF0 != null && (i11 = c0VarF0.f2223c) >= i9 && i11 <= i8) {
                if (i11 == i6) {
                    c0VarF0.A(i7 - i6, false);
                } else {
                    c0VarF0.A(i10, false);
                }
                this.f2177h0.f2320g = true;
            }
        }
        this.f2166c.v(i6, i7);
        requestLayout();
    }

    void C0(int i6, int i7, boolean z5) {
        int i8 = i6 + i7;
        int iJ = this.f2172f.j();
        for (int i9 = 0; i9 < iJ; i9++) {
            c0 c0VarF0 = f0(this.f2172f.i(i9));
            if (c0VarF0 != null && !c0VarF0.J()) {
                int i10 = c0VarF0.f2223c;
                if (i10 >= i8) {
                    c0VarF0.A(-i7, z5);
                } else if (i10 >= i6) {
                    c0VarF0.i(i6 - 1, -i7, z5);
                }
                this.f2177h0.f2320g = true;
            }
        }
        this.f2166c.w(i6, i7, z5);
        requestLayout();
    }

    public void D0(View view) {
    }

    public void E0(View view) {
    }

    public boolean F(int i6, int i7, int[] iArr, int[] iArr2, int i8) {
        return getScrollingChildHelper().d(i6, i7, iArr, iArr2, i8);
    }

    void F0() {
        this.F++;
    }

    public final void G(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        getScrollingChildHelper().e(i6, i7, i8, i9, iArr, i10, iArr2);
    }

    void G0() {
        H0(true);
    }

    void H(int i6) {
        o oVar = this.f2188n;
        if (oVar != null) {
            oVar.e1(i6);
        }
        J0(i6);
        s sVar = this.f2179i0;
        if (sVar != null) {
            sVar.a(this, i6);
        }
        List list = this.f2181j0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((s) this.f2181j0.get(size)).a(this, i6);
            }
        }
    }

    void H0(boolean z5) {
        int i6 = this.F - 1;
        this.F = i6;
        if (i6 < 1) {
            this.F = 0;
            if (z5) {
                A();
                J();
            }
        }
    }

    void I(int i6, int i7) {
        this.G++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i6, scrollY - i7);
        K0(i6, i7);
        s sVar = this.f2179i0;
        if (sVar != null) {
            sVar.b(this, i6, i7);
        }
        List list = this.f2181j0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((s) this.f2181j0.get(size)).b(this, i6, i7);
            }
        }
        this.G--;
    }

    void J() {
        int i6;
        for (int size = this.f2203u0.size() - 1; size >= 0; size--) {
            c0 c0Var = (c0) this.f2203u0.get(size);
            if (c0Var.f2221a.getParent() == this && !c0Var.J() && (i6 = c0Var.f2237q) != -1) {
                e0.b0.u0(c0Var.f2221a, i6);
                c0Var.f2237q = -1;
            }
        }
        this.f2203u0.clear();
    }

    public void J0(int i6) {
    }

    public void K0(int i6, int i7) {
    }

    void L() {
        int measuredWidth;
        int measuredHeight;
        if (this.L != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.H.a(this, 3);
        this.L = edgeEffectA;
        if (this.f2176h) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffectA.setSize(measuredWidth, measuredHeight);
    }

    void L0() {
        if (this.f2189n0 || !this.f2196r) {
            return;
        }
        e0.b0.d0(this, this.f2205v0);
        this.f2189n0 = true;
    }

    void M() {
        int measuredHeight;
        int measuredWidth;
        if (this.I != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.H.a(this, 0);
        this.I = edgeEffectA;
        if (this.f2176h) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffectA.setSize(measuredHeight, measuredWidth);
    }

    void N() {
        int measuredHeight;
        int measuredWidth;
        if (this.K != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.H.a(this, 2);
        this.K = edgeEffectA;
        if (this.f2176h) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffectA.setSize(measuredHeight, measuredWidth);
    }

    void O() {
        int measuredWidth;
        int measuredHeight;
        if (this.J != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.H.a(this, 1);
        this.J = edgeEffectA;
        if (this.f2176h) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffectA.setSize(measuredWidth, measuredHeight);
    }

    void O0(boolean z5) {
        this.E = z5 | this.E;
        this.D = true;
        x0();
    }

    String P() {
        return " " + super.toString() + ", adapter:" + this.f2186m + ", layout:" + this.f2188n + ", context:" + getContext();
    }

    final void Q(z zVar) {
        if (getScrollState() != 2) {
            zVar.f2329p = 0;
            zVar.f2330q = 0;
        } else {
            OverScroller overScroller = this.f2171e0.f2215c;
            zVar.f2329p = overScroller.getFinalX() - overScroller.getCurrX();
            zVar.f2330q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    void Q0(c0 c0Var, l.b bVar) {
        c0Var.F(0, Segment.SIZE);
        if (this.f2177h0.f2322i && c0Var.y() && !c0Var.v() && !c0Var.J()) {
            this.f2174g.c(c0(c0Var), c0Var);
        }
        this.f2174g.e(c0Var, bVar);
    }

    public View R(View view) {
        Object parent;
        while (true) {
            parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public c0 S(View view) {
        View viewR = R(view);
        if (viewR == null) {
            return null;
        }
        return e0(viewR);
    }

    void T0() {
        l lVar = this.M;
        if (lVar != null) {
            lVar.k();
        }
        o oVar = this.f2188n;
        if (oVar != null) {
            oVar.k1(this.f2166c);
            this.f2188n.l1(this.f2166c);
        }
        this.f2166c.c();
    }

    boolean U0(View view) {
        p1();
        boolean zR = this.f2172f.r(view);
        if (zR) {
            c0 c0VarF0 = f0(view);
            this.f2166c.J(c0VarF0);
            this.f2166c.C(c0VarF0);
        }
        r1(!zR);
        return zR;
    }

    public void V0(n nVar) {
        o oVar = this.f2188n;
        if (oVar != null) {
            oVar.g("Cannot remove item decoration during a scroll  or layout");
        }
        this.f2190o.remove(nVar);
        if (this.f2190o.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        w0();
        requestLayout();
    }

    public void W0(r rVar) {
        this.f2192p.remove(rVar);
        if (this.f2194q == rVar) {
            this.f2194q = null;
        }
    }

    public c0 X(int i6) {
        c0 c0Var = null;
        if (this.D) {
            return null;
        }
        int iJ = this.f2172f.j();
        for (int i7 = 0; i7 < iJ; i7++) {
            c0 c0VarF0 = f0(this.f2172f.i(i7));
            if (c0VarF0 != null && !c0VarF0.v() && b0(c0VarF0) == i6) {
                if (!this.f2172f.n(c0VarF0.f2221a)) {
                    return c0VarF0;
                }
                c0Var = c0VarF0;
            }
        }
        return c0Var;
    }

    public void X0(s sVar) {
        List list = this.f2181j0;
        if (list != null) {
            list.remove(sVar);
        }
    }

    public c0 Y(long j6) {
        g gVar = this.f2186m;
        c0 c0Var = null;
        if (gVar != null && gVar.g()) {
            int iJ = this.f2172f.j();
            for (int i6 = 0; i6 < iJ; i6++) {
                c0 c0VarF0 = f0(this.f2172f.i(i6));
                if (c0VarF0 != null && !c0VarF0.v() && c0VarF0.k() == j6) {
                    if (!this.f2172f.n(c0VarF0.f2221a)) {
                        return c0VarF0;
                    }
                    c0Var = c0VarF0;
                }
            }
        }
        return c0Var;
    }

    void Y0() {
        c0 c0Var;
        int iG = this.f2172f.g();
        for (int i6 = 0; i6 < iG; i6++) {
            View viewF = this.f2172f.f(i6);
            c0 c0VarE0 = e0(viewF);
            if (c0VarE0 != null && (c0Var = c0VarE0.f2229i) != null) {
                View view = c0Var.f2221a;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    c0 Z(int i6, boolean z5) {
        int iJ = this.f2172f.j();
        c0 c0Var = null;
        for (int i7 = 0; i7 < iJ; i7++) {
            c0 c0VarF0 = f0(this.f2172f.i(i7));
            if (c0VarF0 != null && !c0VarF0.v()) {
                if (z5) {
                    if (c0VarF0.f2223c != i6) {
                        continue;
                    } else {
                        if (!this.f2172f.n(c0VarF0.f2221a)) {
                            return c0VarF0;
                        }
                        c0Var = c0VarF0;
                    }
                } else if (c0VarF0.m() != i6) {
                    continue;
                }
            }
        }
        return c0Var;
    }

    void a(int i6, int i7) {
        if (i6 < 0) {
            M();
            if (this.I.isFinished()) {
                this.I.onAbsorb(-i6);
            }
        } else if (i6 > 0) {
            N();
            if (this.K.isFinished()) {
                this.K.onAbsorb(i6);
            }
        }
        if (i7 < 0) {
            O();
            if (this.J.isFinished()) {
                this.J.onAbsorb(-i7);
            }
        } else if (i7 > 0) {
            L();
            if (this.L.isFinished()) {
                this.L.onAbsorb(i7);
            }
        }
        if (i6 == 0 && i7 == 0) {
            return;
        }
        e0.b0.c0(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean a0(int i6, int i7) {
        o oVar = this.f2188n;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f2208x) {
            return false;
        }
        int iK = oVar.k();
        boolean zL = this.f2188n.l();
        if (iK == 0 || Math.abs(i6) < this.W) {
            i6 = 0;
        }
        if (!zL || Math.abs(i7) < this.W) {
            i7 = 0;
        }
        if (i6 == 0 && i7 == 0) {
            return false;
        }
        float f6 = i6;
        float f7 = i7;
        if (!dispatchNestedPreFling(f6, f7)) {
            boolean z5 = iK != 0 || zL;
            dispatchNestedFling(f6, f7, z5);
            q qVar = this.V;
            if (qVar != null && qVar.a(i6, i7)) {
                return true;
            }
            if (z5) {
                if (zL) {
                    iK = (iK == true ? 1 : 0) | 2;
                }
                q1(iK, 1);
                int i8 = this.f2163a0;
                int iMax = Math.max(-i8, Math.min(i6, i8));
                int i9 = this.f2163a0;
                this.f2171e0.c(iMax, Math.max(-i9, Math.min(i7, i9)));
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i6, int i7) {
        o oVar = this.f2188n;
        if (oVar == null || !oVar.F0(this, arrayList, i6, i7)) {
            super.addFocusables(arrayList, i6, i7);
        }
    }

    int b0(c0 c0Var) {
        if (c0Var.p(524) || !c0Var.s()) {
            return -1;
        }
        return this.f2170e.e(c0Var.f2223c);
    }

    long c0(c0 c0Var) {
        return this.f2186m.g() ? c0Var.k() : c0Var.f2223c;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof p) && this.f2188n.m((p) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        o oVar = this.f2188n;
        if (oVar != null && oVar.k()) {
            return this.f2188n.q(this.f2177h0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        o oVar = this.f2188n;
        if (oVar != null && oVar.k()) {
            return this.f2188n.r(this.f2177h0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        o oVar = this.f2188n;
        if (oVar != null && oVar.k()) {
            return this.f2188n.s(this.f2177h0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        o oVar = this.f2188n;
        if (oVar != null && oVar.l()) {
            return this.f2188n.t(this.f2177h0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        o oVar = this.f2188n;
        if (oVar != null && oVar.l()) {
            return this.f2188n.u(this.f2177h0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        o oVar = this.f2188n;
        if (oVar != null && oVar.l()) {
            return this.f2188n.v(this.f2177h0);
        }
        return 0;
    }

    public int d0(View view) {
        c0 c0VarF0 = f0(view);
        if (c0VarF0 != null) {
            return c0VarF0.m();
        }
        return -1;
    }

    void d1() {
        int iJ = this.f2172f.j();
        for (int i6 = 0; i6 < iJ; i6++) {
            c0 c0VarF0 = f0(this.f2172f.i(i6));
            if (!c0VarF0.J()) {
                c0VarF0.E();
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f6, float f7, boolean z5) {
        return getScrollingChildHelper().a(f6, f7, z5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f6, float f7) {
        return getScrollingChildHelper().b(f6, f7);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i6, i7, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return getScrollingChildHelper().f(i6, i7, i8, i9, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z5;
        float paddingRight;
        int paddingBottom;
        super.draw(canvas);
        int size = this.f2190o.size();
        boolean z6 = false;
        for (int i6 = 0; i6 < size; i6++) {
            ((n) this.f2190o.get(i6)).i(canvas, this, this.f2177h0);
        }
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z5 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom2 = this.f2176h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom2, 0.0f);
            EdgeEffect edgeEffect2 = this.I;
            z5 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f2176h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.J;
            z5 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.K;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f2176h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.K;
            z5 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.L;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f2176h) {
                paddingRight = (-getWidth()) + getPaddingRight();
                paddingBottom = (-getHeight()) + getPaddingBottom();
            } else {
                paddingRight = -getWidth();
                paddingBottom = -getHeight();
            }
            canvas.translate(paddingRight, paddingBottom);
            EdgeEffect edgeEffect8 = this.L;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z6 = true;
            }
            z5 |= z6;
            canvas.restoreToCount(iSave4);
        }
        if ((z5 || this.M == null || this.f2190o.size() <= 0 || !this.M.p()) ? z5 : true) {
            e0.b0.c0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j6) {
        return super.drawChild(canvas, view, j6);
    }

    public c0 e0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return f0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    boolean e1(int i6, int i7, MotionEvent motionEvent) {
        int i8;
        int i9;
        int i10;
        int i11;
        u();
        if (this.f2186m != null) {
            int[] iArr = this.f2201t0;
            iArr[0] = 0;
            iArr[1] = 0;
            f1(i6, i7, iArr);
            int[] iArr2 = this.f2201t0;
            int i12 = iArr2[0];
            int i13 = iArr2[1];
            i8 = i13;
            i9 = i12;
            i10 = i6 - i12;
            i11 = i7 - i13;
        } else {
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 0;
        }
        if (!this.f2190o.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f2201t0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        G(i9, i8, i10, i11, this.f2197r0, 0, iArr3);
        int[] iArr4 = this.f2201t0;
        int i14 = iArr4[0];
        int i15 = i10 - i14;
        int i16 = iArr4[1];
        int i17 = i11 - i16;
        boolean z5 = (i14 == 0 && i16 == 0) ? false : true;
        int i18 = this.S;
        int[] iArr5 = this.f2197r0;
        int i19 = iArr5[0];
        this.S = i18 - i19;
        int i20 = this.T;
        int i21 = iArr5[1];
        this.T = i20 - i21;
        int[] iArr6 = this.f2199s0;
        iArr6[0] = iArr6[0] + i19;
        iArr6[1] = iArr6[1] + i21;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !e0.o.a(motionEvent, 8194)) {
                P0(motionEvent.getX(), i15, motionEvent.getY(), i17);
            }
            t(i6, i7);
        }
        if (i9 != 0 || i8 != 0) {
            I(i9, i8);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z5 && i9 == 0 && i8 == 0) ? false : true;
    }

    void f1(int i6, int i7, int[] iArr) {
        p1();
        F0();
        a0.b.a("RV Scroll");
        Q(this.f2177h0);
        int iW1 = i6 != 0 ? this.f2188n.w1(i6, this.f2166c, this.f2177h0) : 0;
        int iY1 = i7 != 0 ? this.f2188n.y1(i7, this.f2166c, this.f2177h0) : 0;
        a0.b.b();
        Y0();
        G0();
        r1(false);
        if (iArr != null) {
            iArr[0] = iW1;
            iArr[1] = iY1;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i6) {
        View viewJ0;
        boolean z5;
        View viewQ0 = this.f2188n.Q0(view, i6);
        if (viewQ0 != null) {
            return viewQ0;
        }
        boolean z6 = (this.f2186m == null || this.f2188n == null || t0() || this.f2208x) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z6 && (i6 == 2 || i6 == 1)) {
            if (this.f2188n.l()) {
                int i7 = i6 == 2 ? 130 : 33;
                z5 = focusFinder.findNextFocus(this, view, i7) == null;
                if (C0) {
                    i6 = i7;
                }
            } else {
                z5 = false;
            }
            if (!z5 && this.f2188n.k()) {
                int i8 = (this.f2188n.Z() == 1) ^ (i6 == 2) ? 66 : 17;
                boolean z7 = focusFinder.findNextFocus(this, view, i8) == null;
                if (C0) {
                    i6 = i8;
                }
                z5 = z7;
            }
            if (z5) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                this.f2188n.J0(view, i6, this.f2166c, this.f2177h0);
                r1(false);
            }
            viewJ0 = focusFinder.findNextFocus(this, view, i6);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i6);
            if (viewFindNextFocus == null && z6) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                viewJ0 = this.f2188n.J0(view, i6, this.f2166c, this.f2177h0);
                r1(false);
            } else {
                viewJ0 = viewFindNextFocus;
            }
        }
        if (viewJ0 == null || viewJ0.hasFocusable()) {
            return u0(view, viewJ0, i6) ? viewJ0 : super.focusSearch(view, i6);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i6);
        }
        Z0(viewJ0, null);
        return view;
    }

    public void g1(int i6) {
        if (this.f2208x) {
            return;
        }
        t1();
        o oVar = this.f2188n;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.x1(i6);
            awakenScrollBars();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        o oVar = this.f2188n;
        if (oVar != null) {
            return oVar.D();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        o oVar = this.f2188n;
        if (oVar != null) {
            return oVar.E(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public g getAdapter() {
        return this.f2186m;
    }

    @Override // android.view.View
    public int getBaseline() {
        o oVar = this.f2188n;
        return oVar != null ? oVar.G() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i6, int i7) {
        return super.getChildDrawingOrder(i6, i7);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f2176h;
    }

    public androidx.recyclerview.widget.k getCompatAccessibilityDelegate() {
        return this.f2191o0;
    }

    public k getEdgeEffectFactory() {
        return this.H;
    }

    public l getItemAnimator() {
        return this.M;
    }

    public int getItemDecorationCount() {
        return this.f2190o.size();
    }

    public o getLayoutManager() {
        return this.f2188n;
    }

    public int getMaxFlingVelocity() {
        return this.f2163a0;
    }

    public int getMinFlingVelocity() {
        return this.W;
    }

    long getNanoTime() {
        if (B0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public q getOnFlingListener() {
        return this.V;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f2169d0;
    }

    public t getRecycledViewPool() {
        return this.f2166c.i();
    }

    public int getScrollState() {
        return this.N;
    }

    public void h(n nVar) {
        i(nVar, -1);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(n nVar, int i6) {
        o oVar = this.f2188n;
        if (oVar != null) {
            oVar.g("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f2190o.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i6 < 0) {
            this.f2190o.add(nVar);
        } else {
            this.f2190o.add(i6, nVar);
        }
        w0();
        requestLayout();
    }

    boolean i1(c0 c0Var, int i6) {
        if (!t0()) {
            e0.b0.u0(c0Var.f2221a, i6);
            return true;
        }
        c0Var.f2237q = i6;
        this.f2203u0.add(c0Var);
        return false;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f2196r;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f2208x;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(r rVar) {
        this.f2192p.add(rVar);
    }

    Rect j0(View view) {
        p pVar = (p) view.getLayoutParams();
        if (!pVar.f2281c) {
            return pVar.f2280b;
        }
        if (this.f2177h0.e() && (pVar.b() || pVar.d())) {
            return pVar.f2280b;
        }
        Rect rect = pVar.f2280b;
        rect.set(0, 0, 0, 0);
        int size = this.f2190o.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f2180j.set(0, 0, 0, 0);
            ((n) this.f2190o.get(i6)).e(this.f2180j, view, this, this.f2177h0);
            int i7 = rect.left;
            Rect rect2 = this.f2180j;
            rect.left = i7 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        pVar.f2281c = false;
        return rect;
    }

    boolean j1(AccessibilityEvent accessibilityEvent) {
        if (!t0()) {
            return false;
        }
        int iA = accessibilityEvent != null ? f0.b.a(accessibilityEvent) : 0;
        this.f2210z |= iA != 0 ? iA : 0;
        return true;
    }

    public void k(s sVar) {
        if (this.f2181j0 == null) {
            this.f2181j0 = new ArrayList();
        }
        this.f2181j0.add(sVar);
    }

    public void k1(int i6, int i7) {
        l1(i6, i7, null);
    }

    void l(c0 c0Var, l.b bVar, l.b bVar2) {
        c0Var.G(false);
        if (this.M.a(c0Var, bVar, bVar2)) {
            L0();
        }
    }

    public boolean l0() {
        return !this.f2202u || this.D || this.f2170e.p();
    }

    public void l1(int i6, int i7, Interpolator interpolator) {
        m1(i6, i7, interpolator, Integer.MIN_VALUE);
    }

    public void m1(int i6, int i7, Interpolator interpolator, int i8) {
        n1(i6, i7, interpolator, i8, false);
    }

    void n(c0 c0Var, l.b bVar, l.b bVar2) {
        g(c0Var);
        c0Var.G(false);
        if (this.M.c(c0Var, bVar, bVar2)) {
            L0();
        }
    }

    void n0() {
        this.f2170e = new androidx.recyclerview.widget.a(new f());
    }

    void n1(int i6, int i7, Interpolator interpolator, int i8, boolean z5) {
        o oVar = this.f2188n;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2208x) {
            return;
        }
        if (!oVar.k()) {
            i6 = 0;
        }
        if (!this.f2188n.l()) {
            i7 = 0;
        }
        if (i6 == 0 && i7 == 0) {
            return;
        }
        if (!(i8 == Integer.MIN_VALUE || i8 > 0)) {
            scrollBy(i6, i7);
            return;
        }
        if (z5) {
            int i9 = i6 != 0 ? 1 : 0;
            if (i7 != 0) {
                i9 |= 2;
            }
            q1(i9, 1);
        }
        this.f2171e0.f(i6, i7, i8, interpolator);
    }

    void o(String str) {
        if (t0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + P());
        }
        if (this.G > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(HttpUrl.FRAGMENT_ENCODE_SET + P()));
        }
    }

    public void o1(int i6) {
        if (this.f2208x) {
            return;
        }
        o oVar = this.f2188n;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.I1(this, this.f2177h0, i6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.F = 0;
        this.f2196r = true;
        this.f2202u = this.f2202u && !isLayoutRequested();
        o oVar = this.f2188n;
        if (oVar != null) {
            oVar.z(this);
        }
        this.f2189n0 = false;
        if (B0) {
            ThreadLocal threadLocal = androidx.recyclerview.widget.e.f2470e;
            androidx.recyclerview.widget.e eVar = (androidx.recyclerview.widget.e) threadLocal.get();
            this.f2173f0 = eVar;
            if (eVar == null) {
                this.f2173f0 = new androidx.recyclerview.widget.e();
                Display displayV = e0.b0.v(this);
                if (isInEditMode() || displayV == null) {
                    refreshRate = 60.0f;
                    androidx.recyclerview.widget.e eVar2 = this.f2173f0;
                    eVar2.f2474c = (long) (1.0E9f / refreshRate);
                    threadLocal.set(eVar2);
                } else {
                    refreshRate = displayV.getRefreshRate();
                    if (refreshRate < 30.0f) {
                    }
                    androidx.recyclerview.widget.e eVar22 = this.f2173f0;
                    eVar22.f2474c = (long) (1.0E9f / refreshRate);
                    threadLocal.set(eVar22);
                }
            }
            this.f2173f0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.e eVar;
        super.onDetachedFromWindow();
        l lVar = this.M;
        if (lVar != null) {
            lVar.k();
        }
        t1();
        this.f2196r = false;
        o oVar = this.f2188n;
        if (oVar != null) {
            oVar.A(this, this.f2166c);
        }
        this.f2203u0.clear();
        removeCallbacks(this.f2205v0);
        this.f2174g.j();
        if (!B0 || (eVar = this.f2173f0) == null) {
            return;
        }
        eVar.j(this);
        this.f2173f0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f2190o.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((n) this.f2190o.get(i6)).g(canvas, this, this.f2177h0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f6;
        float axisValue;
        if (this.f2188n != null && !this.f2208x && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f6 = this.f2188n.l() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f2188n.k() ? motionEvent.getAxisValue(10) : 0.0f;
                if (f6 != 0.0f || axisValue != 0.0f) {
                    e1((int) (axisValue * this.f2165b0), (int) (f6 * this.f2167c0), motionEvent);
                }
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f2188n.l()) {
                    f6 = -axisValue2;
                    if (f6 != 0.0f) {
                        e1((int) (axisValue * this.f2165b0), (int) (f6 * this.f2167c0), motionEvent);
                    }
                } else {
                    if (this.f2188n.k()) {
                        axisValue = axisValue2;
                        f6 = 0.0f;
                        if (f6 != 0.0f) {
                        }
                    }
                    f6 = 0.0f;
                    if (f6 != 0.0f) {
                    }
                }
            } else {
                f6 = 0.0f;
                if (f6 != 0.0f) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        if (this.f2208x) {
            return false;
        }
        this.f2194q = null;
        if (T(motionEvent)) {
            q();
            return true;
        }
        o oVar = this.f2188n;
        if (oVar == null) {
            return false;
        }
        boolean zK = oVar.k();
        boolean zL = this.f2188n.l();
        if (this.P == null) {
            this.P = VelocityTracker.obtain();
        }
        this.P.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f2209y) {
                this.f2209y = false;
            }
            this.O = motionEvent.getPointerId(0);
            int x5 = (int) (motionEvent.getX() + 0.5f);
            this.S = x5;
            this.Q = x5;
            int y5 = (int) (motionEvent.getY() + 0.5f);
            this.T = y5;
            this.R = y5;
            if (this.N == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                s1(1);
            }
            int[] iArr = this.f2199s0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i6 = zK;
            if (zL) {
                i6 = (zK ? 1 : 0) | 2;
            }
            q1(i6, 0);
        } else if (actionMasked == 1) {
            this.P.clear();
            s1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.O);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.O + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x6 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y6 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.N != 1) {
                int i7 = x6 - this.Q;
                int i8 = y6 - this.R;
                if (!zK || Math.abs(i7) <= this.U) {
                    z5 = false;
                } else {
                    this.S = x6;
                    z5 = true;
                }
                if (zL && Math.abs(i8) > this.U) {
                    this.T = y6;
                    z5 = true;
                }
                if (z5) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.O = motionEvent.getPointerId(actionIndex);
            int x7 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.S = x7;
            this.Q = x7;
            int y7 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.T = y7;
            this.R = y7;
        } else if (actionMasked == 6) {
            I0(motionEvent);
        }
        return this.N == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        a0.b.a("RV OnLayout");
        B();
        a0.b.b();
        this.f2202u = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        o oVar = this.f2188n;
        if (oVar == null) {
            w(i6, i7);
            return;
        }
        boolean z5 = false;
        if (oVar.s0()) {
            int mode = View.MeasureSpec.getMode(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            this.f2188n.Z0(this.f2166c, this.f2177h0, i6, i7);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z5 = true;
            }
            if (z5 || this.f2186m == null) {
                return;
            }
            if (this.f2177h0.f2318e == 1) {
                C();
            }
            this.f2188n.A1(i6, i7);
            this.f2177h0.f2323j = true;
            D();
            this.f2188n.D1(i6, i7);
            if (this.f2188n.G1()) {
                this.f2188n.A1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f2177h0.f2323j = true;
                D();
                this.f2188n.D1(i6, i7);
                return;
            }
            return;
        }
        if (this.f2198s) {
            this.f2188n.Z0(this.f2166c, this.f2177h0, i6, i7);
            return;
        }
        if (this.A) {
            p1();
            F0();
            N0();
            G0();
            z zVar = this.f2177h0;
            if (zVar.f2325l) {
                zVar.f2321h = true;
            } else {
                this.f2170e.j();
                this.f2177h0.f2321h = false;
            }
            this.A = false;
            r1(false);
        } else if (this.f2177h0.f2325l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        g gVar = this.f2186m;
        if (gVar != null) {
            this.f2177h0.f2319f = gVar.c();
        } else {
            this.f2177h0.f2319f = 0;
        }
        p1();
        this.f2188n.Z0(this.f2166c, this.f2177h0, i6, i7);
        r1(false);
        this.f2177h0.f2321h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i6, Rect rect) {
        if (t0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i6, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof x)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        x xVar = (x) parcelable;
        this.f2168d = xVar;
        super.onRestoreInstanceState(xVar.e());
        o oVar = this.f2188n;
        if (oVar == null || (parcelable2 = this.f2168d.f2298c) == null) {
            return;
        }
        oVar.c1(parcelable2);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        x xVar = new x(super.onSaveInstanceState());
        x xVar2 = this.f2168d;
        if (xVar2 != null) {
            xVar.f(xVar2);
        } else {
            o oVar = this.f2188n;
            xVar.f2298c = oVar != null ? oVar.d1() : null;
        }
        return xVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 == i8 && i7 == i9) {
            return;
        }
        r0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd A[PHI: r0
      0x00dd: PHI (r0v36 int) = (r0v26 int), (r0v40 int) binds: [B:41:0x00c8, B:46:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5 = false;
        if (this.f2208x || this.f2209y) {
            return false;
        }
        if (K(motionEvent)) {
            q();
            return true;
        }
        o oVar = this.f2188n;
        if (oVar == null) {
            return false;
        }
        boolean zK = oVar.k();
        boolean zL = this.f2188n.l();
        if (this.P == null) {
            this.P = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f2199s0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f2199s0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked == 0) {
            this.O = motionEvent.getPointerId(0);
            int x5 = (int) (motionEvent.getX() + 0.5f);
            this.S = x5;
            this.Q = x5;
            int y5 = (int) (motionEvent.getY() + 0.5f);
            this.T = y5;
            this.R = y5;
            int i6 = zK;
            if (zL) {
                i6 = (zK ? 1 : 0) | 2;
            }
            q1(i6, 0);
        } else if (actionMasked == 1) {
            this.P.addMovement(motionEventObtain);
            this.P.computeCurrentVelocity(1000, this.f2163a0);
            float f6 = zK ? -this.P.getXVelocity(this.O) : 0.0f;
            float f7 = zL ? -this.P.getYVelocity(this.O) : 0.0f;
            if ((f6 == 0.0f && f7 == 0.0f) || !a0((int) f6, (int) f7)) {
                setScrollState(0);
            }
            b1();
            z5 = true;
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.O);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.O + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x6 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y6 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            int iMax = this.S - x6;
            int iMax2 = this.T - y6;
            if (this.N != 1) {
                if (zK) {
                    int i7 = this.U;
                    iMax = iMax > 0 ? Math.max(0, iMax - i7) : Math.min(0, iMax + i7);
                    boolean z6 = iMax != 0;
                    if (zL) {
                        int i8 = this.U;
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i8) : Math.min(0, iMax2 + i8);
                        if (iMax2 != 0) {
                            z6 = true;
                        }
                    }
                    if (z6) {
                        setScrollState(1);
                    }
                }
            }
            int i9 = iMax;
            int i10 = iMax2;
            if (this.N == 1) {
                int[] iArr3 = this.f2201t0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                if (F(zK ? i9 : 0, zL ? i10 : 0, iArr3, this.f2197r0, 0)) {
                    int[] iArr4 = this.f2201t0;
                    i9 -= iArr4[0];
                    i10 -= iArr4[1];
                    int[] iArr5 = this.f2199s0;
                    int i11 = iArr5[0];
                    int[] iArr6 = this.f2197r0;
                    iArr5[0] = i11 + iArr6[0];
                    iArr5[1] = iArr5[1] + iArr6[1];
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                int i12 = i10;
                int[] iArr7 = this.f2197r0;
                this.S = x6 - iArr7[0];
                this.T = y6 - iArr7[1];
                if (e1(zK ? i9 : 0, zL ? i12 : 0, motionEvent)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                androidx.recyclerview.widget.e eVar = this.f2173f0;
                if (eVar != null && (i9 != 0 || i12 != 0)) {
                    eVar.f(this, i9, i12);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.O = motionEvent.getPointerId(actionIndex);
            int x7 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.S = x7;
            this.Q = x7;
            int y7 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.T = y7;
            this.R = y7;
        } else if (actionMasked == 6) {
            I0(motionEvent);
        }
        if (!z5) {
            this.P.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    boolean p(c0 c0Var) {
        l lVar = this.M;
        return lVar == null || lVar.g(c0Var, c0Var.o());
    }

    void p1() {
        int i6 = this.f2204v + 1;
        this.f2204v = i6;
        if (i6 != 1 || this.f2208x) {
            return;
        }
        this.f2206w = false;
    }

    void q0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.d(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(m0.b.f12146a), resources.getDimensionPixelSize(m0.b.f12148c), resources.getDimensionPixelOffset(m0.b.f12147b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + P());
        }
    }

    public boolean q1(int i6, int i7) {
        return getScrollingChildHelper().p(i6, i7);
    }

    void r0() {
        this.L = null;
        this.J = null;
        this.K = null;
        this.I = null;
    }

    void r1(boolean z5) {
        if (this.f2204v < 1) {
            this.f2204v = 1;
        }
        if (!z5 && !this.f2208x) {
            this.f2206w = false;
        }
        if (this.f2204v == 1) {
            if (z5 && this.f2206w && !this.f2208x && this.f2188n != null && this.f2186m != null) {
                B();
            }
            if (!this.f2208x) {
                this.f2206w = false;
            }
        }
        this.f2204v--;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z5) {
        c0 c0VarF0 = f0(view);
        if (c0VarF0 != null) {
            if (c0VarF0.x()) {
                c0VarF0.f();
            } else if (!c0VarF0.J()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + c0VarF0 + P());
            }
        }
        view.clearAnimation();
        z(view);
        super.removeDetachedView(view, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f2188n.b1(this, this.f2177h0, view, view2) && view2 != null) {
            Z0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        return this.f2188n.r1(this, view, rect, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        int size = this.f2192p.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((r) this.f2192p.get(i6)).c(z5);
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f2204v != 0 || this.f2208x) {
            this.f2206w = true;
        } else {
            super.requestLayout();
        }
    }

    void s() {
        int iJ = this.f2172f.j();
        for (int i6 = 0; i6 < iJ; i6++) {
            c0 c0VarF0 = f0(this.f2172f.i(i6));
            if (!c0VarF0.J()) {
                c0VarF0.c();
            }
        }
        this.f2166c.d();
    }

    boolean s0() {
        AccessibilityManager accessibilityManager = this.B;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public void s1(int i6) {
        getScrollingChildHelper().r(i6);
    }

    @Override // android.view.View
    public void scrollBy(int i6, int i7) {
        o oVar = this.f2188n;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2208x) {
            return;
        }
        boolean zK = oVar.k();
        boolean zL = this.f2188n.l();
        if (zK || zL) {
            if (!zK) {
                i6 = 0;
            }
            if (!zL) {
                i7 = 0;
            }
            e1(i6, i7, null);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i6, int i7) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (j1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.k kVar) {
        this.f2191o0 = kVar;
        e0.b0.l0(this, kVar);
    }

    public void setAdapter(g gVar) {
        setLayoutFrozen(false);
        h1(gVar, false, true);
        O0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(j jVar) {
        if (jVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z5) {
        if (z5 != this.f2176h) {
            r0();
        }
        this.f2176h = z5;
        super.setClipToPadding(z5);
        if (this.f2202u) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(k kVar) {
        d0.i.c(kVar);
        this.H = kVar;
        r0();
    }

    public void setHasFixedSize(boolean z5) {
        this.f2198s = z5;
    }

    public void setItemAnimator(l lVar) {
        l lVar2 = this.M;
        if (lVar2 != null) {
            lVar2.k();
            this.M.v(null);
        }
        this.M = lVar;
        if (lVar != null) {
            lVar.v(this.f2187m0);
        }
    }

    public void setItemViewCacheSize(int i6) {
        this.f2166c.G(i6);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z5) {
        suppressLayout(z5);
    }

    public void setLayoutManager(o oVar) {
        if (oVar == this.f2188n) {
            return;
        }
        t1();
        if (this.f2188n != null) {
            l lVar = this.M;
            if (lVar != null) {
                lVar.k();
            }
            this.f2188n.k1(this.f2166c);
            this.f2188n.l1(this.f2166c);
            this.f2166c.c();
            if (this.f2196r) {
                this.f2188n.A(this, this.f2166c);
            }
            this.f2188n.E1(null);
            this.f2188n = null;
        } else {
            this.f2166c.c();
        }
        this.f2172f.o();
        this.f2188n = oVar;
        if (oVar != null) {
            if (oVar.f2256b != null) {
                throw new IllegalArgumentException("LayoutManager " + oVar + " is already attached to a RecyclerView:" + oVar.f2256b.P());
            }
            oVar.E1(this);
            if (this.f2196r) {
                this.f2188n.z(this);
            }
        }
        this.f2166c.K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z5) {
        getScrollingChildHelper().m(z5);
    }

    public void setOnFlingListener(q qVar) {
        this.V = qVar;
    }

    @Deprecated
    public void setOnScrollListener(s sVar) {
        this.f2179i0 = sVar;
    }

    public void setPreserveFocusAfterLayout(boolean z5) {
        this.f2169d0 = z5;
    }

    public void setRecycledViewPool(t tVar) {
        this.f2166c.E(tVar);
    }

    public void setRecyclerListener(v vVar) {
    }

    void setScrollState(int i6) {
        if (i6 == this.N) {
            return;
        }
        this.N = i6;
        if (i6 != 2) {
            u1();
        }
        H(i6);
    }

    public void setScrollingTouchSlop(int i6) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i6 == 0) {
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else if (i6 != 1) {
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i6 + "; using default value");
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else {
            scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        }
        this.U = scaledTouchSlop;
    }

    public void setViewCacheExtension(a0 a0Var) {
        this.f2166c.F(a0Var);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i6) {
        return getScrollingChildHelper().o(i6);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z5) {
        if (z5 != this.f2208x) {
            o("Do not suppressLayout in layout or scroll");
            if (z5) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f2208x = true;
                this.f2209y = true;
                t1();
                return;
            }
            this.f2208x = false;
            if (this.f2206w && this.f2188n != null && this.f2186m != null) {
                requestLayout();
            }
            this.f2206w = false;
        }
    }

    void t(int i6, int i7) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect == null || edgeEffect.isFinished() || i6 <= 0) {
            zIsFinished = false;
        } else {
            this.I.onRelease();
            zIsFinished = this.I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.K;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i6 < 0) {
            this.K.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i7 > 0) {
            this.J.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        EdgeEffect edgeEffect4 = this.L;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i7 < 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        if (zIsFinished) {
            e0.b0.c0(this);
        }
    }

    public boolean t0() {
        return this.F > 0;
    }

    public void t1() {
        setScrollState(0);
        u1();
    }

    void u() {
        if (!this.f2202u || this.D) {
            a0.b.a("RV FullInvalidate");
            B();
            a0.b.b();
            return;
        }
        if (this.f2170e.p()) {
            if (this.f2170e.o(4) && !this.f2170e.o(11)) {
                a0.b.a("RV PartialInvalidate");
                p1();
                F0();
                this.f2170e.s();
                if (!this.f2206w) {
                    if (m0()) {
                        B();
                    } else {
                        this.f2170e.i();
                    }
                }
                r1(true);
                G0();
            } else {
                if (!this.f2170e.p()) {
                    return;
                }
                a0.b.a("RV FullInvalidate");
                B();
            }
            a0.b.b();
        }
    }

    void v0(int i6) {
        if (this.f2188n == null) {
            return;
        }
        setScrollState(2);
        this.f2188n.x1(i6);
        awakenScrollBars();
    }

    void v1(int i6, int i7, Object obj) {
        int i8;
        int iJ = this.f2172f.j();
        int i9 = i6 + i7;
        for (int i10 = 0; i10 < iJ; i10++) {
            View viewI = this.f2172f.i(i10);
            c0 c0VarF0 = f0(viewI);
            if (c0VarF0 != null && !c0VarF0.J() && (i8 = c0VarF0.f2223c) >= i6 && i8 < i9) {
                c0VarF0.b(2);
                c0VarF0.a(obj);
                ((p) viewI.getLayoutParams()).f2281c = true;
            }
        }
        this.f2166c.M(i6, i7);
    }

    void w(int i6, int i7) {
        setMeasuredDimension(o.n(i6, getPaddingLeft() + getPaddingRight(), e0.b0.D(this)), o.n(i7, getPaddingTop() + getPaddingBottom(), e0.b0.C(this)));
    }

    void w0() {
        int iJ = this.f2172f.j();
        for (int i6 = 0; i6 < iJ; i6++) {
            ((p) this.f2172f.i(i6).getLayoutParams()).f2281c = true;
        }
        this.f2166c.s();
    }

    void x0() {
        int iJ = this.f2172f.j();
        for (int i6 = 0; i6 < iJ; i6++) {
            c0 c0VarF0 = f0(this.f2172f.i(i6));
            if (c0VarF0 != null && !c0VarF0.J()) {
                c0VarF0.b(6);
            }
        }
        w0();
        this.f2166c.t();
    }

    void y(View view) {
        int size;
        c0 c0VarF0 = f0(view);
        D0(view);
        g gVar = this.f2186m;
        if (gVar != null && c0VarF0 != null) {
            gVar.n(c0VarF0);
        }
        if (this.C == null || r2.size() - 1 < 0) {
            return;
        }
        android.support.v4.media.a.a(this.C.get(size));
        throw null;
    }

    public void y0(int i6) {
        int iG = this.f2172f.g();
        for (int i7 = 0; i7 < iG; i7++) {
            this.f2172f.f(i7).offsetLeftAndRight(i6);
        }
    }

    void z(View view) {
        int size;
        c0 c0VarF0 = f0(view);
        E0(view);
        g gVar = this.f2186m;
        if (gVar != null && c0VarF0 != null) {
            gVar.o(c0VarF0);
        }
        if (this.C == null || r2.size() - 1 < 0) {
            return;
        }
        android.support.v4.media.a.a(this.C.get(size));
        throw null;
    }

    public void z0(int i6) {
        int iG = this.f2172f.g();
        for (int i7 = 0; i7 < iG; i7++) {
            this.f2172f.f(i7).offsetTopAndBottom(i6);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2164b = new w();
        this.f2166c = new u();
        this.f2174g = new androidx.recyclerview.widget.p();
        this.f2178i = new a();
        this.f2180j = new Rect();
        this.f2182k = new Rect();
        this.f2184l = new RectF();
        this.f2190o = new ArrayList();
        this.f2192p = new ArrayList();
        this.f2204v = 0;
        this.D = false;
        this.E = false;
        this.F = 0;
        this.G = 0;
        this.H = new k();
        this.M = new androidx.recyclerview.widget.c();
        this.N = 0;
        this.O = -1;
        this.f2165b0 = Float.MIN_VALUE;
        this.f2167c0 = Float.MIN_VALUE;
        this.f2169d0 = true;
        this.f2171e0 = new b0();
        this.f2175g0 = B0 ? new e.b() : null;
        this.f2177h0 = new z();
        this.f2183k0 = false;
        this.f2185l0 = false;
        this.f2187m0 = new m();
        this.f2189n0 = false;
        this.f2193p0 = new int[2];
        this.f2197r0 = new int[2];
        this.f2199s0 = new int[2];
        this.f2201t0 = new int[2];
        this.f2203u0 = new ArrayList();
        this.f2205v0 = new b();
        this.f2207w0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.U = viewConfiguration.getScaledTouchSlop();
        this.f2165b0 = o0.b(viewConfiguration, context);
        this.f2167c0 = o0.d(viewConfiguration, context);
        this.W = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2163a0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.M.v(this.f2187m0);
        n0();
        p0();
        o0();
        if (e0.b0.z(this) == 0) {
            e0.b0.u0(this, 1);
        }
        this.B = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.k(this));
        int[] iArr = m0.c.f12154f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i6, 0);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i6, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(m0.c.f12163o);
        if (typedArrayObtainStyledAttributes.getInt(m0.c.f12157i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f2176h = typedArrayObtainStyledAttributes.getBoolean(m0.c.f12156h, true);
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(m0.c.f12158j, false);
        this.f2200t = z5;
        if (z5) {
            q0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(m0.c.f12161m), typedArrayObtainStyledAttributes.getDrawable(m0.c.f12162n), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(m0.c.f12159k), typedArrayObtainStyledAttributes.getDrawable(m0.c.f12160l));
        }
        typedArrayObtainStyledAttributes.recycle();
        v(context, string, attributeSet, i6, 0);
        int[] iArr2 = f2160x0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i6, 0);
        if (i7 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i6, 0);
        }
        boolean z6 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z6);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        o oVar = this.f2188n;
        if (oVar != null) {
            return oVar.F(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }
}
