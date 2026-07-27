package g;

import f.InterfaceC0257j$e;

/* JADX INFO: loaded from: classes2.dex */
final class j$W2 extends j$X2 implements InterfaceC0257j$e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f10307b = new Object[128];

    j$W2() {
    }

    @Override // f.InterfaceC0257j$e
    public final void j(Object obj) {
        int i6 = this.f10309a;
        this.f10309a = i6 + 1;
        this.f10307b[i6] = obj;
    }
}
