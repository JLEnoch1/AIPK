package kotlin.sequences;

import defpackage.c31;
import defpackage.e31;
import defpackage.nh3;
import defpackage.os1;
import defpackage.pn1;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class b<T> implements nh3<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c31<T> f23484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e31<T, T> f23485b;

    public static final class a implements Iterator<T>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private T f23486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23487b = -2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b<T> f23488c;

        a(b<T> bVar) {
            this.f23488c = bVar;
        }

        private final void a() {
            T t;
            if (this.f23487b == -2) {
                t = (T) ((b) this.f23488c).f23484a.invoke();
            } else {
                e31 e31Var = ((b) this.f23488c).f23485b;
                T t2 = this.f23486a;
                pn1.c(t2);
                t = (T) e31Var.invoke(t2);
            }
            this.f23486a = t;
            this.f23487b = t == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f23487b < 0) {
                a();
            }
            return this.f23487b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f23487b < 0) {
                a();
            }
            if (this.f23487b == 0) {
                throw new NoSuchElementException();
            }
            T t = this.f23486a;
            pn1.d(t, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f23487b = -1;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(c31<? extends T> c31Var, e31<? super T, ? extends T> e31Var) {
        pn1.f(c31Var, "getInitialValue");
        pn1.f(e31Var, "getNextValue");
        this.f23484a = c31Var;
        this.f23485b = e31Var;
    }

    @Override // defpackage.nh3
    public Iterator<T> iterator() {
        return new a(this);
    }
}
