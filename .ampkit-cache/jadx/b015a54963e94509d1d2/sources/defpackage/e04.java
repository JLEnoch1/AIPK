package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class e04<T, R> implements nh3<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final nh3<T> f20332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e31<T, R> f20333b;

    public static final class a implements Iterator<R>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<T> f20334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e04<T, R> f20335b;

        a(e04<T, R> e04Var) {
            this.f20335b = e04Var;
            this.f20334a = ((e04) e04Var).f20332a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20334a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) ((e04) this.f20335b).f20333b.invoke(this.f20334a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e04(nh3<? extends T> nh3Var, e31<? super T, ? extends R> e31Var) {
        pn1.f(nh3Var, "sequence");
        pn1.f(e31Var, "transformer");
        this.f20332a = nh3Var;
        this.f20333b = e31Var;
    }

    public final <E> nh3<E> c(e31<? super R, ? extends Iterator<? extends E>> e31Var) {
        pn1.f(e31Var, "iterator");
        return new hy0(this.f20332a, this.f20333b, e31Var);
    }

    @Override // defpackage.nh3
    public Iterator<R> iterator() {
        return new a(this);
    }
}
