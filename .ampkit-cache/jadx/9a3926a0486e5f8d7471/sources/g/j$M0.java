package g;

import f.InterfaceC0257j$e;
import f.InterfaceC0274j$v;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
final class j$M0 extends j$C0 {
    j$M0(j$B0 j_b0, j$B0 j_b02) {
        super(j_b0, j_b02);
    }

    @Override // g.j$B0
    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        this.f10170a.b(interfaceC0257j$e);
        this.f10171b.b(interfaceC0257j$e);
    }

    @Override // g.j$B0
    public final Object[] n(InterfaceC0274j$v interfaceC0274j$v) {
        long jCount = count();
        if (jCount >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) interfaceC0274j$v.r((int) jCount);
        p(objArr, 0);
        return objArr;
    }

    @Override // g.j$B0
    public final void p(Object[] objArr, int i6) {
        objArr.getClass();
        j$B0 j_b0 = this.f10170a;
        j_b0.p(objArr, i6);
        this.f10171b.p(objArr, i6 + ((int) j_b0.count()));
    }

    @Override // g.j$B0
    public final j$B0 r(long j6, long j7, InterfaceC0274j$v interfaceC0274j$v) {
        if (j6 == 0 && j7 == count()) {
            return this;
        }
        long jCount = this.f10170a.count();
        if (j6 >= jCount) {
            return this.f10171b.r(j6 - jCount, j7 - jCount, interfaceC0274j$v);
        }
        j$B0 j_b0 = this.f10170a;
        return j7 <= jCount ? j_b0.r(j6, j7, interfaceC0274j$v) : AbstractC0350j$s0.Q(1, j_b0.r(j6, jCount, interfaceC0274j$v), this.f10171b.r(0L, j7 - jCount, interfaceC0274j$v));
    }

    @Override // g.j$B0
    public final e.j$J spliterator() {
        return new AbstractC0295j$e1(this) { // from class: g.j$d1
            @Override // e.j$J
            public final void b(InterfaceC0257j$e interfaceC0257j$e) {
                if (this.f10351a == null) {
                    return;
                }
                if (this.f10354d != null) {
                    while (r(interfaceC0257j$e)) {
                    }
                    return;
                }
                e.j$J j_j = this.f10353c;
                if (j_j != null) {
                    j_j.b(interfaceC0257j$e);
                    return;
                }
                Deque dequeD = d();
                while (true) {
                    j$B0 j_b0A = AbstractC0295j$e1.a(dequeD);
                    if (j_b0A == null) {
                        this.f10351a = null;
                        return;
                    }
                    j_b0A.b(interfaceC0257j$e);
                }
            }

            @Override // e.j$J
            public final boolean r(InterfaceC0257j$e interfaceC0257j$e) {
                j$B0 j_b0A;
                if (!e()) {
                    return false;
                }
                boolean zR = this.f10354d.r(interfaceC0257j$e);
                if (!zR) {
                    if (this.f10353c == null && (j_b0A = AbstractC0295j$e1.a(this.f10355e)) != null) {
                        e.j$J j_jSpliterator = j_b0A.spliterator();
                        this.f10354d = j_jSpliterator;
                        return j_jSpliterator.r(interfaceC0257j$e);
                    }
                    this.f10351a = null;
                }
                return zR;
            }
        };
    }

    public final String toString() {
        return count() < 32 ? String.format("ConcNode[%s.%s]", this.f10170a, this.f10171b) : String.format("ConcNode[size=%d]", Long.valueOf(count()));
    }
}
