package q;

import java.util.ArrayList;
import p.d;
import p.e;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f12864a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f12865b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p.f f12866c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e.b f12867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e.b f12868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12871e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12872f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12873g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f12874h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f12875i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f12876j;
    }

    /* JADX INFO: renamed from: q.b$b, reason: collision with other inner class name */
    public interface InterfaceC0205b {
        void a();

        void b(p.e eVar, a aVar);
    }

    public b(p.f fVar) {
        this.f12866c = fVar;
    }

    private boolean a(InterfaceC0205b interfaceC0205b, p.e eVar, boolean z5) {
        this.f12865b.f12867a = eVar.w();
        this.f12865b.f12868b = eVar.K();
        this.f12865b.f12869c = eVar.N();
        this.f12865b.f12870d = eVar.t();
        a aVar = this.f12865b;
        aVar.f12875i = false;
        aVar.f12876j = z5;
        e.b bVar = aVar.f12867a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z6 = bVar == bVar2;
        boolean z7 = aVar.f12868b == bVar2;
        boolean z8 = z6 && eVar.Q > 0.0f;
        boolean z9 = z7 && eVar.Q > 0.0f;
        if (z8 && eVar.f12780n[0] == 4) {
            aVar.f12867a = e.b.FIXED;
        }
        if (z9 && eVar.f12780n[1] == 4) {
            aVar.f12868b = e.b.FIXED;
        }
        interfaceC0205b.b(eVar, aVar);
        eVar.A0(this.f12865b.f12871e);
        eVar.e0(this.f12865b.f12872f);
        eVar.d0(this.f12865b.f12874h);
        eVar.Y(this.f12865b.f12873g);
        a aVar2 = this.f12865b;
        aVar2.f12876j = false;
        return aVar2.f12875i;
    }

    private void b(p.f fVar) {
        int size = fVar.f12814w0.size();
        InterfaceC0205b interfaceC0205bQ0 = fVar.Q0();
        for (int i6 = 0; i6 < size; i6++) {
            p.e eVar = (p.e) fVar.f12814w0.get(i6);
            if (!(eVar instanceof p.g) && (!eVar.f12762e.f12918e.f12897j || !eVar.f12764f.f12918e.f12897j)) {
                e.b bVarQ = eVar.q(0);
                e.b bVarQ2 = eVar.q(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (!(bVarQ == bVar && eVar.f12776l != 1 && bVarQ2 == bVar && eVar.f12778m != 1)) {
                    a(interfaceC0205bQ0, eVar, false);
                }
            }
        }
        interfaceC0205bQ0.a();
    }

    private void c(p.f fVar, String str, int i6, int i7) {
        int iC = fVar.C();
        int iB = fVar.B();
        fVar.q0(0);
        fVar.p0(0);
        fVar.A0(i6);
        fVar.e0(i7);
        fVar.q0(iC);
        fVar.p0(iB);
        this.f12866c.G0();
    }

    public long d(p.f fVar, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        boolean zO0;
        int i15;
        boolean z5;
        boolean z6;
        int i16;
        int i17;
        int i18;
        InterfaceC0205b interfaceC0205b;
        InterfaceC0205b interfaceC0205bQ0 = fVar.Q0();
        int size = fVar.f12814w0.size();
        int iN = fVar.N();
        int iT = fVar.t();
        boolean zB = p.j.b(i6, 128);
        boolean z7 = zB || p.j.b(i6, 64);
        if (z7) {
            for (int i19 = 0; i19 < size; i19++) {
                p.e eVar = (p.e) fVar.f12814w0.get(i19);
                e.b bVarW = eVar.w();
                e.b bVar = e.b.MATCH_CONSTRAINT;
                boolean z8 = (bVarW == bVar) && (eVar.K() == bVar) && eVar.r() > 0.0f;
                if ((eVar.T() && z8) || ((eVar.V() && z8) || eVar.T() || eVar.V())) {
                    z7 = false;
                    break;
                }
            }
        }
        if (z7) {
            boolean z9 = o.d.f12491r;
        }
        if (z7 && ((i9 == 1073741824 && i11 == 1073741824) || zB)) {
            int iMin = Math.min(fVar.A(), i10);
            int iMin2 = Math.min(fVar.z(), i12);
            if (i9 == 1073741824 && fVar.N() != iMin) {
                fVar.A0(iMin);
                fVar.S0();
            }
            if (i11 == 1073741824 && fVar.t() != iMin2) {
                fVar.e0(iMin2);
                fVar.S0();
            }
            if (i9 == 1073741824 && i11 == 1073741824) {
                zO0 = fVar.N0(zB);
                i15 = 2;
            } else {
                zO0 = fVar.O0(zB);
                if (i9 == 1073741824) {
                    zO0 &= fVar.P0(zB, 0);
                    i15 = 1;
                } else {
                    i15 = 0;
                }
                if (i11 == 1073741824) {
                    zO0 &= fVar.P0(zB, 1);
                    i15++;
                }
            }
            if (zO0) {
                fVar.E0(i9 == 1073741824, i11 == 1073741824);
            }
        } else {
            zO0 = false;
            i15 = 0;
        }
        if (zO0 && i15 == 2) {
            return 0L;
        }
        if (size > 0) {
            b(fVar);
        }
        int iR0 = fVar.R0();
        int size2 = this.f12864a.size();
        if (size > 0) {
            c(fVar, "First pass", iN, iT);
        }
        if (size2 > 0) {
            e.b bVarW2 = fVar.w();
            e.b bVar2 = e.b.WRAP_CONTENT;
            boolean z10 = bVarW2 == bVar2;
            boolean z11 = fVar.K() == bVar2;
            int iMax = Math.max(fVar.N(), this.f12866c.C());
            int iMax2 = Math.max(fVar.t(), this.f12866c.B());
            for (int i20 = 0; i20 < size2; i20++) {
            }
            int i21 = 0;
            boolean zA = false;
            for (int i22 = 2; i21 < i22; i22 = 2) {
                int i23 = 0;
                while (i23 < size2) {
                    p.e eVar2 = (p.e) this.f12864a.get(i23);
                    if ((eVar2 instanceof p.h) || (eVar2 instanceof p.g)) {
                        i16 = size2;
                    } else {
                        i16 = size2;
                        if (eVar2.M() != 8 && (!eVar2.f12762e.f12918e.f12897j || !eVar2.f12764f.f12918e.f12897j)) {
                            int iN2 = eVar2.N();
                            int iT2 = eVar2.t();
                            i17 = iR0;
                            int iL = eVar2.l();
                            i18 = i21;
                            zA |= a(interfaceC0205bQ0, eVar2, true);
                            int iN3 = eVar2.N();
                            interfaceC0205b = interfaceC0205bQ0;
                            int iT3 = eVar2.t();
                            if (iN3 != iN2) {
                                eVar2.A0(iN3);
                                if (z10 && eVar2.G() > iMax) {
                                    iMax = Math.max(iMax, eVar2.G() + eVar2.k(d.b.RIGHT).b());
                                }
                                zA = true;
                            }
                            if (iT3 != iT2) {
                                eVar2.e0(iT3);
                                if (z11 && eVar2.n() > iMax2) {
                                    iMax2 = Math.max(iMax2, eVar2.n() + eVar2.k(d.b.BOTTOM).b());
                                }
                                zA = true;
                            }
                            if (eVar2.Q() && iL != eVar2.l()) {
                                zA = true;
                            }
                        }
                        i23++;
                        size2 = i16;
                        iR0 = i17;
                        i21 = i18;
                        interfaceC0205bQ0 = interfaceC0205b;
                    }
                    i17 = iR0;
                    interfaceC0205b = interfaceC0205bQ0;
                    i18 = i21;
                    i23++;
                    size2 = i16;
                    iR0 = i17;
                    i21 = i18;
                    interfaceC0205bQ0 = interfaceC0205b;
                }
                int i24 = iR0;
                int i25 = size2;
                InterfaceC0205b interfaceC0205b2 = interfaceC0205bQ0;
                int i26 = i21;
                if (zA) {
                    c(fVar, "intermediate pass", iN, iT);
                    zA = false;
                }
                i21 = i26 + 1;
                size2 = i25;
                iR0 = i24;
                interfaceC0205bQ0 = interfaceC0205b2;
            }
            int i27 = iR0;
            if (zA) {
                c(fVar, "2nd pass", iN, iT);
                if (fVar.N() < iMax) {
                    fVar.A0(iMax);
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (fVar.t() < iMax2) {
                    fVar.e0(iMax2);
                    z6 = true;
                } else {
                    z6 = z5;
                }
                if (z6) {
                    c(fVar, "3rd pass", iN, iT);
                }
            }
            iR0 = i27;
        }
        fVar.b1(iR0);
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(p.f fVar) {
        this.f12864a.clear();
        int size = fVar.f12814w0.size();
        for (int i6 = 0; i6 < size; i6++) {
            p.e eVar = (p.e) fVar.f12814w0.get(i6);
            e.b bVarW = eVar.w();
            e.b bVar = e.b.MATCH_CONSTRAINT;
            if (bVarW != bVar) {
                e.b bVarW2 = eVar.w();
                e.b bVar2 = e.b.MATCH_PARENT;
                if (bVarW2 == bVar2 || eVar.K() == bVar || eVar.K() == bVar2) {
                    this.f12864a.add(eVar);
                }
            }
        }
        fVar.S0();
    }
}
