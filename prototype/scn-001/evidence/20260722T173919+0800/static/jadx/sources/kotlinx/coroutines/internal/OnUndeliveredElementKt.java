package kotlinx.coroutines.internal;

import defpackage.b50;
import defpackage.e31;
import defpackage.k34;
import defpackage.qq0;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public final class OnUndeliveredElementKt {
    public static final <E> e31<Throwable, k34> a(final e31<? super E, k34> e31Var, final E e, final CoroutineContext coroutineContext) {
        return new e31<Throwable, k34>() { // from class: kotlinx.coroutines.internal.OnUndeliveredElementKt$bindCancellationFun$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
                invoke2(th);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                OnUndeliveredElementKt.b(e31Var, e, coroutineContext);
            }
        };
    }

    public static final <E> void b(e31<? super E, k34> e31Var, E e, CoroutineContext coroutineContext) {
        UndeliveredElementException undeliveredElementExceptionC = c(e31Var, e, null);
        if (undeliveredElementExceptionC != null) {
            b50.a(coroutineContext, undeliveredElementExceptionC);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <E> UndeliveredElementException c(e31<? super E, k34> e31Var, E e, UndeliveredElementException undeliveredElementException) {
        try {
            e31Var.invoke(e);
        } catch (Throwable th) {
            if (undeliveredElementException == null || undeliveredElementException.getCause() == th) {
                return new UndeliveredElementException("Exception in undelivered element handler for " + e, th);
            }
            qq0.a(undeliveredElementException, th);
        }
        return undeliveredElementException;
    }

    public static /* synthetic */ UndeliveredElementException d(e31 e31Var, Object obj, UndeliveredElementException undeliveredElementException, int i, Object obj2) {
        if ((i & 2) != 0) {
            undeliveredElementException = null;
        }
        return c(e31Var, obj, undeliveredElementException);
    }
}
