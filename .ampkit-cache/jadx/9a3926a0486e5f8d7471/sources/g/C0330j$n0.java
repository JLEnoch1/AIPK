package g;

import f.C0264j$l;

/* JADX INFO: renamed from: g.j$n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0330j$n0 extends AbstractC0334j$o0 implements j$Y1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ EnumC0338j$p0 f10425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C0264j$l f10426d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0330j$n0(C0264j$l c0264j$l, EnumC0338j$p0 enumC0338j$p0) {
        super(enumC0338j$p0);
        this.f10425c = enumC0338j$p0;
        this.f10426d = c0264j$l;
    }

    @Override // g.AbstractC0334j$o0, g.InterfaceC0284j$b2
    public final void d(double d6) {
        if (this.f10433a) {
            return;
        }
        boolean zTest = this.f10426d.f9924a.test(d6);
        EnumC0338j$p0 enumC0338j$p0 = this.f10425c;
        if (zTest == enumC0338j$p0.f10444a) {
            this.f10433a = true;
            this.f10434b = enumC0338j$p0.f10445b;
        }
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ void s(Object obj) {
        s((Double) obj);
    }

    @Override // g.j$Y1
    public final /* synthetic */ void s(Double d6) {
        AbstractC0350j$s0.m(this, d6);
    }
}
