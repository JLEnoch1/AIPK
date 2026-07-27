package g;

import f.C0275j$w;

/* JADX INFO: renamed from: g.j$l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0322j$l0 extends AbstractC0334j$o0 implements j$Z1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ EnumC0338j$p0 f10406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C0275j$w f10407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0322j$l0(C0275j$w c0275j$w, EnumC0338j$p0 enumC0338j$p0) {
        super(enumC0338j$p0);
        this.f10406c = enumC0338j$p0;
        this.f10407d = c0275j$w;
    }

    @Override // g.AbstractC0334j$o0, g.InterfaceC0284j$b2
    public final void e(int i6) {
        if (this.f10433a) {
            return;
        }
        boolean zTest = this.f10407d.f9931a.test(i6);
        EnumC0338j$p0 enumC0338j$p0 = this.f10406c;
        if (zTest == enumC0338j$p0.f10444a) {
            this.f10433a = true;
            this.f10434b = enumC0338j$p0.f10445b;
        }
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ void s(Object obj) {
        m((Integer) obj);
    }

    @Override // g.j$Z1
    public final /* synthetic */ void m(Integer num) {
        AbstractC0350j$s0.o(this, num);
    }
}
