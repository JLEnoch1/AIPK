package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class a implements Iterator, q4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f11517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11518b;

    public a(Object[] objArr) {
        l.d(objArr, "array");
        this.f11517a = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f11518b < this.f11517a.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f11517a;
            int i6 = this.f11518b;
            this.f11518b = i6 + 1;
            return objArr[i6];
        } catch (ArrayIndexOutOfBoundsException e6) {
            this.f11518b--;
            throw new NoSuchElementException(e6.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
