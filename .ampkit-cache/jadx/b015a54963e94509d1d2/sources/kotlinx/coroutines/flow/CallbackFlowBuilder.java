package kotlinx.coroutines.flow;

import defpackage.ce0;
import defpackage.g13;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlow;

/* JADX INFO: loaded from: classes5.dex */
final class CallbackFlowBuilder<T> extends b<T> {
    private final s31<g13<? super T>, o40<? super k34>, Object> e;

    public /* synthetic */ CallbackFlowBuilder(s31 s31Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow, int i2, ce0 ce0Var) {
        this(s31Var, (i2 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.b, kotlinx.coroutines.flow.internal.ChannelFlow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Object e(g13<? super T> g13Var, o40<? super k34> o40Var) {
        CallbackFlowBuilder$collectTo$1 callbackFlowBuilder$collectTo$1;
        if (o40Var instanceof CallbackFlowBuilder$collectTo$1) {
            callbackFlowBuilder$collectTo$1 = (CallbackFlowBuilder$collectTo$1) o40Var;
            int i = callbackFlowBuilder$collectTo$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                callbackFlowBuilder$collectTo$1.label = i - Integer.MIN_VALUE;
            } else {
                callbackFlowBuilder$collectTo$1 = new CallbackFlowBuilder$collectTo$1(this, o40Var);
            }
        }
        Object obj = callbackFlowBuilder$collectTo$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = callbackFlowBuilder$collectTo$1.label;
        if (i2 == 0) {
            p83.b(obj);
            callbackFlowBuilder$collectTo$1.L$0 = g13Var;
            callbackFlowBuilder$collectTo$1.label = 1;
            if (super.e(g13Var, callbackFlowBuilder$collectTo$1) == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g13Var = (g13) callbackFlowBuilder$collectTo$1.L$0;
            p83.b(obj);
        }
        if (g13Var.u()) {
            return k34.f23233a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    protected ChannelFlow<T> g(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return new CallbackFlowBuilder(this.e, coroutineContext, i, bufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CallbackFlowBuilder(s31<? super g13<? super T>, ? super o40<? super k34>, ? extends Object> s31Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(s31Var, coroutineContext, i, bufferOverflow);
        this.e = s31Var;
    }
}
