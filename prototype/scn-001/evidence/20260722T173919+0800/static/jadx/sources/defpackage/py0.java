package defpackage;

import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes5.dex */
public final class py0 {
    public static final void a(AbortFlowException abortFlowException, my0<?> my0Var) {
        if (abortFlowException.owner != my0Var) {
            throw abortFlowException;
        }
    }
}
