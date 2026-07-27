package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode.zzrc;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes3.dex */
public final class ew6 implements qv6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vo6 f20617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private iu6 f20618b = new iu6();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20619c;

    private ew6(vo6 vo6Var, int i) {
        this.f20617a = vo6Var;
        tw6.a();
        this.f20619c = i;
    }

    public static qv6 d(vo6 vo6Var) {
        return new ew6(vo6Var, 0);
    }

    public static qv6 e(vo6 vo6Var, int i) {
        return new ew6(vo6Var, 1);
    }

    @Override // defpackage.qv6
    public final String D() {
        ku6 ku6VarG = this.f20617a.j().g();
        return (ku6VarG == null || yt5.b(ku6VarG.k())) ? "NA" : (String) mz2.k(ku6VarG.k());
    }

    @Override // defpackage.qv6
    public final byte[] a(int i, boolean z) {
        this.f20618b.f(Boolean.valueOf(1 == (i ^ 1)));
        this.f20618b.e(Boolean.FALSE);
        this.f20617a.i(this.f20618b.m());
        try {
            tw6.a();
            if (i == 0) {
                return new vq1().g(ul6.f26841a).h(true).f().b(this.f20617a.j()).getBytes("utf-8");
            }
            xo6 xo6VarJ = this.f20617a.j();
            h26 h26Var = new h26();
            ul6.f26841a.a(h26Var);
            return h26Var.b().a(xo6VarJ);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    @Override // defpackage.qv6
    public final qv6 b(zzrc zzrcVar) {
        this.f20617a.f(zzrcVar);
        return this;
    }

    @Override // defpackage.qv6
    public final qv6 c(iu6 iu6Var) {
        this.f20618b = iu6Var;
        return this;
    }

    @Override // defpackage.qv6
    public final int zza() {
        return this.f20619c;
    }
}
