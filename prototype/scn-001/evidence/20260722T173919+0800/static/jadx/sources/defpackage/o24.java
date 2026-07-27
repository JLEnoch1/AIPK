package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class o24 implements Collection<n24>, os1 {

    private static final class a implements Iterator<n24>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f24710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f24711b;

        public a(byte[] bArr) {
            pn1.f(bArr, "array");
            this.f24710a = bArr;
        }

        public byte a() {
            int i = this.f24711b;
            byte[] bArr = this.f24710a;
            if (i >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f24711b));
            }
            this.f24711b = i + 1;
            return n24.c(bArr[i]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f24711b < this.f24710a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ n24 next() {
            return n24.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static Iterator<n24> a(byte[] bArr) {
        return new a(bArr);
    }
}
