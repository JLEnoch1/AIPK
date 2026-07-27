package g;

import e.AbstractC0227j$a;
import f.InterfaceC0274j$v;
import j$.util.Comparator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: g.j$v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0364j$v2 extends j$R1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f10498t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Comparator f10499u;

    C0364j$v2(j$T1 j_t1) {
        super(j_t1, j$P2.f10268v | j$P2.f10266t);
        this.f10498t = true;
        this.f10499u = Comparator.CC.a();
    }

    C0364j$v2(j$T1 j_t1, java.util.Comparator comparator) {
        super(j_t1, j$P2.f10268v | j$P2.f10267u);
        this.f10498t = false;
        comparator.getClass();
        this.f10499u = comparator;
    }

    @Override // g.AbstractC0285j$c
    public final j$B0 E0(e.j$J j_j, InterfaceC0274j$v interfaceC0274j$v, AbstractC0285j$c abstractC0285j$c) {
        if (j$P2.f10253g.d(abstractC0285j$c.c0()) && this.f10498t) {
            return abstractC0285j$c.u0(j_j, false, interfaceC0274j$v);
        }
        Object[] objArrN = abstractC0285j$c.u0(j_j, true, interfaceC0274j$v).n(interfaceC0274j$v);
        Arrays.sort(objArrN, this.f10499u);
        return new j$D0(objArrN);
    }

    @Override // g.AbstractC0285j$c
    public final InterfaceC0284j$b2 H0(int i6, final InterfaceC0284j$b2 interfaceC0284j$b2) {
        interfaceC0284j$b2.getClass();
        if (j$P2.f10253g.d(i6) && this.f10498t) {
            return interfaceC0284j$b2;
        }
        if (j$P2.f10255i.d(i6)) {
            final java.util.Comparator comparator = this.f10499u;
            return new AbstractC0336j$o2(interfaceC0284j$b2, comparator) { // from class: g.j$A2

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private Object[] f10157d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private int f10158e;

                @Override // g.j$X1, g.InterfaceC0284j$b2
                public final void h() {
                    int i7 = 0;
                    Arrays.sort(this.f10157d, 0, this.f10158e, this.f10435b);
                    long j6 = this.f10158e;
                    InterfaceC0284j$b2 interfaceC0284j$b22 = this.f10308a;
                    interfaceC0284j$b22.i(j6);
                    if (this.f10436c) {
                        while (i7 < this.f10158e && !interfaceC0284j$b22.o()) {
                            interfaceC0284j$b22.s(this.f10157d[i7]);
                            i7++;
                        }
                    } else {
                        while (i7 < this.f10158e) {
                            interfaceC0284j$b22.s(this.f10157d[i7]);
                            i7++;
                        }
                    }
                    interfaceC0284j$b22.h();
                    this.f10157d = null;
                }

                @Override // g.InterfaceC0284j$b2
                public final void i(long j6) {
                    if (j6 >= 2147483639) {
                        throw new IllegalArgumentException("Stream size exceeds max array size");
                    }
                    this.f10157d = new Object[(int) j6];
                }

                @Override // f.InterfaceC0257j$e
                /* JADX INFO: renamed from: j */
                public final void s(Object obj) {
                    Object[] objArr = this.f10157d;
                    int i7 = this.f10158e;
                    this.f10158e = i7 + 1;
                    objArr[i7] = obj;
                }
            };
        }
        final java.util.Comparator comparator2 = this.f10499u;
        return new AbstractC0336j$o2(interfaceC0284j$b2, comparator2) { // from class: g.j$w2

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private ArrayList f10504d;

            @Override // g.j$X1, g.InterfaceC0284j$b2
            public final void h() {
                AbstractC0227j$a.z(this.f10504d, this.f10435b);
                long size = this.f10504d.size();
                InterfaceC0284j$b2 interfaceC0284j$b22 = this.f10308a;
                interfaceC0284j$b22.i(size);
                if (this.f10436c) {
                    for (Object obj : this.f10504d) {
                        if (interfaceC0284j$b22.o()) {
                            break;
                        } else {
                            interfaceC0284j$b22.s(obj);
                        }
                    }
                } else {
                    ArrayList arrayList = this.f10504d;
                    interfaceC0284j$b22.getClass();
                    AbstractC0227j$a.y(arrayList, new C0276j$a(3, interfaceC0284j$b22));
                }
                interfaceC0284j$b22.h();
                this.f10504d = null;
            }

            @Override // g.InterfaceC0284j$b2
            public final void i(long j6) {
                if (j6 >= 2147483639) {
                    throw new IllegalArgumentException("Stream size exceeds max array size");
                }
                this.f10504d = j6 >= 0 ? new ArrayList((int) j6) : new ArrayList();
            }

            @Override // f.InterfaceC0257j$e
            /* JADX INFO: renamed from: j */
            public final void s(Object obj) {
                this.f10504d.add(obj);
            }
        };
    }
}
