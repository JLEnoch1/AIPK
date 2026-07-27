package defpackage;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
final class t83 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineDispatcher f26419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lu<k34> f26420b;

    /* JADX WARN: Multi-variable type inference failed */
    public t83(CoroutineDispatcher coroutineDispatcher, lu<? super k34> luVar) {
        this.f26419a = coroutineDispatcher;
        this.f26420b = luVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f26420b.p(this.f26419a, k34.f23233a);
    }
}
