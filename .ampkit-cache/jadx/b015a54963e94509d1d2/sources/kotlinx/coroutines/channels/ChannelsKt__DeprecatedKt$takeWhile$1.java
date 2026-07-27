package kotlinx.coroutines.channels;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$takeWhile$1", f = "Deprecated.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME, 270, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$takeWhile$1 extends SuspendLambda implements s31 {
    final /* synthetic */ s31 $predicate;
    final /* synthetic */ ReceiveChannel $this_takeWhile;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__DeprecatedKt$takeWhile$1(ReceiveChannel receiveChannel, s31 s31Var, o40 o40Var) {
        super(2, o40Var);
        this.$this_takeWhile = receiveChannel;
        this.$predicate = s31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$takeWhile$1 channelsKt__DeprecatedKt$takeWhile$1 = new ChannelsKt__DeprecatedKt$takeWhile$1(this.$this_takeWhile, this.$predicate, o40Var);
        channelsKt__DeprecatedKt$takeWhile$1.L$0 = obj;
        return channelsKt__DeprecatedKt$takeWhile$1;
    }

    @Override // defpackage.s31
    public final Object invoke(g13 g13Var, o40 o40Var) {
        return ((ChannelsKt__DeprecatedKt$takeWhile$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a7 -> B:14:0x0057). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ChannelIterator it;
        g13 g13Var;
        Object obj2;
        ChannelsKt__DeprecatedKt$takeWhile$1 channelsKt__DeprecatedKt$takeWhile$1;
        ChannelsKt__DeprecatedKt$takeWhile$1 channelsKt__DeprecatedKt$takeWhile$12;
        g13 g13Var2;
        ChannelIterator channelIterator;
        Object objA;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            g13 g13Var3 = (g13) this.L$0;
            it = this.$this_takeWhile.iterator();
            g13Var = g13Var3;
        } else if (i == 1) {
            ChannelIterator channelIterator2 = (ChannelIterator) this.L$1;
            g13 g13Var4 = (g13) this.L$0;
            p83.b(obj);
            g13Var2 = g13Var4;
            channelIterator = channelIterator2;
            obj2 = objD;
            channelsKt__DeprecatedKt$takeWhile$1 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i == 2) {
            Object obj3 = this.L$2;
            ChannelIterator channelIterator3 = (ChannelIterator) this.L$1;
            g13 g13Var5 = (g13) this.L$0;
            p83.b(obj);
            g13 g13Var6 = g13Var5;
            ChannelIterator channelIterator4 = channelIterator3;
            Object obj4 = obj3;
            obj2 = objD;
            channelsKt__DeprecatedKt$takeWhile$1 = this;
            if (((Boolean) obj).booleanValue()) {
                return k34.f23233a;
            }
            channelsKt__DeprecatedKt$takeWhile$1.L$0 = g13Var6;
            channelsKt__DeprecatedKt$takeWhile$1.L$1 = channelIterator4;
            channelsKt__DeprecatedKt$takeWhile$1.L$2 = null;
            channelsKt__DeprecatedKt$takeWhile$1.label = 3;
            if (g13Var6.m(obj4, channelsKt__DeprecatedKt$takeWhile$1) == obj2) {
                return obj2;
            }
            channelsKt__DeprecatedKt$takeWhile$12 = channelsKt__DeprecatedKt$takeWhile$1;
            objD = obj2;
            it = channelIterator4;
            g13Var = g13Var6;
            channelsKt__DeprecatedKt$takeWhile$12.L$0 = g13Var;
            channelsKt__DeprecatedKt$takeWhile$12.L$1 = it;
            channelsKt__DeprecatedKt$takeWhile$12.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$takeWhile$12);
            if (objA != objD) {
                return objD;
            }
            Object obj5 = objD;
            channelsKt__DeprecatedKt$takeWhile$1 = channelsKt__DeprecatedKt$takeWhile$12;
            obj = objA;
            g13Var2 = g13Var;
            channelIterator = it;
            obj2 = obj5;
            if (((Boolean) obj).booleanValue()) {
                return k34.f23233a;
            }
            Object next = channelIterator.next();
            s31 s31Var = channelsKt__DeprecatedKt$takeWhile$1.$predicate;
            channelsKt__DeprecatedKt$takeWhile$1.L$0 = g13Var2;
            channelsKt__DeprecatedKt$takeWhile$1.L$1 = channelIterator;
            channelsKt__DeprecatedKt$takeWhile$1.L$2 = next;
            channelsKt__DeprecatedKt$takeWhile$1.label = 2;
            Object objInvoke = s31Var.invoke(next, channelsKt__DeprecatedKt$takeWhile$1);
            if (objInvoke == obj2) {
                return obj2;
            }
            ChannelIterator channelIterator5 = channelIterator;
            obj4 = next;
            obj = objInvoke;
            g13Var6 = g13Var2;
            channelIterator4 = channelIterator5;
            if (((Boolean) obj).booleanValue()) {
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) this.L$1;
            g13Var = (g13) this.L$0;
            p83.b(obj);
        }
        channelsKt__DeprecatedKt$takeWhile$12 = this;
        channelsKt__DeprecatedKt$takeWhile$12.L$0 = g13Var;
        channelsKt__DeprecatedKt$takeWhile$12.L$1 = it;
        channelsKt__DeprecatedKt$takeWhile$12.label = 1;
        objA = it.a(channelsKt__DeprecatedKt$takeWhile$12);
        if (objA != objD) {
        }
    }
}
