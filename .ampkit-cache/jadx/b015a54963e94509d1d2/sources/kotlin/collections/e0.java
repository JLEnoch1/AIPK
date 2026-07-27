package kotlin.collections;

import defpackage.pn1;
import defpackage.z33;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
final class e0<T> extends b<T> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f23450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23452c;
    private int d;

    public static final class a extends kotlin.collections.a<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f23453c;
        private int d;
        final /* synthetic */ e0<T> e;

        a(e0<T> e0Var) {
            this.e = e0Var;
            this.f23453c = e0Var.size();
            this.d = ((e0) e0Var).f23452c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.collections.a
        protected void a() {
            if (this.f23453c == 0) {
                b();
                return;
            }
            c(((e0) this.e).f23450a[this.d]);
            this.d = (this.d + 1) % ((e0) this.e).f23451b;
            this.f23453c--;
        }
    }

    public e0(Object[] objArr, int i) {
        pn1.f(objArr, "buffer");
        this.f23450a = objArr;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i).toString());
        }
        if (i <= objArr.length) {
            this.f23451b = objArr.length;
            this.d = i;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i + " cannot be larger than the buffer size: " + objArr.length).toString());
    }

    public final void f(T t) {
        if (j()) {
            throw new IllegalStateException("ring buffer is full");
        }
        this.f23450a[(this.f23452c + size()) % this.f23451b] = t;
        this.d = size() + 1;
    }

    @Override // kotlin.collections.b, java.util.List
    public T get(int i) {
        b.Companion.a(i, size());
        return (T) this.f23450a[(this.f23452c + i) % this.f23451b];
    }

    @Override // kotlin.collections.b, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e0<T> i(int i) {
        Object[] array;
        int i2 = this.f23451b;
        int iD = z33.d(i2 + (i2 >> 1) + 1, i);
        if (this.f23452c == 0) {
            array = Arrays.copyOf(this.f23450a, iD);
            pn1.e(array, "copyOf(this, newSize)");
        } else {
            array = toArray(new Object[iD]);
        }
        return new e0<>(array, size());
    }

    @Override // kotlin.collections.b, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this);
    }

    public final boolean j() {
        return size() == this.f23451b;
    }

    public final void k(int i) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i).toString());
        }
        if (!(i <= size())) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i + ", size = " + size()).toString());
        }
        if (i > 0) {
            int i2 = this.f23452c;
            int i3 = (i2 + i) % this.f23451b;
            if (i2 > i3) {
                j.l(this.f23450a, null, i2, this.f23451b);
                j.l(this.f23450a, null, 0, i3);
            } else {
                j.l(this.f23450a, null, i2, i3);
            }
            this.f23452c = i3;
            this.d = size() - i;
        }
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        pn1.f(tArr, "array");
        if (tArr.length < size()) {
            tArr = (T[]) Arrays.copyOf(tArr, size());
            pn1.e(tArr, "copyOf(this, newSize)");
        }
        int size = size();
        int i = 0;
        int i2 = 0;
        for (int i3 = this.f23452c; i2 < size && i3 < this.f23451b; i3++) {
            tArr[i2] = this.f23450a[i3];
            i2++;
        }
        while (i2 < size) {
            tArr[i2] = this.f23450a[i];
            i2++;
            i++;
        }
        if (tArr.length > size()) {
            tArr[size()] = null;
        }
        return tArr;
    }

    public e0(int i) {
        this(new Object[i], 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
