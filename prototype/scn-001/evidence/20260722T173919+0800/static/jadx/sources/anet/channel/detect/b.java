package anet.channel.detect;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f1536a;

    b(a aVar) {
        this.f1536a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1536a.f1535a.e.clear();
        this.f1536a.f1535a.f1527a = 0L;
    }
}
