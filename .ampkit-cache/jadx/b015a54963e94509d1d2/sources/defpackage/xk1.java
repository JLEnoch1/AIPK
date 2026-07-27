package defpackage;

import java.util.Iterator;
import kotlin.collections.o;

/* JADX INFO: loaded from: classes5.dex */
public final class xk1<T> implements nh3<uk1<? extends T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final nh3<T> f27782a;

    public static final class a implements Iterator<uk1<? extends T>>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<T> f27783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f27784b;

        a(xk1<T> xk1Var) {
            this.f27783a = ((xk1) xk1Var).f27782a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public uk1<T> next() {
            int i = this.f27784b;
            this.f27784b = i + 1;
            if (i < 0) {
                o.r();
            }
            return new uk1<>(i, this.f27783a.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27783a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xk1(nh3<? extends T> nh3Var) {
        pn1.f(nh3Var, "sequence");
        this.f27782a = nh3Var;
    }

    @Override // defpackage.nh3
    public Iterator<uk1<T>> iterator() {
        return new a(this);
    }
}
