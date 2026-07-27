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
        */
        private final boolean a() {
            Iterator<? extends E> it = this.f22035b;
            if ((it == null || it.hasNext()) ? false : true) {
                this.f22035b = null;
            }
            while (true) {
                if (this.f22035b != null) {
                    break;
                }
                if (!this.f22034a.hasNext()) {
                    return false;
                }
                Iterator<? extends E> it2 = (Iterator) ((hy0) this.f22036c).f22033c.invoke(((hy0) this.f22036c).f22032b.invoke(this.f22034a.next()));
                if (it2.hasNext()) {
                    this.f22035b = it2;
                    break;
                }
            }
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
