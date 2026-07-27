package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class ze extends am1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f28676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28677b;

    public ze(int[] iArr) {
        pn1.f(iArr, "array");
        this.f28676a = iArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f28677b < this.f28676a.length;
    }

    @Override // defpackage.am1
    public int nextInt() {
        try {
            int[] iArr = this.f28676a;
            int i = this.f28677b;
            this.f28677b = i + 1;
            return iArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f28677b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
