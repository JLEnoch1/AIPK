package defpackage;

import anetwork.channel.util.RequestConstant;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: loaded from: classes3.dex */
public class ny2 implements b13<yx<vx>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t62<xr, vx> f24683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bs f24684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b13<yx<vx>> f24685c;

    public static class a extends oh0<yx<vx>, yx<vx>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final xr f24686c;
        private final boolean d;
        private final t62<xr, vx> e;
        private final boolean f;

        public a(w20<yx<vx>> w20Var, xr xrVar, boolean z, t62<xr, vx> t62Var, boolean z2) {
            super(w20Var);
            this.f24686c = xrVar;
            this.d = z;
            this.e = t62Var;
            this.f = z2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.pk
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(yx<vx> yxVar, int i) {
            if (yxVar == null) {
                if (pk.d(i)) {
                    o().b(null, i);
                }
            } else if (!pk.e(i) || this.d) {
                yx<vx> yxVarA = this.f ? this.e.a(this.f24686c, yxVar) : null;
                try {
                    o().c(1.0f);
                    w20<yx<vx>> w20VarO = o();
                    if (yxVarA != null) {
                        yxVar = yxVarA;
                    }
                    w20VarO.b(yxVar, i);
                } finally {
                    yx.w(yxVarA);
                }
            }
        }
    }

    public ny2(t62<xr, vx> t62Var, bs bsVar, b13<yx<vx>> b13Var) {
        this.f24683a = t62Var;
        this.f24684b = bsVar;
        this.f24685c = b13Var;
    }

    @Override // defpackage.b13
    public void a(w20<yx<vx>> w20Var, c13 c13Var) {
        f13 f13VarE = c13Var.e();
        String id = c13Var.getId();
        ImageRequest imageRequestC = c13Var.c();
        Object objA = c13Var.a();
        oy2 oy2VarF = imageRequestC.f();
        if (oy2VarF == null || oy2VarF.c() == null) {
            this.f24685c.a(w20Var, c13Var);
            return;
        }
        f13VarE.b(id, b());
        xr xrVarC = this.f24684b.c(imageRequestC, objA);
        yx<vx> yxVar = this.f24683a.get(xrVarC);
        if (yxVar == null) {
            a aVar = new a(w20Var, xrVarC, oy2VarF instanceof b63, this.f24683a, c13Var.c().s());
            f13VarE.e(id, b(), f13VarE.d(id) ? ImmutableMap.of("cached_value_found", RequestConstant.FALSE) : null);
            this.f24685c.a(aVar, c13Var);
        } else {
            f13VarE.e(id, b(), f13VarE.d(id) ? ImmutableMap.of("cached_value_found", RequestConstant.TRUE) : null);
            f13VarE.h(id, "PostprocessedBitmapMemoryCacheProducer", true);
            w20Var.c(1.0f);
            w20Var.b(yxVar, 1);
            yxVar.close();
        }
    }

    protected String b() {
        return "PostprocessedBitmapMemoryCacheProducer";
    }
}
