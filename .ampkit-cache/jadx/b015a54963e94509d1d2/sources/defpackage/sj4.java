package defpackage;

import freemarker.core.c;
import freemarker.template.Version;

/* JADX INFO: loaded from: classes5.dex */
public final class sj4 implements fq2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ap2 f26238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f26239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final fq2 f26240c;

    public sj4(fq2 fq2Var, ap2 ap2Var, Integer num) {
        this.f26238a = ap2Var;
        this.f26239b = num;
        this.f26240c = fq2Var;
    }

    @Override // defpackage.fq2
    public ap2 f() {
        ap2 ap2Var = this.f26238a;
        return ap2Var != null ? ap2Var : this.f26240c.f();
    }

    @Override // defpackage.fq2
    public boolean g() {
        return false;
    }

    @Override // defpackage.fq2
    public boolean h() {
        return this.f26240c.h();
    }

    @Override // defpackage.fq2
    public int i() {
        return this.f26240c.i();
    }

    @Override // defpackage.fq2
    public boolean k() {
        return this.f26240c.k();
    }

    @Override // defpackage.fq2
    public int l() {
        Integer num = this.f26239b;
        return num != null ? num.intValue() : this.f26240c.l();
    }

    @Override // defpackage.fq2
    public Version n() {
        return this.f26240c.n();
    }

    @Override // defpackage.fq2
    public int o() {
        return this.f26240c.o();
    }

    @Override // defpackage.fq2
    public int p() {
        return this.f26240c.p();
    }

    @Override // defpackage.fq2
    public c q() {
        return this.f26240c.q();
    }

    @Override // defpackage.fq2
    public int s() {
        return this.f26240c.s();
    }
}
