package defpackage;

import defpackage.tr3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class h44 implements tr3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i44 f21745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k04 f21746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21747c;

    private h44(i44 i44Var, k04 k04Var, int i) {
        this.f21745a = i44Var;
        this.f21746b = k04Var;
        this.f21747c = i;
    }

    public static tr3.a a(i44 i44Var, k04 k04Var, int i) {
        return new h44(i44Var, k04Var, i);
    }

    @Override // tr3.a
    public Object execute() {
        return i44.d(this.f21745a, this.f21746b, this.f21747c);
    }
}
