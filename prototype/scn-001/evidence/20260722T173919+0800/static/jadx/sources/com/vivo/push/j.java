package com.vivo.push;

/* JADX INFO: loaded from: classes5.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.b f19099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f19100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ e f19101c;

    j(e eVar, com.vivo.push.b.b bVar, String str) {
        this.f19101c = eVar;
        this.f19099a = bVar;
        this.f19100b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19101c.a(this.f19099a);
        this.f19101c.e(this.f19100b);
    }
}
