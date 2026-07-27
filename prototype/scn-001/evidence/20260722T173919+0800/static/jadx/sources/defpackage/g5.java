package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class g5 implements b13<io0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b13<io0> f21451a;

    private static class b extends oh0<io0, io0> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.pk
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(io0 io0Var, int i) {
            if (io0Var == null) {
                o().b(null, i);
                return;
            }
            if (!io0.S(io0Var)) {
                io0Var.V();
            }
            o().b(io0Var, i);
        }

        private b(w20<io0> w20Var) {
            super(w20Var);
        }
    }

    public g5(b13<io0> b13Var) {
        this.f21451a = b13Var;
    }

    @Override // defpackage.b13
    public void a(w20<io0> w20Var, c13 c13Var) {
        this.f21451a.a(new b(w20Var), c13Var);
    }
}
