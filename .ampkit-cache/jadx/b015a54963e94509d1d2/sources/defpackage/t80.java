package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t80 {

    class a implements n80 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l80 f26415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u80 f26416b;

        a(u80 u80Var, l80 l80Var) {
            this.f26416b = u80Var;
            this.f26415a = l80Var;
        }

        @Override // defpackage.n80
        public int a() {
            return this.f26415a.f23844c;
        }

        @Override // defpackage.n80
        public boolean b() {
            return this.f26415a.E();
        }
    }

    public static void a(u80 u80Var, l80 l80Var, Runnable runnable) {
        u80Var.a(new q80(l80Var == null ? null : new a(u80Var, l80Var), runnable));
    }

    public static u80 b(String str, int i, int i2) {
        return i == 1 ? new dm3(str, i2) : new w80(str, i, i2);
    }
}
