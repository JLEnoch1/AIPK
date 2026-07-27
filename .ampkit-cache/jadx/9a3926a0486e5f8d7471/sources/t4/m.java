package t4;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class m implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f13666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p4.l f13667b;

    public static final class a implements Iterator, q4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f13668a;

        a() {
            this.f13668a = m.this.f13666a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13668a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return m.this.f13667b.invoke(this.f13668a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public m(d dVar, p4.l lVar) {
        kotlin.jvm.internal.l.d(dVar, "sequence");
        kotlin.jvm.internal.l.d(lVar, "transformer");
        this.f13666a = dVar;
        this.f13667b = lVar;
    }

    @Override // t4.d
    public Iterator iterator() {
        return new a();
    }
}
