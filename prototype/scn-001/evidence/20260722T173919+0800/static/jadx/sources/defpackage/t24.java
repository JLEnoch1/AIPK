package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class t24 implements Collection<s24>, os1 {

    private static final class a implements Iterator<s24>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long[] f26371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f26372b;

        public a(long[] jArr) {
            pn1.f(jArr, "array");
            this.f26371a = jArr;
        }

        public long a() {
            int i = this.f26372b;
            long[] jArr = this.f26371a;
            if (i >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f26372b));
            }
            this.f26372b = i + 1;
            return s24.c(jArr[i]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26372b < this.f26371a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ s24 next() {
            return s24.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static Iterator<s24> a(long[] jArr) {
        return new a(jArr);
    }
}
