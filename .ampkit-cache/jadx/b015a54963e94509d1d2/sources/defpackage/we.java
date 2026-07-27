package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class we extends pk0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f27392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27393b;

    public we(double[] dArr) {
        pn1.f(dArr, "array");
        this.f27392a = dArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f27393b < this.f27392a.length;
    }

    @Override // defpackage.pk0
    public double nextDouble() {
        try {
            double[] dArr = this.f27392a;
            int i = this.f27393b;
            this.f27393b = i + 1;
            return dArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f27393b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
