package t4;

import h4.k;
import h4.q;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class e extends f implements Iterator, j4.a, q4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f13661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator f13662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j4.a f13663d;

    private final Throwable b() {
        int i6 = this.f13660a;
        if (i6 == 4) {
            return new NoSuchElementException();
        }
        if (i6 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f13660a);
    }

    private final Object c() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // t4.f
    public Object a(Object obj, j4.a aVar) {
        this.f13661b = obj;
        this.f13660a = 3;
        this.f13663d = aVar;
        Object objB = kotlin.coroutines.intrinsics.d.b();
        if (objB == kotlin.coroutines.intrinsics.d.b()) {
            kotlin.coroutines.jvm.internal.g.c(aVar);
        }
        return objB == kotlin.coroutines.intrinsics.d.b() ? objB : q.f10980a;
    }

    public final void d(j4.a aVar) {
        this.f13663d = aVar;
    }

    @Override // j4.a
    public j4.c getContext() {
        return j4.d.INSTANCE;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i6 = this.f13660a;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2 || i6 == 3) {
                        return true;
                    }
                    if (i6 == 4) {
                        return false;
                    }
                    throw b();
                }
                Iterator it = this.f13662c;
                kotlin.jvm.internal.l.b(it);
                if (it.hasNext()) {
                    this.f13660a = 2;
                    return true;
                }
                this.f13662c = null;
            }
            this.f13660a = 5;
            j4.a aVar = this.f13663d;
            kotlin.jvm.internal.l.b(aVar);
            this.f13663d = null;
            k.a aVar2 = h4.k.Companion;
            aVar.resumeWith(h4.k.m15constructorimpl(q.f10980a));
        }
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i6 = this.f13660a;
        if (i6 == 0 || i6 == 1) {
            return c();
        }
        if (i6 == 2) {
            this.f13660a = 1;
            Iterator it = this.f13662c;
            kotlin.jvm.internal.l.b(it);
            return it.next();
        }
        if (i6 != 3) {
            throw b();
        }
        this.f13660a = 0;
        Object obj = this.f13661b;
        this.f13661b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // j4.a
    public void resumeWith(Object obj) throws Throwable {
        h4.l.b(obj);
        this.f13660a = 4;
    }
}
