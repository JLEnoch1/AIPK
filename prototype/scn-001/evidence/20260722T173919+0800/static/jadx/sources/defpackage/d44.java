package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class d44 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i44 f20018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k04 f20019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20020c;
    private final Runnable d;

    private d44(i44 i44Var, k04 k04Var, int i, Runnable runnable) {
        this.f20018a = i44Var;
        this.f20019b = k04Var;
        this.f20020c = i;
        this.d = runnable;
    }

    public static Runnable a(i44 i44Var, k04 k04Var, int i, Runnable runnable) {
        return new d44(i44Var, k04Var, i, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        i44.e(this.f20018a, this.f20019b, this.f20020c, this.d);
    }
}
