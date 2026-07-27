package kotlinx.coroutines.channels;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.uk1;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1", f = "Deprecated.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_LOADCONTROL_BUFFERINGTIMEOUT, MediaPlayer.MEDIA_PLAYER_OPTION_PRIMING_WORK_AROUND}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$withIndex$1 extends SuspendLambda implements s31 {
    final /* synthetic */ ReceiveChannel $this_withIndex;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__DeprecatedKt$withIndex$1(ReceiveChannel receiveChannel, o40 o40Var) {
        super(2, o40Var);
        this.$this_withIndex = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$withIndex$1 channelsKt__DeprecatedKt$withIndex$1 = new ChannelsKt__DeprecatedKt$withIndex$1(this.$this_withIndex, o40Var);
        channelsKt__DeprecatedKt$withIndex$1.L$0 = obj;
        return channelsKt__DeprecatedKt$withIndex$1;
    }

    @Override // defpackage.s31
    public final Object invoke(g13 g13Var, o40 o40Var) {
        return ((ChannelsKt__DeprecatedKt$withIndex$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007f -> B:11:0x0047). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        g13 g13Var;
        ChannelIterator it;
        int i;
        ChannelsKt__DeprecatedKt$withIndex$1 channelsKt__DeprecatedKt$withIndex$1;
        ChannelsKt__DeprecatedKt$withIndex$1 channelsKt__DeprecatedKt$withIndex$12;
        g13 g13Var2;
        ChannelIterator channelIterator;
        int i2;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i3 = this.label;
        if (i3 == 0) {
            p83.b(obj);
            g13Var = (g13) this.L$0;
            it = this.$this_withIndex.iterator();
            i = 0;
            channelsKt__DeprecatedKt$withIndex$1 = this;
        } else if (i3 == 1) {
            i2 = this.I$0;
            channelIterator = (ChannelIterator) this.L$1;
            g13Var2 = (g13) this.L$0;
            p83.b(obj);
            channelsKt__DeprecatedKt$withIndex$12 = this;
            if (((Boolean) obj).booleanValue()) {
                return k34.f23233a;
            }
            int i4 = i2 + 1;
            uk1 uk1Var = new uk1(i2, channelIterator.next());
            channelsKt__DeprecatedKt$withIndex$12.L$0 = g13Var2;
            channelsKt__DeprecatedKt$withIndex$12.L$1 = channelIterator;
            channelsKt__DeprecatedKt$withIndex$12.I$0 = i4;
            channelsKt__DeprecatedKt$withIndex$12.label = 2;
            if (g13Var2.m(uk1Var, channelsKt__DeprecatedKt$withIndex$12) == objD) {
                return objD;
            }
            it = channelIterator;
            g13Var = g13Var2;
            channelsKt__DeprecatedKt$withIndex$1 = channelsKt__DeprecatedKt$withIndex$12;
            i = i4;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = this.I$0;
            ChannelIterator channelIterator2 = (ChannelIterator) this.L$1;
            g13 g13Var3 = (g13) this.L$0;
            p83.b(obj);
            g13Var = g13Var3;
            channelsKt__DeprecatedKt$withIndex$1 = this;
            i = i5;
            it = channelIterator2;
        }
        channelsKt__DeprecatedKt$withIndex$1.L$0 = g13Var;
        channelsKt__DeprecatedKt$withIndex$1.L$1 = it;
        channelsKt__DeprecatedKt$withIndex$1.I$0 = i;
        channelsKt__DeprecatedKt$withIndex$1.label = 1;
        Object objA = it.a(channelsKt__DeprecatedKt$withIndex$1);
        if (objA == objD) {
            return objD;
        }
        ChannelsKt__DeprecatedKt$withIndex$1 channelsKt__DeprecatedKt$withIndex$13 = channelsKt__DeprecatedKt$withIndex$1;
        g13Var2 = g13Var;
        obj = objA;
        channelsKt__DeprecatedKt$withIndex$12 = channelsKt__DeprecatedKt$withIndex$13;
        int i6 = i;
        channelIterator = it;
        i2 = i6;
        if (((Boolean) obj).booleanValue()) {
        }
    }
}
