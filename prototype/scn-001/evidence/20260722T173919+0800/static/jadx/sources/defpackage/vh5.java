package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final class vh5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pc5 f27110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Callable f27111b;

    public vh5(pc5 pc5Var, Callable callable) {
        this.f27110a = pc5Var;
        this.f27111b = callable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f27110a.b(this.f27111b.call());
        } catch (Exception e) {
            this.f27110a.a(e);
        }
    }
}
