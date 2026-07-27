package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import f0.y;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    boolean I;
    int J;
    int[] K;
    View[] L;
    final SparseIntArray M;
    final SparseIntArray N;
    c O;
    final Rect P;
    private boolean Q;

    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i6, int i7) {
            return i6 % i7;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i6) {
            return 1;
        }
    }

    public static class b extends RecyclerView.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2121e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f2122f;

        public b(int i6, int i7) {
            super(i6, i7);
            this.f2121e = -1;
            this.f2122f = 0;
        }

        public int e() {
            return this.f2121e;
        }

        public int f() {
            return this.f2122f;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2121e = -1;
            this.f2122f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2121e = -1;
            this.f2122f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2121e = -1;
            this.f2122f = 0;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final SparseIntArray f2123a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SparseIntArray f2124b = new SparseIntArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2125c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2126d = false;

        static int a(SparseIntArray sparseIntArray, int i6) {
            int size = sparseIntArray.size() - 1;
            int i7 = 0;
            while (i7 <= size) {
                int i8 = (i7 + size) >>> 1;
                if (sparseIntArray.keyAt(i8) < i6) {
                    i7 = i8 + 1;
                } else {
                    size = i8 - 1;
                }
            }
            int i9 = i7 - 1;
            if (i9 < 0 || i9 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i9);
        }

        int b(int i6, int i7) {
            if (!this.f2126d) {
                return d(i6, i7);
            }
            int i8 = this.f2124b.get(i6, -1);
            if (i8 != -1) {
                return i8;
            }
            int iD = d(i6, i7);
            this.f2124b.put(i6, iD);
            return iD;
        }

        int c(int i6, int i7) {
            if (!this.f2125c) {
                return e(i6, i7);
            }
            int i8 = this.f2123a.get(i6, -1);
            if (i8 != -1) {
                return i8;
            }
            int iE = e(i6, i7);
            this.f2123a.put(i6, iE);
            return iE;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int d(int i6, int i7) {
            int i8;
            int iC;
            int iA;
            if (this.f2126d && (iA = a(this.f2124b, i6)) != -1) {
                int i9 = this.f2124b.get(iA);
                i8 = iA + 1;
                iC = c(iA, i7) + f(iA);
                i9 = iC == i7 ? i9 + 1 : 0;
                int iF = f(i6);
                while (i8 < i6) {
                    int iF2 = f(i8);
                    iC += iF2;
                    if (iC == i7) {
                        i9++;
                        iC = 0;
                    } else if (iC > i7) {
                        i9++;
                        iC = iF2;
                    }
                    i8++;
                }
                return iC + iF <= i7 ? i9 + 1 : i9;
            }
            i8 = 0;
            iC = 0;
            int iF3 = f(i6);
            while (i8 < i6) {
            }
            if (iC + iF3 <= i7) {
            }
        }

        public abstract int e(int i6, int i7);

        public abstract int f(int i6);

        public void g() {
            this.f2124b.clear();
        }

        public void h() {
            this.f2123a.clear();
        }
    }

    public GridLayoutManager(Context context, int i6, int i7, boolean z5) {
        super(context, i7, z5);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        d3(i6);
    }

    private void N2(RecyclerView.u uVar, RecyclerView.z zVar, int i6, boolean z5) {
        int i7;
        int i8;
        int i9;
        int i10 = 0;
        if (z5) {
            i8 = i6;
            i7 = 0;
            i9 = 1;
        } else {
            i7 = i6 - 1;
            i8 = -1;
            i9 = -1;
        }
        while (i7 != i8) {
            View view = this.L[i7];
            b bVar = (b) view.getLayoutParams();
            int iZ2 = Z2(uVar, zVar, h0(view));
            bVar.f2122f = iZ2;
            bVar.f2121e = i10;
            i10 += iZ2;
            i7 += i9;
        }
    }

    private void O2() {
        int iJ = J();
        for (int i6 = 0; i6 < iJ; i6++) {
            b bVar = (b) I(i6).getLayoutParams();
            int iA = bVar.a();
            this.M.put(iA, bVar.f());
            this.N.put(iA, bVar.e());
        }
    }

    private void P2(int i6) {
        this.K = Q2(this.K, this.J, i6);
    }

    static int[] Q2(int[] iArr, int i6, int i7) {
        int i8;
        if (iArr == null || iArr.length != i6 + 1 || iArr[iArr.length - 1] != i7) {
            iArr = new int[i6 + 1];
        }
        int i9 = 0;
        iArr[0] = 0;
        int i10 = i7 / i6;
        int i11 = i7 % i6;
        int i12 = 0;
        for (int i13 = 1; i13 <= i6; i13++) {
            i9 += i11;
            if (i9 <= 0 || i6 - i9 >= i11) {
                i8 = i10;
            } else {
                i8 = i10 + 1;
                i9 -= i6;
            }
            i12 += i8;
            iArr[i13] = i12;
        }
        return iArr;
    }

    private void R2() {
        this.M.clear();
        this.N.clear();
    }

    private int S2(RecyclerView.z zVar) {
        if (J() != 0 && zVar.b() != 0) {
            T1();
            boolean zR2 = r2();
            View viewY1 = Y1(!zR2, true);
            View viewX1 = X1(!zR2, true);
            if (viewY1 != null && viewX1 != null) {
                int iB = this.O.b(h0(viewY1), this.J);
                int iB2 = this.O.b(h0(viewX1), this.J);
                int iMax = this.f2132x ? Math.max(0, ((this.O.b(zVar.b() - 1, this.J) + 1) - Math.max(iB, iB2)) - 1) : Math.max(0, Math.min(iB, iB2));
                if (zR2) {
                    return Math.round((iMax * (Math.abs(this.f2129u.d(viewX1) - this.f2129u.g(viewY1)) / ((this.O.b(h0(viewX1), this.J) - this.O.b(h0(viewY1), this.J)) + 1))) + (this.f2129u.m() - this.f2129u.g(viewY1)));
                }
                return iMax;
            }
        }
        return 0;
    }

    private int T2(RecyclerView.z zVar) {
        if (J() != 0 && zVar.b() != 0) {
            T1();
            View viewY1 = Y1(!r2(), true);
            View viewX1 = X1(!r2(), true);
            if (viewY1 != null && viewX1 != null) {
                if (!r2()) {
                    return this.O.b(zVar.b() - 1, this.J) + 1;
                }
                int iD = this.f2129u.d(viewX1) - this.f2129u.g(viewY1);
                int iB = this.O.b(h0(viewY1), this.J);
                return (int) ((iD / ((this.O.b(h0(viewX1), this.J) - iB) + 1)) * (this.O.b(zVar.b() - 1, this.J) + 1));
            }
        }
        return 0;
    }

    private void U2(RecyclerView.u uVar, RecyclerView.z zVar, LinearLayoutManager.a aVar, int i6) {
        boolean z5 = i6 == 1;
        int iY2 = Y2(uVar, zVar, aVar.f2136b);
        if (z5) {
            while (iY2 > 0) {
                int i7 = aVar.f2136b;
                if (i7 <= 0) {
                    return;
                }
                int i8 = i7 - 1;
                aVar.f2136b = i8;
                iY2 = Y2(uVar, zVar, i8);
            }
            return;
        }
        int iB = zVar.b() - 1;
        int i9 = aVar.f2136b;
        while (i9 < iB) {
            int i10 = i9 + 1;
            int iY22 = Y2(uVar, zVar, i10);
            if (iY22 <= iY2) {
                break;
            }
            i9 = i10;
            iY2 = iY22;
        }
        aVar.f2136b = i9;
    }

    private void V2() {
        View[] viewArr = this.L;
        if (viewArr == null || viewArr.length != this.J) {
            this.L = new View[this.J];
        }
    }

    private int X2(RecyclerView.u uVar, RecyclerView.z zVar, int i6) {
        if (!zVar.e()) {
            return this.O.b(i6, this.J);
        }
        int iF = uVar.f(i6);
        if (iF != -1) {
            return this.O.b(iF, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i6);
        return 0;
    }

    private int Y2(RecyclerView.u uVar, RecyclerView.z zVar, int i6) {
        if (!zVar.e()) {
            return this.O.c(i6, this.J);
        }
        int i7 = this.N.get(i6, -1);
        if (i7 != -1) {
            return i7;
        }
        int iF = uVar.f(i6);
        if (iF != -1) {
            return this.O.c(iF, this.J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i6);
        return 0;
    }

    private int Z2(RecyclerView.u uVar, RecyclerView.z zVar, int i6) {
        if (!zVar.e()) {
            return this.O.f(i6);
        }
        int i7 = this.M.get(i6, -1);
        if (i7 != -1) {
            return i7;
        }
        int iF = uVar.f(i6);
        if (iF != -1) {
            return this.O.f(iF);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i6);
        return 1;
    }

    private void a3(float f6, int i6) {
        P2(Math.max(Math.round(f6 * this.J), i6));
    }

    private void b3(View view, int i6, boolean z5) {
        int iK;
        int iK2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f2280b;
        int i7 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i8 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iW2 = W2(bVar.f2121e, bVar.f2122f);
        if (this.f2127s == 1) {
            iK2 = RecyclerView.o.K(iW2, i6, i8, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iK = RecyclerView.o.K(this.f2129u.n(), X(), i7, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iK3 = RecyclerView.o.K(iW2, i6, i7, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iK4 = RecyclerView.o.K(this.f2129u.n(), p0(), i8, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iK = iK3;
            iK2 = iK4;
        }
        c3(view, iK2, iK, z5);
    }

    private void c3(View view, int i6, int i7, boolean z5) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        if (z5 ? H1(view, i6, i7, pVar) : F1(view, i6, i7, pVar)) {
            view.measure(i6, i7);
        }
    }

    private void e3() {
        int iW;
        int iG0;
        if (p2() == 1) {
            iW = o0() - f0();
            iG0 = e0();
        } else {
            iW = W() - d0();
            iG0 = g0();
        }
        P2(iW - iG0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void C1(Rect rect, int i6, int i7) {
        int iN;
        int iN2;
        if (this.K == null) {
            super.C1(rect, i6, i7);
        }
        int iE0 = e0() + f0();
        int iG0 = g0() + d0();
        if (this.f2127s == 1) {
            iN2 = RecyclerView.o.n(i7, rect.height() + iG0, b0());
            int[] iArr = this.K;
            iN = RecyclerView.o.n(i6, iArr[iArr.length - 1] + iE0, c0());
        } else {
            iN = RecyclerView.o.n(i6, rect.width() + iE0, c0());
            int[] iArr2 = this.K;
            iN2 = RecyclerView.o.n(i7, iArr2[iArr2.length - 1] + iG0, b0());
        }
        B1(iN, iN2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p D() {
        return this.f2127s == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void E2(boolean z5) {
        if (z5) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.E2(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p F(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d6, code lost:
    
        if (r13 == (r2 > r15)) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0107  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View J0(View view, int i6, RecyclerView.u uVar, RecyclerView.z zVar) {
        int iJ;
        int iJ2;
        int i7;
        View view2;
        View view3;
        int i8;
        int i9;
        boolean z5;
        int i10;
        int i11;
        RecyclerView.u uVar2 = uVar;
        RecyclerView.z zVar2 = zVar;
        View viewB = B(view);
        View view4 = null;
        if (viewB == null) {
            return null;
        }
        b bVar = (b) viewB.getLayoutParams();
        int i12 = bVar.f2121e;
        int i13 = bVar.f2122f + i12;
        if (super.J0(view, i6, uVar, zVar) == null) {
            return null;
        }
        if ((R1(i6) == 1) != this.f2132x) {
            iJ2 = J() - 1;
            iJ = -1;
            i7 = -1;
        } else {
            iJ = J();
            iJ2 = 0;
            i7 = 1;
        }
        boolean z6 = this.f2127s == 1 && q2();
        int iX2 = X2(uVar2, zVar2, iJ2);
        int i14 = iJ2;
        int iMin = 0;
        int i15 = -1;
        int i16 = -1;
        int iMin2 = 0;
        View view5 = null;
        while (i14 != iJ) {
            int iX22 = X2(uVar2, zVar2, i14);
            View viewI = I(i14);
            if (viewI == viewB) {
                break;
            }
            if (!viewI.hasFocusable() || iX22 == iX2) {
                b bVar2 = (b) viewI.getLayoutParams();
                int i17 = bVar2.f2121e;
                view2 = viewB;
                int i18 = bVar2.f2122f + i17;
                if (viewI.hasFocusable() && i17 == i12 && i18 == i13) {
                    return viewI;
                }
                if (!(viewI.hasFocusable() && view4 == null) && (viewI.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i18, i13) - Math.max(i17, i12);
                    if (!viewI.hasFocusable()) {
                        if (view4 == null) {
                            i8 = iMin;
                            i9 = iJ;
                            if (y0(viewI, false, true)) {
                                i10 = iMin2;
                                if (iMin3 > i10) {
                                    i11 = i16;
                                    if (!z5) {
                                        if (viewI.hasFocusable()) {
                                            i15 = bVar2.f2121e;
                                            i16 = i11;
                                            iMin2 = i10;
                                            view5 = view3;
                                            view4 = viewI;
                                            iMin = Math.min(i18, i13) - Math.max(i17, i12);
                                        } else {
                                            int i19 = bVar2.f2121e;
                                            iMin2 = Math.min(i18, i13) - Math.max(i17, i12);
                                            i16 = i19;
                                            iMin = i8;
                                            view5 = viewI;
                                        }
                                    }
                                    i14 += i7;
                                    uVar2 = uVar;
                                    zVar2 = zVar;
                                    viewB = view2;
                                    iJ = i9;
                                } else if (iMin3 == i10) {
                                    i11 = i16;
                                    if (z6 == (i17 > i11)) {
                                        z5 = true;
                                    }
                                    if (!z5) {
                                    }
                                    i14 += i7;
                                    uVar2 = uVar;
                                    zVar2 = zVar;
                                    viewB = view2;
                                    iJ = i9;
                                } else {
                                    i11 = i16;
                                }
                            }
                            z5 = false;
                            if (!z5) {
                            }
                            i14 += i7;
                            uVar2 = uVar;
                            zVar2 = zVar;
                            viewB = view2;
                            iJ = i9;
                        }
                        i11 = i16;
                        i10 = iMin2;
                        z5 = false;
                        if (!z5) {
                        }
                        i14 += i7;
                        uVar2 = uVar;
                        zVar2 = zVar;
                        viewB = view2;
                        iJ = i9;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                    i8 = iMin;
                    i9 = iJ;
                    i11 = i16;
                    i10 = iMin2;
                    z5 = false;
                    if (!z5) {
                    }
                    i14 += i7;
                    uVar2 = uVar;
                    zVar2 = zVar;
                    viewB = view2;
                    iJ = i9;
                } else {
                    view3 = view5;
                }
                i8 = iMin;
                i9 = iJ;
                i11 = i16;
                i10 = iMin2;
                z5 = true;
                if (!z5) {
                }
                i14 += i7;
                uVar2 = uVar;
                zVar2 = zVar;
                viewB = view2;
                iJ = i9;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewB;
                view3 = view5;
                i8 = iMin;
                i9 = iJ;
                i11 = i16;
                i10 = iMin2;
            }
            i16 = i11;
            iMin2 = i10;
            iMin = i8;
            view5 = view3;
            i14 += i7;
            uVar2 = uVar;
            zVar2 = zVar;
            viewB = view2;
            iJ = i9;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public boolean L1() {
        return this.D == null && !this.I;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int N(RecyclerView.u uVar, RecyclerView.z zVar) {
        if (this.f2127s == 1) {
            return this.J;
        }
        if (zVar.b() < 1) {
            return 0;
        }
        return X2(uVar, zVar, zVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void N1(RecyclerView.z zVar, LinearLayoutManager.c cVar, RecyclerView.o.c cVar2) {
        int iF = this.J;
        for (int i6 = 0; i6 < this.J && cVar.c(zVar) && iF > 0; i6++) {
            int i7 = cVar.f2147d;
            cVar2.a(i7, Math.max(0, cVar.f2150g));
            iF -= this.O.f(i7);
            cVar.f2147d += cVar.f2148e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void P0(RecyclerView.u uVar, RecyclerView.z zVar, View view, y yVar) {
        int iF;
        int iE;
        int iF2;
        boolean z5;
        boolean z6;
        int iE2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.O0(view, yVar);
            return;
        }
        b bVar = (b) layoutParams;
        int iX2 = X2(uVar, zVar, bVar.a());
        if (this.f2127s == 0) {
            iE2 = bVar.e();
            iF = bVar.f();
            iF2 = 1;
            z5 = false;
            z6 = false;
            iE = iX2;
        } else {
            iF = 1;
            iE = bVar.e();
            iF2 = bVar.f();
            z5 = false;
            z6 = false;
            iE2 = iX2;
        }
        yVar.Z(y.c.a(iE2, iF, iE, iF2, z5, z6));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void R0(RecyclerView recyclerView, int i6, int i7) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void S0(RecyclerView recyclerView) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void T0(RecyclerView recyclerView, int i6, int i7, int i8) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void U0(RecyclerView recyclerView, int i6, int i7) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void W0(RecyclerView recyclerView, int i6, int i7, Object obj) {
        this.O.h();
        this.O.g();
    }

    int W2(int i6, int i7) {
        if (this.f2127s != 1 || !q2()) {
            int[] iArr = this.K;
            return iArr[i7 + i6] - iArr[i6];
        }
        int[] iArr2 = this.K;
        int i8 = this.J;
        return iArr2[i8 - i6] - iArr2[(i8 - i6) - i7];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView.u uVar, RecyclerView.z zVar) {
        if (zVar.e()) {
            O2();
        }
        super.X0(uVar, zVar);
        R2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView.z zVar) {
        super.Y0(zVar);
        this.I = false;
    }

    public void d3(int i6) {
        if (i6 == this.J) {
            return;
        }
        this.I = true;
        if (i6 >= 1) {
            this.J = i6;
            this.O.h();
            t1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i6);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View h2(RecyclerView.u uVar, RecyclerView.z zVar, int i6, int i7, int i8) {
        T1();
        int iM = this.f2129u.m();
        int i9 = this.f2129u.i();
        int i10 = i7 > i6 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i6 != i7) {
            View viewI = I(i6);
            int iH0 = h0(viewI);
            if (iH0 >= 0 && iH0 < i8 && Y2(uVar, zVar, iH0) == 0) {
                if (((RecyclerView.p) viewI.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewI;
                    }
                } else {
                    if (this.f2129u.g(viewI) < i9 && this.f2129u.d(viewI) >= iM) {
                        return viewI;
                    }
                    if (view == null) {
                        view = viewI;
                    }
                }
            }
            i6 += i10;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int k0(RecyclerView.u uVar, RecyclerView.z zVar) {
        if (this.f2127s == 0) {
            return this.J;
        }
        if (zVar.b() < 1) {
            return 0;
        }
        return X2(uVar, zVar, zVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean m(RecyclerView.p pVar) {
        return pVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int r(RecyclerView.z zVar) {
        return this.Q ? S2(zVar) : super.r(zVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.z zVar) {
        return this.Q ? T2(zVar) : super.s(zVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0212  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void s2(RecyclerView.u uVar, RecyclerView.z zVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i6;
        int i7;
        int iF;
        int i8;
        int i9;
        int i10;
        int i11;
        int iF2;
        int iF3;
        int i12;
        int i13;
        int iK;
        int iK2;
        View viewD;
        int iL = this.f2129u.l();
        boolean z5 = iL != 1073741824;
        int i14 = J() > 0 ? this.K[this.J] : 0;
        if (z5) {
            e3();
        }
        boolean z6 = cVar.f2148e == 1;
        int iY2 = this.J;
        if (!z6) {
            iY2 = Y2(uVar, zVar, cVar.f2147d) + Z2(uVar, zVar, cVar.f2147d);
        }
        int i15 = 0;
        while (i15 < this.J && cVar.c(zVar) && iY2 > 0) {
            int i16 = cVar.f2147d;
            int iZ2 = Z2(uVar, zVar, i16);
            if (iZ2 > this.J) {
                throw new IllegalArgumentException("Item at position " + i16 + " requires " + iZ2 + " spans but GridLayoutManager has only " + this.J + " spans.");
            }
            iY2 -= iZ2;
            if (iY2 < 0 || (viewD = cVar.d(uVar)) == null) {
                break;
            }
            this.L[i15] = viewD;
            i15++;
        }
        if (i15 == 0) {
            bVar.f2141b = true;
            return;
        }
        N2(uVar, zVar, i15, z6);
        float f6 = 0.0f;
        int i17 = 0;
        for (int i18 = 0; i18 < i15; i18++) {
            View view = this.L[i18];
            if (cVar.f2155l == null) {
                if (z6) {
                    d(view);
                } else {
                    e(view, 0);
                }
            } else if (z6) {
                b(view);
            } else {
                c(view, 0);
            }
            j(view, this.P);
            b3(view, iL, false);
            int iE = this.f2129u.e(view);
            if (iE > i17) {
                i17 = iE;
            }
            float f7 = (this.f2129u.f(view) * 1.0f) / ((b) view.getLayoutParams()).f2122f;
            if (f7 > f6) {
                f6 = f7;
            }
        }
        if (z5) {
            a3(f6, i14);
            i17 = 0;
            for (int i19 = 0; i19 < i15; i19++) {
                View view2 = this.L[i19];
                b3(view2, 1073741824, true);
                int iE2 = this.f2129u.e(view2);
                if (iE2 > i17) {
                    i17 = iE2;
                }
            }
        }
        for (int i20 = 0; i20 < i15; i20++) {
            View view3 = this.L[i20];
            if (this.f2129u.e(view3) != i17) {
                b bVar2 = (b) view3.getLayoutParams();
                Rect rect = bVar2.f2280b;
                int i21 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                int i22 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                int iW2 = W2(bVar2.f2121e, bVar2.f2122f);
                if (this.f2127s == 1) {
                    iK2 = RecyclerView.o.K(iW2, 1073741824, i22, ((ViewGroup.MarginLayoutParams) bVar2).width, false);
                    iK = View.MeasureSpec.makeMeasureSpec(i17 - i21, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - i22, 1073741824);
                    iK = RecyclerView.o.K(iW2, 1073741824, i21, ((ViewGroup.MarginLayoutParams) bVar2).height, false);
                    iK2 = iMakeMeasureSpec;
                }
                c3(view3, iK2, iK, true);
            }
        }
        bVar.f2140a = i17;
        if (this.f2127s == 1) {
            if (cVar.f2149f == -1) {
                i10 = cVar.f2145b;
                i13 = i10 - i17;
            } else {
                i13 = cVar.f2145b;
                i10 = i13 + i17;
            }
            i8 = i13;
            i9 = 0;
            iF = 0;
        } else {
            if (cVar.f2149f == -1) {
                i7 = cVar.f2145b;
                i6 = i7 - i17;
            } else {
                i6 = cVar.f2145b;
                i7 = i6 + i17;
            }
            iF = i6;
            i8 = 0;
            i9 = i7;
            i10 = 0;
        }
        int i23 = 0;
        while (i23 < i15) {
            View view4 = this.L[i23];
            b bVar3 = (b) view4.getLayoutParams();
            if (this.f2127s != 1) {
                int iG0 = g0() + this.K[bVar3.f2121e];
                i11 = iG0;
                iF2 = i9;
                iF3 = this.f2129u.f(view4) + iG0;
            } else if (q2()) {
                int iE0 = e0() + this.K[this.J - bVar3.f2121e];
                iF = iE0 - this.f2129u.f(view4);
                iF3 = i10;
                iF2 = iE0;
                i11 = i8;
            } else {
                int iE02 = e0() + this.K[bVar3.f2121e];
                iF3 = i10;
                i12 = iE02;
                i11 = i8;
                iF2 = this.f2129u.f(view4) + iE02;
                z0(view4, i12, i11, iF2, iF3);
                if (!bVar3.c() || bVar3.b()) {
                    bVar.f2142c = true;
                }
                bVar.f2143d |= view4.hasFocusable();
                i23++;
                i10 = iF3;
                i9 = iF2;
                i8 = i11;
                iF = i12;
            }
            i12 = iF;
            z0(view4, i12, i11, iF2, iF3);
            if (!bVar3.c()) {
                bVar.f2142c = true;
            }
            bVar.f2143d |= view4.hasFocusable();
            i23++;
            i10 = iF3;
            i9 = iF2;
            i8 = i11;
            iF = i12;
        }
        Arrays.fill(this.L, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int u(RecyclerView.z zVar) {
        return this.Q ? S2(zVar) : super.u(zVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void u2(RecyclerView.u uVar, RecyclerView.z zVar, LinearLayoutManager.a aVar, int i6) {
        super.u2(uVar, zVar, aVar, i6);
        e3();
        if (zVar.b() > 0 && !zVar.e()) {
            U2(uVar, zVar, aVar, i6);
        }
        V2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.z zVar) {
        return this.Q ? T2(zVar) : super.v(zVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int w1(int i6, RecyclerView.u uVar, RecyclerView.z zVar) {
        e3();
        V2();
        return super.w1(i6, uVar, zVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int y1(int i6, RecyclerView.u uVar, RecyclerView.z zVar) {
        e3();
        V2();
        return super.y1(i6, uVar, zVar);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        d3(RecyclerView.o.i0(context, attributeSet, i6, i7).f2276b);
    }
}
