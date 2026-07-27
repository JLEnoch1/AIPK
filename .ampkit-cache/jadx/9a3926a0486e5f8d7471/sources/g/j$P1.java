package g;

import j$.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
final class j$P1 extends j$S1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f10250t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ Function f10251u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j$P1(j$T1 j_t1, int i6, Function function, int i7) {
        super(j_t1, i6);
        this.f10250t = i7;
        this.f10251u = function;
    }

    @Override // g.AbstractC0285j$c
    final InterfaceC0284j$b2 H0(int i6, InterfaceC0284j$b2 interfaceC0284j$b2) {
        switch (this.f10250t) {
            case 0:
                return new j$N1(this, interfaceC0284j$b2, 2);
            default:
                return new j$N1(this, interfaceC0284j$b2, 6);
        }
    }
}
