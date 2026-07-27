package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class ye extends jy0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f28392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28393b;

    public ye(float[] fArr) {
        pn1.f(fArr, "array");
        this.f28392a = fArr;
    }

    @Override // defpackage.jy0
    public float a() {
        try {
            float[] fArr = this.f28392a;
            int i = this.f28393b;
            this.f28393b = i + 1;
            return fArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f28393b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f28393b < this.f28392a.length;
    }
}
