package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class xi4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f27771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27772b = 0;

    public xi4(Object[] objArr) {
        this.f27771a = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f27772b < this.f27771a.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i = this.f27772b;
        Object[] objArr = this.f27771a;
        if (i >= objArr.length) {
            throw new NoSuchElementException();
        }
        this.f27772b = i + 1;
        return objArr[i];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
