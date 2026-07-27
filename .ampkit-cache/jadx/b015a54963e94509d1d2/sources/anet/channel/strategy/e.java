package anet.channel.strategy;

/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ StrategyInfoHolder f1705b;

    e(StrategyInfoHolder strategyInfoHolder, String str) {
        this.f1705b = strategyInfoHolder;
        this.f1704a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1705b.a(this.f1704a, true);
    }
}
