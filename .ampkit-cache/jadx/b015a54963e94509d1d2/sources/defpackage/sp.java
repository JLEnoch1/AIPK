package defpackage;

import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: loaded from: classes3.dex */
public class sp implements b13<io0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b13<io0> f26282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b13<io0> f26283b;

    private class b extends oh0<io0, io0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c13 f26284c;

        @Override // defpackage.oh0, defpackage.pk
        protected void g(Throwable th) {
            sp.this.f26283b.a(o(), this.f26284c);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.pk
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(io0 io0Var, int i) {
            ImageRequest imageRequestC = this.f26284c.c();
            boolean zD = pk.d(i);
            imageRequestC.l();
            boolean zC = hx3.c(io0Var, null);
            if (io0Var != null && (zC || imageRequestC.d())) {
                if (zD && zC) {
                    o().b(io0Var, i);
                } else {
                    o().b(io0Var, pk.n(i, 1));
                }
            }
            if (!zD || zC) {
                return;
            }
            io0.q(io0Var);
            sp.this.f26283b.a(o(), this.f26284c);
        }

        private b(w20<io0> w20Var, c13 c13Var) {
            super(w20Var);
            this.f26284c = c13Var;
        }
    }

    public sp(b13<io0> b13Var, b13<io0> b13Var2) {
        this.f26282a = b13Var;
        this.f26283b = b13Var2;
    }

    @Override // defpackage.b13
    public void a(w20<io0> w20Var, c13 c13Var) {
        this.f26282a.a(new b(w20Var, c13Var), c13Var);
    }
}
