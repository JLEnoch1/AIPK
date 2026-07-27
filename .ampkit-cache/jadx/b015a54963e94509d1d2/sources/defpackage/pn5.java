package defpackage;

import com.google.android.gms.signin.internal.zak;

/* JADX INFO: loaded from: classes3.dex */
final class pn5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zak f25290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ rn5 f25291b;

    pn5(rn5 rn5Var, zak zakVar) {
        this.f25291b = rn5Var;
        this.f25290a = zakVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rn5.f(this.f25291b, this.f25290a);
    }
}
