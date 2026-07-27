package defpackage;

import anetwork.channel.util.RequestConstant;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: loaded from: classes3.dex */
public class ko0 implements b13<io0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t62<xr, PooledByteBuffer> f23418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bs f23419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b13<io0> f23420c;

    private static class a extends oh0<io0, io0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final t62<xr, PooledByteBuffer> f23421c;
        private final xr d;
        private final boolean e;

        public a(w20<io0> w20Var, t62<xr, PooledByteBuffer> t62Var, xr xrVar, boolean z) {
            super(w20Var);
            this.f23421c = t62Var;
            this.d = xrVar;
            this.e = z;
        }

        @Override // defpackage.pk
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(io0 io0Var, int i) {
            boolean zD;
            try {
                if (z21.d()) {
                    z21.a("EncodedMemoryCacheProducer#onNewResultImpl");
                }
                if (!pk.e(i) && io0Var != null && !pk.l(i, 10) && io0Var.H() != si1.f26209c) {
                    yx<PooledByteBuffer> yxVarW = io0Var.w();
                    if (yxVarW != null) {
                        try {
                            yx<PooledByteBuffer> yxVarA = this.e ? this.f23421c.a(this.d, yxVarW) : null;
                            if (yxVarA != null) {
                                try {
                                    io0 io0Var2 = new io0(yxVarA);
                                    io0Var2.r(io0Var);
                                    try {
                                        o().c(1.0f);
                                        o().b(io0Var2, i);
                                        if (z21.d()) {
                                            z21.b();
                                            return;
                                        }
                                        return;
                                    } finally {
                                        io0.q(io0Var2);
                                    }
                                } finally {
                                    yx.w(yxVarA);
                                }
                            }
                        } finally {
                            yx.w(yxVarW);
                        }
                    }
                    o().b(io0Var, i);
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                o().b(io0Var, i);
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

    public ko0(t62<xr, PooledByteBuffer> t62Var, bs bsVar, b13<io0> b13Var) {
        this.f23418a = t62Var;
        this.f23419b = bsVar;
        this.f23420c = b13Var;
    }

    @Override // defpackage.b13
    public void a(w20<io0> w20Var, c13 c13Var) {
        boolean zD;
        try {
            if (z21.d()) {
                z21.a("EncodedMemoryCacheProducer#produceResults");
            }
            String id = c13Var.getId();
            f13 f13VarE = c13Var.e();
            f13VarE.b(id, "EncodedMemoryCacheProducer");
            xr xrVarD = this.f23419b.d(c13Var.c(), c13Var.a());
            yx<PooledByteBuffer> yxVar = this.f23418a.get(xrVarD);
            try {
                if (yxVar != null) {
                    io0 io0Var = new io0(yxVar);
                    try {
                        f13VarE.e(id, "EncodedMemoryCacheProducer", f13VarE.d(id) ? ImmutableMap.of("cached_value_found", RequestConstant.TRUE) : null);
                        f13VarE.h(id, "EncodedMemoryCacheProducer", true);
                        w20Var.c(1.0f);
                        w20Var.b(io0Var, 1);
                        if (zD) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        io0.q(io0Var);
                    }
                }
                if (c13Var.f().getValue() >= ImageRequest.RequestLevel.ENCODED_MEMORY_CACHE.getValue()) {
                    f13VarE.e(id, "EncodedMemoryCacheProducer", f13VarE.d(id) ? ImmutableMap.of("cached_value_found", RequestConstant.FALSE) : null);
                    f13VarE.h(id, "EncodedMemoryCacheProducer", false);
                    w20Var.b(null, 1);
                    if (z21.d()) {
                        z21.b();
                        return;
                    }
                    return;
                }
                a aVar = new a(w20Var, this.f23418a, xrVarD, c13Var.c().s());
                f13VarE.e(id, "EncodedMemoryCacheProducer", f13VarE.d(id) ? ImmutableMap.of("cached_value_found", RequestConstant.FALSE) : null);
                this.f23420c.a(aVar, c13Var);
                if (z21.d()) {
                    z21.b();
                }
            } finally {
                yx.w(yxVar);
            }
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }
}
