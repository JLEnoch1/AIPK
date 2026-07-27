package com.vivo.push.d;

/* JADX INFO: loaded from: classes5.dex */
final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.m f19064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l f19065b;

    m(l lVar, com.vivo.push.b.m mVar) {
        this.f19065b = lVar;
        this.f19064a = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f19065b;
        ((z) lVar).f19081b.onListTags(((com.vivo.push.l) lVar).f19104a, this.f19064a.h(), this.f19064a.d(), this.f19064a.g());
    }
}
