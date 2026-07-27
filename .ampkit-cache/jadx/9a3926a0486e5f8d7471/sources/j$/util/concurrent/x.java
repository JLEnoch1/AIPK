package j$.util.concurrent;

import e.AbstractC0227j$a;
import e.j$B;
import f.InterfaceC0257j$e;
import f.InterfaceC0261j$i;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class x implements j$B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f11323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final double f11325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final double f11326d;

    x(long j6, long j7, double d6, double d7) {
        this.f11323a = j6;
        this.f11324b = j7;
        this.f11325c = d6;
        this.f11326d = d7;
    }

    @Override // e.j$J
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final x trySplit() {
        long j6 = this.f11323a;
        long j7 = (this.f11324b + j6) >>> 1;
        if (j7 <= j6) {
            return null;
        }
        this.f11323a = j7;
        return new x(j6, j7, this.f11325c, this.f11326d);
    }

    @Override // e.j$J
    public final /* synthetic */ void b(InterfaceC0257j$e interfaceC0257j$e) {
        AbstractC0227j$a.d(this, interfaceC0257j$e);
    }

    @Override // e.j$J
    public final int characteristics() {
        return 17728;
    }

    @Override // e.j$J
    public final long estimateSize() {
        return this.f11324b - this.f11323a;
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

    @Override // e.j$H
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void l(InterfaceC0261j$i interfaceC0261j$i) {
        interfaceC0261j$i.getClass();
        long j6 = this.f11323a;
        long j7 = this.f11324b;
        if (j6 < j7) {
            this.f11323a = j7;
            A aB = A.b();
            do {
                interfaceC0261j$i.d(aB.d(this.f11325c, this.f11326d));
                j6++;
            } while (j6 < j7);
        }
    }

    @Override // e.j$H
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final boolean p(InterfaceC0261j$i interfaceC0261j$i) {
        interfaceC0261j$i.getClass();
        long j6 = this.f11323a;
        if (j6 >= this.f11324b) {
            return false;
        }
        interfaceC0261j$i.d(A.b().d(this.f11325c, this.f11326d));
        this.f11323a = j6 + 1;
        return true;
    }

    @Override // e.j$J
    public final /* synthetic */ boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        return AbstractC0227j$a.o(this, interfaceC0257j$e);
    }
}
