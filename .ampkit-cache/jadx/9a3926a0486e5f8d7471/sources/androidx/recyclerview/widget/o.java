package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f2519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f2520b = new a();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2521a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2523c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2524d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2525e;

        a() {
        }

        void a(int i6) {
            this.f2521a = i6 | this.f2521a;
        }

        boolean b() {
            int i6 = this.f2521a;
            if ((i6 & 7) != 0 && (i6 & (c(this.f2524d, this.f2522b) << 0)) == 0) {
                return false;
            }
            int i7 = this.f2521a;
            if ((i7 & 112) != 0 && (i7 & (c(this.f2524d, this.f2523c) << 4)) == 0) {
                return false;
            }
            int i8 = this.f2521a;
            if ((i8 & 1792) != 0 && (i8 & (c(this.f2525e, this.f2522b) << 8)) == 0) {
                return false;
            }
            int i9 = this.f2521a;
            return (i9 & 28672) == 0 || (i9 & (c(this.f2525e, this.f2523c) << 12)) != 0;
        }

        int c(int i6, int i7) {
            if (i6 > i7) {
                return 1;
            }
            return i6 == i7 ? 2 : 4;
        }

        void d() {
            this.f2521a = 0;
        }

        void e(int i6, int i7, int i8, int i9) {
            this.f2522b = i6;
            this.f2523c = i7;
            this.f2524d = i8;
            this.f2525e = i9;
        }
    }

    interface b {
        View a(int i6);

        int b();

        int c(View view);

        int d();

        int e(View view);
    }

    o(b bVar) {
        this.f2519a = bVar;
    }

    View a(int i6, int i7, int i8, int i9) {
        int iD = this.f2519a.d();
        int iB = this.f2519a.b();
        int i10 = i7 > i6 ? 1 : -1;
        View view = null;
        while (i6 != i7) {
            View viewA = this.f2519a.a(i6);
            this.f2520b.e(iD, iB, this.f2519a.c(viewA), this.f2519a.e(viewA));
            if (i8 != 0) {
                this.f2520b.d();
                this.f2520b.a(i8);
                if (this.f2520b.b()) {
                    return viewA;
                }
            }
            if (i9 != 0) {
                this.f2520b.d();
                this.f2520b.a(i9);
                if (this.f2520b.b()) {
                    view = viewA;
                }
            }
            i6 += i10;
        }
        return view;
    }

    boolean b(View view, int i6) {
        this.f2520b.e(this.f2519a.d(), this.f2519a.b(), this.f2519a.c(view), this.f2519a.e(view));
        if (i6 == 0) {
            return false;
        }
        this.f2520b.d();
        this.f2520b.a(i6);
        return this.f2520b.b();
    }
}
