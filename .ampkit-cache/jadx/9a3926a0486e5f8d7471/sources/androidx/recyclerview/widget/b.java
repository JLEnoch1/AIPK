package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0022b f2383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f2384b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List f2385c = new ArrayList();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f2386a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f2387b;

        a() {
        }

        private void c() {
            if (this.f2387b == null) {
                this.f2387b = new a();
            }
        }

        void a(int i6) {
            if (i6 < 64) {
                this.f2386a &= ~(1 << i6);
                return;
            }
            a aVar = this.f2387b;
            if (aVar != null) {
                aVar.a(i6 - 64);
            }
        }

        int b(int i6) {
            a aVar = this.f2387b;
            return aVar == null ? i6 >= 64 ? Long.bitCount(this.f2386a) : Long.bitCount(this.f2386a & ((1 << i6) - 1)) : i6 < 64 ? Long.bitCount(this.f2386a & ((1 << i6) - 1)) : aVar.b(i6 - 64) + Long.bitCount(this.f2386a);
        }

        boolean d(int i6) {
            if (i6 < 64) {
                return (this.f2386a & (1 << i6)) != 0;
            }
            c();
            return this.f2387b.d(i6 - 64);
        }

        void e(int i6, boolean z5) {
            if (i6 >= 64) {
                c();
                this.f2387b.e(i6 - 64, z5);
                return;
            }
            long j6 = this.f2386a;
            boolean z6 = (Long.MIN_VALUE & j6) != 0;
            long j7 = (1 << i6) - 1;
            this.f2386a = ((j6 & (~j7)) << 1) | (j6 & j7);
            if (z5) {
                h(i6);
            } else {
                a(i6);
            }
            if (z6 || this.f2387b != null) {
                c();
                this.f2387b.e(0, z6);
            }
        }

        boolean f(int i6) {
            if (i6 >= 64) {
                c();
                return this.f2387b.f(i6 - 64);
            }
            long j6 = 1 << i6;
            long j7 = this.f2386a;
            boolean z5 = (j7 & j6) != 0;
            long j8 = j7 & (~j6);
            this.f2386a = j8;
            long j9 = j6 - 1;
            this.f2386a = (j8 & j9) | Long.rotateRight((~j9) & j8, 1);
            a aVar = this.f2387b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f2387b.f(0);
            }
            return z5;
        }

        void g() {
            this.f2386a = 0L;
            a aVar = this.f2387b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i6) {
            if (i6 < 64) {
                this.f2386a |= 1 << i6;
            } else {
                c();
                this.f2387b.h(i6 - 64);
            }
        }

        public String toString() {
            if (this.f2387b == null) {
                return Long.toBinaryString(this.f2386a);
            }
            return this.f2387b.toString() + "xx" + Long.toBinaryString(this.f2386a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    interface InterfaceC0022b {
        View a(int i6);

        void b(View view);

        RecyclerView.c0 c(View view);

        void d(int i6);

        void e(View view);

        void f(View view, int i6);

        int g();

        void h(int i6);

        void i();

        void j(View view, int i6, ViewGroup.LayoutParams layoutParams);

        int k(View view);
    }

    b(InterfaceC0022b interfaceC0022b) {
        this.f2383a = interfaceC0022b;
    }

    private int h(int i6) {
        if (i6 < 0) {
            return -1;
        }
        int iG = this.f2383a.g();
        int i7 = i6;
        while (i7 < iG) {
            int iB = i6 - (i7 - this.f2384b.b(i7));
            if (iB == 0) {
                while (this.f2384b.d(i7)) {
                    i7++;
                }
                return i7;
            }
            i7 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.f2385c.add(view);
        this.f2383a.b(view);
    }

    private boolean t(View view) {
        if (!this.f2385c.remove(view)) {
            return false;
        }
        this.f2383a.e(view);
        return true;
    }

    void a(View view, int i6, boolean z5) {
        int iG = i6 < 0 ? this.f2383a.g() : h(i6);
        this.f2384b.e(iG, z5);
        if (z5) {
            l(view);
        }
        this.f2383a.f(view, iG);
    }

    void b(View view, boolean z5) {
        a(view, -1, z5);
    }

    void c(View view, int i6, ViewGroup.LayoutParams layoutParams, boolean z5) {
        int iG = i6 < 0 ? this.f2383a.g() : h(i6);
        this.f2384b.e(iG, z5);
        if (z5) {
            l(view);
        }
        this.f2383a.j(view, iG, layoutParams);
    }

    void d(int i6) {
        int iH = h(i6);
        this.f2384b.f(iH);
        this.f2383a.d(iH);
    }

    View e(int i6) {
        int size = this.f2385c.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) this.f2385c.get(i7);
            RecyclerView.c0 c0VarC = this.f2383a.c(view);
            if (c0VarC.m() == i6 && !c0VarC.t() && !c0VarC.v()) {
                return view;
            }
        }
        return null;
    }

    View f(int i6) {
        return this.f2383a.a(h(i6));
    }

    int g() {
        return this.f2383a.g() - this.f2385c.size();
    }

    View i(int i6) {
        return this.f2383a.a(i6);
    }

    int j() {
        return this.f2383a.g();
    }

    void k(View view) {
        int iK = this.f2383a.k(view);
        if (iK >= 0) {
            this.f2384b.h(iK);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int iK = this.f2383a.k(view);
        if (iK == -1 || this.f2384b.d(iK)) {
            return -1;
        }
        return iK - this.f2384b.b(iK);
    }

    boolean n(View view) {
        return this.f2385c.contains(view);
    }

    void o() {
        this.f2384b.g();
        for (int size = this.f2385c.size() - 1; size >= 0; size--) {
            this.f2383a.e((View) this.f2385c.get(size));
            this.f2385c.remove(size);
        }
        this.f2383a.i();
    }

    void p(View view) {
        int iK = this.f2383a.k(view);
        if (iK < 0) {
            return;
        }
        if (this.f2384b.f(iK)) {
            t(view);
        }
        this.f2383a.h(iK);
    }

    void q(int i6) {
        int iH = h(i6);
        View viewA = this.f2383a.a(iH);
        if (viewA == null) {
            return;
        }
        if (this.f2384b.f(iH)) {
            t(viewA);
        }
        this.f2383a.h(iH);
    }

    boolean r(View view) {
        int iK = this.f2383a.k(view);
        if (iK == -1) {
            t(view);
            return true;
        }
        if (!this.f2384b.d(iK)) {
            return false;
        }
        this.f2384b.f(iK);
        t(view);
        this.f2383a.h(iK);
        return true;
    }

    void s(View view) {
        int iK = this.f2383a.k(view);
        if (iK < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f2384b.d(iK)) {
            this.f2384b.a(iK);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f2384b.toString() + ", hidden list:" + this.f2385c.size();
    }
}
