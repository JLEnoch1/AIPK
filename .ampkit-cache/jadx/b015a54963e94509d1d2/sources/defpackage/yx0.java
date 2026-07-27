package defpackage;

import defpackage.by0;
import defpackage.yl;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class yx0 extends yl {

    private static final class b implements yl.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final fy0 f28543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f28544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final by0.a f28545c;

        private long c(os0 os0Var) throws IOException {
            while (os0Var.i() < os0Var.getLength() - 6 && !by0.h(os0Var, this.f28543a, this.f28544b, this.f28545c)) {
                os0Var.k(1);
            }
            if (os0Var.i() < os0Var.getLength() - 6) {
                return this.f28545c.f2310a;
            }
            os0Var.k((int) (os0Var.getLength() - os0Var.i()));
            return this.f28543a.j;
        }

        @Override // yl.f
        public yl.e a(os0 os0Var, long j) throws IOException {
            long position = os0Var.getPosition();
            long jC = c(os0Var);
            long jI = os0Var.i();
            os0Var.k(Math.max(6, this.f28543a.f21397c));
            long jC2 = c(os0Var);
            return (jC > j || jC2 <= j) ? jC2 <= j ? yl.e.f(jC2, os0Var.i()) : yl.e.d(jC, position) : yl.e.e(jI);
        }

        @Override // yl.f
        public /* synthetic */ void b() {
            zl.a(this);
        }

        private b(fy0 fy0Var, int i) {
            this.f28543a = fy0Var;
            this.f28544b = i;
            this.f28545c = new by0.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx0(final fy0 fy0Var, int i, long j, long j2) {
        super(new yl.d() { // from class: xx0
            @Override // yl.d
            public final long a(long j3) {
                return fy0Var.i(j3);
            }
        }, new b(fy0Var, i), fy0Var.f(), 0L, fy0Var.j, j, j2, fy0Var.d(), Math.max(6, fy0Var.f21397c));
        Objects.requireNonNull(fy0Var);
    }
}
