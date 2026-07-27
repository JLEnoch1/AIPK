package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.facebook.imagepipeline.producers.JobScheduler;
import com.facebook.imagepipeline.request.ImageRequest;
import defpackage.b13;
import defpackage.b33;
import defpackage.c13;
import defpackage.dl;
import defpackage.f13;
import defpackage.io0;
import defpackage.jf0;
import defpackage.ki1;
import defpackage.kz2;
import defpackage.mk1;
import defpackage.n93;
import defpackage.ni1;
import defpackage.oh0;
import defpackage.pk;
import defpackage.r44;
import defpackage.si1;
import defpackage.su0;
import defpackage.t13;
import defpackage.tk0;
import defpackage.u13;
import defpackage.vx;
import defpackage.w20;
import defpackage.wq;
import defpackage.yx;
import defpackage.z21;
import defpackage.zx;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public class a implements b13<yx<vx>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wq f9103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f9104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ni1 f9105c;
    private final t13 d;
    private final b13<io0> e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final int i;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.a$a, reason: collision with other inner class name */
    private class C0413a extends c {
        public C0413a(w20<yx<vx>> w20Var, c13 c13Var, boolean z, int i) {
            super(w20Var, c13Var, z, i);
        }

        @Override // com.facebook.imagepipeline.producers.a.c
        protected synchronized boolean D(io0 io0Var, int i) {
            if (pk.e(i)) {
                return false;
            }
            return super.D(io0Var, i);
        }

        @Override // com.facebook.imagepipeline.producers.a.c
        protected int v(io0 io0Var) {
            return io0Var.M();
        }

        @Override // com.facebook.imagepipeline.producers.a.c
        protected b33 w() {
            return mk1.d(0, false, false);
        }
    }

    private class b extends c {
        private final u13 j;
        private final t13 k;
        private int l;

        public b(w20<yx<vx>> w20Var, c13 c13Var, u13 u13Var, t13 t13Var, boolean z, int i) {
            super(w20Var, c13Var, z, i);
            this.j = (u13) kz2.g(u13Var);
            this.k = (t13) kz2.g(t13Var);
            this.l = 0;
        }

        @Override // com.facebook.imagepipeline.producers.a.c
        protected synchronized boolean D(io0 io0Var, int i) {
            boolean zD = super.D(io0Var, i);
            if ((pk.e(i) || pk.m(i, 8)) && !pk.m(i, 4) && io0.U(io0Var) && io0Var.H() == jf0.f23052a) {
                if (!this.j.g(io0Var)) {
                    return false;
                }
                int iD = this.j.d();
                int i2 = this.l;
                if (iD <= i2) {
                    return false;
                }
                if (iD < this.k.a(i2) && !this.j.e()) {
                    return false;
                }
                this.l = iD;
            }
            return zD;
        }

        @Override // com.facebook.imagepipeline.producers.a.c
        protected int v(io0 io0Var) {
            return this.j.c();
        }

        @Override // com.facebook.imagepipeline.producers.a.c
        protected b33 w() {
            return this.k.b(this.j.d());
        }
    }

    private abstract class c extends oh0<io0, yx<vx>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f9106c;
        private final c13 d;
        private final f13 e;
        private final ki1 f;

        @GuardedBy
        private boolean g;
        private final JobScheduler h;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.a$c$a, reason: collision with other inner class name */
        class C0414a implements JobScheduler.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a f9107a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c13 f9108b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f9109c;

            C0414a(a aVar, c13 c13Var, int i) {
                this.f9107a = aVar;
                this.f9108b = c13Var;
                this.f9109c = i;
            }

            @Override // com.facebook.imagepipeline.producers.JobScheduler.d
            public void a(io0 io0Var, int i) {
                if (io0Var != null) {
                    if (a.this.f || !pk.m(i, 16)) {
                        ImageRequest imageRequestC = this.f9108b.c();
                        if (a.this.g || !r44.k(imageRequestC.o())) {
                            n93 n93VarM = imageRequestC.m();
                            imageRequestC.l();
                            io0Var.A0(tk0.b(n93VarM, null, io0Var, this.f9109c));
                        }
                    }
                    c.this.t(io0Var, i);
                }
            }
        }

        class b extends dl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a f9110a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f9111b;

            b(a aVar, boolean z) {
                this.f9110a = aVar;
                this.f9111b = z;
            }

            @Override // defpackage.dl, defpackage.d13
            public void a() {
                if (c.this.d.b()) {
                    c.this.h.h();
                }
            }

            @Override // defpackage.d13
            public void b() {
                if (this.f9111b) {
                    c.this.x();
                }
            }
        }

        public c(w20<yx<vx>> w20Var, c13 c13Var, boolean z, int i) {
            super(w20Var);
            this.f9106c = "ProgressiveDecoder";
            this.d = c13Var;
            this.e = c13Var.e();
            ki1 ki1VarC = c13Var.c().c();
            this.f = ki1VarC;
            this.g = false;
            this.h = new JobScheduler(a.this.f9104b, new C0414a(a.this, c13Var, i), ki1VarC.f23375a);
            c13Var.g(new b(a.this, z));
        }

        private synchronized boolean A() {
            return this.g;
        }

        private void B(boolean z) {
            synchronized (this) {
                if (z) {
                    if (!this.g) {
                        o().c(1.0f);
                        this.g = true;
                        this.h.c();
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(io0 io0Var, int i) {
            vx vxVar;
            vx vxVarA;
            int i2 = i;
            if ((io0Var.H() == jf0.f23052a || !pk.e(i)) && !A() && io0.U(io0Var)) {
                si1 si1VarH = io0Var.H();
                String strA = si1VarH != null ? si1VarH.a() : "unknown";
                String str = io0Var.getWidth() + "x" + io0Var.getHeight();
                String strValueOf = String.valueOf(io0Var.J());
                boolean zD = pk.d(i);
                boolean z = zD && !pk.m(i2, 8);
                boolean zM = pk.m(i2, 4);
                this.d.c().l();
                try {
                    long jF = this.h.f();
                    String strValueOf2 = String.valueOf(this.d.c().o());
                    int iM = (z || zM) ? io0Var.M() : v(io0Var);
                    b33 b33VarW = (z || zM) ? mk1.d : w();
                    this.e.b(this.d.getId(), "DecodeProducer");
                    try {
                        try {
                            vxVarA = a.this.f9105c.a(io0Var, iM, b33VarW, this.f);
                        } catch (DecodeException e) {
                            io0 encodedImage = e.getEncodedImage();
                            su0.w("ProgressiveDecoder", "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", e.getMessage(), strValueOf2, encodedImage.F(10), Integer.valueOf(encodedImage.M()));
                            throw e;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        vxVar = null;
                    }
                    try {
                        if (io0Var.J() != 1) {
                            i2 |= 16;
                        }
                        this.e.e(this.d.getId(), "DecodeProducer", u(vxVarA, jF, b33VarW, zD, strA, str, "unknown", strValueOf));
                        z(vxVarA, i2);
                    } catch (Exception e3) {
                        e = e3;
                        vxVar = vxVarA;
                        this.e.f(this.d.getId(), "DecodeProducer", e, u(vxVar, jF, b33VarW, zD, strA, str, "unknown", strValueOf));
                        y(e);
                    }
                } finally {
                    io0.q(io0Var);
                }
            }
        }

        private Map<String, String> u(@Nullable vx vxVar, long j, b33 b33Var, boolean z, String str, String str2, String str3, String str4) {
            if (!this.e.d(this.d.getId())) {
                return null;
            }
            String strValueOf = String.valueOf(j);
            String strValueOf2 = String.valueOf(b33Var.b());
            String strValueOf3 = String.valueOf(z);
            if (!(vxVar instanceof zx)) {
                HashMap map = new HashMap(7);
                map.put("queueTime", strValueOf);
                map.put("hasGoodQuality", strValueOf2);
                map.put("isFinal", strValueOf3);
                map.put("encodedImageSize", str2);
                map.put("imageFormat", str);
                map.put("requestedImageSize", str3);
                map.put("sampleSize", str4);
                return ImmutableMap.copyOf((Map) map);
            }
            Bitmap bitmapI = ((zx) vxVar).I();
            String str5 = bitmapI.getWidth() + "x" + bitmapI.getHeight();
            HashMap map2 = new HashMap(8);
            map2.put("bitmapSize", str5);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", str2);
            map2.put("imageFormat", str);
            map2.put("requestedImageSize", str3);
            map2.put("sampleSize", str4);
            return ImmutableMap.copyOf((Map) map2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x() {
            B(true);
            o().a();
        }

        private void y(Throwable th) {
            B(true);
            o().onFailure(th);
        }

        private void z(vx vxVar, int i) {
            yx<vx> yxVarH = yx.H(vxVar);
            try {
                B(pk.d(i));
                o().b(yxVarH, i);
            } finally {
                yx.w(yxVarH);
            }
        }

        @Override // defpackage.pk
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public void h(io0 io0Var, int i) {
            boolean zD;
            try {
                if (z21.d()) {
                    z21.a("DecodeProducer#onNewResultImpl");
                }
                boolean zD2 = pk.d(i);
                if (zD2 && !io0.U(io0Var)) {
                    y(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                if (!D(io0Var, i)) {
                    if (z21.d()) {
                        z21.b();
                        return;
                    }
                    return;
                }
                boolean zM = pk.m(i, 4);
                if (zD2 || zM || this.d.b()) {
                    this.h.h();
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

        protected boolean D(io0 io0Var, int i) {
            return this.h.k(io0Var, i);
        }

        @Override // defpackage.oh0, defpackage.pk
        public void f() {
            x();
        }

        @Override // defpackage.oh0, defpackage.pk
        public void g(Throwable th) {
            y(th);
        }

        @Override // defpackage.oh0, defpackage.pk
        protected void i(float f) {
            super.i(f * 0.99f);
        }

        protected abstract int v(io0 io0Var);

        protected abstract b33 w();
    }

    public a(wq wqVar, Executor executor, ni1 ni1Var, t13 t13Var, boolean z, boolean z2, boolean z3, b13<io0> b13Var, int i) {
        this.f9103a = (wq) kz2.g(wqVar);
        this.f9104b = (Executor) kz2.g(executor);
        this.f9105c = (ni1) kz2.g(ni1Var);
        this.d = (t13) kz2.g(t13Var);
        this.f = z;
        this.g = z2;
        this.e = (b13) kz2.g(b13Var);
        this.h = z3;
        this.i = i;
    }

    @Override // defpackage.b13
    public void a(w20<yx<vx>> w20Var, c13 c13Var) {
        try {
            if (z21.d()) {
                z21.a("DecodeProducer#produceResults");
            }
            this.e.a(!r44.k(c13Var.c().o()) ? new C0413a(w20Var, c13Var, this.h, this.i) : new b(w20Var, c13Var, new u13(this.f9103a), this.d, this.h, this.i), c13Var);
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }
}
