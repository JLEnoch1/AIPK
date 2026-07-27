package defpackage;

import defpackage.sd3;

/* JADX INFO: loaded from: classes3.dex */
public final class ep3 implements ps0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ps0 f20540b;

    class a implements sd3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ sd3 f20541a;

        a(sd3 sd3Var) {
            this.f20541a = sd3Var;
        }

        @Override // defpackage.sd3
        public sd3.a f(long j) {
            sd3.a aVarF = this.f20541a.f(j);
            ud3 ud3Var = aVarF.f26159a;
            ud3 ud3Var2 = new ud3(ud3Var.f26769a, ud3Var.f26770b + ep3.this.f20539a);
            ud3 ud3Var3 = aVarF.f26160b;
            return new sd3.a(ud3Var2, new ud3(ud3Var3.f26769a, ud3Var3.f26770b + ep3.this.f20539a));
        }

        @Override // defpackage.sd3
        public boolean h() {
            return this.f20541a.h();
        }

        @Override // defpackage.sd3
        public long i() {
            return this.f20541a.i();
        }
    }

    public ep3(long j, ps0 ps0Var) {
        this.f20539a = j;
        this.f20540b = ps0Var;
    }

    @Override // defpackage.ps0
    public cz3 f(int i, int i2) {
        return this.f20540b.f(i, i2);
    }

    @Override // defpackage.ps0
    public void p(sd3 sd3Var) {
        this.f20540b.p(new a(sd3Var));
    }

    @Override // defpackage.ps0
    public void s() {
        this.f20540b.s();
    }
}
