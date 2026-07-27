package defpackage;

import com.facebook.common.internal.ImmutableMap;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class pi0 implements b13<io0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final eq f25245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final eq f25246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bs f25247c;
    private final b13<io0> d;

    class a implements p40<io0, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f13 f25248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w20 f25250c;
        final /* synthetic */ c13 d;

        a(f13 f13Var, String str, w20 w20Var, c13 c13Var) {
            this.f25248a = f13Var;
            this.f25249b = str;
            this.f25250c = w20Var;
            this.d = c13Var;
        }

        @Override // defpackage.p40
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(ls3<io0> ls3Var) throws Exception {
            if (pi0.e(ls3Var)) {
                this.f25248a.g(this.f25249b, "DiskCacheProducer", null);
                this.f25250c.a();
            } else if (ls3Var.l()) {
                this.f25248a.f(this.f25249b, "DiskCacheProducer", ls3Var.g(), null);
                pi0.this.d.a(this.f25250c, this.d);
            } else {
                io0 io0VarH = ls3Var.h();
                if (io0VarH != null) {
                    f13 f13Var = this.f25248a;
                    String str = this.f25249b;
                    f13Var.e(str, "DiskCacheProducer", pi0.d(f13Var, str, true, io0VarH.M()));
                    this.f25248a.h(this.f25249b, "DiskCacheProducer", true);
                    this.f25250c.c(1.0f);
                    this.f25250c.b(io0VarH, 1);
                    io0VarH.close();
                } else {
                    f13 f13Var2 = this.f25248a;
                    String str2 = this.f25249b;
                    f13Var2.e(str2, "DiskCacheProducer", pi0.d(f13Var2, str2, false, 0));
                    pi0.this.d.a(this.f25250c, this.d);
                }
            }
            return null;
        }
    }

    class b extends dl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f25251a;

        b(AtomicBoolean atomicBoolean) {
            this.f25251a = atomicBoolean;
        }

        @Override // defpackage.d13
        public void b() {
            this.f25251a.set(true);
        }
    }

    public pi0(eq eqVar, eq eqVar2, bs bsVar, b13<io0> b13Var) {
        this.f25245a = eqVar;
        this.f25246b = eqVar2;
        this.f25247c = bsVar;
        this.d = b13Var;
    }

    static Map<String, String> d(f13 f13Var, String str, boolean z, int i) {
        if (f13Var.d(str)) {
            return z ? ImmutableMap.of("cached_value_found", String.valueOf(z), "encodedImageSize", String.valueOf(i)) : ImmutableMap.of("cached_value_found", String.valueOf(z));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(ls3<?> ls3Var) {
        return ls3Var.j() || (ls3Var.l() && (ls3Var.g() instanceof CancellationException));
    }

    private void f(w20<io0> w20Var, c13 c13Var) {
        if (c13Var.f().getValue() >= ImageRequest.RequestLevel.DISK_CACHE.getValue()) {
            w20Var.b(null, 1);
        } else {
            this.d.a(w20Var, c13Var);
        }
    }

    private p40<io0, Void> g(w20<io0> w20Var, c13 c13Var) {
        return new a(c13Var.e(), c13Var.getId(), w20Var, c13Var);
    }

    private void h(AtomicBoolean atomicBoolean, c13 c13Var) {
        c13Var.g(new b(atomicBoolean));
    }

    @Override // defpackage.b13
    public void a(w20<io0> w20Var, c13 c13Var) {
        ImageRequest imageRequestC = c13Var.c();
        if (!imageRequestC.r()) {
            f(w20Var, c13Var);
            return;
        }
        c13Var.e().b(c13Var.getId(), "DiskCacheProducer");
        xr xrVarD = this.f25247c.d(imageRequestC, c13Var.a());
        eq eqVar = imageRequestC.b() == ImageRequest.CacheChoice.SMALL ? this.f25246b : this.f25245a;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        eqVar.i(xrVarD, atomicBoolean).c(g(w20Var, c13Var));
        h(atomicBoolean, c13Var);
    }
}
