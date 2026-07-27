package defpackage;

import anetwork.channel.util.RequestConstant;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: loaded from: classes3.dex */
public class wn implements b13<yx<vx>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t62<xr, vx> f27501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bs f27502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b13<yx<vx>> f27503c;

    class a extends oh0<yx<vx>, yx<vx>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ xr f27504c;
        final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(w20 w20Var, xr xrVar, boolean z) {
            super(w20Var);
            this.f27504c = xrVar;
            this.d = z;
        }

        @Override // defpackage.pk
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(yx<vx> yxVar, int i) {
            yx<vx> yxVar2;
            boolean zD;
            try {
                if (z21.d()) {
                    z21.a("BitmapMemoryCacheProducer#onNewResultImpl");
                }
                boolean zD2 = pk.d(i);
                if (yxVar == null) {
                    if (zD2) {
                        o().b(null, i);
                    }
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                if (!yxVar.A().w() && !pk.m(i, 8)) {
                    if (!zD2 && (yxVar2 = wn.this.f27501a.get(this.f27504c)) != null) {
                        try {
                            b33 b33VarH = yxVar.A().h();
                            b33 b33VarH2 = yxVar2.A().h();
                            if (b33VarH2.a() || b33VarH2.c() >= b33VarH.c()) {
                                o().b(yxVar2, i);
                                if (z21.d()) {
                                    z21.b();
                                    return;
                                }
                                return;
                            }
                        } finally {
                            yx.w(yxVar2);
                        }
                    }
                    yx<vx> yxVarA = this.d ? wn.this.f27501a.a(this.f27504c, yxVar) : null;
                    if (zD2) {
                        try {
                            o().c(1.0f);
                        } finally {
                            yx.w(yxVarA);
                        }
                    }
                    w20<yx<vx>> w20VarO = o();
                    if (yxVarA != null) {
                        yxVar = yxVarA;
                    }
                    w20VarO.b(yxVar, i);
                    if (z21.d()) {
                        z21.b();
                        return;
                    }
                    return;
                }
                o().b(yxVar, i);
                if (z21.d()) {
                    z21.b();
                }
            } finally {
                if (z21.d()) {
                    z21.b();
                }
            }
        }
    }

    public wn(t62<xr, vx> t62Var, bs bsVar, b13<yx<vx>> b13Var) {
        this.f27501a = t62Var;
        this.f27502b = bsVar;
        this.f27503c = b13Var;
    }

    @Override // defpackage.b13
    public void a(w20<yx<vx>> w20Var, c13 c13Var) {
        boolean zD;
        try {
            if (z21.d()) {
                z21.a("BitmapMemoryCacheProducer#produceResults");
            }
            f13 f13VarE = c13Var.e();
            String id = c13Var.getId();
            f13VarE.b(id, c());
            xr xrVarA = this.f27502b.a(c13Var.c(), c13Var.a());
            yx<vx> yxVar = this.f27501a.get(xrVarA);
            if (yxVar != null) {
                boolean zA = yxVar.A().h().a();
                if (zA) {
                    f13VarE.e(id, c(), f13VarE.d(id) ? ImmutableMap.of("cached_value_found", RequestConstant.TRUE) : null);
                    f13VarE.h(id, c(), true);
                    w20Var.c(1.0f);
                }
                w20Var.b(yxVar, pk.k(zA));
                yxVar.close();
                if (zA) {
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            if (c13Var.f().getValue() >= ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE.getValue()) {
                f13VarE.e(id, c(), f13VarE.d(id) ? ImmutableMap.of("cached_value_found", RequestConstant.FALSE) : null);
                f13VarE.h(id, c(), false);
                w20Var.b(null, 1);
                if (z21.d()) {
                    z21.b();
                    return;
                }
                return;
            }
            w20<yx<vx>> w20VarD = d(w20Var, xrVarA, c13Var.c().s());
            f13VarE.e(id, c(), f13VarE.d(id) ? ImmutableMap.of("cached_value_found", RequestConstant.FALSE) : null);
            if (z21.d()) {
                z21.a("mInputProducer.produceResult");
            }
            this.f27503c.a(w20VarD, c13Var);
            if (z21.d()) {
                z21.b();
            }
            if (z21.d()) {
                z21.b();
            }
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    protected String c() {
        return "BitmapMemoryCacheProducer";
    }

    protected w20<yx<vx>> d(w20<yx<vx>> w20Var, xr xrVar, boolean z) {
        return new a(w20Var, xrVar, z);
    }
}
