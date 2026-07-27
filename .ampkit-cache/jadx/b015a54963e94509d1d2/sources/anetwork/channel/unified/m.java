package anetwork.channel.unified;

import anetwork.channel.unified.k.a;

/* JADX INFO: loaded from: classes.dex */
class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f1875a;

    m(k kVar) {
        this.f1875a = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f1875a;
        kVar.new a(0, kVar.f1870a.f1867a.a(), this.f1875a.f1870a.f1868b).proceed(this.f1875a.f1870a.f1867a.a(), this.f1875a.f1870a.f1868b);
    }
}
