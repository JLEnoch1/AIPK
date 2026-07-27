package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class r24 implements Collection<q24>, os1 {

    private static final class a implements Iterator<q24>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f25794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f25795b;

        public a(int[] iArr) {
            pn1.f(iArr, "array");
            this.f25794a = iArr;
        }

        public int a() {
            int i = this.f25795b;
            int[] iArr = this.f25794a;
            if (i >= iArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f25795b));
            }
            this.f25795b = i + 1;
            return q24.c(iArr[i]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f25795b < this.f25794a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ q24 next() {
            return q24.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static Iterator<q24> a(int[] iArr) {
        return new a(iArr);
    }
}
