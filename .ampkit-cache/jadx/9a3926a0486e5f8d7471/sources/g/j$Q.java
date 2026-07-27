package g;

import java.util.concurrent.CountedCompleter;

/* JADX INFO: loaded from: classes2.dex */
final class j$Q extends CountedCompleter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e.j$J f10278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0284j$b2 f10279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC0350j$s0 f10280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10281d;

    j$Q(j$Q j_q, e.j$J j_j) {
        super(j_q);
        this.f10278a = j_j;
        this.f10279b = j_q.f10279b;
        this.f10281d = j_q.f10281d;
        this.f10280c = j_q.f10280c;
    }

    j$Q(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j, InterfaceC0284j$b2 interfaceC0284j$b2) {
        super(null);
        this.f10279b = interfaceC0284j$b2;
        this.f10280c = abstractC0350j$s0;
        this.f10278a = j_j;
        this.f10281d = 0L;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        e.j$J j_jTrySplit;
        e.j$J j_j = this.f10278a;
        long jEstimateSize = j_j.estimateSize();
        long jF = this.f10281d;
        if (jF == 0) {
            jF = AbstractC0297j$f.f(jEstimateSize);
            this.f10281d = jF;
        }
        boolean zD = j$P2.f10256j.d(this.f10280c.c0());
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10279b;
        boolean z5 = false;
        j$Q j_q = this;
        while (true) {
            if (zD && interfaceC0284j$b2.o()) {
                break;
            }
            if (jEstimateSize <= jF || (j_jTrySplit = j_j.trySplit()) == null) {
                break;
            }
            j$Q j_q2 = new j$Q(j_q, j_jTrySplit);
            j_q.addToPendingCount(1);
            if (z5) {
                j_j = j_jTrySplit;
            } else {
                j$Q j_q3 = j_q;
                j_q = j_q2;
                j_q2 = j_q3;
            }
            z5 = !z5;
            j_q.fork();
            j_q = j_q2;
            jEstimateSize = j_j.estimateSize();
        }
        j_q.f10280c.R(j_j, interfaceC0284j$b2);
        j_q.f10278a = null;
        j_q.propagateCompletion();
    }
}
