package g;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.ForkJoinPool;

/* JADX INFO: renamed from: g.j$f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0297j$f extends CountedCompleter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f10359g = ForkJoinPool.getCommonPoolParallelism() << 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AbstractC0350j$s0 f10360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e.j$J f10361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f10362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected AbstractC0297j$f f10363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected AbstractC0297j$f f10364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f10365f;

    protected AbstractC0297j$f(AbstractC0297j$f abstractC0297j$f, e.j$J j_j) {
        super(abstractC0297j$f);
        this.f10361b = j_j;
        this.f10360a = abstractC0297j$f.f10360a;
        this.f10362c = abstractC0297j$f.f10362c;
    }

    protected AbstractC0297j$f(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j) {
        super(null);
        this.f10360a = abstractC0350j$s0;
        this.f10361b = j_j;
        this.f10362c = 0L;
    }

    public static long f(long j6) {
        long j7 = j6 / ((long) f10359g);
        if (j7 > 0) {
            return j7;
        }
        return 1L;
    }

    protected abstract Object a();

    protected Object b() {
        return this.f10365f;
    }

    protected final AbstractC0297j$f c() {
        return (AbstractC0297j$f) getCompleter();
    }

    @Override // java.util.concurrent.CountedCompleter
    public void compute() {
        e.j$J j_jTrySplit;
        e.j$J j_j = this.f10361b;
        long jEstimateSize = j_j.estimateSize();
        long jF = this.f10362c;
        if (jF == 0) {
            jF = f(jEstimateSize);
            this.f10362c = jF;
        }
        boolean z5 = false;
        AbstractC0297j$f abstractC0297j$f = this;
        while (jEstimateSize > jF && (j_jTrySplit = j_j.trySplit()) != null) {
            AbstractC0297j$f abstractC0297j$fD = abstractC0297j$f.d(j_jTrySplit);
            abstractC0297j$f.f10363d = abstractC0297j$fD;
            AbstractC0297j$f abstractC0297j$fD2 = abstractC0297j$f.d(j_j);
            abstractC0297j$f.f10364e = abstractC0297j$fD2;
            abstractC0297j$f.setPendingCount(1);
            if (z5) {
                j_j = j_jTrySplit;
                abstractC0297j$f = abstractC0297j$fD;
                abstractC0297j$fD = abstractC0297j$fD2;
            } else {
                abstractC0297j$f = abstractC0297j$fD2;
            }
            z5 = !z5;
            abstractC0297j$fD.fork();
            jEstimateSize = j_j.estimateSize();
        }
        abstractC0297j$f.e(abstractC0297j$f.a());
        abstractC0297j$f.tryComplete();
    }

    protected abstract AbstractC0297j$f d(e.j$J j_j);

    protected void e(Object obj) {
        this.f10365f = obj;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public Object getRawResult() {
        return this.f10365f;
    }

    @Override // java.util.concurrent.CountedCompleter
    public void onCompletion(CountedCompleter countedCompleter) {
        this.f10361b = null;
        this.f10364e = null;
        this.f10363d = null;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    protected final void setRawResult(Object obj) {
        if (obj != null) {
            throw new IllegalStateException();
        }
    }
}
