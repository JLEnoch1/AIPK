package j$.util.concurrent;

import e.AbstractC0227j$a;
import e.j$J;
import f.InterfaceC0257j$e;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class f extends p implements j$J {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final ConcurrentHashMap f11285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f11286j;

    f(l[] lVarArr, int i6, int i7, int i8, long j6, ConcurrentHashMap concurrentHashMap) {
        super(lVarArr, i6, i7, i8);
        this.f11285i = concurrentHashMap;
        this.f11286j = j6;
    }

    @Override // e.j$J
    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        interfaceC0257j$e.getClass();
        while (true) {
            l lVarA = a();
            if (lVarA == null) {
                return;
            } else {
                interfaceC0257j$e.s(new k(lVarA.f11295b, lVarA.f11296c, this.f11285i));
            }
        }
    }

    @Override // e.j$J
    public final int characteristics() {
        return 4353;
    }

    @Override // e.j$J
    public final long estimateSize() {
        return this.f11286j;
    }

    @Override // e.j$J
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // e.j$J
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC0227j$a.h(this);
    }

    @Override // e.j$J
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return AbstractC0227j$a.i(this, i6);
    }

    @Override // e.j$J
    public final boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        interfaceC0257j$e.getClass();
        l lVarA = a();
        if (lVarA == null) {
            return false;
        }
        interfaceC0257j$e.s(new k(lVarA.f11295b, lVarA.f11296c, this.f11285i));
        return true;
    }

    @Override // e.j$J
    public final j$J trySplit() {
        int i6 = this.f11307f;
        int i7 = this.f11308g;
        int i8 = (i6 + i7) >>> 1;
        if (i8 <= i6) {
            return null;
        }
        l[] lVarArr = this.f11302a;
        int i9 = this.f11309h;
        this.f11308g = i8;
        long j6 = this.f11286j >>> 1;
        this.f11286j = j6;
        return new f(lVarArr, i9, i8, i7, j6, this.f11285i);
    }
}
