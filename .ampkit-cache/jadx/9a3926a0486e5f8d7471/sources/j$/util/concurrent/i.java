package j$.util.concurrent;

import e.AbstractC0227j$a;
import e.InterfaceC0228j$b;
import e.j$I;
import e.j$J;
import f.C0256j$d;
import f.InterfaceC0257j$e;
import f.j$S;
import g.AbstractC0350j$s0;
import g.j$L2;
import g.j$M2;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends b implements Set, InterfaceC0228j$b {
    i(ConcurrentHashMap concurrentHashMap) {
        super(concurrentHashMap);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // e.InterfaceC0228j$b
    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        interfaceC0257j$e.getClass();
        l[] lVarArr = this.f11284a.f11276a;
        if (lVarArr == null) {
            return;
        }
        p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
        while (true) {
            l lVarA = pVar.a();
            if (lVarA == null) {
                return;
            } else {
                interfaceC0257j$e.s(lVarA.f11295b);
            }
        }
    }

    @Override // e.InterfaceC0228j$b
    public final /* synthetic */ boolean c(j$S j_s) {
        return AbstractC0227j$a.j(this, j_s);
    }

    @Override // j$.util.concurrent.b, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f11284a.containsKey(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Set set;
        return (obj instanceof Set) && ((set = (Set) obj) == this || (containsAll(set) && set.containsAll(this)));
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ void forEach(Consumer consumer) {
        b(C0256j$d.b(consumer));
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Object it = iterator();
        int iHashCode = 0;
        while (((AbstractC0381a) it).hasNext()) {
            iHashCode += ((h) it).next().hashCode();
        }
        return iHashCode;
    }

    @Override // j$.util.concurrent.b, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        ConcurrentHashMap concurrentHashMap = this.f11284a;
        l[] lVarArr = concurrentHashMap.f11276a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        return new h(lVarArr, length, length, concurrentHashMap, 0);
    }

    @Override // java.util.Collection
    public final Stream parallelStream() {
        return j$L2.g(AbstractC0350j$s0.r0(AbstractC0227j$a.A(this), true));
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        return this.f11284a.remove(obj) != null;
    }

    @Override // java.util.Collection
    public final /* synthetic */ boolean removeIf(Predicate predicate) {
        return AbstractC0227j$a.j(this, j$S.a(predicate));
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set, e.InterfaceC0228j$b
    public final j$J spliterator() {
        ConcurrentHashMap concurrentHashMap = this.f11284a;
        long jL = concurrentHashMap.l();
        l[] lVarArr = concurrentHashMap.f11276a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        return new j(lVarArr, length, 0, length, jL >= 0 ? jL : 0L, 0);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return j$I.a(spliterator());
    }

    @Override // java.util.Collection, e.InterfaceC0228j$b
    public final /* synthetic */ j$M2 stream() {
        return AbstractC0227j$a.m(this);
    }

    @Override // java.util.Collection
    public final /* synthetic */ Stream stream() {
        return j$L2.g(AbstractC0227j$a.m(this));
    }
}
