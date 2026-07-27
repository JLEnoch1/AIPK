package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import defpackage.sd3;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class yl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f28437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f f28438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    protected c f28439c;
    private final int d;

    public static class a implements sd3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f28440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f28441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f28442c;
        private final long d;
        private final long e;
        private final long f;
        private final long g;

        public a(d dVar, long j, long j2, long j3, long j4, long j5, long j6) {
            this.f28440a = dVar;
            this.f28441b = j;
            this.f28442c = j2;
            this.d = j3;
            this.e = j4;
            this.f = j5;
            this.g = j6;
        }

        @Override // defpackage.sd3
        public sd3.a f(long j) {
            return new sd3.a(new ud3(j, c.h(this.f28440a.a(j), this.f28442c, this.d, this.e, this.f, this.g)));
        }

        @Override // defpackage.sd3
        public boolean h() {
            return true;
        }

        @Override // defpackage.sd3
        public long i() {
            return this.f28441b;
        }

        public long k(long j) {
            return this.f28440a.a(j);
        }
    }

    public static final class b implements d {
        @Override // yl.d
        public long a(long j) {
            return j;
        }
    }

    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f28443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f28444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f28445c;
        private long d;
        private long e;
        private long f;
        private long g;
        private long h;

        protected c(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.f28443a = j;
            this.f28444b = j2;
            this.d = j3;
            this.e = j4;
            this.f = j5;
            this.g = j6;
            this.f28445c = j7;
            this.h = h(j2, j3, j4, j5, j6, j7);
        }

        protected static long h(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = (long) ((j - j2) * ((j5 - j4) / (j3 - j2)));
            return p54.r(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.f28443a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f28444b;
        }

        private void n() {
            this.h = h(this.f28444b, this.d, this.e, this.f, this.g, this.f28445c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j, long j2) {
            this.e = j;
            this.g = j2;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j, long j2) {
            this.d = j;
            this.f = j2;
            n();
        }
    }

    protected interface d {
        long a(long j);
    }

    public static final class e {
        public static final e d = new e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f28446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f28447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f28448c;

        private e(int i, long j, long j2) {
            this.f28446a = i;
            this.f28447b = j;
            this.f28448c = j2;
        }

        public static e d(long j, long j2) {
            return new e(-1, j, j2);
        }

        public static e e(long j) {
            return new e(0, -9223372036854775807L, j);
        }

        public static e f(long j, long j2) {
            return new e(-2, j, j2);
        }
    }

    protected interface f {
        e a(os0 os0Var, long j) throws IOException;

        void b();
    }

    protected yl(d dVar, f fVar, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.f28438b = fVar;
        this.d = i;
        this.f28437a = new a(dVar, j, j2, j3, j4, j5, j6);
    }

    protected c a(long j) {
        return new c(j, this.f28437a.k(j), this.f28437a.f28442c, this.f28437a.d, this.f28437a.e, this.f28437a.f, this.f28437a.g);
    }

    public final sd3 b() {
        return this.f28437a;
    }

    public int c(os0 os0Var, my2 my2Var) throws IOException {
        while (true) {
            c cVar = (c) mf.i(this.f28439c);
            long j = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j <= this.d) {
                e(false, j);
                return g(os0Var, j, my2Var);
            }
            if (!i(os0Var, jK)) {
                return g(os0Var, jK, my2Var);
            }
            os0Var.e();
            e eVarA = this.f28438b.a(os0Var, cVar.m());
            int i = eVarA.f28446a;
            if (i == -3) {
                e(false, jK);
                return g(os0Var, jK, my2Var);
            }
            if (i == -2) {
                cVar.p(eVarA.f28447b, eVarA.f28448c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(os0Var, eVarA.f28448c);
                    e(true, eVarA.f28448c);
                    return g(os0Var, eVarA.f28448c, my2Var);
                }
                cVar.o(eVarA.f28447b, eVarA.f28448c);
            }
        }
    }

    public final boolean d() {
        return this.f28439c != null;
    }

    protected final void e(boolean z, long j) {
        this.f28439c = null;
        this.f28438b.b();
        f(z, j);
    }

    protected void f(boolean z, long j) {
    }

    protected final int g(os0 os0Var, long j, my2 my2Var) {
        if (j == os0Var.getPosition()) {
            return 0;
        }
        my2Var.f24436a = j;
        return 1;
    }

    public final void h(long j) {
        c cVar = this.f28439c;
        if (cVar == null || cVar.l() != j) {
            this.f28439c = a(j);
        }
    }

    protected final boolean i(os0 os0Var, long j) throws IOException {
        long position = j - os0Var.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        os0Var.m((int) position);
        return true;
    }
}
