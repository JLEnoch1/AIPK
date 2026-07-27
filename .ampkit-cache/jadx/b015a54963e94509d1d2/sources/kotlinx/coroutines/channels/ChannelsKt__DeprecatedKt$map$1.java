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
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1", f = "Deprecated.kt", l = {487, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_FRAME_META_CALLBACK, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_FRAME_META_CALLBACK}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$map$1 extends SuspendLambda implements s31<g13<Object>, o40<? super k34>, Object> {
    final /* synthetic */ ReceiveChannel<Object> $this_map;
    final /* synthetic */ s31<Object, o40<Object>, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChannelsKt__DeprecatedKt$map$1(ReceiveChannel<Object> receiveChannel, s31<Object, ? super o40<Object>, ? extends Object> s31Var, o40<? super ChannelsKt__DeprecatedKt$map$1> o40Var) {
        super(2, o40Var);
        this.$this_map = receiveChannel;
        this.$transform = s31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$map$1 channelsKt__DeprecatedKt$map$1 = new ChannelsKt__DeprecatedKt$map$1(this.$this_map, this.$transform, o40Var);
        channelsKt__DeprecatedKt$map$1.L$0 = obj;
        return channelsKt__DeprecatedKt$map$1;
    }

    @Override // defpackage.s31
    public final Object invoke(g13<Object> g13Var, o40<? super k34> o40Var) {
        return ((ChannelsKt__DeprecatedKt$map$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0093 A[Catch: all -> 0x00d1, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:8:0x0022, B:22:0x0076, B:26:0x008b, B:28:0x0093, B:36:0x00c9, B:18:0x005e, B:21:0x006e), top: B:44:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9 A[Catch: all -> 0x00d1, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:8:0x0022, B:22:0x0076, B:26:0x008b, B:28:0x0093, B:36:0x00c9, B:18:0x005e, B:21:0x006e), top: B:44:0x000a }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00c3 -> B:22:0x0076). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ReceiveChannel<Object> receiveChannel;
        g13 g13Var;
        ChannelsKt__DeprecatedKt$map$1 channelsKt__DeprecatedKt$map$1;
        s31<Object, o40<Object>, Object> s31Var;
        ChannelIterator<Object> it;
        ReceiveChannel<Object> receiveChannel2;
        ChannelsKt__DeprecatedKt$map$1 channelsKt__DeprecatedKt$map$12;
        g13 g13Var2;
        s31<Object, o40<Object>, Object> s31Var2;
        ChannelIterator<Object> channelIterator;
        g13 g13Var3;
        ChannelsKt__DeprecatedKt$map$1 channelsKt__DeprecatedKt$map$13;
        g13 g13Var4;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i == 0) {
            p83.b(obj);
            g13Var = (g13) this.L$0;
            receiveChannel = this.$this_map;
            channelsKt__DeprecatedKt$map$1 = this;
            s31Var = this.$transform;
            it = receiveChannel.iterator();
        } else {
            if (i == 1) {
                it = (ChannelIterator) this.L$3;
                receiveChannel = (ReceiveChannel) this.L$2;
                s31Var = (s31) this.L$1;
                g13Var4 = (g13) this.L$0;
                p83.b(obj);
                channelsKt__DeprecatedKt$map$13 = this;
                if (((Boolean) obj).booleanValue()) {
                    k34 k34Var = k34.f23233a;
                    b.b(receiveChannel, null);
                    return k34.f23233a;
                }
                Object next = it.next();
                channelsKt__DeprecatedKt$map$13.L$0 = g13Var4;
                channelsKt__DeprecatedKt$map$13.L$1 = s31Var;
                channelsKt__DeprecatedKt$map$13.L$2 = receiveChannel;
                channelsKt__DeprecatedKt$map$13.L$3 = it;
                channelsKt__DeprecatedKt$map$13.L$4 = g13Var4;
                channelsKt__DeprecatedKt$map$13.label = 2;
                obj = s31Var.invoke(next, channelsKt__DeprecatedKt$map$13);
                if (obj == objD) {
                    return objD;
                }
                channelsKt__DeprecatedKt$map$12 = channelsKt__DeprecatedKt$map$13;
                g13Var2 = g13Var4;
                s31Var2 = s31Var;
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                g13Var3 = g13Var2;
                channelsKt__DeprecatedKt$map$12.L$0 = g13Var2;
                channelsKt__DeprecatedKt$map$12.L$1 = s31Var2;
                channelsKt__DeprecatedKt$map$12.L$2 = receiveChannel2;
                channelsKt__DeprecatedKt$map$12.L$3 = channelIterator;
                channelsKt__DeprecatedKt$map$12.L$4 = null;
                channelsKt__DeprecatedKt$map$12.label = 3;
                if (g13Var3.m(obj, channelsKt__DeprecatedKt$map$12) != objD) {
                }
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.b(receiveChannel, th);
                    throw th2;
                }
            }
            if (i == 2) {
                g13Var3 = (g13) this.L$4;
                channelIterator = (ChannelIterator) this.L$3;
                receiveChannel2 = (ReceiveChannel) this.L$2;
                s31Var2 = (s31) this.L$1;
                g13Var2 = (g13) this.L$0;
                try {
                    p83.b(obj);
                    channelsKt__DeprecatedKt$map$12 = this;
                    channelsKt__DeprecatedKt$map$12.L$0 = g13Var2;
                    channelsKt__DeprecatedKt$map$12.L$1 = s31Var2;
                    channelsKt__DeprecatedKt$map$12.L$2 = receiveChannel2;
                    channelsKt__DeprecatedKt$map$12.L$3 = channelIterator;
                    channelsKt__DeprecatedKt$map$12.L$4 = null;
                    channelsKt__DeprecatedKt$map$12.label = 3;
                    if (g13Var3.m(obj, channelsKt__DeprecatedKt$map$12) != objD) {
                        return objD;
                    }
                    it = channelIterator;
                    receiveChannel = receiveChannel2;
                    s31Var = s31Var2;
                    g13Var = g13Var2;
                    channelsKt__DeprecatedKt$map$1 = channelsKt__DeprecatedKt$map$12;
                } catch (Throwable th3) {
                    th = th3;
                    receiveChannel = receiveChannel2;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (ChannelIterator) this.L$3;
                receiveChannel = (ReceiveChannel) this.L$2;
                s31Var = (s31) this.L$1;
                g13 g13Var5 = (g13) this.L$0;
                p83.b(obj);
                g13Var = g13Var5;
                channelsKt__DeprecatedKt$map$1 = this;
            }
        }
        channelsKt__DeprecatedKt$map$1.L$0 = g13Var;
        channelsKt__DeprecatedKt$map$1.L$1 = s31Var;
        channelsKt__DeprecatedKt$map$1.L$2 = receiveChannel;
        channelsKt__DeprecatedKt$map$1.L$3 = it;
        channelsKt__DeprecatedKt$map$1.label = 1;
        Object objA = it.a(channelsKt__DeprecatedKt$map$1);
        if (objA == objD) {
            return objD;
        }
        ChannelsKt__DeprecatedKt$map$1 channelsKt__DeprecatedKt$map$14 = channelsKt__DeprecatedKt$map$1;
        g13Var4 = g13Var;
        obj = objA;
        channelsKt__DeprecatedKt$map$13 = channelsKt__DeprecatedKt$map$14;
        if (((Boolean) obj).booleanValue()) {
        }
        throw th;
    }
}
