package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class sn {

    static class a implements v62<xr> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ uh1 f26274a;

        a(uh1 uh1Var) {
            this.f26274a = uh1Var;
        }

        @Override // defpackage.v62
        public void b() {
            this.f26274a.e();
        }

        @Override // defpackage.v62
        public void c() {
            this.f26274a.h();
        }

        @Override // defpackage.v62
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(xr xrVar) {
            this.f26274a.f(xrVar);
        }
    }

    public static yl1<xr, vx> a(j50<xr, vx> j50Var, uh1 uh1Var) {
        uh1Var.g(j50Var);
        return new yl1<>(j50Var, new a(uh1Var));
    }
}
