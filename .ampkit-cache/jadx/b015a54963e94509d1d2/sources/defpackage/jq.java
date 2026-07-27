package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes5.dex */
public final class jq {
    public static final wp1 a(e50 e50Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, s31<? super e50, ? super o40<? super k34>, ? extends Object> s31Var) {
        return lq.a(e50Var, coroutineContext, coroutineStart, s31Var);
    }

    public static final <T> T c(CoroutineContext coroutineContext, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var) throws InterruptedException {
        return (T) kq.a(coroutineContext, s31Var);
    }

    public static final <T> Object e(CoroutineContext coroutineContext, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var, o40<? super T> o40Var) {
        return lq.c(coroutineContext, s31Var, o40Var);
    }
}
