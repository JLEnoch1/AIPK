package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class te extends gr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f26472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26473b;

    public te(byte[] bArr) {
        pn1.f(bArr, "array");
        this.f26472a = bArr;
    }

    @Override // defpackage.gr
    public byte f() {
        try {
            byte[] bArr = this.f26472a;
            int i = this.f26473b;
            this.f26473b = i + 1;
            return bArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f26473b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f26473b < this.f26472a.length;
    }
}
