package defpackage;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
final class ij0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineDispatcher f22252a;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f22252a.dispatch(EmptyCoroutineContext.INSTANCE, runnable);
    }

    public String toString() {
        return this.f22252a.toString();
    }
}
