package defpackage;

import android.net.Uri;
import anetwork.channel.util.RequestConstant;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class gq2 implements b13<io0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final eq f21621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bs f21622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dy2 f21623c;
    private final wq d;
    private final b13<io0> e;

    class a implements p40<io0, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f13 f21624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f21625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w20 f21626c;
        final /* synthetic */ c13 d;
        final /* synthetic */ xr e;

        a(f13 f13Var, String str, w20 w20Var, c13 c13Var, xr xrVar) {
            this.f21624a = f13Var;
            this.f21625b = str;
            this.f21626c = w20Var;
            this.d = c13Var;
            this.e = xrVar;
        }

        @Override // defpackage.p40
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(ls3<io0> ls3Var) throws Exception {
            if (gq2.f(ls3Var)) {
                this.f21624a.g(this.f21625b, "PartialDiskCacheProducer", null);
                this.f21626c.a();
            } else if (ls3Var.l()) {
                this.f21624a.f(this.f21625b, "PartialDiskCacheProducer", ls3Var.g(), null);
                gq2.this.h(this.f21626c, this.d, this.e, null);
            } else {
                io0 io0VarH = ls3Var.h();
                if (io0VarH != null) {
                    f13 f13Var = this.f21624a;
                    String str = this.f21625b;
                    f13Var.e(str, "PartialDiskCacheProducer", gq2.e(f13Var, str, true, io0VarH.M()));
                    lr lrVarC = lr.c(io0VarH.M() - 1);
                    io0VarH.o0(lrVarC);
                    int iM = io0VarH.M();
                    ImageRequest imageRequestC = this.d.c();
                    if (lrVarC.a(imageRequestC.a())) {
                        this.f21624a.h(this.f21625b, "PartialDiskCacheProducer", true);
                        this.f21626c.b(io0VarH, 9);
                    } else {
                        this.f21626c.b(io0VarH, 8);
                        gq2.this.h(this.f21626c, new hi3(ImageRequestBuilder.b(imageRequestC).r(lr.b(iM - 1)).a(), this.d), this.e, io0VarH);
                    }
                } else {
                    f13 f13Var2 = this.f21624a;
                    String str2 = this.f21625b;
                    f13Var2.e(str2, "PartialDiskCacheProducer", gq2.e(f13Var2, str2, false, 0));
                    gq2.this.h(this.f21626c, this.d, this.e, io0VarH);
                }
            }
            return null;
        }
    }

    class b extends dl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f21627a;

        b(AtomicBoolean atomicBoolean) {
            this.f21627a = atomicBoolean;
        }

        @Override // defpackage.d13
        public void b() {
            this.f21627a.set(true);
        }
    }

    private static class c extends oh0<io0, io0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final eq f21629c;
        private final xr d;
        private final dy2 e;
        private final wq f;

        @Nullable
        private final io0 g;

        /* synthetic */ c(w20 w20Var, eq eqVar, xr xrVar, dy2 dy2Var, wq wqVar, io0 io0Var, a aVar) {
            this(w20Var, eqVar, xrVar, dy2Var, wqVar, io0Var);
        }

        private void p(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
            byte[] bArr = this.f.get(16384);
            int i2 = i;
            while (i2 > 0) {
                try {
                    int i3 = inputStream.read(bArr, 0, Math.min(16384, i2));
                    if (i3 < 0) {
                        break;
                    } else if (i3 > 0) {
                        outputStream.write(bArr, 0, i3);
                        i2 -= i3;
                    }
                } finally {
                    this.f.release(bArr);
                }
            }
            if (i2 > 0) {
                throw new IOException(String.format(null, "Failed to read %d bytes - finished %d short", Integer.valueOf(i), Integer.valueOf(i2)));
            }
        }

        private fy2 q(io0 io0Var, io0 io0Var2) throws IOException {
            fy2 fy2VarE = this.e.e(io0Var2.M() + io0Var2.A().f23994a);
            p(io0Var.getInputStream(), fy2VarE, io0Var2.A().f23994a);
            p(io0Var2.getInputStream(), fy2VarE, io0Var2.M());
            return fy2VarE;
        }

        private void s(fy2 fy2Var) throws Throwable {
            io0 io0Var;
            Throwable th;
            yx yxVarH = yx.H(fy2Var.h());
            try {
                io0Var = new io0((yx<PooledByteBuffer>) yxVarH);
                try {
                    io0Var.V();
                    o().b(io0Var, 1);
                    io0.q(io0Var);
                    yx.w(yxVarH);
                } catch (Throwable th2) {
                    th = th2;
                    io0.q(io0Var);
                    yx.w(yxVarH);
                    throw th;
                }
            } catch (Throwable th3) {
                io0Var = null;
                th = th3;
            }
        }

        @Override // defpackage.pk
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void h(io0 io0Var, int i) {
            if (pk.e(i)) {
                return;
            }
            if (this.g != null) {
                try {
                    if (io0Var.A() != null) {
                        try {
                            s(q(this.g, io0Var));
                        } catch (IOException e) {
                            su0.h("PartialDiskCacheProducer", "Error while merging image data", e);
                            o().onFailure(e);
                        }
                        this.f21629c.m(this.d);
                        return;
                    }
                } finally {
                    io0Var.close();
                    this.g.close();
                }
            }
            if (!pk.m(i, 8) || !pk.d(i) || io0Var.H() == si1.f26209c) {
                o().b(io0Var, i);
            } else {
                this.f21629c.k(this.d, io0Var);
                o().b(io0Var, i);
            }
        }

        private c(w20<io0> w20Var, eq eqVar, xr xrVar, dy2 dy2Var, wq wqVar, @Nullable io0 io0Var) {
            super(w20Var);
            this.f21629c = eqVar;
            this.d = xrVar;
            this.e = dy2Var;
            this.f = wqVar;
            this.g = io0Var;
        }
    }

    public gq2(eq eqVar, bs bsVar, dy2 dy2Var, wq wqVar, b13<io0> b13Var) {
        this.f21621a = eqVar;
        this.f21622b = bsVar;
        this.f21623c = dy2Var;
        this.d = wqVar;
        this.e = b13Var;
    }

    private static Uri d(ImageRequest imageRequest) {
        return imageRequest.o().buildUpon().appendQueryParameter("fresco_partial", RequestConstant.TRUE).build();
    }

    @Nullable
    static Map<String, String> e(f13 f13Var, String str, boolean z, int i) {
        if (f13Var.d(str)) {
            return z ? ImmutableMap.of("cached_value_found", String.valueOf(z), "encodedImageSize", String.valueOf(i)) : ImmutableMap.of("cached_value_found", String.valueOf(z));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f(ls3<?> ls3Var) {
        return ls3Var.j() || (ls3Var.l() && (ls3Var.g() instanceof CancellationException));
    }

    private p40<io0, Void> g(w20<io0> w20Var, c13 c13Var, xr xrVar) {
        return new a(c13Var.e(), c13Var.getId(), w20Var, c13Var, xrVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(w20<io0> w20Var, c13 c13Var, xr xrVar, @Nullable io0 io0Var) {
        this.e.a(new c(w20Var, this.f21621a, xrVar, this.f21623c, this.d, io0Var, null), c13Var);
    }

    private void i(AtomicBoolean atomicBoolean, c13 c13Var) {
        c13Var.g(new b(atomicBoolean));
    }

    @Override // defpackage.b13
    public void a(w20<io0> w20Var, c13 c13Var) {
        ImageRequest imageRequestC = c13Var.c();
        if (!imageRequestC.r()) {
            this.e.a(w20Var, c13Var);
            return;
        }
        c13Var.e().b(c13Var.getId(), "PartialDiskCacheProducer");
        xr xrVarB = this.f21622b.b(imageRequestC, d(imageRequestC), c13Var.a());
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f21621a.i(xrVarB, atomicBoolean).c(g(w20Var, c13Var, xrVarB));
        i(atomicBoolean, c13Var);
    }
}
