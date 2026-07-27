package kotlinx.coroutines.channels;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import java.util.HashSet;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1", f = "Deprecated.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$distinctBy$1 extends SuspendLambda implements s31<g13<Object>, o40<? super k34>, Object> {
    final /* synthetic */ s31<Object, o40<Object>, Object> $selector;
    final /* synthetic */ ReceiveChannel<Object> $this_distinctBy;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChannelsKt__DeprecatedKt$distinctBy$1(ReceiveChannel<Object> receiveChannel, s31<Object, ? super o40<Object>, ? extends Object> s31Var, o40<? super ChannelsKt__DeprecatedKt$distinctBy$1> o40Var) {
        super(2, o40Var);
        this.$this_distinctBy = receiveChannel;
        this.$selector = s31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$distinctBy$1 channelsKt__DeprecatedKt$distinctBy$1 = new ChannelsKt__DeprecatedKt$distinctBy$1(this.$this_distinctBy, this.$selector, o40Var);
        channelsKt__DeprecatedKt$distinctBy$1.L$0 = obj;
        return channelsKt__DeprecatedKt$distinctBy$1;
    }

    @Override // defpackage.s31
    public final Object invoke(g13<Object> g13Var, o40<? super k34> o40Var) {
        return ((ChannelsKt__DeprecatedKt$distinctBy$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c5 -> B:29:0x00cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00d2 -> B:13:0x0071). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        g13 g13Var;
        ChannelsKt__DeprecatedKt$distinctBy$1 channelsKt__DeprecatedKt$distinctBy$1;
        HashSet hashSet;
        ChannelIterator<Object> it;
        g13 g13Var2;
        HashSet hashSet2;
        Object obj2;
        ChannelIterator<Object> channelIterator;
        Object obj3;
        ChannelsKt__DeprecatedKt$distinctBy$1 channelsKt__DeprecatedKt$distinctBy$12;
        g13 g13Var3;
        HashSet hashSet3;
        Object objA;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            g13 g13Var4 = (g13) this.L$0;
            HashSet hashSet4 = new HashSet();
            g13Var = g13Var4;
            channelsKt__DeprecatedKt$distinctBy$1 = this;
            hashSet = hashSet4;
            it = this.$this_distinctBy.iterator();
            channelsKt__DeprecatedKt$distinctBy$1.L$0 = g13Var;
            channelsKt__DeprecatedKt$distinctBy$1.L$1 = hashSet;
            channelsKt__DeprecatedKt$distinctBy$1.L$2 = it;
            channelsKt__DeprecatedKt$distinctBy$1.L$3 = null;
            channelsKt__DeprecatedKt$distinctBy$1.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$distinctBy$1);
            if (objA != objD) {
            }
        } else if (i == 1) {
            ChannelIterator<Object> channelIterator2 = (ChannelIterator) this.L$2;
            HashSet hashSet5 = (HashSet) this.L$1;
            g13 g13Var5 = (g13) this.L$0;
            p83.b(obj);
            g13Var3 = g13Var5;
            hashSet3 = hashSet5;
            channelIterator = channelIterator2;
            obj3 = objD;
            channelsKt__DeprecatedKt$distinctBy$12 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i == 2) {
            Object obj4 = this.L$3;
            channelIterator = (ChannelIterator) this.L$2;
            HashSet hashSet6 = (HashSet) this.L$1;
            g13 g13Var6 = (g13) this.L$0;
            p83.b(obj);
            g13Var2 = g13Var6;
            hashSet2 = hashSet6;
            obj2 = obj4;
            obj3 = objD;
            channelsKt__DeprecatedKt$distinctBy$12 = this;
            if (hashSet2.contains(obj)) {
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj5 = this.L$3;
            channelIterator = (ChannelIterator) this.L$2;
            HashSet hashSet7 = (HashSet) this.L$1;
            g13 g13Var7 = (g13) this.L$0;
            p83.b(obj);
            channelsKt__DeprecatedKt$distinctBy$1 = this;
            hashSet7.add(obj5);
            it = channelIterator;
            hashSet = hashSet7;
            g13Var = g13Var7;
            channelsKt__DeprecatedKt$distinctBy$1.L$0 = g13Var;
            channelsKt__DeprecatedKt$distinctBy$1.L$1 = hashSet;
            channelsKt__DeprecatedKt$distinctBy$1.L$2 = it;
            channelsKt__DeprecatedKt$distinctBy$1.L$3 = null;
            channelsKt__DeprecatedKt$distinctBy$1.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$distinctBy$1);
            if (objA != objD) {
                return objD;
            }
            Object obj6 = objD;
            channelsKt__DeprecatedKt$distinctBy$12 = channelsKt__DeprecatedKt$distinctBy$1;
            obj = objA;
            g13Var3 = g13Var;
            hashSet3 = hashSet;
            channelIterator = it;
            obj3 = obj6;
            if (((Boolean) obj).booleanValue()) {
                return k34.f23233a;
            }
            Object next = channelIterator.next();
            s31<Object, o40<Object>, Object> s31Var = channelsKt__DeprecatedKt$distinctBy$12.$selector;
            channelsKt__DeprecatedKt$distinctBy$12.L$0 = g13Var3;
            channelsKt__DeprecatedKt$distinctBy$12.L$1 = hashSet3;
            channelsKt__DeprecatedKt$distinctBy$12.L$2 = channelIterator;
            channelsKt__DeprecatedKt$distinctBy$12.L$3 = next;
            channelsKt__DeprecatedKt$distinctBy$12.label = 2;
            Object objInvoke = s31Var.invoke(next, channelsKt__DeprecatedKt$distinctBy$12);
            if (objInvoke == obj3) {
                return obj3;
            }
            HashSet hashSet8 = hashSet3;
            obj2 = next;
            obj = objInvoke;
            g13Var2 = g13Var3;
            hashSet2 = hashSet8;
            if (hashSet2.contains(obj)) {
                channelsKt__DeprecatedKt$distinctBy$12.L$0 = g13Var2;
                channelsKt__DeprecatedKt$distinctBy$12.L$1 = hashSet2;
                channelsKt__DeprecatedKt$distinctBy$12.L$2 = channelIterator;
                channelsKt__DeprecatedKt$distinctBy$12.L$3 = obj;
                channelsKt__DeprecatedKt$distinctBy$12.label = 3;
                if (g13Var2.m(obj2, channelsKt__DeprecatedKt$distinctBy$12) == obj3) {
                    return obj3;
                }
                hashSet7 = hashSet2;
                g13Var7 = g13Var2;
                Object obj7 = obj3;
                obj5 = obj;
                channelsKt__DeprecatedKt$distinctBy$1 = channelsKt__DeprecatedKt$distinctBy$12;
                objD = obj7;
                hashSet7.add(obj5);
                it = channelIterator;
                hashSet = hashSet7;
                g13Var = g13Var7;
                channelsKt__DeprecatedKt$distinctBy$1.L$0 = g13Var;
                channelsKt__DeprecatedKt$distinctBy$1.L$1 = hashSet;
                channelsKt__DeprecatedKt$distinctBy$1.L$2 = it;
                channelsKt__DeprecatedKt$distinctBy$1.L$3 = null;
                channelsKt__DeprecatedKt$distinctBy$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$distinctBy$1);
                if (objA != objD) {
                }
            } else {
                channelsKt__DeprecatedKt$distinctBy$1 = channelsKt__DeprecatedKt$distinctBy$12;
                objD = obj3;
                it = channelIterator;
                hashSet = hashSet2;
                g13Var = g13Var2;
                channelsKt__DeprecatedKt$distinctBy$1.L$0 = g13Var;
                channelsKt__DeprecatedKt$distinctBy$1.L$1 = hashSet;
                channelsKt__DeprecatedKt$distinctBy$1.L$2 = it;
                channelsKt__DeprecatedKt$distinctBy$1.L$3 = null;
                channelsKt__DeprecatedKt$distinctBy$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$distinctBy$1);
                if (objA != objD) {
                }
            }
        }
    }
}
