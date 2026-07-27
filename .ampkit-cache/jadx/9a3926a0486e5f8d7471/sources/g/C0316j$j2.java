package g;

import f.InterfaceC0274j$v;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: g.j$j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0316j$j2 extends AbstractC0373j$y {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f10390v = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final /* synthetic */ long f10391t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ long f10392u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0316j$j2(j$A j_a, int i6, long j6, long j7) {
        super(j_a, i6);
        this.f10391t = j6;
        this.f10392u = j7;
    }

    static e.j$B T0(e.j$B j_b, long j6, long j7, long j8) {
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
        return new j$o3(j_b, j9, jMin);
    }

    @Override // g.AbstractC0285j$c
    final j$B0 E0(e.j$J j_j, InterfaceC0274j$v interfaceC0274j$v, AbstractC0285j$c abstractC0285j$c) {
        long jW = abstractC0285j$c.W(j_j);
        return (jW <= 0 || !j_j.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) ? !j$P2.f10254h.d(abstractC0285j$c.c0()) ? AbstractC0350j$s0.N(this, T0((e.j$B) abstractC0285j$c.N0(j_j), this.f10391t, this.f10392u, jW), true) : (j$B0) new C0320j$k2(this, abstractC0285j$c, j_j, interfaceC0274j$v, this.f10391t, this.f10392u).invoke() : AbstractC0350j$s0.N(abstractC0285j$c, AbstractC0350j$s0.G(abstractC0285j$c.A0(), j_j, this.f10391t, this.f10392u), true);
    }

    @Override // g.AbstractC0285j$c
    final e.j$J F0(AbstractC0285j$c abstractC0285j$c, e.j$J j_j) {
        long jW = abstractC0285j$c.W(j_j);
        if (jW <= 0 || !j_j.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) {
            return !j$P2.f10254h.d(abstractC0285j$c.c0()) ? T0((e.j$B) abstractC0285j$c.N0(j_j), this.f10391t, this.f10392u, jW) : ((j$B0) new C0320j$k2(this, abstractC0285j$c, j_j, new j$F0(11), this.f10391t, this.f10392u).invoke()).spliterator();
        }
        e.j$B j_b = (e.j$B) abstractC0285j$c.N0(j_j);
        long j6 = this.f10391t;
        return new j$g3(j_b, j6, AbstractC0350j$s0.F(j6, this.f10392u));
    }

    @Override // g.AbstractC0285j$c
    final InterfaceC0284j$b2 H0(int i6, final InterfaceC0284j$b2 interfaceC0284j$b2) {
        return new j$U1(interfaceC0284j$b2) { // from class: g.j$i2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            long f10385b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f10386c;

            {
                this.f10385b = this.f10387d.f10391t;
                long j6 = this.f10387d.f10392u;
                this.f10386c = j6 < 0 ? Long.MAX_VALUE : j6;
            }

            @Override // g.InterfaceC0284j$b2
            public final void d(double d6) {
                long j6 = this.f10385b;
                if (j6 != 0) {
                    this.f10385b = j6 - 1;
                    return;
                }
                long j7 = this.f10386c;
                if (j7 > 0) {
                    this.f10386c = j7 - 1;
                    this.f10300a.d(d6);
                }
            }

            @Override // g.InterfaceC0284j$b2
            public final void i(long j6) {
                this.f10300a.i(AbstractC0350j$s0.H(j6, this.f10387d.f10391t, this.f10386c));
            }

            @Override // g.j$U1, g.InterfaceC0284j$b2
            public final boolean o() {
                return this.f10386c == 0 || this.f10300a.o();
            }
        };
    }
}
