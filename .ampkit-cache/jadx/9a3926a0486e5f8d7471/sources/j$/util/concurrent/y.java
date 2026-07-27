package j$.util.concurrent;

import e.AbstractC0227j$a;
import e.j$D;
import f.InterfaceC0257j$e;
import f.InterfaceC0272j$t;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class y implements j$D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f11327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f11329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f11330d;

    y(long j6, long j7, int i6, int i7) {
        this.f11327a = j6;
        this.f11328b = j7;
        this.f11329c = i6;
        this.f11330d = i7;
    }

    @Override // e.j$J
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final y trySplit() {
        long j6 = this.f11327a;
        long j7 = (this.f11328b + j6) >>> 1;
        if (j7 <= j6) {
            return null;
        }
        this.f11327a = j7;
        return new y(j6, j7, this.f11329c, this.f11330d);
    }

    @Override // e.j$J
    public final /* synthetic */ void b(InterfaceC0257j$e interfaceC0257j$e) {
        AbstractC0227j$a.e(this, interfaceC0257j$e);
    }

    @Override // e.j$J
    public final int characteristics() {
        return 17728;
    }

    @Override // e.j$J
    public final long estimateSize() {
        return this.f11328b - this.f11327a;
    }

    @Override // e.j$H
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final boolean p(InterfaceC0272j$t interfaceC0272j$t) {
        interfaceC0272j$t.getClass();
        long j6 = this.f11327a;
        if (j6 >= this.f11328b) {
            return false;
        }
        interfaceC0272j$t.e(A.b().e(this.f11329c, this.f11330d));
        this.f11327a = j6 + 1;
        return true;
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
    public final void l(InterfaceC0272j$t interfaceC0272j$t) {
        interfaceC0272j$t.getClass();
        long j6 = this.f11327a;
        long j7 = this.f11328b;
        if (j6 < j7) {
            this.f11327a = j7;
            A aB = A.b();
            do {
                interfaceC0272j$t.e(aB.e(this.f11329c, this.f11330d));
                j6++;
            } while (j6 < j7);
        }
    }

    @Override // e.j$J
    public final /* synthetic */ boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        return AbstractC0227j$a.q(this, interfaceC0257j$e);
    }
}
