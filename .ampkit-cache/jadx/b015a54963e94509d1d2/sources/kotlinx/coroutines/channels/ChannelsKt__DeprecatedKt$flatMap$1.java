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
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1", f = "Deprecated.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RENDER_STALL_THRESHOLD, 322, 322}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$flatMap$1 extends SuspendLambda implements s31 {
    final /* synthetic */ ReceiveChannel $this_flatMap;
    final /* synthetic */ s31 $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__DeprecatedKt$flatMap$1(ReceiveChannel receiveChannel, s31 s31Var, o40 o40Var) {
        super(2, o40Var);
        this.$this_flatMap = receiveChannel;
        this.$transform = s31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$flatMap$1 channelsKt__DeprecatedKt$flatMap$1 = new ChannelsKt__DeprecatedKt$flatMap$1(this.$this_flatMap, this.$transform, o40Var);
        channelsKt__DeprecatedKt$flatMap$1.L$0 = obj;
        return channelsKt__DeprecatedKt$flatMap$1;
    }

    @Override // defpackage.s31
    public final Object invoke(g13 g13Var, o40 o40Var) {
        return ((ChannelsKt__DeprecatedKt$flatMap$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0091 -> B:14:0x0054). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ChannelIterator it;
        g13 g13Var;
        g13 g13Var2;
        ChannelIterator channelIterator;
        Object obj2;
        ChannelsKt__DeprecatedKt$flatMap$1 channelsKt__DeprecatedKt$flatMap$1;
        ChannelsKt__DeprecatedKt$flatMap$1 channelsKt__DeprecatedKt$flatMap$12;
        Object objA;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            g13 g13Var3 = (g13) this.L$0;
            it = this.$this_flatMap.iterator();
            g13Var = g13Var3;
        } else if (i == 1) {
            ChannelIterator channelIterator2 = (ChannelIterator) this.L$1;
            g13 g13Var4 = (g13) this.L$0;
            p83.b(obj);
            g13Var2 = g13Var4;
            channelIterator = channelIterator2;
            obj2 = objD;
            channelsKt__DeprecatedKt$flatMap$1 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i == 2) {
            ChannelIterator channelIterator3 = (ChannelIterator) this.L$1;
            g13 g13Var5 = (g13) this.L$0;
            p83.b(obj);
            g13Var2 = g13Var5;
            channelIterator = channelIterator3;
            obj2 = objD;
            channelsKt__DeprecatedKt$flatMap$1 = this;
            channelsKt__DeprecatedKt$flatMap$1.L$0 = g13Var2;
            channelsKt__DeprecatedKt$flatMap$1.L$1 = channelIterator;
            channelsKt__DeprecatedKt$flatMap$1.label = 3;
            if (b.s((ReceiveChannel) obj, g13Var2, channelsKt__DeprecatedKt$flatMap$1) != obj2) {
                return obj2;
            }
            channelsKt__DeprecatedKt$flatMap$12 = channelsKt__DeprecatedKt$flatMap$1;
            objD = obj2;
            it = channelIterator;
            g13Var = g13Var2;
            channelsKt__DeprecatedKt$flatMap$12.L$0 = g13Var;
            channelsKt__DeprecatedKt$flatMap$12.L$1 = it;
            channelsKt__DeprecatedKt$flatMap$12.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$flatMap$12);
            if (objA != objD) {
                return objD;
            }
            Object obj3 = objD;
            channelsKt__DeprecatedKt$flatMap$1 = channelsKt__DeprecatedKt$flatMap$12;
            obj = objA;
            g13Var2 = g13Var;
            channelIterator = it;
            obj2 = obj3;
            if (((Boolean) obj).booleanValue()) {
                return k34.f23233a;
            }
            Object next = channelIterator.next();
            s31 s31Var = channelsKt__DeprecatedKt$flatMap$1.$transform;
            channelsKt__DeprecatedKt$flatMap$1.L$0 = g13Var2;
            channelsKt__DeprecatedKt$flatMap$1.L$1 = channelIterator;
            channelsKt__DeprecatedKt$flatMap$1.label = 2;
            obj = s31Var.invoke(next, channelsKt__DeprecatedKt$flatMap$1);
            if (obj == obj2) {
                return obj2;
            }
            channelsKt__DeprecatedKt$flatMap$1.L$0 = g13Var2;
            channelsKt__DeprecatedKt$flatMap$1.L$1 = channelIterator;
            channelsKt__DeprecatedKt$flatMap$1.label = 3;
            if (b.s((ReceiveChannel) obj, g13Var2, channelsKt__DeprecatedKt$flatMap$1) != obj2) {
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) this.L$1;
            g13Var = (g13) this.L$0;
            p83.b(obj);
        }
        channelsKt__DeprecatedKt$flatMap$12 = this;
        channelsKt__DeprecatedKt$flatMap$12.L$0 = g13Var;
        channelsKt__DeprecatedKt$flatMap$12.L$1 = it;
        channelsKt__DeprecatedKt$flatMap$12.label = 1;
        objA = it.a(channelsKt__DeprecatedKt$flatMap$12);
        if (objA != objD) {
        }
    }
}
