package g;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f10428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f10429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e.j$J f10430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f10431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f10432e;

    j$n3(e.j$J j_j, long j6, long j7, long j8, long j9) {
        this.f10430c = j_j;
        this.f10428a = j6;
        this.f10429b = j7;
        this.f10431d = j8;
        this.f10432e = j9;
    }

    protected abstract e.j$J a(e.j$J j_j, long j6, long j7, long j8, long j9);

    public final int characteristics() {
        return this.f10430c.characteristics();
    }

    public final long estimateSize() {
        long j6 = this.f10432e;
        long j7 = this.f10428a;
        if (j7 < j6) {
            return j6 - Math.max(j7, this.f10431d);
        }
        return 0L;
    }

    public /* bridge */ /* synthetic */ e.j$B trySplit() {
        return (e.j$B) m9trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ e.j$D m6trySplit() {
        return (e.j$D) m9trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ e.j$F m7trySplit() {
        return (e.j$F) m9trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ e.j$H m8trySplit() {
        return (e.j$H) m9trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public final e.j$J m9trySplit() {
        long j6 = this.f10432e;
        if (this.f10428a >= j6 || this.f10431d >= j6) {
            return null;
        }
        while (true) {
            e.j$J j_jTrySplit = this.f10430c.trySplit();
            if (j_jTrySplit == null) {
                return null;
            }
            long jEstimateSize = j_jTrySplit.estimateSize() + this.f10431d;
            long jMin = Math.min(jEstimateSize, this.f10429b);
            long j7 = this.f10428a;
            if (j7 >= jMin) {
                this.f10431d = jMin;
            } else {
                long j8 = this.f10429b;
                if (jMin < j8) {
                    long j9 = this.f10431d;
                    if (j9 < j7 || jEstimateSize > j8) {
                        this.f10431d = jMin;
                        return a(j_jTrySplit, j7, j8, j9, jMin);
                    }
                    this.f10431d = jMin;
                    return j_jTrySplit;
                }
                this.f10430c = j_jTrySplit;
                this.f10432e = jMin;
            }
        }
    }
}
