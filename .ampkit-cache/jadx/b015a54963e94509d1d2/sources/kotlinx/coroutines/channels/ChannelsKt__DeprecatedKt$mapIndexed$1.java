package kotlinx.coroutines.channels;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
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
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1", f = "Deprecated.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_PTS, MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_PTS}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$mapIndexed$1 extends SuspendLambda implements s31<g13<Object>, o40<? super k34>, Object> {
    final /* synthetic */ ReceiveChannel<Object> $this_mapIndexed;
    final /* synthetic */ t31<Integer, Object, o40<Object>, Object> $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChannelsKt__DeprecatedKt$mapIndexed$1(ReceiveChannel<Object> receiveChannel, t31<? super Integer, Object, ? super o40<Object>, ? extends Object> t31Var, o40<? super ChannelsKt__DeprecatedKt$mapIndexed$1> o40Var) {
        super(2, o40Var);
        this.$this_mapIndexed = receiveChannel;
        this.$transform = t31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$mapIndexed$1 channelsKt__DeprecatedKt$mapIndexed$1 = new ChannelsKt__DeprecatedKt$mapIndexed$1(this.$this_mapIndexed, this.$transform, o40Var);
        channelsKt__DeprecatedKt$mapIndexed$1.L$0 = obj;
        return channelsKt__DeprecatedKt$mapIndexed$1;
    }

    @Override // defpackage.s31
    public final Object invoke(g13<Object> g13Var, o40<? super k34> o40Var) {
        return ((ChannelsKt__DeprecatedKt$mapIndexed$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00ab -> B:13:0x005c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        g13 g13Var;
        ChannelsKt__DeprecatedKt$mapIndexed$1 channelsKt__DeprecatedKt$mapIndexed$1;
        ChannelIterator<Object> it;
        int i;
        ChannelsKt__DeprecatedKt$mapIndexed$1 channelsKt__DeprecatedKt$mapIndexed$12;
        g13 g13Var2;
        ChannelIterator<Object> channelIterator;
        g13 g13Var3;
        ChannelsKt__DeprecatedKt$mapIndexed$1 channelsKt__DeprecatedKt$mapIndexed$13;
        g13 g13Var4;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = this.label;
        if (i2 == 0) {
            p83.b(obj);
            g13Var = (g13) this.L$0;
            channelsKt__DeprecatedKt$mapIndexed$1 = this;
            it = this.$this_mapIndexed.iterator();
            i = 0;
        } else if (i2 == 1) {
            i = this.I$0;
            it = (ChannelIterator) this.L$1;
            g13Var4 = (g13) this.L$0;
            p83.b(obj);
            channelsKt__DeprecatedKt$mapIndexed$13 = this;
            if (((Boolean) obj).booleanValue()) {
                return k34.f23233a;
            }
            Object next = it.next();
            t31<Integer, Object, o40<Object>, Object> t31Var = channelsKt__DeprecatedKt$mapIndexed$13.$transform;
            int i3 = i + 1;
            Integer numB = rp.b(i);
            channelsKt__DeprecatedKt$mapIndexed$13.L$0 = g13Var4;
            channelsKt__DeprecatedKt$mapIndexed$13.L$1 = it;
            channelsKt__DeprecatedKt$mapIndexed$13.L$2 = g13Var4;
            channelsKt__DeprecatedKt$mapIndexed$13.I$0 = i3;
            channelsKt__DeprecatedKt$mapIndexed$13.label = 2;
            obj = t31Var.invoke(numB, next, channelsKt__DeprecatedKt$mapIndexed$13);
            if (obj == objD) {
                return objD;
            }
            channelsKt__DeprecatedKt$mapIndexed$12 = channelsKt__DeprecatedKt$mapIndexed$13;
            i = i3;
            g13Var2 = g13Var4;
            channelIterator = it;
            g13Var3 = g13Var2;
            channelsKt__DeprecatedKt$mapIndexed$12.L$0 = g13Var2;
            channelsKt__DeprecatedKt$mapIndexed$12.L$1 = channelIterator;
            channelsKt__DeprecatedKt$mapIndexed$12.L$2 = null;
            channelsKt__DeprecatedKt$mapIndexed$12.I$0 = i;
            channelsKt__DeprecatedKt$mapIndexed$12.label = 3;
            if (g13Var3.m(obj, channelsKt__DeprecatedKt$mapIndexed$12) != objD) {
            }
        } else if (i2 == 2) {
            i = this.I$0;
            g13Var3 = (g13) this.L$2;
            channelIterator = (ChannelIterator) this.L$1;
            g13Var2 = (g13) this.L$0;
            p83.b(obj);
            channelsKt__DeprecatedKt$mapIndexed$12 = this;
            channelsKt__DeprecatedKt$mapIndexed$12.L$0 = g13Var2;
            channelsKt__DeprecatedKt$mapIndexed$12.L$1 = channelIterator;
            channelsKt__DeprecatedKt$mapIndexed$12.L$2 = null;
            channelsKt__DeprecatedKt$mapIndexed$12.I$0 = i;
            channelsKt__DeprecatedKt$mapIndexed$12.label = 3;
            if (g13Var3.m(obj, channelsKt__DeprecatedKt$mapIndexed$12) != objD) {
                return objD;
            }
            it = channelIterator;
            g13Var = g13Var2;
            channelsKt__DeprecatedKt$mapIndexed$1 = channelsKt__DeprecatedKt$mapIndexed$12;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            it = (ChannelIterator) this.L$1;
            g13 g13Var5 = (g13) this.L$0;
            p83.b(obj);
            g13Var = g13Var5;
            channelsKt__DeprecatedKt$mapIndexed$1 = this;
        }
        channelsKt__DeprecatedKt$mapIndexed$1.L$0 = g13Var;
        channelsKt__DeprecatedKt$mapIndexed$1.L$1 = it;
        channelsKt__DeprecatedKt$mapIndexed$1.I$0 = i;
        channelsKt__DeprecatedKt$mapIndexed$1.label = 1;
        Object objA = it.a(channelsKt__DeprecatedKt$mapIndexed$1);
        if (objA == objD) {
            return objD;
        }
        ChannelsKt__DeprecatedKt$mapIndexed$1 channelsKt__DeprecatedKt$mapIndexed$14 = channelsKt__DeprecatedKt$mapIndexed$1;
        g13Var4 = g13Var;
        obj = objA;
        channelsKt__DeprecatedKt$mapIndexed$13 = channelsKt__DeprecatedKt$mapIndexed$14;
        if (((Boolean) obj).booleanValue()) {
        }
    }
}
