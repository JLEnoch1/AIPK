package defpackage;

import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: loaded from: classes3.dex */
public class si0 implements b13<io0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final eq f26205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final eq f26206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bs f26207c;
    private final b13<io0> d;

    private static class b extends oh0<io0, io0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c13 f26208c;
        private final eq d;
        private final eq e;
        private final bs f;

        @Override // defpackage.pk
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(io0 io0Var, int i) {
            if (pk.e(i) || io0Var == null || pk.l(i, 10) || io0Var.H() == si1.f26209c) {
                o().b(io0Var, i);
                return;
            }
            ImageRequest imageRequestC = this.f26208c.c();
            xr xrVarD = this.f.d(imageRequestC, this.f26208c.a());
            if (imageRequestC.b() == ImageRequest.CacheChoice.SMALL) {
                this.e.k(xrVarD, io0Var);
            } else {
                this.d.k(xrVarD, io0Var);
            }
            o().b(io0Var, i);
        }

        private b(w20<io0> w20Var, c13 c13Var, eq eqVar, eq eqVar2, bs bsVar) {
            super(w20Var);
            this.f26208c = c13Var;
            this.d = eqVar;
            this.e = eqVar2;
            this.f = bsVar;
        }
    }

    public si0(eq eqVar, eq eqVar2, bs bsVar, b13<io0> b13Var) {
        this.f26205a = eqVar;
        this.f26206b = eqVar2;
        this.f26207c = bsVar;
        this.d = b13Var;
    }

    private void b(w20<io0> w20Var, c13 c13Var) {
        if (c13Var.f().getValue() >= ImageRequest.RequestLevel.DISK_CACHE.getValue()) {
            w20Var.b(null, 1);
            return;
        }
        if (c13Var.c().r()) {
            w20Var = new b(w20Var, c13Var, this.f26205a, this.f26206b, this.f26207c);
        }
        this.d.a(w20Var, c13Var);
    }

    @Override // defpackage.b13
    public void a(w20<io0> w20Var, c13 c13Var) {
        b(w20Var, c13Var);
    }
}
