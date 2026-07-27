package g;

import f.InterfaceC0272j$t;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j$R implements InterfaceC0272j$t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0284j$b2 f10283b;

    public /* synthetic */ j$R(int i6, InterfaceC0284j$b2 interfaceC0284j$b2) {
        this.f10282a = i6;
        this.f10283b = interfaceC0284j$b2;
    }

    @Override // f.InterfaceC0272j$t
    public final void e(int i6) {
        int i7 = this.f10282a;
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10283b;
        switch (i7) {
            case 0:
                interfaceC0284j$b2.e(i6);
                break;
            default:
                ((j$T) interfaceC0284j$b2).f10302a.e(i6);
                break;
        }
    }
}
