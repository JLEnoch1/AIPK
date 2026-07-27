package kotlinx.coroutines.flow;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.bw;
import defpackage.j90;
import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.uk2;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE}, m = "invokeSuspend")
final class FlowKt__DelayKt$debounceInternal$1$3$2 extends SuspendLambda implements s31<bw<? extends Object>, o40<? super k34>, Object> {
    final /* synthetic */ my0<Object> $downstream;
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$debounceInternal$1$3$2(Ref$ObjectRef<Object> ref$ObjectRef, my0<Object> my0Var, o40<? super FlowKt__DelayKt$debounceInternal$1$3$2> o40Var) {
        super(2, o40Var);
        this.$lastValue = ref$ObjectRef;
        this.$downstream = my0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        FlowKt__DelayKt$debounceInternal$1$3$2 flowKt__DelayKt$debounceInternal$1$3$2 = new FlowKt__DelayKt$debounceInternal$1$3$2(this.$lastValue, this.$downstream, o40Var);
        flowKt__DelayKt$debounceInternal$1$3$2.L$0 = obj;
        return flowKt__DelayKt$debounceInternal$1$3$2;
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ Object invoke(bw<? extends Object> bwVar, o40<? super k34> o40Var) {
        return m801invokeWpGqRn0(bwVar.k(), o40Var);
    }

    /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m801invokeWpGqRn0(Object obj, o40<? super k34> o40Var) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$2) create(bw.b(obj), o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, sr3] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref$ObjectRef<Object> ref$ObjectRef;
        Ref$ObjectRef<Object> ref$ObjectRef2;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            ?? K = ((bw) this.L$0).k();
            ref$ObjectRef = this.$lastValue;
            boolean z = K instanceof bw.c;
            if (!z) {
                ref$ObjectRef.element = K;
            }
            my0<Object> my0Var = this.$downstream;
            if (z) {
                Throwable thE = bw.e(K);
                if (thE != null) {
                    throw thE;
                }
                Object obj2 = ref$ObjectRef.element;
                if (obj2 != null) {
                    if (obj2 == uk2.f26819a) {
                        obj2 = null;
                    }
                    this.L$0 = K;
                    this.L$1 = ref$ObjectRef;
                    this.label = 1;
                    if (my0Var.emit(obj2, this) == objD) {
                        return objD;
                    }
                    ref$ObjectRef2 = ref$ObjectRef;
                }
                ref$ObjectRef.element = uk2.f26821c;
            }
            return k34.f23233a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ref$ObjectRef2 = (Ref$ObjectRef) this.L$1;
        p83.b(obj);
        ref$ObjectRef = ref$ObjectRef2;
        ref$ObjectRef.element = uk2.f26821c;
        return k34.f23233a;
    }
}
