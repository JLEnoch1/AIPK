package kotlinx.coroutines.flow.internal;

import defpackage.eq1;
import defpackage.g50;
import defpackage.k34;
import defpackage.m90;
import defpackage.my0;
import defpackage.o40;
import defpackage.pn1;
import defpackage.s31;
import defpackage.zk0;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: loaded from: classes5.dex */
public final class SafeCollector<T> extends ContinuationImpl implements my0<T> {
    public final CoroutineContext collectContext;
    public final int collectContextSize;
    public final my0<T> collector;
    private o40<? super k34> completion;
    private CoroutineContext lastEmissionContext;

    /* JADX WARN: Multi-variable type inference failed */
    public SafeCollector(my0<? super T> my0Var, CoroutineContext coroutineContext) {
        super(c.f23631a, EmptyCoroutineContext.INSTANCE);
        this.collector = my0Var;
        this.collectContext = coroutineContext;
        this.collectContextSize = ((Number) coroutineContext.fold(0, new s31<Integer, CoroutineContext.a, Integer>() { // from class: kotlinx.coroutines.flow.internal.SafeCollector$collectContextSize$1
            public final Integer invoke(int i, CoroutineContext.a aVar) {
                return Integer.valueOf(i + 1);
            }

            @Override // defpackage.s31
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, CoroutineContext.a aVar) {
                return invoke(num.intValue(), aVar);
            }
        })).intValue();
    }

    private final void checkContext(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, T t) {
        if (coroutineContext2 instanceof zk0) {
            exceptionTransparencyViolated((zk0) coroutineContext2, t);
        }
        SafeCollector_commonKt.a(this, coroutineContext);
    }

    private final void exceptionTransparencyViolated(zk0 zk0Var, Object obj) {
        throw new IllegalStateException(StringsKt__IndentKt.f("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + zk0Var.f28730a + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // defpackage.my0
    public Object emit(T t, o40<? super k34> o40Var) {
        try {
            Object objEmit = emit(o40Var, t);
            if (objEmit == kotlin.coroutines.intrinsics.b.d()) {
                m90.c(o40Var);
            }
            return objEmit == kotlin.coroutines.intrinsics.b.d() ? objEmit : k34.f23233a;
        } catch (Throwable th) {
            this.lastEmissionContext = new zk0(th, o40Var.getContext());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, defpackage.g50
    public g50 getCallerFrame() {
        o40<? super k34> o40Var = this.completion;
        if (o40Var instanceof g50) {
            return (g50) o40Var;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl, defpackage.o40
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.lastEmissionContext;
        return coroutineContext == null ? EmptyCoroutineContext.INSTANCE : coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, defpackage.g50
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public Object invokeSuspend(Object obj) {
        Throwable thM791exceptionOrNullimpl = Result.m791exceptionOrNullimpl(obj);
        if (thM791exceptionOrNullimpl != null) {
            this.lastEmissionContext = new zk0(thM791exceptionOrNullimpl, getContext());
        }
        o40<? super k34> o40Var = this.completion;
        if (o40Var != null) {
            o40Var.resumeWith(obj);
        }
        return kotlin.coroutines.intrinsics.b.d();
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }

    private final Object emit(o40<? super k34> o40Var, T t) {
        CoroutineContext context = o40Var.getContext();
        eq1.h(context);
        CoroutineContext coroutineContext = this.lastEmissionContext;
        if (coroutineContext != context) {
            checkContext(context, coroutineContext, t);
            this.lastEmissionContext = context;
        }
        this.completion = o40Var;
        Object objInvoke = SafeCollectorKt.f23627a.invoke(this.collector, t, this);
        if (!pn1.a(objInvoke, kotlin.coroutines.intrinsics.b.d())) {
            this.completion = null;
        }
        return objInvoke;
    }
}
