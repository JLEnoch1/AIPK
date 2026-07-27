package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class se extends qp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean[] f26166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26167b;

    public se(boolean[] zArr) {
        pn1.f(zArr, "array");
        this.f26166a = zArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f26167b < this.f26166a.length;
    }

    @Override // defpackage.qp
    public boolean nextBoolean() {
        try {
            boolean[] zArr = this.f26166a;
            int i = this.f26167b;
            this.f26167b = i + 1;
            return zArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f26167b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
