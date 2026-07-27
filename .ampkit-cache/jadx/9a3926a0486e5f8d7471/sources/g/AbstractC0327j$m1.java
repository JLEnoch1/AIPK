package g;

import java.util.concurrent.CountedCompleter;

/* JADX INFO: renamed from: g.j$m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0327j$m1 extends CountedCompleter implements InterfaceC0284j$b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final e.j$J f10414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final AbstractC0350j$s0 f10415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final long f10416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected long f10417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected long f10418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f10419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f10420g;

    AbstractC0327j$m1(int i6, e.j$J j_j, AbstractC0350j$s0 abstractC0350j$s0) {
        this.f10414a = j_j;
        this.f10415b = abstractC0350j$s0;
        this.f10416c = AbstractC0297j$f.f(j_j.estimateSize());
        this.f10417d = 0L;
        this.f10418e = i6;
    }

    AbstractC0327j$m1(AbstractC0327j$m1 abstractC0327j$m1, e.j$J j_j, long j6, long j7, int i6) {
        super(abstractC0327j$m1);
        this.f10414a = j_j;
        this.f10415b = abstractC0327j$m1.f10415b;
        this.f10416c = abstractC0327j$m1.f10416c;
        this.f10417d = j6;
        this.f10418e = j7;
        if (j6 < 0 || j7 < 0 || (j6 + j7) - 1 >= i6) {
            throw new IllegalArgumentException(String.format("offset and length interval [%d, %d + %d) is not within array size interval [0, %d)", Long.valueOf(j6), Long.valueOf(j6), Long.valueOf(j7), Integer.valueOf(i6)));
        }
    }

    abstract AbstractC0327j$m1 b(e.j$J j_j, long j6, long j7);

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        e.j$J j_jTrySplit;
        e.j$J j_j = this.f10414a;
        AbstractC0327j$m1 abstractC0327j$m1B = this;
        while (j_j.estimateSize() > abstractC0327j$m1B.f10416c && (j_jTrySplit = j_j.trySplit()) != null) {
            abstractC0327j$m1B.setPendingCount(1);
            long jEstimateSize = j_jTrySplit.estimateSize();
            abstractC0327j$m1B.b(j_jTrySplit, abstractC0327j$m1B.f10417d, jEstimateSize).fork();
            abstractC0327j$m1B = abstractC0327j$m1B.b(j_j, abstractC0327j$m1B.f10417d + jEstimateSize, abstractC0327j$m1B.f10418e - jEstimateSize);
        }
        abstractC0327j$m1B.f10415b.s0(j_j, abstractC0327j$m1B);
        abstractC0327j$m1B.propagateCompletion();
    }

    public /* synthetic */ void d(double d6) {
        AbstractC0350j$s0.j();
        throw null;
    }

    public /* synthetic */ void e(int i6) {
        AbstractC0350j$s0.s();
        throw null;
    }

    public /* synthetic */ void f(long j6) {
        AbstractC0350j$s0.t();
        throw null;
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ void h() {
    }

    @Override // g.InterfaceC0284j$b2
    public final void i(long j6) {
        long j7 = this.f10418e;
        if (j6 > j7) {
            throw new IllegalStateException("size passed to Sink.begin exceeds array length");
        }
        int i6 = (int) this.f10417d;
        this.f10419f = i6;
        this.f10420g = i6 + ((int) j7);
    }

    @Override // g.InterfaceC0284j$b2
    public final /* synthetic */ boolean o() {
        return false;
    }
}
