package defpackage;

import java.util.concurrent.Callable;
import rx.Observable;
import rx.Scheduler;

/* JADX INFO: loaded from: classes4.dex */
public class ga3<T, K> extends fa3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.greenrobot.greendao.a<T, K> f21498b;

    class a implements Callable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f21499a;

        a(Object obj) {
            this.f21499a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.Callable
        public T call() throws Exception {
            ga3.this.f21498b.update(this.f21499a);
            return (T) this.f21499a;
        }
    }

    class b implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f21501a;

        b(Object obj) {
            this.f21501a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            ga3.this.f21498b.delete(this.f21501a);
            return null;
        }
    }

    class c implements Callable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f21503a;

        c(Object obj) {
            this.f21503a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.Callable
        public T call() throws Exception {
            ga3.this.f21498b.insert(this.f21503a);
            return (T) this.f21503a;
        }
    }

    public ga3(org.greenrobot.greendao.a<T, K> aVar) {
        this(aVar, null);
    }

    public Observable<Void> delete(T t) {
        return a(new b(t));
    }

    public Observable<T> insert(T t) {
        return (Observable<T>) a(new c(t));
    }

    public Observable<T> update(T t) {
        return (Observable<T>) a(new a(t));
    }

    public ga3(org.greenrobot.greendao.a<T, K> aVar, Scheduler scheduler) {
        super(scheduler);
        this.f21498b = aVar;
    }
}
