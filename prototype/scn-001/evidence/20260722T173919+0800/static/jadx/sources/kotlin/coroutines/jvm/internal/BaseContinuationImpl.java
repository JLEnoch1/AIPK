package kotlin.coroutines.jvm.internal;

import defpackage.g50;
import defpackage.k34;
import defpackage.k90;
import defpackage.m90;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import java.io.Serializable;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseContinuationImpl implements o40<Object>, g50, Serializable {
    private final o40<Object> completion;

    public BaseContinuationImpl(o40<Object> o40Var) {
        this.completion = o40Var;
    }

    public o40<k34> create(o40<?> o40Var) {
        pn1.f(o40Var, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // defpackage.g50
    public g50 getCallerFrame() {
        o40<Object> o40Var = this.completion;
        if (o40Var instanceof g50) {
            return (g50) o40Var;
        }
        return null;
    }

    public final o40<Object> getCompletion() {
        return this.completion;
    }

    @Override // defpackage.o40
    public abstract /* synthetic */ CoroutineContext getContext();

    @Override // defpackage.g50
    public StackTraceElement getStackTraceElement() {
        return k90.d(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    protected void releaseIntercepted() {
    }

    @Override // defpackage.o40
    public final void resumeWith(Object obj) {
        Object objInvokeSuspend;
        o40<Object> o40Var = this;
        while (true) {
            m90.b(o40Var);
            BaseContinuationImpl baseContinuationImpl = (BaseContinuationImpl) o40Var;
            o40<Object> o40Var2 = baseContinuationImpl.completion;
            pn1.c(o40Var2);
            try {
                objInvokeSuspend = baseContinuationImpl.invokeSuspend(obj);
            } catch (Throwable th) {
                Result.a aVar = Result.Companion;
                obj = Result.m788constructorimpl(p83.a(th));
            }
            if (objInvokeSuspend == b.d()) {
                return;
            }
            obj = Result.m788constructorimpl(objInvokeSuspend);
            baseContinuationImpl.releaseIntercepted();
            if (!(o40Var2 instanceof BaseContinuationImpl)) {
                o40Var2.resumeWith(obj);
                return;
            }
            o40Var = o40Var2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public o40<k34> create(Object obj, o40<?> o40Var) {
        pn1.f(o40Var, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
