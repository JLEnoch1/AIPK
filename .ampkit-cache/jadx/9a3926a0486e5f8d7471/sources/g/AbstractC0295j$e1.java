package g;

import e.AbstractC0227j$a;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;

/* JADX INFO: renamed from: g.j$e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0295j$e1 implements e.j$J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    j$B0 f10351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f10352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e.j$J f10353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    e.j$J f10354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Deque f10355e;

    AbstractC0295j$e1(j$B0 j_b0) {
        this.f10351a = j_b0;
    }

    protected static j$B0 a(Deque deque) {
        while (true) {
            ArrayDeque arrayDeque = (ArrayDeque) deque;
            j$B0 j_b0 = (j$B0) arrayDeque.pollFirst();
            if (j_b0 == null) {
                return null;
            }
            if (j_b0.t() != 0) {
                int iT = j_b0.t();
                while (true) {
                    iT--;
                    if (iT >= 0) {
                        arrayDeque.addFirst(j_b0.c(iT));
                    }
                }
            } else if (j_b0.count() > 0) {
                return j_b0;
            }
        }
    }

    @Override // e.j$J
    public final int characteristics() {
        return 64;
    }

    protected final Deque d() {
        ArrayDeque arrayDeque = new ArrayDeque(8);
        int iT = this.f10351a.t();
        while (true) {
            iT--;
            if (iT < this.f10352b) {
                return arrayDeque;
            }
            arrayDeque.addFirst(this.f10351a.c(iT));
        }
    }

    protected final boolean e() {
        if (this.f10351a == null) {
            return false;
        }
        if (this.f10354d != null) {
            return true;
        }
        e.j$J j_jSpliterator = this.f10353c;
        if (j_jSpliterator == null) {
            Deque dequeD = d();
            this.f10355e = dequeD;
            j$B0 j_b0A = a(dequeD);
            if (j_b0A == null) {
                this.f10351a = null;
                return false;
            }
            j_jSpliterator = j_b0A.spliterator();
        }
        this.f10354d = j_jSpliterator;
        return true;
    }

    @Override // e.j$J
    public final long estimateSize() {
        long jCount = 0;
        if (this.f10351a == null) {
            return 0L;
        }
        e.j$J j_j = this.f10353c;
        if (j_j != null) {
            return j_j.estimateSize();
        }
        for (int i6 = this.f10352b; i6 < this.f10351a.t(); i6++) {
            jCount += this.f10351a.c(i6).count();
        }
        return jCount;
    }

    @Override // e.j$J
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // e.j$J
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC0227j$a.h(this);
    }

    @Override // e.j$J
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return AbstractC0227j$a.i(this, i6);
    }

    @Override // e.j$J
    public /* bridge */ /* synthetic */ e.j$B trySplit() {
        return (e.j$B) trySplit();
    }

    @Override // e.j$J
    public /* bridge */ /* synthetic */ e.j$D trySplit() {
        return (e.j$D) trySplit();
    }

    @Override // e.j$J
    public /* bridge */ /* synthetic */ e.j$F trySplit() {
        return (e.j$F) trySplit();
    }

    @Override // e.j$J
    public /* bridge */ /* synthetic */ e.j$H trySplit() {
        return (e.j$H) trySplit();
    }

    @Override // e.j$J
    public final e.j$J trySplit() {
        if (this.f10351a == null || this.f10354d != null) {
            return null;
        }
        e.j$J j_j = this.f10353c;
        if (j_j != null) {
            return j_j.trySplit();
        }
        if (this.f10352b < r0.t() - 1) {
            j$B0 j_b0 = this.f10351a;
            int i6 = this.f10352b;
            this.f10352b = i6 + 1;
            return j_b0.c(i6).spliterator();
        }
        j$B0 j_b0C = this.f10351a.c(this.f10352b);
        this.f10351a = j_b0C;
        if (j_b0C.t() == 0) {
            e.j$J j_jSpliterator = this.f10351a.spliterator();
            this.f10353c = j_jSpliterator;
            return j_jSpliterator.trySplit();
        }
        j$B0 j_b02 = this.f10351a;
        this.f10352b = 0 + 1;
        return j_b02.c(0).spliterator();
    }
}
