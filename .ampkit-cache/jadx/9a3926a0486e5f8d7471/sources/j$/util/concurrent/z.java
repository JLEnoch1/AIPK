package j$.util.concurrent;

import e.AbstractC0227j$a;
import e.j$F;
import f.InterfaceC0257j$e;
import f.j$E;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class z implements j$F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f11331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f11333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f11334d;

    z(long j6, long j7, long j8, long j9) {
        this.f11331a = j6;
        this.f11332b = j7;
        this.f11333c = j8;
        this.f11334d = j9;
    }

    @Override // e.j$J
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final z trySplit() {
        long j6 = this.f11331a;
        long j7 = (this.f11332b + j6) >>> 1;
        if (j7 <= j6) {
            return null;
        }
        this.f11331a = j7;
        return new z(j6, j7, this.f11333c, this.f11334d);
    }

    @Override // e.j$J
    public final /* synthetic */ void b(InterfaceC0257j$e interfaceC0257j$e) {
        AbstractC0227j$a.f(this, interfaceC0257j$e);
    }

    @Override // e.j$H
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void l(j$E j_e) {
        j_e.getClass();
        long j6 = this.f11331a;
        long j7 = this.f11332b;
        if (j6 < j7) {
            this.f11331a = j7;
            A aB = A.b();
            do {
                j_e.f(aB.f(this.f11333c, this.f11334d));
                j6++;
            } while (j6 < j7);
        }
    }

    @Override // e.j$J
    public final int characteristics() {
        return 17728;
    }

    @Override // e.j$J
    public final long estimateSize() {
        return this.f11332b - this.f11331a;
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
    public final boolean p(j$E j_e) {
        j_e.getClass();
        long j6 = this.f11331a;
        if (j6 >= this.f11332b) {
            return false;
        }
        j_e.f(A.b().f(this.f11333c, this.f11334d));
        this.f11331a = j6 + 1;
        return true;
    }

    @Override // e.j$J
    public final /* synthetic */ boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        return AbstractC0227j$a.s(this, interfaceC0257j$e);
    }
}
