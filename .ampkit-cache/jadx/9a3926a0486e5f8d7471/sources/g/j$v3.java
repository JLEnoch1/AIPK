package g;

import f.InterfaceC0257j$e;

/* JADX INFO: loaded from: classes2.dex */
final class j$v3 extends j$R2 {
    j$v3(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j, boolean z5) {
        super(abstractC0350j$s0, j_j, z5);
    }

    j$v3(AbstractC0350j$s0 abstractC0350j$s0, C0276j$a c0276j$a, boolean z5) {
        super(abstractC0350j$s0, c0276j$a, z5);
    }

    @Override // e.j$J
    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        if (this.f10291h != null || this.f10292i) {
            while (r(interfaceC0257j$e)) {
            }
            return;
        }
        interfaceC0257j$e.getClass();
        e();
        j$u3 j_u3 = new j$u3(interfaceC0257j$e, 1);
        this.f10285b.s0(this.f10287d, j_u3);
        this.f10292i = true;
    }

    @Override // g.j$R2
    final void f() {
        j$K2 j_k2 = new j$K2();
        this.f10291h = j_k2;
        this.f10288e = this.f10285b.t0(new j$u3(j_k2, 0));
        this.f10289f = new C0276j$a(7, this);
    }

    @Override // g.j$R2
    final j$R2 h(e.j$J j_j) {
        return new j$v3(this.f10285b, j_j, this.f10284a);
    }

    @Override // e.j$J
    public final boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        Object obj;
        interfaceC0257j$e.getClass();
        boolean zA = a();
        if (zA) {
            j$K2 j_k2 = (j$K2) this.f10291h;
            long j6 = this.f10290g;
            if (j_k2.f10349c != 0) {
                if (j6 >= j_k2.count()) {
                    throw new IndexOutOfBoundsException(Long.toString(j6));
                }
                for (int i6 = 0; i6 <= j_k2.f10349c; i6++) {
                    long j7 = j_k2.f10350d[i6];
                    Object[] objArr = j_k2.f10223f[i6];
                    if (j6 < ((long) objArr.length) + j7) {
                        obj = objArr[(int) (j6 - j7)];
                    }
                }
                throw new IndexOutOfBoundsException(Long.toString(j6));
            }
            if (j6 >= j_k2.f10348b) {
                throw new IndexOutOfBoundsException(Long.toString(j6));
            }
            obj = j_k2.f10222e[(int) j6];
            interfaceC0257j$e.s(obj);
        }
        return zA;
    }
}
