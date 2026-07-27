package j$.util.concurrent;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class d extends AbstractC0381a implements Iterator {
    d(l[] lVarArr, int i6, int i7, ConcurrentHashMap concurrentHashMap) {
        super(lVarArr, i6, i7, concurrentHashMap);
    }

    @Override // java.util.Iterator
    public final Object next() {
        l lVar = this.f11303b;
        if (lVar == null) {
            throw new NoSuchElementException();
        }
        Object obj = lVar.f11295b;
        Object obj2 = lVar.f11296c;
        this.f11283j = lVar;
        a();
        return new k(obj, obj2, this.f11282i);
    }
}
