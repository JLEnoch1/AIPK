package kotlinx.coroutines.flow;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.cl1;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.t31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1", f = "Merge.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME}, m = "invokeSuspend")
public final class FlowKt__MergeKt$flatMapLatest$1 extends SuspendLambda implements t31<my0<Object>, Object, o40<? super k34>, Object> {
    final /* synthetic */ s31<Object, o40<? super ly0<Object>>, Object> $transform;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__MergeKt$flatMapLatest$1(s31<Object, ? super o40<? super ly0<Object>>, ? extends Object> s31Var, o40<? super FlowKt__MergeKt$flatMapLatest$1> o40Var) {
        super(3, o40Var);
        this.$transform = s31Var;
    }

    @Override // defpackage.t31
    public final Object invoke(my0<Object> my0Var, Object obj, o40<? super k34> o40Var) {
        FlowKt__MergeKt$flatMapLatest$1 flowKt__MergeKt$flatMapLatest$1 = new FlowKt__MergeKt$flatMapLatest$1(this.$transform, o40Var);
        flowKt__MergeKt$flatMapLatest$1.L$0 = my0Var;
        flowKt__MergeKt$flatMapLatest$1.L$1 = obj;
        return flowKt__MergeKt$flatMapLatest$1.invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        my0 my0Var;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            my0Var = (my0) this.L$0;
            Object obj2 = this.L$1;
            s31<Object, o40<? super ly0<Object>>, Object> s31Var = this.$transform;
            this.L$0 = my0Var;
            this.label = 1;
            obj = s31Var.invoke(obj2, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
                return k34.f23233a;
            }
            my0Var = (my0) this.L$0;
            p83.b(obj);
        }
        this.L$0 = null;
        this.label = 2;
        if (c.l(my0Var, (ly0) obj, this) == objD) {
            return objD;
        }
        return k34.f23233a;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        my0 my0Var = (my0) this.L$0;
        ly0 ly0Var = (ly0) this.$transform.invoke(this.L$1, this);
        cl1.c(0);
        c.l(my0Var, ly0Var, this);
        cl1.c(1);
        return k34.f23233a;
    }
}
