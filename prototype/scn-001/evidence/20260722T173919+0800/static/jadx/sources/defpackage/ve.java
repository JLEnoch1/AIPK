package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class ve extends cw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f27074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27075b;

    public ve(char[] cArr) {
        pn1.f(cArr, "array");
        this.f27074a = cArr;
    }

    @Override // defpackage.cw
    public char a() {
        try {
            char[] cArr = this.f27074a;
            int i = this.f27075b;
            this.f27075b = i + 1;
            return cArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f27075b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f27075b < this.f27074a.length;
    }
}
