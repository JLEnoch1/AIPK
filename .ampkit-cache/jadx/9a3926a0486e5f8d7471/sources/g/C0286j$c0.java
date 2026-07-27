package g;

/* JADX INFO: renamed from: g.j$c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0286j$c0 implements f.j$E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0284j$b2 f10335b;

    public /* synthetic */ C0286j$c0(int i6, InterfaceC0284j$b2 interfaceC0284j$b2) {
        this.f10334a = i6;
        this.f10335b = interfaceC0284j$b2;
    }

    @Override // f.j$E
    public final void f(long j6) {
        int i6 = this.f10334a;
        InterfaceC0284j$b2 interfaceC0284j$b2 = this.f10335b;
        switch (i6) {
            case 0:
                interfaceC0284j$b2.f(j6);
                break;
            default:
                ((C0290j$d0) interfaceC0284j$b2).f10306a.f(j6);
                break;
        }
    }
}
