package com.vivo.push.d;

/* JADX INFO: loaded from: classes5.dex */
final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.n f19066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ n f19067b;

    o(n nVar, com.vivo.push.b.n nVar2) {
        this.f19067b = nVar;
        this.f19066a = nVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f19067b;
        ((z) nVar).f19081b.onLog(((com.vivo.push.l) nVar).f19104a, this.f19066a.d(), this.f19066a.e(), this.f19066a.f());
    }
}
