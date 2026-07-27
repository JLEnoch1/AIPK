package e;

import f.InterfaceC0257j$e;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class j$K implements Iterator, InterfaceC0257j$e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f9448a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f9449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ j$J f9450c;

    j$K(j$J j_j) {
        this.f9450c = j_j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f9448a) {
            this.f9450c.r(this);
        }
        return this.f9448a;
    }

    @Override // f.InterfaceC0257j$e
    public final void j(Object obj) {
        this.f9448a = true;
        this.f9449b = obj;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f9448a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f9448a = false;
        return this.f9449b;
    }
}
