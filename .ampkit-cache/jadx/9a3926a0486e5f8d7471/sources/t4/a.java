package t4;

import io.jsonwebtoken.JwtParser;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f13651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13652b;

    /* JADX INFO: renamed from: t4.a$a, reason: collision with other inner class name */
    public static final class C0217a implements Iterator, q4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f13653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f13654b;

        C0217a(a aVar) {
            this.f13653a = aVar.f13651a.iterator();
            this.f13654b = aVar.f13652b;
        }

        private final void a() {
            while (this.f13654b > 0 && this.f13653a.hasNext()) {
                this.f13653a.next();
                this.f13654b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f13653a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            return this.f13653a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public a(d dVar, int i6) {
        kotlin.jvm.internal.l.d(dVar, "sequence");
        this.f13651a = dVar;
        this.f13652b = i6;
        if (i6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i6 + JwtParser.SEPARATOR_CHAR).toString());
    }

    @Override // t4.b
    public d a(int i6) {
        int i7 = this.f13652b + i6;
        return i7 < 0 ? new a(this, i6) : new a(this.f13651a, i7);
    }

    @Override // t4.d
    public Iterator iterator() {
        return new C0217a(this);
    }
}
