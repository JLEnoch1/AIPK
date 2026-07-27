package com.facebook.imagepipeline.producers;

import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.util.TriState;
import com.facebook.imagepipeline.producers.JobScheduler;
import com.facebook.imagepipeline.request.ImageRequest;
import defpackage.b13;
import defpackage.b73;
import defpackage.c13;
import defpackage.dk1;
import defpackage.dl;
import defpackage.dy2;
import defpackage.ek1;
import defpackage.fk1;
import defpackage.fy2;
import defpackage.io0;
import defpackage.jf0;
import defpackage.kz2;
import defpackage.n93;
import defpackage.nq1;
import defpackage.oh0;
import defpackage.pk;
import defpackage.w20;
import defpackage.yx;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class b implements b13<io0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f9113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dy2 f9114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b13<io0> f9115c;
    private final boolean d;
    private final fk1 e;

    private class a extends oh0<io0, io0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f9116c;
        private final fk1 d;
        private final c13 e;
        private boolean f;
        private final JobScheduler g;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.b$a$a, reason: collision with other inner class name */
        class C0415a implements JobScheduler.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f9117a;

            C0415a(b bVar) {
                this.f9117a = bVar;
            }

            @Override // com.facebook.imagepipeline.producers.JobScheduler.d
            public void a(io0 io0Var, int i) {
                a aVar = a.this;
                aVar.v(io0Var, i, (ek1) kz2.g(aVar.d.a(io0Var.H(), a.this.f9116c)));
            }
        }

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.b$a$b, reason: collision with other inner class name */
        class C0416b extends dl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f9119a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ w20 f9120b;

            C0416b(b bVar, w20 w20Var) {
                this.f9119a = bVar;
                this.f9120b = w20Var;
            }

            @Override // defpackage.dl, defpackage.d13
            public void a() {
                if (a.this.e.b()) {
                    a.this.g.h();
                }
            }

            @Override // defpackage.d13
            public void b() {
                a.this.g.c();
                a.this.f = true;
                this.f9120b.a();
            }
        }

        a(w20<io0> w20Var, c13 c13Var, boolean z, fk1 fk1Var) {
            super(w20Var);
            this.f = false;
            this.e = c13Var;
            this.f9116c = z;
            this.d = fk1Var;
            this.g = new JobScheduler(b.this.f9113a, new C0415a(b.this), 100);
            c13Var.g(new C0416b(b.this, w20Var));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v(io0 io0Var, int i, ek1 ek1Var) {
            this.e.e().b(this.e.getId(), "ResizeAndRotateProducer");
            ImageRequest imageRequestC = this.e.c();
            fy2 fy2VarC = b.this.f9114b.c();
            try {
                n93 n93VarM = imageRequestC.m();
                imageRequestC.l();
                dk1 dk1VarC = ek1Var.c(io0Var, fy2VarC, n93VarM, null, null, 85);
                if (dk1VarC.a() == 2) {
                    throw new RuntimeException("Error while transcoding the image");
                }
                imageRequestC.l();
                Map<String, String> mapW = w(io0Var, null, dk1VarC, ek1Var.getIdentifier());
                yx yxVarH = yx.H(fy2VarC.h());
                try {
                    io0 io0Var2 = new io0((yx<PooledByteBuffer>) yxVarH);
                    io0Var2.v0(jf0.f23052a);
                    try {
                        io0Var2.V();
                        this.e.e().e(this.e.getId(), "ResizeAndRotateProducer", mapW);
                        if (dk1VarC.a() != 1) {
                            i |= 16;
                        }
                        o().b(io0Var2, i);
                    } finally {
                        io0.q(io0Var2);
                    }
                } finally {
                    yx.w(yxVarH);
                }
            } catch (Exception e) {
                this.e.e().f(this.e.getId(), "ResizeAndRotateProducer", e, null);
                if (pk.d(i)) {
                    o().onFailure(e);
                }
            } finally {
                fy2VarC.close();
            }
        }

        private Map<String, String> w(io0 io0Var, @Nullable b73 b73Var, @Nullable dk1 dk1Var, @Nullable String str) {
            if (!this.e.e().d(this.e.getId())) {
                return null;
            }
            String str2 = io0Var.getWidth() + "x" + io0Var.getHeight();
            HashMap map = new HashMap();
            map.put("Image format", String.valueOf(io0Var.H()));
            map.put("Original size", str2);
            map.put("Requested size", "Unspecified");
            map.put("queueTime", String.valueOf(this.g.f()));
            map.put("Transcoder id", str);
            map.put("Transcoding result", String.valueOf(dk1Var));
            return ImmutableMap.copyOf((Map) map);
        }

        private io0 x(io0 io0Var) {
            io0 io0VarM = io0.m(io0Var);
            io0Var.close();
            return io0VarM;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.pk
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void h(@Nullable io0 io0Var, int i) {
            if (this.f) {
                return;
            }
            boolean zD = pk.d(i);
            if (io0Var == null) {
                if (zD) {
                    o().b(null, 1);
                    return;
                }
                return;
            }
            TriState triStateG = b.g(this.e.c(), io0Var, (ek1) kz2.g(this.d.a(io0Var.H(), this.f9116c)));
            if (zD || triStateG != TriState.UNSET) {
                if (triStateG != TriState.YES) {
                    if (!this.e.c().m().c() && io0Var.I() != 0 && io0Var.I() != -1) {
                        io0Var = x(io0Var);
                        io0Var.y0(0);
                    }
                    o().b(io0Var, i);
                    return;
                }
                if (this.g.k(io0Var, i)) {
                    if (zD || this.e.b()) {
                        this.g.h();
                    }
                }
            }
        }
    }

    public b(Executor executor, dy2 dy2Var, b13<io0> b13Var, boolean z, fk1 fk1Var) {
        this.f9113a = (Executor) kz2.g(executor);
        this.f9114b = (dy2) kz2.g(dy2Var);
        this.f9115c = (b13) kz2.g(b13Var);
        this.e = (fk1) kz2.g(fk1Var);
        this.d = z;
    }

    private static boolean e(n93 n93Var, io0 io0Var) {
        return !n93Var.c() && (nq1.d(n93Var, io0Var) != 0 || f(n93Var, io0Var));
    }

    private static boolean f(n93 n93Var, io0 io0Var) {
        if (n93Var.e() && !n93Var.c()) {
            return nq1.f24626a.contains(Integer.valueOf(io0Var.E()));
        }
        io0Var.p0(0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.common.util.TriState g(com.facebook.imagepipeline.request.ImageRequest r2, defpackage.io0 r3, defpackage.ek1 r4) {
        /*
            if (r3 == 0) goto L39
            si1 r0 = r3.H()
            si1 r1 = defpackage.si1.f26209c
            if (r0 != r1) goto Lb
            goto L39
        Lb:
            si1 r0 = r3.H()
            boolean r0 = r4.b(r0)
            if (r0 != 0) goto L18
            com.facebook.common.util.TriState r2 = com.facebook.common.util.TriState.NO
            return r2
        L18:
            n93 r0 = r2.m()
            boolean r0 = e(r0, r3)
            if (r0 != 0) goto L33
            n93 r0 = r2.m()
            r2.l()
            r2 = 0
            boolean r2 = r4.a(r3, r0, r2)
            if (r2 == 0) goto L31
            goto L33
        L31:
            r2 = 0
            goto L34
        L33:
            r2 = 1
        L34:
            com.facebook.common.util.TriState r2 = com.facebook.common.util.TriState.valueOf(r2)
            return r2
        L39:
            com.facebook.common.util.TriState r2 = com.facebook.common.util.TriState.UNSET
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.b.g(com.facebook.imagepipeline.request.ImageRequest, io0, ek1):com.facebook.common.util.TriState");
    }

    @Override // defpackage.b13
    public void a(w20<io0> w20Var, c13 c13Var) {
        this.f9115c.a(new a(w20Var, c13Var, this.d, this.e), c13Var);
    }
}
