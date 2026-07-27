package defpackage;

import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.v0;
import defpackage.sd3;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class aq3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cz3 f1891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ps0 f1892c;
    private yl2 d;
    private long e;
    private long f;
    private long g;
    private int h;
    private int i;
    private long k;
    private boolean l;
    private boolean m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wl2 f1890a = new wl2();
    private b j = new b();

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        v0 f1893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        yl2 f1894b;

        b() {
        }
    }

    private static final class c implements yl2 {
        private c() {
        }

        @Override // defpackage.yl2
        public long a(os0 os0Var) {
            return -1L;
        }

        @Override // defpackage.yl2
        public sd3 b() {
            return new sd3.b(-9223372036854775807L);
        }

        @Override // defpackage.yl2
        public void c(long j) {
        }
    }

    @EnsuresNonNull({"trackOutput", "extractorOutput"})
    private void a() {
        mf.i(this.f1891b);
        p54.j(this.f1892c);
    }

    @EnsuresNonNullIf(expression = {"setupData.format"}, result = true)
    private boolean h(os0 os0Var) throws IOException {
        while (this.f1890a.d(os0Var)) {
            this.k = os0Var.getPosition() - this.f;
            if (!i(this.f1890a.c(), this.f, this.j)) {
                return true;
            }
            this.f = os0Var.getPosition();
        }
        this.h = 3;
        return false;
    }

    @RequiresNonNull({"trackOutput"})
    private int j(os0 os0Var) throws IOException {
        if (!h(os0Var)) {
            return -1;
        }
        v0 v0Var = this.j.f1893a;
        this.i = v0Var.z;
        if (!this.m) {
            this.f1891b.d(v0Var);
            this.m = true;
        }
        yl2 yl2Var = this.j.f1894b;
        if (yl2Var != null) {
            this.d = yl2Var;
        } else if (os0Var.getLength() == -1) {
            this.d = new c();
        } else {
            xl2 xl2VarB = this.f1890a.b();
            this.d = new pf0(this, this.f, os0Var.getLength(), xl2VarB.h + xl2VarB.i, xl2VarB.f27799c, (xl2VarB.f27798b & 4) != 0);
        }
        this.h = 2;
        this.f1890a.f();
        return 0;
    }

    @RequiresNonNull({"trackOutput", "oggSeeker", "extractorOutput"})
    private int k(os0 os0Var, my2 my2Var) throws IOException {
        long jA = this.d.a(os0Var);
        if (jA >= 0) {
            my2Var.f24436a = jA;
            return 1;
        }
        if (jA < -1) {
            e(-(jA + 2));
        }
        if (!this.l) {
            this.f1892c.p((sd3) mf.i(this.d.b()));
            this.l = true;
        }
        if (this.k <= 0 && !this.f1890a.d(os0Var)) {
            this.h = 3;
            return -1;
        }
        this.k = 0L;
        cq2 cq2VarC = this.f1890a.c();
        long jF = f(cq2VarC);
        if (jF >= 0) {
            long j = this.g;
            if (j + jF >= this.e) {
                long jB = b(j);
                this.f1891b.a(cq2VarC, cq2VarC.g());
                this.f1891b.b(jB, 1, cq2VarC.g(), 0, null);
                this.e = -1L;
            }
        }
        this.g += jF;
        return 0;
    }

    protected long b(long j) {
        return (j * C.MICROS_PER_SECOND) / ((long) this.i);
    }

    protected long c(long j) {
        return (((long) this.i) * j) / C.MICROS_PER_SECOND;
    }

    void d(ps0 ps0Var, cz3 cz3Var) {
        this.f1892c = ps0Var;
        this.f1891b = cz3Var;
        l(true);
    }

    protected void e(long j) {
        this.g = j;
    }

    protected abstract long f(cq2 cq2Var);

    final int g(os0 os0Var, my2 my2Var) throws IOException {
        a();
        int i = this.h;
        if (i == 0) {
            return j(os0Var);
        }
        if (i == 1) {
            os0Var.m((int) this.f);
            this.h = 2;
            return 0;
        }
        if (i == 2) {
            p54.j(this.d);
            return k(os0Var, my2Var);
        }
        if (i == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    protected abstract boolean i(cq2 cq2Var, long j, b bVar) throws IOException;

    protected void l(boolean z) {
        if (z) {
            this.j = new b();
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }

    final void m(long j, long j2) {
        this.f1890a.e();
        if (j == 0) {
            l(!this.l);
        } else if (this.h != 0) {
            this.e = c(j2);
            ((yl2) p54.j(this.d)).c(this.e);
            this.h = 2;
        }
    }
}
