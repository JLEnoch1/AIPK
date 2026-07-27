package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class bx0<T> implements nh3<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final nh3<T> f2294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e31<T, Boolean> f2296c;

    public static final class a implements Iterator<T>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<T> f2297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2298b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f2299c;
        final /* synthetic */ bx0<T> d;

        a(bx0<T> bx0Var) {
            this.d = bx0Var;
            this.f2297a = ((bx0) bx0Var).f2294a.iterator();
        }

        private final void a() {
            while (this.f2297a.hasNext()) {
                T next = this.f2297a.next();
                if (((Boolean) ((bx0) this.d).f2296c.invoke(next)).booleanValue() == ((bx0) this.d).f2295b) {
                    this.f2299c = next;
                    this.f2298b = 1;
                    return;
                }
            }
            this.f2298b = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f2298b == -1) {
                a();
            }
            return this.f2298b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f2298b == -1) {
                a();
            }
            if (this.f2298b == 0) {
                throw new NoSuchElementException();
            }
            T t = this.f2299c;
            this.f2299c = null;
            this.f2298b = -1;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bx0(nh3<? extends T> nh3Var, boolean z, e31<? super T, Boolean> e31Var) {
        pn1.f(nh3Var, "sequence");
        pn1.f(e31Var, "predicate");
        this.f2294a = nh3Var;
        this.f2295b = z;
        this.f2296c = e31Var;
    }

    @Override // defpackage.nh3
    public Iterator<T> iterator() {
        return new a(this);
    }
}
