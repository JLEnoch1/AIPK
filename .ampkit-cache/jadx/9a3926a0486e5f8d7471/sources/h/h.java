package h;

import android.view.View;
import android.view.animation.Interpolator;
import e0.r0;
import e0.s0;
import e0.t0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f10791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    s0 f10792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10793e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10790b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t0 f10794f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList f10789a = new ArrayList();

    class a extends t0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f10795a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10796b = 0;

        a() {
        }

        @Override // e0.s0
        public void b(View view) {
            int i6 = this.f10796b + 1;
            this.f10796b = i6;
            if (i6 == h.this.f10789a.size()) {
                s0 s0Var = h.this.f10792d;
                if (s0Var != null) {
                    s0Var.b(null);
                }
                d();
            }
        }

        @Override // e0.t0, e0.s0
        public void c(View view) {
            if (this.f10795a) {
                return;
            }
            this.f10795a = true;
            s0 s0Var = h.this.f10792d;
            if (s0Var != null) {
                s0Var.c(null);
            }
        }

        void d() {
            this.f10796b = 0;
            this.f10795a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f10793e) {
            Iterator it = this.f10789a.iterator();
            while (it.hasNext()) {
                ((r0) it.next()).b();
            }
            this.f10793e = false;
        }
    }

    void b() {
        this.f10793e = false;
    }

    public h c(r0 r0Var) {
        if (!this.f10793e) {
            this.f10789a.add(r0Var);
        }
        return this;
    }

    public h d(r0 r0Var, r0 r0Var2) {
        this.f10789a.add(r0Var);
        r0Var2.h(r0Var.c());
        this.f10789a.add(r0Var2);
        return this;
    }

    public h e(long j6) {
        if (!this.f10793e) {
            this.f10790b = j6;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f10793e) {
            this.f10791c = interpolator;
        }
        return this;
    }

    public h g(s0 s0Var) {
        if (!this.f10793e) {
            this.f10792d = s0Var;
        }
        return this;
    }

    public void h() {
        if (this.f10793e) {
            return;
        }
        for (r0 r0Var : this.f10789a) {
            long j6 = this.f10790b;
            if (j6 >= 0) {
                r0Var.d(j6);
            }
            Interpolator interpolator = this.f10791c;
            if (interpolator != null) {
                r0Var.e(interpolator);
            }
            if (this.f10792d != null) {
                r0Var.f(this.f10794f);
            }
            r0Var.j();
        }
        this.f10793e = true;
    }
}
