package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.internal.ChildCancelledException;

/* JADX INFO: loaded from: classes5.dex */
final class ny0<T> extends yc3<T> {
    public ny0(CoroutineContext coroutineContext, o40<? super T> o40Var) {
        super(coroutineContext, o40Var);
    }

    @Override // defpackage.iq1
    public boolean O(Throwable th) {
        if (th instanceof ChildCancelledException) {
            return true;
        }
        return J(th);
    }
}
