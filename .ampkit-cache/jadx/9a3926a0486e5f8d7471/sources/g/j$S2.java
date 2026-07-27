package g;

import f.InterfaceC0261j$i;

/* JADX INFO: loaded from: classes2.dex */
final class j$S2 extends j$V2 implements InterfaceC0261j$i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final double[] f10294c = new double[128];

    j$S2() {
    }

    @Override // g.j$V2
    final void b(Object obj, long j6) {
        InterfaceC0261j$i interfaceC0261j$i = (InterfaceC0261j$i) obj;
        for (int i6 = 0; i6 < j6; i6++) {
            interfaceC0261j$i.d(this.f10294c[i6]);
        }
    }

    @Override // f.InterfaceC0261j$i
    public final void d(double d6) {
        int i6 = this.f10303b;
        this.f10303b = i6 + 1;
        this.f10294c[i6] = d6;
    }
}
