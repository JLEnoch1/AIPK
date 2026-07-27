package com.vivo.push.d;

/* JADX INFO: loaded from: classes5.dex */
final class ae implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.i f19053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ad f19054b;

    ae(ad adVar, com.vivo.push.b.i iVar) {
        this.f19054b = adVar;
        this.f19053a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ad adVar = this.f19054b;
        ((z) adVar).f19081b.onUnBind(((com.vivo.push.l) adVar).f19104a, this.f19053a.h(), this.f19053a.d());
    }
}
