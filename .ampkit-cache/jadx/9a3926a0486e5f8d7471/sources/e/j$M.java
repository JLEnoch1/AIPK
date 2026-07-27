package e;

import f.InterfaceC0257j$e;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class j$M implements InterfaceC0251j$y, f.j$E, InterfaceC0236j$j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f9454a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f9455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ j$F f9456c;

    j$M(j$F j_f) {
        this.f9456c = j_f;
    }

    @Override // e.InterfaceC0236j$j
    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        if (interfaceC0257j$e instanceof f.j$E) {
            c((f.j$E) interfaceC0257j$e);
            return;
        }
        interfaceC0257j$e.getClass();
        if (j$Z.f9485a) {
            j$Z.a(j$M.class, "{0} calling PrimitiveIterator.OfLong.forEachRemainingLong(action::accept)");
            throw null;
        }
        c(new C0249j$w(interfaceC0257j$e));
    }

    public final void c(f.j$E j_e) {
        j_e.getClass();
        while (hasNext()) {
            j_e.f(nextLong());
        }
    }

    @Override // f.j$E
    public final void f(long j6) {
        this.f9454a = true;
        this.f9455b = j6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f9454a) {
            this.f9456c.p(this);
        }
        return this.f9454a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!j$Z.f9485a) {
            return Long.valueOf(nextLong());
        }
        j$Z.a(j$M.class, "{0} calling PrimitiveIterator.OfLong.nextLong()");
        throw null;
    }

    public final long nextLong() {
        if (!this.f9454a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f9454a = false;
        return this.f9455b;
    }
}
