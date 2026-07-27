package kotlinx.coroutines.flow.internal;

import defpackage.g13;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.pn1;
import defpackage.q40;
import defpackage.ue3;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ChannelFlowOperator<S, T> extends ChannelFlow<T> {
    protected final ly0<S> d;

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowOperator(ly0<? extends S> ly0Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(coroutineContext, i, bufferOverflow);
        this.d = ly0Var;
    }

    static /* synthetic */ Object l(ChannelFlowOperator channelFlowOperator, my0 my0Var, o40 o40Var) {
        if (channelFlowOperator.f23616b == -3) {
            CoroutineContext context = o40Var.getContext();
            CoroutineContext coroutineContextPlus = context.plus(channelFlowOperator.f23615a);
            if (pn1.a(coroutineContextPlus, context)) {
                Object objO = channelFlowOperator.o(my0Var, o40Var);
                return objO == kotlin.coroutines.intrinsics.b.d() ? objO : k34.f23233a;
            }
            q40.b bVar = q40.b0;
            if (pn1.a(coroutineContextPlus.get(bVar), context.get(bVar))) {
                Object objN = channelFlowOperator.n(my0Var, coroutineContextPlus, o40Var);
                return objN == kotlin.coroutines.intrinsics.b.d() ? objN : k34.f23233a;
            }
        }
        Object objCollect = super.collect(my0Var, o40Var);
        return objCollect == kotlin.coroutines.intrinsics.b.d() ? objCollect : k34.f23233a;
    }

    static /* synthetic */ Object m(ChannelFlowOperator channelFlowOperator, g13 g13Var, o40 o40Var) {
        Object objO = channelFlowOperator.o(new ue3(g13Var), o40Var);
        return objO == kotlin.coroutines.intrinsics.b.d() ? objO : k34.f23233a;
    }

    private final Object n(my0<? super T> my0Var, CoroutineContext coroutineContext, o40<? super k34> o40Var) {
        Object objC = a.c(coroutineContext, a.d(my0Var, o40Var.getContext()), null, new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), o40Var, 4, null);
        return objC == kotlin.coroutines.intrinsics.b.d() ? objC : k34.f23233a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, defpackage.ly0
    public Object collect(my0<? super T> my0Var, o40<? super k34> o40Var) {
        return l(this, my0Var, o40Var);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected Object e(g13<? super T> g13Var, o40<? super k34> o40Var) {
        return m(this, g13Var, o40Var);
    }

    protected abstract Object o(my0<? super T> my0Var, o40<? super k34> o40Var);

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public String toString() {
        return this.d + " -> " + super.toString();
    }
}
