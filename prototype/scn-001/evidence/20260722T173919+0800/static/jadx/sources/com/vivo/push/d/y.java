package com.vivo.push.d;

/* JADX INFO: loaded from: classes5.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.r f19079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ x f19080b;

    y(x xVar, com.vivo.push.b.r rVar) {
        this.f19080b = xVar;
        this.f19079a = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.f19080b;
        ((z) xVar).f19081b.onPublish(((com.vivo.push.l) xVar).f19104a, this.f19079a.h(), this.f19079a.g());
    }
}
