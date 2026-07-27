package w1;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public interface e0 {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v.a f14238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f14239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f14240d;

        /* JADX INFO: renamed from: w1.e0$a$a, reason: collision with other inner class name */
        private static final class C0221a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f14241a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public e0 f14242b;

            public C0221a(Handler handler, e0 e0Var) {
                this.f14241a = handler;
                this.f14242b = e0Var;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private long h(long j6) {
            long jB = com.google.android.exoplayer2.p.b(j6);
            if (jB == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f14240d + jB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(e0 e0Var, s sVar) {
            e0Var.l(this.f14237a, this.f14238b, sVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(e0 e0Var, p pVar, s sVar) {
            e0Var.v(this.f14237a, this.f14238b, pVar, sVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(e0 e0Var, p pVar, s sVar) {
            e0Var.n(this.f14237a, this.f14238b, pVar, sVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(e0 e0Var, p pVar, s sVar, IOException iOException, boolean z5) {
            e0Var.I(this.f14237a, this.f14238b, pVar, sVar, iOException, z5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(e0 e0Var, p pVar, s sVar) {
            e0Var.Q(this.f14237a, this.f14238b, pVar, sVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(e0 e0Var, v.a aVar, s sVar) {
            e0Var.j(this.f14237a, aVar, sVar);
        }

        public void A(p pVar, int i6, int i7, com.google.android.exoplayer2.s0 s0Var, int i8, Object obj, long j6, long j7) {
            B(pVar, new s(i6, i7, s0Var, i8, obj, h(j6), h(j7)));
        }

        public void B(final p pVar, final s sVar) {
            for (C0221a c0221a : this.f14239c) {
                final e0 e0Var = c0221a.f14242b;
                com.google.android.exoplayer2.util.s0.C0(c0221a.f14241a, new Runnable() { // from class: w1.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14509a.o(e0Var, pVar, sVar);
                    }
                });
            }
        }

        public void C(e0 e0Var) {
            for (C0221a c0221a : this.f14239c) {
                if (c0221a.f14242b == e0Var) {
                    this.f14239c.remove(c0221a);
                }
            }
        }

        public void D(int i6, long j6, long j7) {
            E(new s(1, i6, null, 3, null, h(j6), h(j7)));
        }

        public void E(final s sVar) {
            final v.a aVar = (v.a) com.google.android.exoplayer2.util.a.e(this.f14238b);
            for (C0221a c0221a : this.f14239c) {
                final e0 e0Var = c0221a.f14242b;
                com.google.android.exoplayer2.util.s0.C0(c0221a.f14241a, new Runnable() { // from class: w1.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14217a.p(e0Var, aVar, sVar);
                    }
                });
            }
        }

        public a F(int i6, v.a aVar, long j6) {
            return new a(this.f14239c, i6, aVar, j6);
        }

        public void g(Handler handler, e0 e0Var) {
            com.google.android.exoplayer2.util.a.e(handler);
            com.google.android.exoplayer2.util.a.e(e0Var);
            this.f14239c.add(new C0221a(handler, e0Var));
        }

        public void i(int i6, com.google.android.exoplayer2.s0 s0Var, int i7, Object obj, long j6) {
            j(new s(1, i6, s0Var, i7, obj, h(j6), -9223372036854775807L));
        }

        public void j(final s sVar) {
            for (C0221a c0221a : this.f14239c) {
                final e0 e0Var = c0221a.f14242b;
                com.google.android.exoplayer2.util.s0.C0(c0221a.f14241a, new Runnable() { // from class: w1.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14517a.k(e0Var, sVar);
                    }
                });
            }
        }

        public void q(p pVar, int i6) {
            r(pVar, i6, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void r(p pVar, int i6, int i7, com.google.android.exoplayer2.s0 s0Var, int i8, Object obj, long j6, long j7) {
            s(pVar, new s(i6, i7, s0Var, i8, obj, h(j6), h(j7)));
        }

        public void s(final p pVar, final s sVar) {
            for (C0221a c0221a : this.f14239c) {
                final e0 e0Var = c0221a.f14242b;
                com.google.android.exoplayer2.util.s0.C0(c0221a.f14241a, new Runnable() { // from class: w1.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14204a.l(e0Var, pVar, sVar);
                    }
                });
            }
        }

        public void t(p pVar, int i6) {
            u(pVar, i6, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void u(p pVar, int i6, int i7, com.google.android.exoplayer2.s0 s0Var, int i8, Object obj, long j6, long j7) {
            v(pVar, new s(i6, i7, s0Var, i8, obj, h(j6), h(j7)));
        }

        public void v(final p pVar, final s sVar) {
            for (C0221a c0221a : this.f14239c) {
                final e0 e0Var = c0221a.f14242b;
                com.google.android.exoplayer2.util.s0.C0(c0221a.f14241a, new Runnable() { // from class: w1.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14197a.m(e0Var, pVar, sVar);
                    }
                });
            }
        }

        public void w(p pVar, int i6, int i7, com.google.android.exoplayer2.s0 s0Var, int i8, Object obj, long j6, long j7, IOException iOException, boolean z5) {
            y(pVar, new s(i6, i7, s0Var, i8, obj, h(j6), h(j7)), iOException, z5);
        }

        public void x(p pVar, int i6, IOException iOException, boolean z5) {
            w(pVar, i6, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z5);
        }

        public void y(final p pVar, final s sVar, final IOException iOException, final boolean z5) {
            for (C0221a c0221a : this.f14239c) {
                final e0 e0Var = c0221a.f14242b;
                com.google.android.exoplayer2.util.s0.C0(c0221a.f14241a, new Runnable() { // from class: w1.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14191a.n(e0Var, pVar, sVar, iOException, z5);
                    }
                });
            }
        }

        public void z(p pVar, int i6) {
            A(pVar, i6, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i6, v.a aVar, long j6) {
            this.f14239c = copyOnWriteArrayList;
            this.f14237a = i6;
            this.f14238b = aVar;
            this.f14240d = j6;
        }
    }

    void I(int i6, v.a aVar, p pVar, s sVar, IOException iOException, boolean z5);

    void Q(int i6, v.a aVar, p pVar, s sVar);

    void j(int i6, v.a aVar, s sVar);

    void l(int i6, v.a aVar, s sVar);

    void n(int i6, v.a aVar, p pVar, s sVar);

    void v(int i6, v.a aVar, p pVar, s sVar);
}
