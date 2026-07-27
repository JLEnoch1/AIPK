package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public final class on1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T b(CoroutineContext coroutineContext, c31<? extends T> c31Var) throws Throwable {
        try {
            uw3 uw3Var = new uw3(eq1.i(coroutineContext));
            uw3Var.d();
            try {
                return c31Var.invoke();
            } finally {
                uw3Var.a();
            }
        } catch (InterruptedException e) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
        }
    }
}
