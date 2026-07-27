package g;

import f.InterfaceC0274j$v;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: g.j$h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0308j$h2 extends AbstractC0298j$f0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f10376v = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final /* synthetic */ long f10377t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ long f10378u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0308j$h2(AbstractC0306j$h0 abstractC0306j$h0, int i6, long j6, long j7) {
        super(abstractC0306j$h0, i6);
        this.f10377t = j6;
        this.f10378u = j7;
    }

    static e.j$F T0(e.j$F j_f, long j6, long j7, long j8) {
        long j9;
        long jMin;
        if (j6 <= j8) {
            long j10 = j8 - j6;
            jMin = j7 >= 0 ? Math.min(j7, j10) : j10;
            j9 = 0;
        } else {
            j9 = j6;
            jMin = j7;
        }
        return new j$q3(j_f, j9, jMin);
    }

    @Override // g.AbstractC0285j$c
    final j$B0 E0(e.j$J j_j, InterfaceC0274j$v interfaceC0274j$v, AbstractC0285j$c abstractC0285j$c) {
        long jW = abstractC0285j$c.W(j_j);
        return (jW <= 0 || !j_j.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) ? !j$P2.f10254h.d(abstractC0285j$c.c0()) ? AbstractC0350j$s0.P(this, T0((e.j$F) abstractC0285j$c.N0(j_j), this.f10377t, this.f10378u, jW), true) : (j$B0) new C0320j$k2(this, abstractC0285j$c, j_j, interfaceC0274j$v, this.f10377t, this.f10378u).invoke() : AbstractC0350j$s0.P(abstractC0285j$c, AbstractC0350j$s0.G(abstractC0285j$c.A0(), j_j, this.f10377t, this.f10378u), true);
    }

    @Override // g.AbstractC0285j$c
    final e.j$J F0(AbstractC0285j$c abstractC0285j$c, e.j$J j_j) {
        long jW = abstractC0285j$c.W(j_j);
        if (jW <= 0 || !j_j.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) {
            return !j$P2.f10254h.d(abstractC0285j$c.c0()) ? T0((e.j$F) abstractC0285j$c.N0(j_j), this.f10377t, this.f10378u, jW) : ((j$B0) new C0320j$k2(this, abstractC0285j$c, j_j, new j$F0(10), this.f10377t, this.f10378u).invoke()).spliterator();
        }
        e.j$F j_f = (e.j$F) abstractC0285j$c.N0(j_j);
        long j6 = this.f10377t;
        return new j$k3(j_f, j6, AbstractC0350j$s0.F(j6, this.f10378u));
    }

    @Override // g.AbstractC0285j$c
    final InterfaceC0284j$b2 H0(int i6, final InterfaceC0284j$b2 interfaceC0284j$b2) {
        return new j$W1(interfaceC0284j$b2) { // from class: g.j$g2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            long f10372b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f10373c;

            {
                this.f10372b = this.f10374d.f10377t;
                long j6 = this.f10374d.f10378u;
                this.f10373c = j6 < 0 ? Long.MAX_VALUE : j6;
            }

            @Override // g.InterfaceC0284j$b2
            public final void f(long j6) {
                long j7 = this.f10372b;
                if (j7 != 0) {
                    this.f10372b = j7 - 1;
                    return;
                }
                long j8 = this.f10373c;
                if (j8 > 0) {
                    this.f10373c = j8 - 1;
                    this.f10306a.f(j6);
                }
            }

            @Override // g.InterfaceC0284j$b2
            public final void i(long j6) {
                this.f10306a.i(AbstractC0350j$s0.H(j6, this.f10374d.f10377t, this.f10373c));
            }

            @Override // g.j$W1, g.InterfaceC0284j$b2
            public final boolean o() {
                return this.f10373c == 0 || this.f10306a.o();
            }
        };
    }
}
