package g;

import java.util.Comparator;

/* JADX INFO: renamed from: g.j$o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0336j$o2 extends j$X1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Comparator f10435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f10436c;

    AbstractC0336j$o2(InterfaceC0284j$b2 interfaceC0284j$b2, Comparator comparator) {
        super(interfaceC0284j$b2);
        this.f10435b = comparator;
    }

    @Override // g.j$X1, g.InterfaceC0284j$b2
    public final boolean o() {
        this.f10436c = true;
        return false;
    }
}
