package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class gf extends zi3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final short[] f21539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21540b;

    public gf(short[] sArr) {
        pn1.f(sArr, "array");
        this.f21539a = sArr;
    }

    @Override // defpackage.zi3
    public short a() {
        try {
            short[] sArr = this.f21539a;
            int i = this.f21540b;
            this.f21540b = i + 1;
            return sArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f21540b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f21540b < this.f21539a.length;
    }
}
