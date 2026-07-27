package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.v0;
import defpackage.mf;
import defpackage.n32;
import defpackage.p54;
import defpackage.sv1;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public interface p {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final o.b f9846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0432a> f9847c;
        private final long d;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.source.p$a$a, reason: collision with other inner class name */
        private static final class C0432a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f9848a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p f9849b;

            public C0432a(Handler handler, p pVar) {
                this.f9848a = handler;
                this.f9849b = pVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private long h(long j) {
            long jI1 = p54.i1(j);
            if (jI1 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.d + jI1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(p pVar, n32 n32Var) {
            pVar.s(this.f9845a, this.f9846b, n32Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(p pVar, sv1 sv1Var, n32 n32Var) {
            pVar.B(this.f9845a, this.f9846b, sv1Var, n32Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(p pVar, sv1 sv1Var, n32 n32Var) {
            pVar.y(this.f9845a, this.f9846b, sv1Var, n32Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(p pVar, sv1 sv1Var, n32 n32Var, IOException iOException, boolean z) {
            pVar.F(this.f9845a, this.f9846b, sv1Var, n32Var, iOException, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(p pVar, sv1 sv1Var, n32 n32Var) {
            pVar.E(this.f9845a, this.f9846b, sv1Var, n32Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(p pVar, o.b bVar, n32 n32Var) {
            pVar.z(this.f9845a, bVar, n32Var);
        }

        public void A(sv1 sv1Var, int i, int i2, @Nullable v0 v0Var, int i3, @Nullable Object obj, long j, long j2) {
            B(sv1Var, new n32(i, i2, v0Var, i3, obj, h(j), h(j2)));
        }

        public void B(final sv1 sv1Var, final n32 n32Var) {
            for (C0432a c0432a : this.f9847c) {
                final p pVar = c0432a.f9849b;
                p54.N0(c0432a.f9848a, new Runnable() { // from class: f62
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f20709a.o(pVar, sv1Var, n32Var);
                    }
                });
            }
        }

        public void C(p pVar) {
            for (C0432a c0432a : this.f9847c) {
                if (c0432a.f9849b == pVar) {
                    this.f9847c.remove(c0432a);
                }
            }
        }

        public void D(int i, long j, long j2) {
            E(new n32(1, i, null, 3, null, h(j), h(j2)));
        }

        public void E(final n32 n32Var) {
            final o.b bVar = (o.b) mf.e(this.f9846b);
            for (C0432a c0432a : this.f9847c) {
                final p pVar = c0432a.f9849b;
                p54.N0(c0432a.f9848a, new Runnable() { // from class: k62
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23251a.p(pVar, bVar, n32Var);
                    }
                });
            }
        }

        @CheckResult
        public a F(int i, @Nullable o.b bVar, long j) {
            return new a(this.f9847c, i, bVar, j);
        }

        public void g(Handler handler, p pVar) {
            mf.e(handler);
            mf.e(pVar);
            this.f9847c.add(new C0432a(handler, pVar));
        }

        public void i(int i, @Nullable v0 v0Var, int i2, @Nullable Object obj, long j) {
            j(new n32(1, i, v0Var, i2, obj, h(j), -9223372036854775807L));
        }

        public void j(final n32 n32Var) {
            for (C0432a c0432a : this.f9847c) {
                final p pVar = c0432a.f9849b;
                p54.N0(c0432a.f9848a, new Runnable() { // from class: g62
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21456a.k(pVar, n32Var);
                    }
                });
            }
        }

        public void q(sv1 sv1Var, int i) {
            r(sv1Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void r(sv1 sv1Var, int i, int i2, @Nullable v0 v0Var, int i3, @Nullable Object obj, long j, long j2) {
            s(sv1Var, new n32(i, i2, v0Var, i3, obj, h(j), h(j2)));
        }

        public void s(final sv1 sv1Var, final n32 n32Var) {
            for (C0432a c0432a : this.f9847c) {
                final p pVar = c0432a.f9849b;
                p54.N0(c0432a.f9848a, new Runnable() { // from class: j62
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f22961a.l(pVar, sv1Var, n32Var);
                    }
                });
            }
        }

        public void t(sv1 sv1Var, int i) {
            u(sv1Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void u(sv1 sv1Var, int i, int i2, @Nullable v0 v0Var, int i3, @Nullable Object obj, long j, long j2) {
            v(sv1Var, new n32(i, i2, v0Var, i3, obj, h(j), h(j2)));
        }

        public void v(final sv1 sv1Var, final n32 n32Var) {
            for (C0432a c0432a : this.f9847c) {
                final p pVar = c0432a.f9849b;
                p54.N0(c0432a.f9848a, new Runnable() { // from class: i62
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f22107a.m(pVar, sv1Var, n32Var);
                    }
                });
            }
        }

        public void w(sv1 sv1Var, int i, int i2, @Nullable v0 v0Var, int i3, @Nullable Object obj, long j, long j2, IOException iOException, boolean z) {
            y(sv1Var, new n32(i, i2, v0Var, i3, obj, h(j), h(j2)), iOException, z);
        }

        public void x(sv1 sv1Var, int i, IOException iOException, boolean z) {
            w(sv1Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
        }

        public void y(final sv1 sv1Var, final n32 n32Var, final IOException iOException, final boolean z) {
            for (C0432a c0432a : this.f9847c) {
                final p pVar = c0432a.f9849b;
                p54.N0(c0432a.f9848a, new Runnable() { // from class: h62
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21757a.n(pVar, sv1Var, n32Var, iOException, z);
                    }
                });
            }
        }

        public void z(sv1 sv1Var, int i) {
            A(sv1Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        private a(CopyOnWriteArrayList<C0432a> copyOnWriteArrayList, int i, @Nullable o.b bVar, long j) {
            this.f9847c = copyOnWriteArrayList;
            this.f9845a = i;
            this.f9846b = bVar;
            this.d = j;
        }
    }

    void B(int i, @Nullable o.b bVar, sv1 sv1Var, n32 n32Var);

    void E(int i, @Nullable o.b bVar, sv1 sv1Var, n32 n32Var);

    void F(int i, @Nullable o.b bVar, sv1 sv1Var, n32 n32Var, IOException iOException, boolean z);

    void s(int i, @Nullable o.b bVar, n32 n32Var);

    void y(int i, @Nullable o.b bVar, sv1 sv1Var, n32 n32Var);

    void z(int i, o.b bVar, n32 n32Var);
}
