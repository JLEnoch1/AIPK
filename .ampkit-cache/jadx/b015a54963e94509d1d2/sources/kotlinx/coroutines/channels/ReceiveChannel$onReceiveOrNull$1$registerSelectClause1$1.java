package kotlinx.coroutines.channels;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.bw;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.channels.ReceiveChannel$onReceiveOrNull$1$registerSelectClause1$1", f = "Channel.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS}, m = "invokeSuspend")
final class ReceiveChannel$onReceiveOrNull$1$registerSelectClause1$1 extends SuspendLambda implements s31<bw<Object>, o40<Object>, Object> {
    final /* synthetic */ s31<Object, o40<Object>, Object> $block;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ReceiveChannel$onReceiveOrNull$1$registerSelectClause1$1(s31<Object, ? super o40<Object>, ? extends Object> s31Var, o40<? super ReceiveChannel$onReceiveOrNull$1$registerSelectClause1$1> o40Var) {
        super(2, o40Var);
        this.$block = s31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ReceiveChannel$onReceiveOrNull$1$registerSelectClause1$1 receiveChannel$onReceiveOrNull$1$registerSelectClause1$1 = new ReceiveChannel$onReceiveOrNull$1$registerSelectClause1$1(this.$block, o40Var);
        receiveChannel$onReceiveOrNull$1$registerSelectClause1$1.L$0 = obj;
        return receiveChannel$onReceiveOrNull$1$registerSelectClause1$1;
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ Object invoke(bw<Object> bwVar, o40<Object> o40Var) {
        return m800invokeWpGqRn0(bwVar.k(), o40Var);
    }

    /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m800invokeWpGqRn0(Object obj, o40<Object> o40Var) {
        return ((ReceiveChannel$onReceiveOrNull$1$registerSelectClause1$1) create(bw.b(obj), o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            Object objK = ((bw) this.L$0).k();
            Throwable thE = bw.e(objK);
            if (thE != null) {
                throw thE;
            }
            s31<Object, o40<Object>, Object> s31Var = this.$block;
            Object objF = bw.f(objK);
            this.label = 1;
            obj = s31Var.invoke(objF, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
        }
        return obj;
    }
}
