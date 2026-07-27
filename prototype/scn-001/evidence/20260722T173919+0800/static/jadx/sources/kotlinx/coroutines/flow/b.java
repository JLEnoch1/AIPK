package kotlinx.coroutines.flow;

import defpackage.g13;
import defpackage.k34;
import defpackage.o40;
import defpackage.s31;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlow;

/* JADX INFO: loaded from: classes5.dex */
class b<T> extends ChannelFlow<T> {
    private final s31<g13<? super T>, o40<? super k34>, Object> d;

    /* JADX WARN: Multi-variable type inference failed */
    public b(s31<? super g13<? super T>, ? super o40<? super k34>, ? extends Object> s31Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(coroutineContext, i, bufferOverflow);
        this.d = s31Var;
    }

    static /* synthetic */ Object l(b bVar, g13 g13Var, o40 o40Var) {
        Object objInvoke = bVar.d.invoke(g13Var, o40Var);
        return objInvoke == kotlin.coroutines.intrinsics.b.d() ? objInvoke : k34.f23233a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected Object e(g13<? super T> g13Var, o40<? super k34> o40Var) {
        return l(this, g13Var, o40Var);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }
}
