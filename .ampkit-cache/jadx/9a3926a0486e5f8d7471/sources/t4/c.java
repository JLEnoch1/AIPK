package t4;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p4.a f13655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p4.l f13656b;

    public static final class a implements Iterator, q4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f13657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f13658b = -2;

        a() {
        }

        private final void a() {
            Object objInvoke;
            if (this.f13658b == -2) {
                objInvoke = c.this.f13655a.invoke();
            } else {
                p4.l lVar = c.this.f13656b;
                Object obj = this.f13657a;
                kotlin.jvm.internal.l.b(obj);
                objInvoke = lVar.invoke(obj);
            }
            this.f13657a = objInvoke;
            this.f13658b = objInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f13658b < 0) {
                a();
            }
            return this.f13658b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f13658b < 0) {
                a();
            }
            if (this.f13658b == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f13657a;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            }
            this.f13658b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(p4.a aVar, p4.l lVar) {
        kotlin.jvm.internal.l.d(aVar, "getInitialValue");
        kotlin.jvm.internal.l.d(lVar, "getNextValue");
        this.f13655a = aVar;
        this.f13656b = lVar;
    }

    @Override // t4.d
    public Iterator iterator() {
        return new a();
    }
}
