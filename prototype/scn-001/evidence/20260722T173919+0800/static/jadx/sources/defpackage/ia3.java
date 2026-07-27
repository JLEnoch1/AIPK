package defpackage;

import java.util.concurrent.Callable;
import rx.Observable;
import rx.functions.Func0;

/* JADX INFO: loaded from: classes4.dex */
class ia3 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements Func0<Observable<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callable f22150a;

        a(Callable callable) {
            this.f22150a = callable;
        }

        public Observable<T> call() {
            try {
                return Observable.just(this.f22150a.call());
            } catch (Exception e) {
                return Observable.error(e);
            }
        }
    }

    static <T> Observable<T> a(Callable<T> callable) {
        return Observable.defer(new a(callable));
    }
}
