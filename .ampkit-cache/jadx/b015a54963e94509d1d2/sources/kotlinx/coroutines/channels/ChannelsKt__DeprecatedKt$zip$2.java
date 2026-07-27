package kotlinx.coroutines.channels;

import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2", f = "Deprecated.kt", l = {487, 469, 471}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$zip$2 extends SuspendLambda implements s31<g13<Object>, o40<? super k34>, Object> {
    final /* synthetic */ ReceiveChannel<Object> $other;
    final /* synthetic */ ReceiveChannel<Object> $this_zip;
    final /* synthetic */ s31<Object, Object, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__DeprecatedKt$zip$2(ReceiveChannel<Object> receiveChannel, ReceiveChannel<Object> receiveChannel2, s31<Object, Object, Object> s31Var, o40<? super ChannelsKt__DeprecatedKt$zip$2> o40Var) {
        super(2, o40Var);
        this.$other = receiveChannel;
        this.$this_zip = receiveChannel2;
        this.$transform = s31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$zip$2 channelsKt__DeprecatedKt$zip$2 = new ChannelsKt__DeprecatedKt$zip$2(this.$other, this.$this_zip, this.$transform, o40Var);
        channelsKt__DeprecatedKt$zip$2.L$0 = obj;
        return channelsKt__DeprecatedKt$zip$2;
    }

    @Override // defpackage.s31
    public final Object invoke(g13<Object> g13Var, o40<? super k34> o40Var) {
        return ((ChannelsKt__DeprecatedKt$zip$2) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0093, code lost:
    
        r14 = r0;
        r0 = r1;
        r1 = r6;
        r6 = r8;
        r7 = r9;
        r8 = r10;
        r9 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b9 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #3 {all -> 0x0056, blocks: (B:26:0x00b1, B:28:0x00b9, B:40:0x0109, B:13:0x004a), top: B:54:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e1 A[Catch: all -> 0x0106, TRY_LEAVE, TryCatch #2 {all -> 0x0106, blocks: (B:32:0x00d9, B:34:0x00e1), top: B:52:0x00d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0109 A[Catch: all -> 0x0056, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0056, blocks: (B:26:0x00b1, B:28:0x00b9, B:40:0x0109, B:13:0x004a), top: B:54:0x004a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ReceiveChannel<Object> receiveChannel;
        s31<Object, Object, Object> s31Var;
        g13 g13Var;
        ChannelsKt__DeprecatedKt$zip$2 channelsKt__DeprecatedKt$zip$2;
        ChannelIterator<Object> channelIterator;
        ChannelIterator<Object> it;
        ReceiveChannel<Object> receiveChannel2;
        g13 g13Var2;
        ChannelIterator<Object> channelIterator2;
        s31<Object, Object, Object> s31Var2;
        ReceiveChannel<Object> receiveChannel3;
        Object obj2;
        ChannelIterator<Object> channelIterator3;
        Object obj3;
        ChannelsKt__DeprecatedKt$zip$2 channelsKt__DeprecatedKt$zip$22;
        g13 g13Var3;
        ChannelIterator<Object> channelIterator4;
        s31<Object, Object, Object> s31Var3;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        try {
            if (i == 0) {
                p83.b(obj);
                g13 g13Var4 = (g13) this.L$0;
                ChannelIterator<Object> it2 = this.$other.iterator();
                receiveChannel = this.$this_zip;
                s31Var = this.$transform;
                g13Var = g13Var4;
                channelsKt__DeprecatedKt$zip$2 = this;
                channelIterator = it2;
                it = receiveChannel.iterator();
            } else if (i == 1) {
                ChannelIterator<Object> channelIterator5 = (ChannelIterator) this.L$4;
                ReceiveChannel<Object> receiveChannel4 = (ReceiveChannel) this.L$3;
                s31<Object, Object, Object> s31Var4 = (s31) this.L$2;
                ChannelIterator<Object> channelIterator6 = (ChannelIterator) this.L$1;
                g13 g13Var5 = (g13) this.L$0;
                p83.b(obj);
                g13Var3 = g13Var5;
                channelIterator4 = channelIterator6;
                s31Var3 = s31Var4;
                receiveChannel2 = receiveChannel4;
                channelIterator3 = channelIterator5;
                obj3 = objD;
                channelsKt__DeprecatedKt$zip$22 = this;
                if (((Boolean) obj).booleanValue()) {
                    k34 k34Var = k34.f23233a;
                    b.b(receiveChannel2, null);
                    return k34.f23233a;
                }
                Object next = channelIterator3.next();
                channelsKt__DeprecatedKt$zip$22.L$0 = g13Var3;
                channelsKt__DeprecatedKt$zip$22.L$1 = channelIterator4;
                channelsKt__DeprecatedKt$zip$22.L$2 = s31Var3;
                channelsKt__DeprecatedKt$zip$22.L$3 = receiveChannel2;
                channelsKt__DeprecatedKt$zip$22.L$4 = channelIterator3;
                channelsKt__DeprecatedKt$zip$22.L$5 = next;
                channelsKt__DeprecatedKt$zip$22.label = 2;
                Object objA = channelIterator4.a(channelsKt__DeprecatedKt$zip$22);
                if (objA == obj3) {
                    return obj3;
                }
                ReceiveChannel<Object> receiveChannel5 = receiveChannel2;
                obj2 = next;
                obj = objA;
                g13Var2 = g13Var3;
                channelIterator2 = channelIterator4;
                s31Var2 = s31Var3;
                receiveChannel3 = receiveChannel5;
                if (!((Boolean) obj).booleanValue()) {
                }
            } else if (i == 2) {
                Object obj4 = this.L$5;
                channelIterator3 = (ChannelIterator) this.L$4;
                receiveChannel2 = (ReceiveChannel) this.L$3;
                s31<Object, Object, Object> s31Var5 = (s31) this.L$2;
                ChannelIterator<Object> channelIterator7 = (ChannelIterator) this.L$1;
                g13 g13Var6 = (g13) this.L$0;
                try {
                    p83.b(obj);
                    g13Var2 = g13Var6;
                    channelIterator2 = channelIterator7;
                    s31Var2 = s31Var5;
                    receiveChannel3 = receiveChannel2;
                    obj2 = obj4;
                    obj3 = objD;
                    channelsKt__DeprecatedKt$zip$22 = this;
                    try {
                        if (!((Boolean) obj).booleanValue()) {
                            Object objInvoke = s31Var2.invoke(obj2, channelIterator2.next());
                            channelsKt__DeprecatedKt$zip$22.L$0 = g13Var2;
                            channelsKt__DeprecatedKt$zip$22.L$1 = channelIterator2;
                            channelsKt__DeprecatedKt$zip$22.L$2 = s31Var2;
                            channelsKt__DeprecatedKt$zip$22.L$3 = receiveChannel3;
                            channelsKt__DeprecatedKt$zip$22.L$4 = channelIterator3;
                            channelsKt__DeprecatedKt$zip$22.L$5 = null;
                            channelsKt__DeprecatedKt$zip$22.label = 3;
                            if (g13Var2.m(objInvoke, channelsKt__DeprecatedKt$zip$22) == obj3) {
                                return obj3;
                            }
                            channelsKt__DeprecatedKt$zip$2 = channelsKt__DeprecatedKt$zip$22;
                            objD = obj3;
                            it = channelIterator3;
                            receiveChannel = receiveChannel3;
                            s31Var = s31Var2;
                            channelIterator = channelIterator2;
                            g13Var = g13Var2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        receiveChannel = receiveChannel3;
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            b.b(receiveChannel, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    receiveChannel = receiveChannel2;
                    throw th;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (ChannelIterator) this.L$4;
                receiveChannel = (ReceiveChannel) this.L$3;
                s31Var = (s31) this.L$2;
                channelIterator = (ChannelIterator) this.L$1;
                g13Var = (g13) this.L$0;
                p83.b(obj);
                channelsKt__DeprecatedKt$zip$2 = this;
            }
            channelsKt__DeprecatedKt$zip$2.L$0 = g13Var;
            channelsKt__DeprecatedKt$zip$2.L$1 = channelIterator;
            channelsKt__DeprecatedKt$zip$2.L$2 = s31Var;
            channelsKt__DeprecatedKt$zip$2.L$3 = receiveChannel;
            channelsKt__DeprecatedKt$zip$2.L$4 = it;
            channelsKt__DeprecatedKt$zip$2.L$5 = null;
            channelsKt__DeprecatedKt$zip$2.label = 1;
            Object objA2 = it.a(channelsKt__DeprecatedKt$zip$2);
            if (objA2 == objD) {
                return objD;
            }
            Object obj5 = objD;
            channelsKt__DeprecatedKt$zip$22 = channelsKt__DeprecatedKt$zip$2;
            obj = objA2;
            g13Var3 = g13Var;
            channelIterator4 = channelIterator;
            s31Var3 = s31Var;
            receiveChannel2 = receiveChannel;
            channelIterator3 = it;
            obj3 = obj5;
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
