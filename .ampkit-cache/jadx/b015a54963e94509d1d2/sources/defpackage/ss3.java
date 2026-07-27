package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class ss3 extends ms3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f26301c;

    public ss3(Runnable runnable, long j, ps3 ps3Var) {
        super(j, ps3Var);
        this.f26301c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f26301c.run();
        } finally {
            this.f24398b.a();
        }
    }

    public String toString() {
        return "Task[" + n90.a(this.f26301c) + '@' + n90.b(this.f26301c) + ", " + this.f24397a + ", " + this.f24398b + ']';
    }
}
