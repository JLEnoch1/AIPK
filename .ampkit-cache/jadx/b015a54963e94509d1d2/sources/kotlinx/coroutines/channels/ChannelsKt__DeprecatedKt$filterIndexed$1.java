package kotlinx.coroutines.channels;

import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.rp;
import defpackage.s31;
import defpackage.t31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1", f = "Deprecated.kt", l = {211, 212, 212}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$filterIndexed$1 extends SuspendLambda implements s31 {
    final /* synthetic */ t31 $predicate;
    final /* synthetic */ ReceiveChannel $this_filterIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__DeprecatedKt$filterIndexed$1(ReceiveChannel receiveChannel, t31 t31Var, o40 o40Var) {
        super(2, o40Var);
        this.$this_filterIndexed = receiveChannel;
        this.$predicate = t31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$filterIndexed$1 channelsKt__DeprecatedKt$filterIndexed$1 = new ChannelsKt__DeprecatedKt$filterIndexed$1(this.$this_filterIndexed, this.$predicate, o40Var);
        channelsKt__DeprecatedKt$filterIndexed$1.L$0 = obj;
        return channelsKt__DeprecatedKt$filterIndexed$1;
    }

    @Override // defpackage.s31
    public final Object invoke(g13 g13Var, o40 o40Var) {
        return ((ChannelsKt__DeprecatedKt$filterIndexed$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        r13 = r0;
        r0 = r1;
        r7 = r8;
        r1 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        g13 g13Var;
        ChannelIterator it;
        int i;
        g13 g13Var2;
        Object obj2;
        ChannelsKt__DeprecatedKt$filterIndexed$1 channelsKt__DeprecatedKt$filterIndexed$1;
        ChannelsKt__DeprecatedKt$filterIndexed$1 channelsKt__DeprecatedKt$filterIndexed$12;
        ChannelIterator channelIterator;
        int i2;
        Object objA;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i3 = this.label;
        if (i3 == 0) {
            p83.b(obj);
            g13Var = (g13) this.L$0;
            it = this.$this_filterIndexed.iterator();
            i = 0;
        } else if (i3 == 1) {
            int i4 = this.I$0;
            ChannelIterator channelIterator2 = (ChannelIterator) this.L$1;
            g13 g13Var3 = (g13) this.L$0;
            p83.b(obj);
            g13Var2 = g13Var3;
            channelIterator = channelIterator2;
            i2 = i4;
            obj2 = objD;
            channelsKt__DeprecatedKt$filterIndexed$1 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i3 == 2) {
            int i5 = this.I$0;
            Object obj3 = this.L$2;
            ChannelIterator channelIterator3 = (ChannelIterator) this.L$1;
            g13Var2 = (g13) this.L$0;
            p83.b(obj);
            int i6 = i5;
            obj2 = objD;
            channelsKt__DeprecatedKt$filterIndexed$1 = this;
            ChannelIterator channelIterator4 = channelIterator3;
            Object obj4 = obj3;
            it = channelIterator4;
            if (!((Boolean) obj).booleanValue()) {
                channelsKt__DeprecatedKt$filterIndexed$1.L$0 = g13Var2;
                channelsKt__DeprecatedKt$filterIndexed$1.L$1 = it;
                channelsKt__DeprecatedKt$filterIndexed$1.L$2 = null;
                channelsKt__DeprecatedKt$filterIndexed$1.I$0 = i6;
                channelsKt__DeprecatedKt$filterIndexed$1.label = 3;
                if (g13Var2.m(obj4, channelsKt__DeprecatedKt$filterIndexed$1) == obj2) {
                    return obj2;
                }
                channelsKt__DeprecatedKt$filterIndexed$12 = channelsKt__DeprecatedKt$filterIndexed$1;
                objD = obj2;
                g13Var = g13Var2;
                i = i6;
            }
            channelsKt__DeprecatedKt$filterIndexed$12.L$0 = g13Var;
            channelsKt__DeprecatedKt$filterIndexed$12.L$1 = it;
            channelsKt__DeprecatedKt$filterIndexed$12.L$2 = null;
            channelsKt__DeprecatedKt$filterIndexed$12.I$0 = i;
            channelsKt__DeprecatedKt$filterIndexed$12.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$filterIndexed$12);
            if (objA == objD) {
                return objD;
            }
            Object obj5 = objD;
            channelsKt__DeprecatedKt$filterIndexed$1 = channelsKt__DeprecatedKt$filterIndexed$12;
            obj = objA;
            g13Var2 = g13Var;
            channelIterator = it;
            i2 = i;
            obj2 = obj5;
            if (((Boolean) obj).booleanValue()) {
                return k34.f23233a;
            }
            Object next = channelIterator.next();
            t31 t31Var = channelsKt__DeprecatedKt$filterIndexed$1.$predicate;
            i6 = i2 + 1;
            Integer numB = rp.b(i2);
            channelsKt__DeprecatedKt$filterIndexed$1.L$0 = g13Var2;
            channelsKt__DeprecatedKt$filterIndexed$1.L$1 = channelIterator;
            channelsKt__DeprecatedKt$filterIndexed$1.L$2 = next;
            channelsKt__DeprecatedKt$filterIndexed$1.I$0 = i6;
            channelsKt__DeprecatedKt$filterIndexed$1.label = 2;
            Object objInvoke = t31Var.invoke(numB, next, channelsKt__DeprecatedKt$filterIndexed$1);
            if (objInvoke == obj2) {
                return obj2;
            }
            channelIterator4 = channelIterator;
            obj4 = next;
            obj = objInvoke;
            it = channelIterator4;
            if (!((Boolean) obj).booleanValue()) {
            }
            channelsKt__DeprecatedKt$filterIndexed$12.L$0 = g13Var;
            channelsKt__DeprecatedKt$filterIndexed$12.L$1 = it;
            channelsKt__DeprecatedKt$filterIndexed$12.L$2 = null;
            channelsKt__DeprecatedKt$filterIndexed$12.I$0 = i;
            channelsKt__DeprecatedKt$filterIndexed$12.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$filterIndexed$12);
            if (objA == objD) {
            }
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            it = (ChannelIterator) this.L$1;
            g13Var = (g13) this.L$0;
            p83.b(obj);
        }
        channelsKt__DeprecatedKt$filterIndexed$12 = this;
        channelsKt__DeprecatedKt$filterIndexed$12.L$0 = g13Var;
        channelsKt__DeprecatedKt$filterIndexed$12.L$1 = it;
        channelsKt__DeprecatedKt$filterIndexed$12.L$2 = null;
        channelsKt__DeprecatedKt$filterIndexed$12.I$0 = i;
        channelsKt__DeprecatedKt$filterIndexed$12.label = 1;
        objA = it.a(channelsKt__DeprecatedKt$filterIndexed$12);
        if (objA == objD) {
        }
    }
}
