package kotlinx.coroutines.flow;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.e50;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.m90;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.t31;
import defpackage.uk2;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT}, m = "invokeSuspend")
final class FlowKt__DelayKt$sample$2 extends SuspendLambda implements t31<e50, my0<Object>, o40<? super k34>, Object> {
    final /* synthetic */ long $periodMillis;
    final /* synthetic */ ly0<Object> $this_sample;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$sample$2(long j, ly0<Object> ly0Var, o40<? super FlowKt__DelayKt$sample$2> o40Var) {
        super(3, o40Var);
        this.$periodMillis = j;
        this.$this_sample = ly0Var;
    }

    @Override // defpackage.t31
    public final Object invoke(e50 e50Var, my0<Object> my0Var, o40<? super k34> o40Var) {
        FlowKt__DelayKt$sample$2 flowKt__DelayKt$sample$2 = new FlowKt__DelayKt$sample$2(this.$periodMillis, this.$this_sample, o40Var);
        flowKt__DelayKt$sample$2.L$0 = e50Var;
        flowKt__DelayKt$sample$2.L$1 = my0Var;
        return flowKt__DelayKt$sample$2.invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        my0 my0Var;
        ReceiveChannel receiveChannel;
        Ref$ObjectRef ref$ObjectRef;
        ReceiveChannel receiveChannelB;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            e50 e50Var = (e50) this.L$0;
            my0 my0Var2 = (my0) this.L$1;
            ReceiveChannel receiveChannelD = ProduceKt.d(e50Var, null, -1, new FlowKt__DelayKt$sample$2$values$1(this.$this_sample, null), 1, null);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            my0Var = my0Var2;
            receiveChannel = receiveChannelD;
            ref$ObjectRef = ref$ObjectRef2;
            receiveChannelB = FlowKt__DelayKt.b(e50Var, this.$periodMillis, 0L, 2, null);
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            receiveChannelB = (ReceiveChannel) this.L$3;
            ref$ObjectRef = (Ref$ObjectRef) this.L$2;
            receiveChannel = (ReceiveChannel) this.L$1;
            my0Var = (my0) this.L$0;
            p83.b(obj);
        }
        while (ref$ObjectRef.element != uk2.f26821c) {
            this.L$0 = my0Var;
            this.L$1 = receiveChannel;
            this.L$2 = ref$ObjectRef;
            this.L$3 = receiveChannelB;
            this.label = 1;
            kotlinx.coroutines.selects.a aVar = new kotlinx.coroutines.selects.a(this);
            try {
                aVar.g(receiveChannel.j(), new FlowKt__DelayKt$sample$2$1$1(ref$ObjectRef, receiveChannelB, null));
                aVar.g(receiveChannelB.i(), new FlowKt__DelayKt$sample$2$1$2(ref$ObjectRef, my0Var, null));
            } catch (Throwable th) {
                aVar.V(th);
            }
            Object objU = aVar.U();
            if (objU == kotlin.coroutines.intrinsics.b.d()) {
                m90.c(this);
            }
            if (objU == objD) {
                return objD;
            }
        }
        return k34.f23233a;
    }
}
