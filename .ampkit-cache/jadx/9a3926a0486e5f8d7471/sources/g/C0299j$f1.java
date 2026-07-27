package g;

import f.InterfaceC0257j$e;
import f.InterfaceC0274j$v;
import java.util.Arrays;

/* JADX INFO: renamed from: g.j$f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0299j$f1 implements InterfaceC0378j$z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long[] f10366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10367b;

    C0299j$f1(long j6) {
        if (j6 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f10366a = new long[(int) j6];
        this.f10367b = 0;
    }

    C0299j$f1(long[] jArr) {
        this.f10366a = jArr;
        this.f10367b = jArr.length;
    }

    @Override // g.j$B0
    public final /* synthetic */ void b(InterfaceC0257j$e interfaceC0257j$e) {
        AbstractC0350j$s0.A(this, interfaceC0257j$e);
    }

    @Override // g.j$A0, g.j$B0
    public final j$A0 c(int i6) {
        throw new IndexOutOfBoundsException();
    }

    @Override // g.j$B0
    public final /* bridge */ /* synthetic */ j$B0 c(int i6) {
        c(i6);
        throw null;
    }

    @Override // g.j$B0
    public final long count() {
        return this.f10367b;
    }

    @Override // g.j$A0
    public final Object k() {
        long[] jArr = this.f10366a;
        int length = jArr.length;
        int i6 = this.f10367b;
        return length == i6 ? jArr : Arrays.copyOf(jArr, i6);
    }

    @Override // g.j$A0
    public final void l(Object obj) {
        f.j$E j_e = (f.j$E) obj;
        for (int i6 = 0; i6 < this.f10367b; i6++) {
            j_e.f(this.f10366a[i6]);
        }
    }

    @Override // g.j$B0
    public final /* synthetic */ Object[] n(InterfaceC0274j$v interfaceC0274j$v) {
        return AbstractC0350j$s0.u(this, interfaceC0274j$v);
    }

    @Override // g.j$B0
    public final /* synthetic */ j$B0 r(long j6, long j7, InterfaceC0274j$v interfaceC0274j$v) {
        return AbstractC0350j$s0.D(this, j6, j7);
    }

    @Override // g.j$A0, g.j$B0
    public final e.j$H spliterator() {
        return e.j$X.l(this.f10366a, 0, this.f10367b);
    }

    @Override // g.j$B0
    public final e.j$J spliterator() {
        return e.j$X.l(this.f10366a, 0, this.f10367b);
    }

    @Override // g.j$B0
    public final /* synthetic */ int t() {
        return 0;
    }

    public String toString() {
        long[] jArr = this.f10366a;
        return String.format("LongArrayNode[%d][%s]", Integer.valueOf(jArr.length - this.f10367b), Arrays.toString(jArr));
    }

    @Override // g.j$A0
    public final void u(int i6, Object obj) {
        int i7 = this.f10367b;
        System.arraycopy(this.f10366a, 0, (long[]) obj, i6, i7);
    }

    @Override // g.j$B0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void p(Long[] lArr, int i6) {
        AbstractC0350j$s0.x(this, lArr, i6);
    }
}
