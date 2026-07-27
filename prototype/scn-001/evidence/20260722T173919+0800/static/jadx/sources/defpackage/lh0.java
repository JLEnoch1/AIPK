package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public interface lh0 {

    public static final class a {
        public static zj0 a(lh0 lh0Var, long j, Runnable runnable, CoroutineContext coroutineContext) {
            return re0.a().m(j, runnable, coroutineContext);
        }
    }

    void h(long j, lu<? super k34> luVar);

    zj0 m(long j, Runnable runnable, CoroutineContext coroutineContext);
}
