package k;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f11458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f11459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeakHashMap f11460c = new WeakHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11461d = 0;

    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // k.b.e
        c b(c cVar) {
            return cVar.f11465d;
        }

        @Override // k.b.e
        c c(c cVar) {
            return cVar.f11464c;
        }
    }

    /* JADX INFO: renamed from: k.b$b, reason: collision with other inner class name */
    private static class C0182b extends e {
        C0182b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // k.b.e
        c b(c cVar) {
            return cVar.f11464c;
        }

        @Override // k.b.e
        c c(c cVar) {
            return cVar.f11465d;
        }
    }

    static class c implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f11462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f11463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f11464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c f11465d;

        c(Object obj, Object obj2) {
            this.f11462a = obj;
            this.f11463b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f11462a.equals(cVar.f11462a) && this.f11463b.equals(cVar.f11463b);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f11462a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f11463b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f11462a.hashCode() ^ this.f11463b.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f11462a + "=" + this.f11463b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public class d implements Iterator, f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f11466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f11467b = true;

        d() {
        }

        @Override // k.b.f
        public void a(c cVar) {
            c cVar2 = this.f11466a;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f11465d;
                this.f11466a = cVar3;
                this.f11467b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar;
            if (this.f11467b) {
                this.f11467b = false;
                cVar = b.this.f11458a;
            } else {
                c cVar2 = this.f11466a;
                cVar = cVar2 != null ? cVar2.f11464c : null;
            }
            this.f11466a = cVar;
            return this.f11466a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11467b) {
                return b.this.f11458a != null;
            }
            c cVar = this.f11466a;
            return (cVar == null || cVar.f11464c == null) ? false : true;
        }
    }

    private static abstract class e implements Iterator, f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f11469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c f11470b;

        e(c cVar, c cVar2) {
            this.f11469a = cVar2;
            this.f11470b = cVar;
        }

        private c e() {
            c cVar = this.f11470b;
            c cVar2 = this.f11469a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // k.b.f
        public void a(c cVar) {
            if (this.f11469a == cVar && cVar == this.f11470b) {
                this.f11470b = null;
                this.f11469a = null;
            }
            c cVar2 = this.f11469a;
            if (cVar2 == cVar) {
                this.f11469a = b(cVar2);
            }
            if (this.f11470b == cVar) {
                this.f11470b = e();
            }
        }

        abstract c b(c cVar);

        abstract c c(c cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f11470b;
            this.f11470b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11470b != null;
        }
    }

    interface f {
        void a(c cVar);
    }

    public Map.Entry a() {
        return this.f11458a;
    }

    protected c b(Object obj) {
        c cVar = this.f11458a;
        while (cVar != null && !cVar.f11462a.equals(obj)) {
            cVar = cVar.f11464c;
        }
        return cVar;
    }

    public d c() {
        d dVar = new d();
        this.f11460c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry d() {
        return this.f11459b;
    }

    public Iterator descendingIterator() {
        C0182b c0182b = new C0182b(this.f11459b, this.f11458a);
        this.f11460c.put(c0182b, Boolean.FALSE);
        return c0182b;
    }

    protected c e(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f11461d++;
        c cVar2 = this.f11459b;
        if (cVar2 == null) {
            this.f11458a = cVar;
        } else {
            cVar2.f11464c = cVar;
            cVar.f11465d = cVar2;
        }
        this.f11459b = cVar;
        return cVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public Object f(Object obj) {
        c cVarB = b(obj);
        if (cVarB == null) {
            return null;
        }
        this.f11461d--;
        if (!this.f11460c.isEmpty()) {
            Iterator it = this.f11460c.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(cVarB);
            }
        }
        c cVar = cVarB.f11465d;
        c cVar2 = cVarB.f11464c;
        if (cVar != null) {
            cVar.f11464c = cVar2;
        } else {
            this.f11458a = cVar2;
        }
        c cVar3 = cVarB.f11464c;
        if (cVar3 != null) {
            cVar3.f11465d = cVar;
        } else {
            this.f11459b = cVar;
        }
        cVarB.f11464c = null;
        cVarB.f11465d = null;
        return cVarB.f11463b;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f11458a, this.f11459b);
        this.f11460c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f11461d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
