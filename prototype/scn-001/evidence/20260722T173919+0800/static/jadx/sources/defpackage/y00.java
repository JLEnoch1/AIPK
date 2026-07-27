package defpackage;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class y00 implements g23 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28252a;

    private y00(String str) {
        this.f28252a = str;
    }

    public static g23 a(String str) {
        return new y00(str);
    }

    @Override // defpackage.g23
    public Object get() {
        return z00.c(this.f28252a);
    }
}
