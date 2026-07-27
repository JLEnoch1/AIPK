package defpackage;

import java.util.concurrent.Callable;
import org.greenrobot.greendao.c;
import rx.Observable;
import rx.Scheduler;

/* JADX INFO: loaded from: classes4.dex */
public class ha3 extends fa3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f21797b;

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements Callable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callable f21798a;

        a(Callable callable) {
            this.f21798a = callable;
        }

        @Override // java.util.concurrent.Callable
        public T call() throws Exception {
            return (T) ha3.this.f21797b.callInTx(this.f21798a);
        }
    }

    public ha3(c cVar) {
        this.f21797b = cVar;
    }

    public <T> Observable<T> call(Callable<T> callable) {
        return a(new a(callable));
    }

    public ha3(c cVar, Scheduler scheduler) {
        super(scheduler);
        this.f21797b = cVar;
    }
}
