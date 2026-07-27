package kotlinx.coroutines.flow;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.e31;
import defpackage.e50;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.m90;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.sr3;
import defpackage.t31;
import defpackage.uk2;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {222, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT}, m = "invokeSuspend")
final class FlowKt__DelayKt$debounceInternal$1 extends SuspendLambda implements t31<e50, my0<Object>, o40<? super k34>, Object> {
    final /* synthetic */ ly0<Object> $this_debounceInternal;
    final /* synthetic */ e31<Object, Long> $timeoutMillisSelector;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$debounceInternal$1(e31<Object, Long> e31Var, ly0<Object> ly0Var, o40<? super FlowKt__DelayKt$debounceInternal$1> o40Var) {
        super(3, o40Var);
        this.$timeoutMillisSelector = e31Var;
        this.$this_debounceInternal = ly0Var;
    }

    @Override // defpackage.t31
    public final Object invoke(e50 e50Var, my0<Object> my0Var, o40<? super k34> o40Var) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.$timeoutMillisSelector, this.$this_debounceInternal, o40Var);
        flowKt__DelayKt$debounceInternal$1.L$0 = e50Var;
        flowKt__DelayKt$debounceInternal$1.L$1 = my0Var;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:9|31|32|35|51|36|(1:38)|39|43|(1:45)|(1:47)(1:48)) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f8, code lost:
    
        r10.V(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:36:0x00dc, B:38:0x00e0, B:39:0x00ea), top: B:51:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x010b -> B:11:0x006f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        my0 my0Var;
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1;
        ReceiveChannel receiveChannelD;
        Ref$ObjectRef ref$ObjectRef;
        Ref$LongRef ref$LongRef;
        Object obj2;
        Object objU;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            e50 e50Var = (e50) this.L$0;
            my0Var = (my0) this.L$1;
            flowKt__DelayKt$debounceInternal$1 = this;
            receiveChannelD = ProduceKt.d(e50Var, null, 0, new FlowKt__DelayKt$debounceInternal$1$values$1(this.$this_debounceInternal, null), 3, null);
            ref$ObjectRef = new Ref$ObjectRef();
        } else if (i == 1) {
            Ref$LongRef ref$LongRef2 = (Ref$LongRef) this.L$3;
            ref$ObjectRef = (Ref$ObjectRef) this.L$2;
            receiveChannelD = (ReceiveChannel) this.L$1;
            my0Var = (my0) this.L$0;
            p83.b(obj);
            ref$LongRef = ref$LongRef2;
            flowKt__DelayKt$debounceInternal$1 = this;
            ref$ObjectRef.element = null;
            FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$12 = flowKt__DelayKt$debounceInternal$1;
            obj2 = objD;
            Ref$LongRef ref$LongRef3 = ref$LongRef;
            my0 my0Var2 = my0Var;
            ReceiveChannel receiveChannel = receiveChannelD;
            flowKt__DelayKt$debounceInternal$12.L$0 = my0Var2;
            flowKt__DelayKt$debounceInternal$12.L$1 = receiveChannel;
            flowKt__DelayKt$debounceInternal$12.L$2 = ref$ObjectRef;
            flowKt__DelayKt$debounceInternal$12.L$3 = ref$LongRef3;
            flowKt__DelayKt$debounceInternal$12.label = 2;
            kotlinx.coroutines.selects.a aVar = new kotlinx.coroutines.selects.a(flowKt__DelayKt$debounceInternal$12);
            if (ref$ObjectRef.element != 0) {
                aVar.a(ref$LongRef3.element, new FlowKt__DelayKt$debounceInternal$1$3$1(my0Var2, ref$ObjectRef, null));
            }
            aVar.g(receiveChannel.j(), new FlowKt__DelayKt$debounceInternal$1$3$2(ref$ObjectRef, my0Var2, null));
            objU = aVar.U();
            if (objU == kotlin.coroutines.intrinsics.b.d()) {
                m90.c(flowKt__DelayKt$debounceInternal$12);
            }
            if (objU != obj2) {
                return obj2;
            }
            objD = obj2;
            flowKt__DelayKt$debounceInternal$1 = flowKt__DelayKt$debounceInternal$12;
            receiveChannelD = receiveChannel;
            my0Var = my0Var2;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.L$2;
            ReceiveChannel receiveChannel2 = (ReceiveChannel) this.L$1;
            my0 my0Var3 = (my0) this.L$0;
            p83.b(obj);
            my0Var = my0Var3;
            receiveChannelD = receiveChannel2;
            ref$ObjectRef = ref$ObjectRef2;
            flowKt__DelayKt$debounceInternal$1 = this;
        }
        if (ref$ObjectRef.element == uk2.f26821c) {
            return k34.f23233a;
        }
        ref$LongRef = new Ref$LongRef();
        Object obj3 = ref$ObjectRef.element;
        if (obj3 != null) {
            e31<Object, Long> e31Var = flowKt__DelayKt$debounceInternal$1.$timeoutMillisSelector;
            sr3 sr3Var = uk2.f26819a;
            if (obj3 == sr3Var) {
                obj3 = null;
            }
            long jLongValue = e31Var.invoke(obj3).longValue();
            ref$LongRef.element = jLongValue;
            if (!(jLongValue >= 0)) {
                throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
            }
            if (jLongValue == 0) {
                Object obj4 = ref$ObjectRef.element;
                if (obj4 == sr3Var) {
                    obj4 = null;
                }
                flowKt__DelayKt$debounceInternal$1.L$0 = my0Var;
                flowKt__DelayKt$debounceInternal$1.L$1 = receiveChannelD;
                flowKt__DelayKt$debounceInternal$1.L$2 = ref$ObjectRef;
                flowKt__DelayKt$debounceInternal$1.L$3 = ref$LongRef;
                flowKt__DelayKt$debounceInternal$1.label = 1;
                if (my0Var.emit(obj4, flowKt__DelayKt$debounceInternal$1) == objD) {
                    return objD;
                }
                ref$ObjectRef.element = null;
            }
        }
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$122 = flowKt__DelayKt$debounceInternal$1;
        obj2 = objD;
        Ref$LongRef ref$LongRef32 = ref$LongRef;
        my0 my0Var22 = my0Var;
        ReceiveChannel receiveChannel3 = receiveChannelD;
        flowKt__DelayKt$debounceInternal$122.L$0 = my0Var22;
        flowKt__DelayKt$debounceInternal$122.L$1 = receiveChannel3;
        flowKt__DelayKt$debounceInternal$122.L$2 = ref$ObjectRef;
        flowKt__DelayKt$debounceInternal$122.L$3 = ref$LongRef32;
        flowKt__DelayKt$debounceInternal$122.label = 2;
        kotlinx.coroutines.selects.a aVar2 = new kotlinx.coroutines.selects.a(flowKt__DelayKt$debounceInternal$122);
        if (ref$ObjectRef.element != 0) {
        }
        aVar2.g(receiveChannel3.j(), new FlowKt__DelayKt$debounceInternal$1$3$2(ref$ObjectRef, my0Var22, null));
        objU = aVar2.U();
        if (objU == kotlin.coroutines.intrinsics.b.d()) {
        }
        if (objU != obj2) {
        }
    }
}
