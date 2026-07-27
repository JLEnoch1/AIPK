package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class pw3<T> implements b13<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b13<T> f25359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final qw3 f25360b;

    class a extends hp3<T> {
        final /* synthetic */ f13 f;
        final /* synthetic */ String g;
        final /* synthetic */ w20 h;
        final /* synthetic */ c13 i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(w20 w20Var, f13 f13Var, String str, String str2, f13 f13Var2, String str3, w20 w20Var2, c13 c13Var) {
            super(w20Var, f13Var, str, str2);
            this.f = f13Var2;
            this.g = str3;
            this.h = w20Var2;
            this.i = c13Var;
        }

        @Override // defpackage.ip3
        protected void b(T t) {
        }

        @Override // defpackage.ip3
        protected T c() throws Exception {
            return null;
        }

        @Override // defpackage.hp3, defpackage.ip3
        protected void f(T t) {
            this.f.e(this.g, "BackgroundThreadHandoffProducer", null);
            pw3.this.f25359a.a(this.h, this.i);
        }
    }

    class b extends dl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ hp3 f25361a;

        b(hp3 hp3Var) {
            this.f25361a = hp3Var;
        }

        @Override // defpackage.d13
        public void b() {
            this.f25361a.a();
            pw3.this.f25360b.b(this.f25361a);
        }
    }

    public pw3(b13<T> b13Var, qw3 qw3Var) {
        this.f25359a = (b13) kz2.g(b13Var);
        this.f25360b = qw3Var;
    }

    @Override // defpackage.b13
    public void a(w20<T> w20Var, c13 c13Var) {
        f13 f13VarE = c13Var.e();
        String id = c13Var.getId();
        a aVar = new a(w20Var, f13VarE, "BackgroundThreadHandoffProducer", id, f13VarE, id, w20Var, c13Var);
        c13Var.g(new b(aVar));
        this.f25360b.a(aVar);
    }
}
