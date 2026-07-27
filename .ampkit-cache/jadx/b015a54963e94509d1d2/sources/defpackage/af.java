package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class af<T> implements Iterator<T>, os1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T[] f1258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1259b;

    public af(T[] tArr) {
        pn1.f(tArr, "array");
        this.f1258a = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f1259b < this.f1258a.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f1258a;
            int i = this.f1259b;
            this.f1259b = i + 1;
            return tArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f1259b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
