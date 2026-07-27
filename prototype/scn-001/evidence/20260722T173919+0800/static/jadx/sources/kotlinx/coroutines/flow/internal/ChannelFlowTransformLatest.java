package kotlinx.coroutines.flow.internal;

import defpackage.ce0;
import defpackage.f50;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.t31;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelFlowTransformLatest<T, R> extends ChannelFlowOperator<T, R> {
    private final t31<my0<? super R>, T, o40<? super k34>, Object> e;

    public /* synthetic */ ChannelFlowTransformLatest(t31 t31Var, ly0 ly0Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow, int i2, ce0 ce0Var) {
        this(t31Var, ly0Var, (i2 & 4) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i2 & 8) != 0 ? -2 : i, (i2 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected ChannelFlow<R> g(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return new ChannelFlowTransformLatest(this.e, this.d, coroutineContext, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    protected Object o(my0<? super R> my0Var, o40<? super k34> o40Var) {
        Object objD = f50.d(new ChannelFlowTransformLatest$flowCollect$3(this, my0Var, null), o40Var);
        return objD == kotlin.coroutines.intrinsics.b.d() ? objD : k34.f23233a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowTransformLatest(t31<? super my0<? super R>, ? super T, ? super o40<? super k34>, ? extends Object> t31Var, ly0<? extends T> ly0Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(ly0Var, coroutineContext, i, bufferOverflow);
        this.e = t31Var;
    }
}
