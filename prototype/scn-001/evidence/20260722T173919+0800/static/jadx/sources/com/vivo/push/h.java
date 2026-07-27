package com.vivo.push;

/* JADX INFO: loaded from: classes5.dex */
final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.b f19095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f19096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ e f19097c;

    h(e eVar, com.vivo.push.b.b bVar, String str) {
        this.f19097c = eVar;
        this.f19095a = bVar;
        this.f19096b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19097c.a(this.f19095a);
        this.f19097c.e(this.f19096b);
    }
}
