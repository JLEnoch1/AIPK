package g;

/* JADX INFO: renamed from: g.j$m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0326j$m0 extends AbstractC0334j$o0 implements InterfaceC0279j$a2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ EnumC0338j$p0 f10412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ f.j$H f10413d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0326j$m0(f.j$H j_h, EnumC0338j$p0 enumC0338j$p0) {
        super(enumC0338j$p0);
        this.f10412c = enumC0338j$p0;
        this.f10413d = j_h;
    }

    @Override // g.AbstractC0334j$o0, g.InterfaceC0284j$b2
    public final void f(long j6) {
        if (this.f10433a) {
            return;
        }
        boolean zTest = this.f10413d.f9907a.test(j6);
        EnumC0338j$p0 enumC0338j$p0 = this.f10412c;
        if (zTest == enumC0338j$p0.f10444a) {
            this.f10433a = true;
            this.f10434b = enumC0338j$p0.f10445b;
        }
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ void s(Object obj) {
        q((Long) obj);
    }

    @Override // g.InterfaceC0279j$a2
    public final /* synthetic */ void q(Long l6) {
        AbstractC0350j$s0.q(this, l6);
    }
}
