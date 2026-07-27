package defpackage;

import defpackage.il2;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
final class tv0<T> extends il2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f33 f26594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f26595b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final il2.a<T> f26596c;

    private static final class a extends ByteArrayOutputStream {
        a() {
        }

        byte[] h() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    private final class b implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<byte[]> f26597a;

        b(Iterator<byte[]> it) {
            this.f26597a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26597a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            try {
                return tv0.this.f26596c.b(this.f26597a.next());
            } catch (IOException e) {
                throw ((Error) f33.T(e));
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f26597a.remove();
        }
    }

    tv0(f33 f33Var, il2.a<T> aVar) {
        this.f26594a = f33Var;
        this.f26596c = aVar;
    }

    @Override // defpackage.il2
    public void T(int i) throws IOException {
        this.f26594a.A0(i);
    }

    @Override // defpackage.il2
    public void clear() throws IOException {
        this.f26594a.clear();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f26594a.close();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new b(this.f26594a.iterator());
    }

    @Override // defpackage.il2
    public void m(T t) throws IOException {
        this.f26595b.reset();
        this.f26596c.a(t, this.f26595b);
        this.f26594a.M(this.f26595b.h(), 0, this.f26595b.size());
    }

    @Override // defpackage.il2
    public int size() {
        return this.f26594a.size();
    }

    public String toString() {
        return "FileObjectQueue{queueFile=" + this.f26594a + '}';
    }
}
