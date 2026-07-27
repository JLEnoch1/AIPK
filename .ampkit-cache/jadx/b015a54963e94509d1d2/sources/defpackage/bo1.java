package defpackage;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class bo1 implements ag1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runtime f2196a = Runtime.getRuntime();

    @Override // defpackage.ag1
    public void c() {
    }

    @Override // defpackage.ag1
    public void d(tr2 tr2Var) {
        tr2Var.b(new x62(System.currentTimeMillis(), this.f2196a.totalMemory() - this.f2196a.freeMemory()));
    }
}
