package defpackage;

import com.google.protobuf.ByteString;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class s34 extends AbstractList<String> implements du1, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final du1 f26079a;

    class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ListIterator<String> f26080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f26081b;

        a(int i) {
            this.f26081b = i;
            this.f26080a = s34.this.f26079a.listIterator(i);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f26080a.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f26080a.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f26080a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f26080a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f26080a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f26080a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator<String> f26083a;

        b() {
            this.f26083a = s34.this.f26079a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f26083a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26083a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public s34(du1 du1Var) {
        this.f26079a = du1Var;
    }

    @Override // defpackage.du1
    public du1 J() {
        return this;
    }

    @Override // defpackage.du1
    public void g(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // defpackage.du1
    public Object k0(int i) {
        return this.f26079a.k0(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i) {
        return new a(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26079a.size();
    }

    @Override // defpackage.du1
    public List<?> w() {
        return this.f26079a.w();
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i) {
        return (String) this.f26079a.get(i);
    }
}
