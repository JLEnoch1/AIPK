package j$.util.concurrent;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class h extends AbstractC0381a implements Iterator, Enumeration {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11288k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(l[] lVarArr, int i6, int i7, ConcurrentHashMap concurrentHashMap, int i8) {
        super(lVarArr, i6, i7, concurrentHashMap);
        this.f11288k = i8;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f11288k) {
            case 0:
                l lVar = this.f11303b;
                if (lVar == null) {
                    throw new NoSuchElementException();
                }
                Object obj = lVar.f11295b;
                this.f11283j = lVar;
                a();
                return obj;
            default:
                l lVar2 = this.f11303b;
                if (lVar2 == null) {
                    throw new NoSuchElementException();
                }
                Object obj2 = lVar2.f11296c;
                this.f11283j = lVar2;
                a();
                return obj2;
        }
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        switch (this.f11288k) {
        }
        return next();
    }
}
