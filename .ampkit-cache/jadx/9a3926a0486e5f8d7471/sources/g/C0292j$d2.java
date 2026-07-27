package g;

import f.InterfaceC0274j$v;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: g.j$d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0292j$d2 extends j$R1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final /* synthetic */ long f10343t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ long f10344u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0292j$d2(j$T1 j_t1, int i6, long j6, long j7) {
        super(j_t1, i6);
        this.f10343t = j6;
        this.f10344u = j7;
    }

    static e.j$J R0(e.j$J j_j, long j6, long j7, long j8) {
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
        return new j$s3(j_j, j9, jMin);
    }

    @Override // g.AbstractC0285j$c
    final j$B0 E0(e.j$J j_j, InterfaceC0274j$v interfaceC0274j$v, AbstractC0285j$c abstractC0285j$c) {
        long jW = abstractC0285j$c.W(j_j);
        return (jW <= 0 || !j_j.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) ? !j$P2.f10254h.d(abstractC0285j$c.c0()) ? AbstractC0350j$s0.M(this, R0(abstractC0285j$c.N0(j_j), this.f10343t, this.f10344u, jW), true, interfaceC0274j$v) : (j$B0) new C0320j$k2(this, abstractC0285j$c, j_j, interfaceC0274j$v, this.f10343t, this.f10344u).invoke() : AbstractC0350j$s0.M(abstractC0285j$c, AbstractC0350j$s0.G(abstractC0285j$c.A0(), j_j, this.f10343t, this.f10344u), true, interfaceC0274j$v);
    }

    @Override // g.AbstractC0285j$c
    final e.j$J F0(AbstractC0285j$c abstractC0285j$c, e.j$J j_j) {
        long jW = abstractC0285j$c.W(j_j);
        if (jW <= 0 || !j_j.hasCharacteristics(Http2.INITIAL_MAX_FRAME_SIZE)) {
            return !j$P2.f10254h.d(abstractC0285j$c.c0()) ? R0(abstractC0285j$c.N0(j_j), this.f10343t, this.f10344u, jW) : ((j$B0) new C0320j$k2(this, abstractC0285j$c, j_j, new j$F0(8), this.f10343t, this.f10344u).invoke()).spliterator();
        }
        e.j$J j_jN0 = abstractC0285j$c.N0(j_j);
        long j6 = this.f10343t;
        return new j$m3(j_jN0, j6, AbstractC0350j$s0.F(j6, this.f10344u));
    }

    @Override // g.AbstractC0285j$c
    final InterfaceC0284j$b2 H0(int i6, final InterfaceC0284j$b2 interfaceC0284j$b2) {
        return new j$X1(interfaceC0284j$b2) { // from class: g.j$c2

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            long f10336b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f10337c;

            {
                this.f10336b = this.f10338d.f10343t;
                long j6 = this.f10338d.f10344u;
                this.f10337c = j6 < 0 ? Long.MAX_VALUE : j6;
            }

            @Override // g.InterfaceC0284j$b2
            public final void i(long j6) {
                this.f10308a.i(AbstractC0350j$s0.H(j6, this.f10338d.f10343t, this.f10337c));
            }

            @Override // f.InterfaceC0257j$e
            /* JADX INFO: renamed from: j */
            public final void s(Object obj) {
                long j6 = this.f10336b;
                if (j6 != 0) {
                    this.f10336b = j6 - 1;
                    return;
                }
                long j7 = this.f10337c;
                if (j7 > 0) {
                    this.f10337c = j7 - 1;
                    this.f10308a.s(obj);
                }
            }

            @Override // g.j$X1, g.InterfaceC0284j$b2
            public final boolean o() {
                return this.f10337c == 0 || this.f10308a.o();
            }
        };
    }
}
