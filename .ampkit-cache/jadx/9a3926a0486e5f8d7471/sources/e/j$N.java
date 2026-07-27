package e;

import f.InterfaceC0257j$e;
import f.InterfaceC0261j$i;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class j$N implements InterfaceC0245j$s, InterfaceC0261j$i, InterfaceC0236j$j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f9457a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f9458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ j$B f9459c;

    j$N(j$B j_b) {
        this.f9459c = j_b;
    }

    @Override // e.InterfaceC0236j$j
    public final /* synthetic */ void b(InterfaceC0257j$e interfaceC0257j$e) {
        AbstractC0227j$a.a(this, interfaceC0257j$e);
    }

    public final void c(InterfaceC0261j$i interfaceC0261j$i) {
        interfaceC0261j$i.getClass();
        while (hasNext()) {
            interfaceC0261j$i.d(nextDouble());
        }
    }

    @Override // f.InterfaceC0261j$i
    public final void d(double d6) {
        this.f9457a = true;
        this.f9458b = d6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f9457a) {
            this.f9459c.p(this);
        }
        return this.f9457a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!j$Z.f9485a) {
            return Double.valueOf(nextDouble());
        }
        j$Z.a(j$N.class, "{0} calling PrimitiveIterator.OfDouble.nextLong()");
        throw null;
    }

    public final double nextDouble() {
        if (!this.f9457a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f9457a = false;
        return this.f9458b;
    }
}
