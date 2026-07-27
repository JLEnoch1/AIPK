package e1;

import c1.a;
import c1.j;
import c1.p;
import c1.s;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class b extends c1.a {

    /* JADX INFO: renamed from: e1.b$b, reason: collision with other inner class name */
    private static final class C0157b implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f9615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p.a f9617c;

        private C0157b(s sVar, int i6) {
            this.f9615a = sVar;
            this.f9616b = i6;
            this.f9617c = new p.a();
        }

        private long c(j jVar) {
            while (jVar.m() < jVar.a() - 6 && !p.h(jVar, this.f9615a, this.f9616b, this.f9617c)) {
                jVar.o(1);
            }
            if (jVar.m() < jVar.a() - 6) {
                return this.f9617c.f3349a;
            }
            jVar.o((int) (jVar.a() - jVar.m()));
            return this.f9615a.f3362j;
        }

        @Override // c1.a.f
        public /* synthetic */ void a() {
            c1.b.a(this);
        }

        @Override // c1.a.f
        public a.e b(j jVar, long j6) {
            long jP = jVar.p();
            long jC = c(jVar);
            long jM = jVar.m();
            jVar.o(Math.max(6, this.f9615a.f3355c));
            long jC2 = c(jVar);
            return (jC > j6 || jC2 <= j6) ? jC2 <= j6 ? a.e.f(jC2, jVar.m()) : a.e.d(jC, jP) : a.e.e(jM);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final s sVar, int i6, long j6, long j7) {
        super(new a.d() { // from class: e1.a
            @Override // c1.a.d
            public final long a(long j8) {
                return sVar.j(j8);
            }
        }, new C0157b(sVar, i6), sVar.g(), 0L, sVar.f3362j, j6, j7, sVar.e(), Math.max(6, sVar.f3355c));
        Objects.requireNonNull(sVar);
    }
}
