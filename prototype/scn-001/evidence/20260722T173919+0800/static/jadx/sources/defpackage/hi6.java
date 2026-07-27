package defpackage;

import com.google.android.gms.internal.mlkit_vision_common.zziv;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes3.dex */
public final class hi6 implements ph6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ja6 f21905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private we6 f21906b = new we6();

    private hi6(ja6 ja6Var, int i) {
        this.f21905a = ja6Var;
        fj6.a();
    }

    public static ph6 d(ja6 ja6Var) {
        return new hi6(ja6Var, 0);
    }

    @Override // defpackage.ph6
    public final String S() {
        hf6 hf6VarC = this.f21905a.f().c();
        return (hf6VarC == null || c46.b(hf6VarC.k())) ? "NA" : (String) mz2.k(hf6VarC.k());
    }

    @Override // defpackage.ph6
    public final ph6 a(zziv zzivVar) {
        this.f21905a.c(zzivVar);
        return this;
    }

    @Override // defpackage.ph6
    public final byte[] b(int i, boolean z) {
        this.f21906b.f(Boolean.valueOf(1 == (i ^ 1)));
        this.f21906b.e(Boolean.FALSE);
        this.f21905a.e(this.f21906b.m());
        try {
            fj6.a();
            if (i == 0) {
                return new vq1().g(v66.f26995a).h(true).f().b(this.f21905a.f()).getBytes("utf-8");
            }
            na6 na6VarF = this.f21905a.f();
            cs5 cs5Var = new cs5();
            v66.f26995a.a(cs5Var);
            return cs5Var.b().a(na6VarF);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    @Override // defpackage.ph6
    public final ph6 c(we6 we6Var) {
        this.f21906b = we6Var;
        return this;
    }
}
