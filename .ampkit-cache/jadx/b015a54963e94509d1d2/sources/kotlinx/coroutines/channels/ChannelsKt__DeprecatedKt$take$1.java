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
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$take$1", f = "Deprecated.kt", l = {MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE, 255}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$take$1 extends SuspendLambda implements s31 {
    final /* synthetic */ int $n;
    final /* synthetic */ ReceiveChannel $this_take;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__DeprecatedKt$take$1(int i, ReceiveChannel receiveChannel, o40 o40Var) {
        super(2, o40Var);
        this.$n = i;
        this.$this_take = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$take$1 channelsKt__DeprecatedKt$take$1 = new ChannelsKt__DeprecatedKt$take$1(this.$n, this.$this_take, o40Var);
        channelsKt__DeprecatedKt$take$1.L$0 = obj;
        return channelsKt__DeprecatedKt$take$1;
    }

    @Override // defpackage.s31
    public final Object invoke(g13 g13Var, o40 o40Var) {
        return ((ChannelsKt__DeprecatedKt$take$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0080 -> B:29:0x0082). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        g13 g13Var;
        int i;
        ChannelIterator it;
        ChannelsKt__DeprecatedKt$take$1 channelsKt__DeprecatedKt$take$1;
        ChannelsKt__DeprecatedKt$take$1 channelsKt__DeprecatedKt$take$12;
        g13 g13Var2;
        Object objA;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = this.label;
        if (i2 == 0) {
            p83.b(obj);
            g13Var = (g13) this.L$0;
            i = this.$n;
            if (i == 0) {
                return k34.f23233a;
            }
            if (!(i >= 0)) {
                throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
            }
            it = this.$this_take.iterator();
            channelsKt__DeprecatedKt$take$1 = this;
            channelsKt__DeprecatedKt$take$1.L$0 = g13Var;
            channelsKt__DeprecatedKt$take$1.L$1 = it;
            channelsKt__DeprecatedKt$take$1.I$0 = i;
            channelsKt__DeprecatedKt$take$1.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$take$1);
            if (objA == objD) {
            }
        } else if (i2 == 1) {
            i = this.I$0;
            it = (ChannelIterator) this.L$1;
            g13Var2 = (g13) this.L$0;
            p83.b(obj);
            channelsKt__DeprecatedKt$take$12 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            it = (ChannelIterator) this.L$1;
            g13 g13Var3 = (g13) this.L$0;
            p83.b(obj);
            g13Var = g13Var3;
            channelsKt__DeprecatedKt$take$1 = this;
            i--;
            if (i == 0) {
                return k34.f23233a;
            }
            channelsKt__DeprecatedKt$take$1.L$0 = g13Var;
            channelsKt__DeprecatedKt$take$1.L$1 = it;
            channelsKt__DeprecatedKt$take$1.I$0 = i;
            channelsKt__DeprecatedKt$take$1.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$take$1);
            if (objA == objD) {
                return objD;
            }
            ChannelsKt__DeprecatedKt$take$1 channelsKt__DeprecatedKt$take$13 = channelsKt__DeprecatedKt$take$1;
            g13Var2 = g13Var;
            obj = objA;
            channelsKt__DeprecatedKt$take$12 = channelsKt__DeprecatedKt$take$13;
            if (((Boolean) obj).booleanValue()) {
                return k34.f23233a;
            }
            Object next = it.next();
            channelsKt__DeprecatedKt$take$12.L$0 = g13Var2;
            channelsKt__DeprecatedKt$take$12.L$1 = it;
            channelsKt__DeprecatedKt$take$12.I$0 = i;
            channelsKt__DeprecatedKt$take$12.label = 2;
            if (g13Var2.m(next, channelsKt__DeprecatedKt$take$12) == objD) {
                return objD;
            }
            g13Var = g13Var2;
            channelsKt__DeprecatedKt$take$1 = channelsKt__DeprecatedKt$take$12;
            i--;
            if (i == 0) {
            }
            channelsKt__DeprecatedKt$take$1.L$0 = g13Var;
            channelsKt__DeprecatedKt$take$1.L$1 = it;
            channelsKt__DeprecatedKt$take$1.I$0 = i;
            channelsKt__DeprecatedKt$take$1.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$take$1);
            if (objA == objD) {
            }
        }
    }
}
