package defpackage;

import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: loaded from: classes3.dex */
public class lj1 extends fl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bc2 f23933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mj1 f23934b;

    public lj1(bc2 bc2Var, mj1 mj1Var) {
        this.f23933a = bc2Var;
        this.f23934b = mj1Var;
    }

    @Override // defpackage.fl, defpackage.s63
    public void a(ImageRequest imageRequest, Object obj, String str, boolean z) {
        this.f23934b.o(this.f23933a.now());
        this.f23934b.m(imageRequest);
        this.f23934b.c(obj);
        this.f23934b.t(str);
        this.f23934b.s(z);
    }

    @Override // defpackage.fl, defpackage.s63
    public void c(ImageRequest imageRequest, String str, boolean z) {
        this.f23934b.n(this.f23933a.now());
        this.f23934b.m(imageRequest);
        this.f23934b.t(str);
        this.f23934b.s(z);
    }

    @Override // defpackage.fl, defpackage.s63
    public void i(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        this.f23934b.n(this.f23933a.now());
        this.f23934b.m(imageRequest);
        this.f23934b.t(str);
        this.f23934b.s(z);
    }

    @Override // defpackage.fl, defpackage.s63
    public void k(String str) {
        this.f23934b.n(this.f23933a.now());
        this.f23934b.t(str);
    }
}
