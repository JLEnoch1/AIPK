package g;

import f.InterfaceC0270j$r;

/* JADX INFO: loaded from: classes2.dex */
final class j$D1 extends AbstractC0350j$s0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ InterfaceC0270j$r f10183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f10184i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j$D1(InterfaceC0270j$r interfaceC0270j$r, int i6) {
        super(2);
        this.f10183h = interfaceC0270j$r;
        this.f10184i = i6;
    }

    @Override // g.AbstractC0350j$s0
    public final j$K1 q0() {
        return new j$E1(this.f10184i, this.f10183h);
    }
}
