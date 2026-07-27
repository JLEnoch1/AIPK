package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class b02 extends zz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f1965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f1966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1967c;
    private long d;

    public b02(long j, long j2, long j3) {
        this.f1965a = j3;
        this.f1966b = j2;
        boolean z = true;
        if (j3 <= 0 ? j < j2 : j > j2) {
            z = false;
        }
        this.f1967c = z;
        this.d = z ? j : j2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1967c;
    }

    @Override // defpackage.zz1
    public long nextLong() {
        long j = this.d;
        if (j != this.f1966b) {
            this.d = this.f1965a + j;
        } else {
            if (!this.f1967c) {
                throw new NoSuchElementException();
            }
            this.f1967c = false;
        }
        return j;
    }
}
