package g;

import java.util.concurrent.CountedCompleter;

/* JADX INFO: renamed from: g.j$q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0343j$q1 extends CountedCompleter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final j$B0 f10454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f10455b;

    AbstractC0343j$q1(j$B0 j_b0) {
        this.f10454a = j_b0;
        this.f10455b = 0;
    }

    AbstractC0343j$q1(AbstractC0343j$q1 abstractC0343j$q1, j$B0 j_b0, int i6) {
        super(abstractC0343j$q1);
        this.f10454a = j_b0;
        this.f10455b = i6;
    }

    abstract void a();

    abstract C0339j$p1 b(int i6, int i7);

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        AbstractC0343j$q1 abstractC0343j$q1B = this;
        while (abstractC0343j$q1B.f10454a.t() != 0) {
            abstractC0343j$q1B.setPendingCount(abstractC0343j$q1B.f10454a.t() - 1);
            int i6 = 0;
            int iCount = 0;
            while (i6 < abstractC0343j$q1B.f10454a.t() - 1) {
                C0339j$p1 c0339j$p1B = abstractC0343j$q1B.b(i6, abstractC0343j$q1B.f10455b + iCount);
                iCount = (int) (((long) iCount) + c0339j$p1B.f10454a.count());
                c0339j$p1B.fork();
                i6++;
            }
            abstractC0343j$q1B = abstractC0343j$q1B.b(i6, abstractC0343j$q1B.f10455b + iCount);
        }
        abstractC0343j$q1B.a();
        abstractC0343j$q1B.propagateCompletion();
    }
}
