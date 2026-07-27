package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class jj1 implements cj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mj1 f23103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kj1 f23104b;

    public jj1(mj1 mj1Var, kj1 kj1Var) {
        this.f23103a = mj1Var;
        this.f23104b = kj1Var;
    }

    @Override // defpackage.cj1
    public void a(String str, int i, boolean z) {
        this.f23103a.l(i);
        this.f23104b.p(this.f23103a, 1);
    }
}
