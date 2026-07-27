package defpackage;

import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class fr0 {
    public static final CoroutineDispatcher a(Executor executor) {
        CoroutineDispatcher coroutineDispatcher;
        ij0 ij0Var = executor instanceof ij0 ? (ij0) executor : null;
        return (ij0Var == null || (coroutineDispatcher = ij0Var.f22252a) == null) ? new xq0(executor) : coroutineDispatcher;
    }
}
