package defpackage;

import java.util.concurrent.Callable;
import rx.Observable;
import rx.Scheduler;

/* JADX INFO: loaded from: classes4.dex */
class fa3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Scheduler f20745a;

    fa3() {
        this.f20745a = null;
    }

    protected <R> Observable<R> a(Callable<R> callable) {
        return b(ia3.a(callable));
    }

    protected <R> Observable<R> b(Observable<R> observable) {
        Scheduler scheduler = this.f20745a;
        return scheduler != null ? observable.subscribeOn(scheduler) : observable;
    }

    fa3(Scheduler scheduler) {
        this.f20745a = scheduler;
    }
}
