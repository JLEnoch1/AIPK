package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import defpackage.sd3;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class pf0 implements yl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xl2 f25228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f25229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f25230c;
    private final aq3 d;
    private int e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;

    private final class b implements sd3 {
        private b() {
        }

        @Override // defpackage.sd3
        public sd3.a f(long j) {
            return new sd3.a(new ud3(j, p54.r((pf0.this.f25229b + ((pf0.this.d.c(j) * (pf0.this.f25230c - pf0.this.f25229b)) / pf0.this.f)) - 30000, pf0.this.f25229b, pf0.this.f25230c - 1)));
        }

        @Override // defpackage.sd3
        public boolean h() {
            return true;
        }

        @Override // defpackage.sd3
        public long i() {
            return pf0.this.d.b(pf0.this.f);
        }
    }

    public pf0(aq3 aq3Var, long j, long j2, long j3, long j4, boolean z) {
        mf.a(j >= 0 && j2 > j);
        this.d = aq3Var;
        this.f25229b = j;
        this.f25230c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = 4;
        } else {
            this.e = 0;
        }
        this.f25228a = new xl2();
    }

    private long i(os0 os0Var) throws IOException {
        if (this.i == this.j) {
            return -1L;
        }
        long position = os0Var.getPosition();
        if (!this.f25228a.d(os0Var, this.j)) {
            long j = this.i;
            if (j != position) {
                return j;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f25228a.a(os0Var, false);
        os0Var.e();
        long j2 = this.h;
        xl2 xl2Var = this.f25228a;
        long j3 = xl2Var.f27799c;
        long j4 = j2 - j3;
        int i = xl2Var.h + xl2Var.i;
        if (0 <= j4 && j4 < 72000) {
            return -1L;
        }
        if (j4 < 0) {
            this.j = position;
            this.l = j3;
        } else {
            this.i = os0Var.getPosition() + ((long) i);
            this.k = this.f25228a.f27799c;
        }
        long j5 = this.j;
        long j6 = this.i;
        if (j5 - j6 < 100000) {
            this.j = j6;
            return j6;
        }
        long position2 = os0Var.getPosition() - (((long) i) * (j4 <= 0 ? 2L : 1L));
        long j7 = this.j;
        long j8 = this.i;
        return p54.r(position2 + ((j4 * (j7 - j8)) / (this.l - this.k)), j8, j7 - 1);
    }

    private void k(os0 os0Var) throws IOException {
        while (true) {
            this.f25228a.c(os0Var);
            this.f25228a.a(os0Var, false);
            xl2 xl2Var = this.f25228a;
            if (xl2Var.f27799c > this.h) {
                os0Var.e();
                return;
            } else {
                os0Var.m(xl2Var.h + xl2Var.i);
                this.i = os0Var.getPosition();
                this.k = this.f25228a.f27799c;
            }
        }
    }

    @Override // defpackage.yl2
    public long a(os0 os0Var) throws IOException {
        int i = this.e;
        if (i == 0) {
            long position = os0Var.getPosition();
            this.g = position;
            this.e = 1;
            long j = this.f25230c - 65307;
            if (j > position) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long jI = i(os0Var);
                if (jI != -1) {
                    return jI;
                }
                this.e = 3;
            } else if (i != 3) {
                if (i == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(os0Var);
            this.e = 4;
            return -(this.k + 2);
        }
        this.f = j(os0Var);
        this.e = 4;
        return this.g;
    }

    @Override // defpackage.yl2
    public void c(long j) {
        this.h = p54.r(j, 0L, this.f - 1);
        this.e = 2;
        this.i = this.f25229b;
        this.j = this.f25230c;
        this.k = 0L;
        this.l = this.f;
    }

    @Override // defpackage.yl2
    @Nullable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b b() {
        if (this.f != 0) {
            return new b();
        }
        return null;
    }

    @VisibleForTesting
    long j(os0 os0Var) throws IOException {
        this.f25228a.b();
        if (!this.f25228a.c(os0Var)) {
            throw new EOFException();
        }
        this.f25228a.a(os0Var, false);
        xl2 xl2Var = this.f25228a;
        os0Var.m(xl2Var.h + xl2Var.i);
        long j = this.f25228a.f27799c;
        while (true) {
            xl2 xl2Var2 = this.f25228a;
            if ((xl2Var2.f27798b & 4) == 4 || !xl2Var2.c(os0Var) || os0Var.getPosition() >= this.f25230c || !this.f25228a.a(os0Var, true)) {
                break;
            }
            xl2 xl2Var3 = this.f25228a;
            if (!qs0.e(os0Var, xl2Var3.h + xl2Var3.i)) {
                break;
            }
            j = this.f25228a.f27799c;
        }
        return j;
    }
}
