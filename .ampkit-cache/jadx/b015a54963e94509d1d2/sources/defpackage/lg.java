package defpackage;

import android.content.Context;
import com.umeng.analytics.pro.f;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: loaded from: classes.dex */
public final class lg {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Context context, ObservableEmitter observableEmitter) {
        pn1.f(context, "$context");
        pn1.f(observableEmitter, "it");
        y21.a(context.getApplicationContext());
        observableEmitter.onComplete();
    }

    public void b(final Context context) {
        pn1.f(context, f.X);
        Observable.create(new ObservableOnSubscribe() { // from class: kg
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                lg.c(context, observableEmitter);
            }
        }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
    }
}
