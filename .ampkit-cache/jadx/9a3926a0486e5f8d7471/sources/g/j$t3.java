package g;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final e.j$J f10483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final boolean f10484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicLong f10486d;

    j$t3(e.j$J j_j, long j6, long j7) {
        this.f10483a = j_j;
        this.f10484b = j7 < 0;
        this.f10485c = j7 >= 0 ? j7 : 0L;
        this.f10486d = new AtomicLong(j7 >= 0 ? j6 + j7 : j6);
    }

    j$t3(e.j$J j_j, j$t3 j_t3) {
        this.f10483a = j_j;
        this.f10484b = j_t3.f10484b;
        this.f10486d = j_t3.f10486d;
        this.f10485c = j_t3.f10485c;
    }

    public final int characteristics() {
        return this.f10483a.characteristics() & (-16465);
    }

    public final long estimateSize() {
        return this.f10483a.estimateSize();
    }

    protected final long t(long j6) {
        AtomicLong atomicLong;
        long j7;
        boolean z5;
        long jMin;
        do {
            atomicLong = this.f10486d;
            j7 = atomicLong.get();
            z5 = this.f10484b;
            if (j7 != 0) {
                jMin = Math.min(j7, j6);
                if (jMin <= 0) {
                    break;
                }
            } else {
                if (z5) {
                    return j6;
                }
                return 0L;
            }
        } while (!atomicLong.compareAndSet(j7, j7 - jMin));
        if (z5) {
            return Math.max(j6 - jMin, 0L);
        }
        long j8 = this.f10485c;
        return j7 > j8 ? Math.max(jMin - (j7 - j8), 0L) : jMin;
    }

    public /* bridge */ /* synthetic */ e.j$B trySplit() {
        return (e.j$B) m13trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ e.j$D m10trySplit() {
        return (e.j$D) m13trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ e.j$F m11trySplit() {
        return (e.j$F) m13trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ e.j$H m12trySplit() {
        return (e.j$H) m13trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public final e.j$J m13trySplit() {
        e.j$J j_jTrySplit;
        if (this.f10486d.get() == 0 || (j_jTrySplit = this.f10483a.trySplit()) == null) {
            return null;
        }
        return u(j_jTrySplit);
    }

    protected abstract e.j$J u(e.j$J j_j);

    protected final int w() {
        if (this.f10486d.get() > 0) {
            return 2;
        }
        return this.f10484b ? 3 : 1;
    }
}
