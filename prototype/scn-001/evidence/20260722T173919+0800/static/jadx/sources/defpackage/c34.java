package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class c34 implements Collection<b34>, os1 {

    private static final class a implements Iterator<b34>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final short[] f2392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2393b;

        public a(short[] sArr) {
            pn1.f(sArr, "array");
            this.f2392a = sArr;
        }

        public short a() {
            int i = this.f2393b;
            short[] sArr = this.f2392a;
            if (i >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f2393b));
            }
            this.f2393b = i + 1;
            return b34.c(sArr[i]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2393b < this.f2392a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ b34 next() {
            return b34.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static Iterator<b34> a(short[] sArr) {
        return new a(sArr);
    }
}
