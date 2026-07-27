package kotlin.coroutines.jvm.internal;

import defpackage.o40;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RestrictedContinuationImpl extends BaseContinuationImpl {
    public RestrictedContinuationImpl(o40<Object> o40Var) {
        super(o40Var);
        if (o40Var != null) {
            if (!(o40Var.getContext() == EmptyCoroutineContext.INSTANCE)) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, defpackage.o40
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }
}
