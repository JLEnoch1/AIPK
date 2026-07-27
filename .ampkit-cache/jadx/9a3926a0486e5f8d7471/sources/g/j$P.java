package g;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountedCompleter;

/* JADX INFO: loaded from: classes2.dex */
final class j$P extends CountedCompleter {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f10242h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0350j$s0 f10243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e.j$J f10244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConcurrentHashMap f10246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0284j$b2 f10247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j$P f10248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private j$B0 f10249g;

    j$P(j$P j_p, e.j$J j_j, j$P j_p2) {
        super(j_p);
        this.f10243a = j_p.f10243a;
        this.f10244b = j_j;
        this.f10245c = j_p.f10245c;
        this.f10246d = j_p.f10246d;
        this.f10247e = j_p.f10247e;
        this.f10248f = j_p2;
    }

    protected j$P(AbstractC0350j$s0 abstractC0350j$s0, e.j$J j_j, InterfaceC0284j$b2 interfaceC0284j$b2) {
        super(null);
        this.f10243a = abstractC0350j$s0;
        this.f10244b = j_j;
        this.f10245c = AbstractC0297j$f.f(j_j.estimateSize());
        this.f10246d = new ConcurrentHashMap(Math.max(16, AbstractC0297j$f.f10359g << 1));
        this.f10247e = interfaceC0284j$b2;
        this.f10248f = null;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        e.j$J j_jTrySplit;
        e.j$J j_j = this.f10244b;
        long j6 = this.f10245c;
        boolean z5 = false;
        j$P j_p = this;
        while (j_j.estimateSize() > j6 && (j_jTrySplit = j_j.trySplit()) != null) {
            j$P j_p2 = new j$P(j_p, j_jTrySplit, j_p.f10248f);
            j$P j_p3 = new j$P(j_p, j_j, j_p2);
            j_p.addToPendingCount(1);
            j_p3.addToPendingCount(1);
            j_p.f10246d.put(j_p2, j_p3);
            if (j_p.f10248f != null) {
                j_p2.addToPendingCount(1);
                if (j_p.f10246d.replace(j_p.f10248f, j_p, j_p2)) {
                    j_p.addToPendingCount(-1);
                } else {
                    j_p2.addToPendingCount(-1);
                }
            }
            if (z5) {
                j_j = j_jTrySplit;
                j_p = j_p2;
                j_p2 = j_p3;
            } else {
                j_p = j_p3;
            }
            z5 = !z5;
            j_p2.fork();
        }
        if (j_p.getPendingCount() > 0) {
            C0281j$b c0281j$b = new C0281j$b(14);
            AbstractC0350j$s0 abstractC0350j$s0 = j_p.f10243a;
            InterfaceC0366j$w0 interfaceC0366j$w0N0 = abstractC0350j$s0.n0(abstractC0350j$s0.W(j_j), c0281j$b);
            j_p.f10243a.s0(j_j, interfaceC0366j$w0N0);
            j_p.f10249g = interfaceC0366j$w0N0.a();
            j_p.f10244b = null;
        }
        j_p.tryComplete();
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        j$B0 j_b0 = this.f10249g;
        if (j_b0 != null) {
            j_b0.b(this.f10247e);
            this.f10249g = null;
        } else {
            e.j$J j_j = this.f10244b;
            if (j_j != null) {
                this.f10243a.s0(j_j, this.f10247e);
                this.f10244b = null;
            }
        }
        j$P j_p = (j$P) this.f10246d.remove(this);
        if (j_p != null) {
            j_p.tryComplete();
        }
    }
}
