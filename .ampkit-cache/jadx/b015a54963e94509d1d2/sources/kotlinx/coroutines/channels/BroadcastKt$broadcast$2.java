package kotlinx.coroutines.channels;

import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.channels.BroadcastKt$broadcast$2", f = "Broadcast.kt", l = {53, 54}, m = "invokeSuspend")
final class BroadcastKt$broadcast$2 extends SuspendLambda implements s31<g13<Object>, o40<? super k34>, Object> {
    final /* synthetic */ ReceiveChannel<Object> $this_broadcast;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BroadcastKt$broadcast$2(ReceiveChannel<Object> receiveChannel, o40<? super BroadcastKt$broadcast$2> o40Var) {
        super(2, o40Var);
        this.$this_broadcast = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        BroadcastKt$broadcast$2 broadcastKt$broadcast$2 = new BroadcastKt$broadcast$2(this.$this_broadcast, o40Var);
        broadcastKt$broadcast$2.L$0 = obj;
        return broadcastKt$broadcast$2;
    }

    @Override // defpackage.s31
    public final Object invoke(g13<Object> g13Var, o40<? super k34> o40Var) {
        return ((BroadcastKt$broadcast$2) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0068 -> B:12:0x003e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        g13 g13Var;
        ChannelIterator<Object> it;
        BroadcastKt$broadcast$2 broadcastKt$broadcast$2;
        Object objA;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            g13Var = (g13) this.L$0;
            it = this.$this_broadcast.iterator();
        } else if (i == 1) {
            it = (ChannelIterator) this.L$1;
            g13 g13Var2 = (g13) this.L$0;
            p83.b(obj);
            BroadcastKt$broadcast$2 broadcastKt$broadcast$22 = this;
            if (!((Boolean) obj).booleanValue()) {
                Object next = it.next();
                broadcastKt$broadcast$22.L$0 = g13Var2;
                broadcastKt$broadcast$22.L$1 = it;
                broadcastKt$broadcast$22.label = 2;
                if (g13Var2.m(next, broadcastKt$broadcast$22) == objD) {
                    return objD;
                }
                g13Var = g13Var2;
                broadcastKt$broadcast$2 = broadcastKt$broadcast$22;
                broadcastKt$broadcast$2.L$0 = g13Var;
                broadcastKt$broadcast$2.L$1 = it;
                broadcastKt$broadcast$2.label = 1;
                objA = it.a(broadcastKt$broadcast$2);
                if (objA != objD) {
                    return objD;
                }
                BroadcastKt$broadcast$2 broadcastKt$broadcast$23 = broadcastKt$broadcast$2;
                g13Var2 = g13Var;
                obj = objA;
                broadcastKt$broadcast$22 = broadcastKt$broadcast$23;
                if (!((Boolean) obj).booleanValue()) {
                    return k34.f23233a;
                }
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) this.L$1;
            g13 g13Var3 = (g13) this.L$0;
            p83.b(obj);
            g13Var = g13Var3;
        }
        broadcastKt$broadcast$2 = this;
        broadcastKt$broadcast$2.L$0 = g13Var;
        broadcastKt$broadcast$2.L$1 = it;
        broadcastKt$broadcast$2.label = 1;
        objA = it.a(broadcastKt$broadcast$2);
        if (objA != objD) {
        }
    }
}
