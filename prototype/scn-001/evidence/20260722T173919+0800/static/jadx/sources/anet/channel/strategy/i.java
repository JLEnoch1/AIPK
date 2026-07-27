package anet.channel.strategy;

/* JADX INFO: loaded from: classes.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f1712a;

    i(g gVar) {
        this.f1712a = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1712a.a()) {
            return;
        }
        this.f1712a.f1709b.c();
    }
}
