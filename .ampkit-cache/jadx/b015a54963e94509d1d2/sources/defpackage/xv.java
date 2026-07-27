package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.b;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowOperator;

/* JADX INFO: loaded from: classes5.dex */
public final class xv<T> extends ChannelFlowOperator<T, T> {
    public /* synthetic */ xv(ly0 ly0Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow, int i2, ce0 ce0Var) {
        this(ly0Var, (i2 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected ChannelFlow<T> g(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return new xv(this.d, coroutineContext, i, bufferOverflow);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    protected Object o(my0<? super T> my0Var, o40<? super k34> o40Var) {
        Object objCollect = this.d.collect((my0<? super S>) my0Var, o40Var);
        return objCollect == b.d() ? objCollect : k34.f23233a;
    }

    public xv(ly0<? extends T> ly0Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(ly0Var, coroutineContext, i, bufferOverflow);
    }
}
