package kotlinx.coroutines.channels;

import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1", f = "Deprecated.kt", l = {198, 199, 199}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$filter$1 extends SuspendLambda implements s31<g13<Object>, o40<? super k34>, Object> {
    final /* synthetic */ s31<Object, o40<? super Boolean>, Object> $predicate;
    final /* synthetic */ ReceiveChannel<Object> $this_filter;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChannelsKt__DeprecatedKt$filter$1(ReceiveChannel<Object> receiveChannel, s31<Object, ? super o40<? super Boolean>, ? extends Object> s31Var, o40<? super ChannelsKt__DeprecatedKt$filter$1> o40Var) {
        super(2, o40Var);
        this.$this_filter = receiveChannel;
        this.$predicate = s31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$filter$1 channelsKt__DeprecatedKt$filter$1 = new ChannelsKt__DeprecatedKt$filter$1(this.$this_filter, this.$predicate, o40Var);
        channelsKt__DeprecatedKt$filter$1.L$0 = obj;
        return channelsKt__DeprecatedKt$filter$1;
    }

    @Override // defpackage.s31
    public final Object invoke(g13<Object> g13Var, o40<? super k34> o40Var) {
        return ((ChannelsKt__DeprecatedKt$filter$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
    
        r11 = r0;
        r0 = r1;
        r1 = r6;
        r6 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ChannelIterator<Object> it;
        g13 g13Var;
        ChannelIterator<Object> channelIterator;
        Object obj2;
        ChannelsKt__DeprecatedKt$filter$1 channelsKt__DeprecatedKt$filter$1;
        ChannelsKt__DeprecatedKt$filter$1 channelsKt__DeprecatedKt$filter$12;
        g13 g13Var2;
        Object objA;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            g13 g13Var3 = (g13) this.L$0;
            it = this.$this_filter.iterator();
            g13Var = g13Var3;
        } else if (i == 1) {
            ChannelIterator<Object> channelIterator2 = (ChannelIterator) this.L$1;
            g13 g13Var4 = (g13) this.L$0;
            p83.b(obj);
            g13Var2 = g13Var4;
            channelIterator = channelIterator2;
            obj2 = objD;
            channelsKt__DeprecatedKt$filter$1 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i == 2) {
            Object obj3 = this.L$2;
            channelIterator = (ChannelIterator) this.L$1;
            g13 g13Var5 = (g13) this.L$0;
            p83.b(obj);
            g13 g13Var6 = g13Var5;
            Object obj4 = obj3;
            obj2 = objD;
            channelsKt__DeprecatedKt$filter$1 = this;
            if (!((Boolean) obj).booleanValue()) {
                channelsKt__DeprecatedKt$filter$1.L$0 = g13Var6;
                channelsKt__DeprecatedKt$filter$1.L$1 = channelIterator;
                channelsKt__DeprecatedKt$filter$1.L$2 = null;
                channelsKt__DeprecatedKt$filter$1.label = 3;
                if (g13Var6.m(obj4, channelsKt__DeprecatedKt$filter$1) == obj2) {
                    return obj2;
                }
                channelsKt__DeprecatedKt$filter$12 = channelsKt__DeprecatedKt$filter$1;
                objD = obj2;
                it = channelIterator;
                g13Var = g13Var6;
            }
            channelsKt__DeprecatedKt$filter$12.L$0 = g13Var;
            channelsKt__DeprecatedKt$filter$12.L$1 = it;
            channelsKt__DeprecatedKt$filter$12.L$2 = null;
            channelsKt__DeprecatedKt$filter$12.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$filter$12);
            if (objA == objD) {
                return objD;
            }
            Object obj5 = objD;
            channelsKt__DeprecatedKt$filter$1 = channelsKt__DeprecatedKt$filter$12;
            obj = objA;
            g13Var2 = g13Var;
            channelIterator = it;
            obj2 = obj5;
            if (((Boolean) obj).booleanValue()) {
                return k34.f23233a;
            }
            Object next = channelIterator.next();
            s31<Object, o40<? super Boolean>, Object> s31Var = channelsKt__DeprecatedKt$filter$1.$predicate;
            channelsKt__DeprecatedKt$filter$1.L$0 = g13Var2;
            channelsKt__DeprecatedKt$filter$1.L$1 = channelIterator;
            channelsKt__DeprecatedKt$filter$1.L$2 = next;
            channelsKt__DeprecatedKt$filter$1.label = 2;
            Object objInvoke = s31Var.invoke(next, channelsKt__DeprecatedKt$filter$1);
            if (objInvoke == obj2) {
                return obj2;
            }
            g13 g13Var7 = g13Var2;
            obj4 = next;
            obj = objInvoke;
            g13Var6 = g13Var7;
            if (!((Boolean) obj).booleanValue()) {
            }
            channelsKt__DeprecatedKt$filter$12.L$0 = g13Var;
            channelsKt__DeprecatedKt$filter$12.L$1 = it;
            channelsKt__DeprecatedKt$filter$12.L$2 = null;
            channelsKt__DeprecatedKt$filter$12.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$filter$12);
            if (objA == objD) {
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) this.L$1;
            g13Var = (g13) this.L$0;
            p83.b(obj);
        }
        channelsKt__DeprecatedKt$filter$12 = this;
        channelsKt__DeprecatedKt$filter$12.L$0 = g13Var;
        channelsKt__DeprecatedKt$filter$12.L$1 = it;
        channelsKt__DeprecatedKt$filter$12.L$2 = null;
        channelsKt__DeprecatedKt$filter$12.label = 1;
        objA = it.a(channelsKt__DeprecatedKt$filter$12);
        if (objA == objD) {
        }
    }
}
