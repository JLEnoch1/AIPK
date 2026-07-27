package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class df extends zz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f20157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20158b;

    public df(long[] jArr) {
        pn1.f(jArr, "array");
        this.f20157a = jArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f20158b < this.f20157a.length;
    }

    @Override // defpackage.zz1
    public long nextLong() {
        try {
            long[] jArr = this.f20157a;
            int i = this.f20158b;
            this.f20158b = i + 1;
            return jArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f20158b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
