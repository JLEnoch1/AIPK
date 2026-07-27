package kotlinx.coroutines.channels;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.icinfo.fastjson.asm.Opcodes;
import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$drop$1", f = "Deprecated.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, Opcodes.RET, 170}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$drop$1 extends SuspendLambda implements s31 {
    final /* synthetic */ int $n;
    final /* synthetic */ ReceiveChannel $this_drop;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__DeprecatedKt$drop$1(int i, ReceiveChannel receiveChannel, o40 o40Var) {
        super(2, o40Var);
        this.$n = i;
        this.$this_drop = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__DeprecatedKt$drop$1 channelsKt__DeprecatedKt$drop$1 = new ChannelsKt__DeprecatedKt$drop$1(this.$n, this.$this_drop, o40Var);
        channelsKt__DeprecatedKt$drop$1.L$0 = obj;
        return channelsKt__DeprecatedKt$drop$1;
    }

    @Override // defpackage.s31
    public final Object invoke(g13 g13Var, o40 o40Var) {
        return ((ChannelsKt__DeprecatedKt$drop$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ca  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0077 -> B:23:0x007e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00c8 -> B:32:0x009f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        g13 g13Var;
        int i;
        Object obj2;
        ChannelsKt__DeprecatedKt$drop$1 channelsKt__DeprecatedKt$drop$1;
        ChannelIterator it;
        g13 g13Var2;
        ChannelsKt__DeprecatedKt$drop$1 channelsKt__DeprecatedKt$drop$12;
        ChannelIterator it2;
        Object objA;
        g13 g13Var3;
        Object objA2;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = this.label;
        if (i2 == 0) {
            p83.b(obj);
            g13Var = (g13) this.L$0;
            i = this.$n;
            if (!(i >= 0)) {
                throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
            }
            if (i > 0) {
                it = this.$this_drop.iterator();
                g13Var2 = g13Var;
                channelsKt__DeprecatedKt$drop$12 = this;
                channelsKt__DeprecatedKt$drop$12.L$0 = g13Var2;
                channelsKt__DeprecatedKt$drop$12.L$1 = it;
                channelsKt__DeprecatedKt$drop$12.I$0 = i;
                channelsKt__DeprecatedKt$drop$12.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$drop$12);
                if (objA != objD) {
                }
            } else {
                obj2 = objD;
                channelsKt__DeprecatedKt$drop$1 = this;
                it2 = channelsKt__DeprecatedKt$drop$1.$this_drop.iterator();
                channelsKt__DeprecatedKt$drop$1.L$0 = g13Var;
                channelsKt__DeprecatedKt$drop$1.L$1 = it2;
                channelsKt__DeprecatedKt$drop$1.label = 2;
                objA2 = it2.a(channelsKt__DeprecatedKt$drop$1);
                if (objA2 != obj2) {
                }
            }
        } else if (i2 == 1) {
            int i3 = this.I$0;
            ChannelIterator channelIterator = (ChannelIterator) this.L$1;
            g13 g13Var4 = (g13) this.L$0;
            p83.b(obj);
            g13 g13Var5 = g13Var4;
            ChannelIterator channelIterator2 = channelIterator;
            int i4 = i3;
            obj2 = objD;
            channelsKt__DeprecatedKt$drop$1 = this;
            if (((Boolean) obj).booleanValue()) {
                channelIterator2.next();
                int i5 = i4 - 1;
                if (i5 != 0) {
                    it = channelIterator2;
                    g13Var2 = g13Var5;
                    Object obj3 = obj2;
                    i = i5;
                    channelsKt__DeprecatedKt$drop$12 = channelsKt__DeprecatedKt$drop$1;
                    objD = obj3;
                    channelsKt__DeprecatedKt$drop$12.L$0 = g13Var2;
                    channelsKt__DeprecatedKt$drop$12.L$1 = it;
                    channelsKt__DeprecatedKt$drop$12.I$0 = i;
                    channelsKt__DeprecatedKt$drop$12.label = 1;
                    objA = it.a(channelsKt__DeprecatedKt$drop$12);
                    if (objA != objD) {
                        return objD;
                    }
                    Object obj4 = objD;
                    channelsKt__DeprecatedKt$drop$1 = channelsKt__DeprecatedKt$drop$12;
                    obj = objA;
                    g13Var5 = g13Var2;
                    channelIterator2 = it;
                    i4 = i;
                    obj2 = obj4;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
            }
            g13Var = g13Var5;
            it2 = channelsKt__DeprecatedKt$drop$1.$this_drop.iterator();
            channelsKt__DeprecatedKt$drop$1.L$0 = g13Var;
            channelsKt__DeprecatedKt$drop$1.L$1 = it2;
            channelsKt__DeprecatedKt$drop$1.label = 2;
            objA2 = it2.a(channelsKt__DeprecatedKt$drop$1);
            if (objA2 != obj2) {
            }
        } else if (i2 == 2) {
            ChannelIterator channelIterator3 = (ChannelIterator) this.L$1;
            g13 g13Var6 = (g13) this.L$0;
            p83.b(obj);
            g13Var3 = g13Var6;
            it2 = channelIterator3;
            obj2 = objD;
            channelsKt__DeprecatedKt$drop$1 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ChannelIterator channelIterator4 = (ChannelIterator) this.L$1;
            g13 g13Var7 = (g13) this.L$0;
            p83.b(obj);
            g13Var = g13Var7;
            it2 = channelIterator4;
            obj2 = objD;
            channelsKt__DeprecatedKt$drop$1 = this;
            channelsKt__DeprecatedKt$drop$1.L$0 = g13Var;
            channelsKt__DeprecatedKt$drop$1.L$1 = it2;
            channelsKt__DeprecatedKt$drop$1.label = 2;
            objA2 = it2.a(channelsKt__DeprecatedKt$drop$1);
            if (objA2 != obj2) {
                return obj2;
            }
            g13Var3 = g13Var;
            obj = objA2;
            if (((Boolean) obj).booleanValue()) {
                return k34.f23233a;
            }
            Object next = it2.next();
            channelsKt__DeprecatedKt$drop$1.L$0 = g13Var3;
            channelsKt__DeprecatedKt$drop$1.L$1 = it2;
            channelsKt__DeprecatedKt$drop$1.label = 3;
            if (g13Var3.m(next, channelsKt__DeprecatedKt$drop$1) == obj2) {
                return obj2;
            }
            g13Var = g13Var3;
            channelsKt__DeprecatedKt$drop$1.L$0 = g13Var;
            channelsKt__DeprecatedKt$drop$1.L$1 = it2;
            channelsKt__DeprecatedKt$drop$1.label = 2;
            objA2 = it2.a(channelsKt__DeprecatedKt$drop$1);
            if (objA2 != obj2) {
            }
        }
    }
}
