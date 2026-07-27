package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class hy0<T, R, E> implements nh3<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final nh3<T> f22031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e31<T, R> f22032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e31<R, Iterator<E>> f22033c;

    public static final class a implements Iterator<E>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<T> f22034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<? extends E> f22035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ hy0<T, R, E> f22036c;

        a(hy0<T, R, E> hy0Var) {
            this.f22036c = hy0Var;
            this.f22034a = ((hy0) hy0Var).f22031a.iterator();
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final boolean a() {
            /*
                r5 = this;
                java.util.Iterator<? extends E> r0 = r5.f22035b
                r1 = 1
                r2 = 0
                if (r0 == 0) goto Le
                boolean r0 = r0.hasNext()
                if (r0 != 0) goto Le
                r0 = 1
                goto Lf
            Le:
                r0 = 0
            Lf:
                if (r0 == 0) goto L14
                r0 = 0
                r5.f22035b = r0
            L14:
                java.util.Iterator<? extends E> r0 = r5.f22035b
                if (r0 != 0) goto L45
                java.util.Iterator<T> r0 = r5.f22034a
                boolean r0 = r0.hasNext()
                if (r0 != 0) goto L21
                return r2
            L21:
                java.util.Iterator<T> r0 = r5.f22034a
                java.lang.Object r0 = r0.next()
                hy0<T, R, E> r3 = r5.f22036c
                e31 r3 = defpackage.hy0.a(r3)
                hy0<T, R, E> r4 = r5.f22036c
                e31 r4 = defpackage.hy0.c(r4)
                java.lang.Object r0 = r4.invoke(r0)
                java.lang.Object r0 = r3.invoke(r0)
                java.util.Iterator r0 = (java.util.Iterator) r0
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L14
                r5.f22035b = r0
            L45:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: hy0.a.a():boolean");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return a();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            Iterator<? extends E> it = this.f22035b;
            pn1.c(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hy0(nh3<? extends T> nh3Var, e31<? super T, ? extends R> e31Var, e31<? super R, ? extends Iterator<? extends E>> e31Var2) {
        pn1.f(nh3Var, "sequence");
        pn1.f(e31Var, "transformer");
        pn1.f(e31Var2, "iterator");
        this.f22031a = nh3Var;
        this.f22032b = e31Var;
        this.f22033c = e31Var2;
    }

    @Override // defpackage.nh3
    public Iterator<E> iterator() {
        return new a(this);
    }
}
