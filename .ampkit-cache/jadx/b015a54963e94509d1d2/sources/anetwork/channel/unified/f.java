package anetwork.channel.unified;

import anet.channel.thread.ThreadPoolExecutorFactory;

/* JADX INFO: loaded from: classes.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f1857a;

    f(e eVar) {
        this.f1857a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ThreadPoolExecutorFactory.submitPriorityTask(this.f1857a, ThreadPoolExecutorFactory.Priority.HIGH);
    }
}
