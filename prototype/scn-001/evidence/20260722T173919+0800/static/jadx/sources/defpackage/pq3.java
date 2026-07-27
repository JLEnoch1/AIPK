package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public interface pq3<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(rq3 rq3Var);
}
