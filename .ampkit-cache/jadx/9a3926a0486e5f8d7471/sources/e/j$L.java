package e;

import f.InterfaceC0257j$e;
import f.InterfaceC0272j$t;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class j$L implements InterfaceC0248j$v, InterfaceC0272j$t, InterfaceC0236j$j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f9451a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f9452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ j$D f9453c;

    j$L(j$D j_d) {
        this.f9453c = j_d;
    }

    @Override // e.InterfaceC0236j$j
    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        if (interfaceC0257j$e instanceof InterfaceC0272j$t) {
            c((InterfaceC0272j$t) interfaceC0257j$e);
            return;
        }
        interfaceC0257j$e.getClass();
        if (j$Z.f9485a) {
            j$Z.a(j$L.class, "{0} calling PrimitiveIterator.OfInt.forEachRemainingInt(action::accept)");
            throw null;
        }
        c(new C0246j$t(interfaceC0257j$e));
    }

    public final void c(InterfaceC0272j$t interfaceC0272j$t) {
        interfaceC0272j$t.getClass();
        while (hasNext()) {
            interfaceC0272j$t.e(nextInt());
        }
    }

    @Override // f.InterfaceC0272j$t
    public final void e(int i6) {
        this.f9451a = true;
        this.f9452b = i6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f9451a) {
            this.f9453c.g(this);
        }
        return this.f9451a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!j$Z.f9485a) {
            return Integer.valueOf(nextInt());
        }
        j$Z.a(j$L.class, "{0} calling PrimitiveIterator.OfInt.nextInt()");
        throw null;
    }

    public final int nextInt() {
        if (!this.f9451a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f9451a = false;
        return this.f9452b;
    }
}
