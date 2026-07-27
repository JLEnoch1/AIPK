package defpackage;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes3.dex */
final class on5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ rn5 f24882a;

    on5(rn5 rn5Var) {
        this.f24882a = rn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f24882a.g.c(new ConnectionResult(4));
    }
}
