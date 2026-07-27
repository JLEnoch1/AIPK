package kotlinx.coroutines.flow;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.cd2;
import defpackage.e50;
import defpackage.eq1;
import defpackage.fp3;
import defpackage.g00;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1", f = "Share.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO}, m = "invokeSuspend")
final class FlowKt__ShareKt$launchSharingDeferred$1 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
    final /* synthetic */ g00<fp3<Object>> $result;
    final /* synthetic */ ly0<Object> $upstream;
    private /* synthetic */ Object L$0;
    int label;

    static final class a<T> implements my0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$ObjectRef<cd2<T>> f23600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e50 f23601b;

        a(Ref$ObjectRef<cd2<T>> ref$ObjectRef, e50 e50Var, g00<fp3<T>> g00Var) {
            this.f23600a = ref$ObjectRef;
            this.f23601b = e50Var;
        }

        @Override // defpackage.my0
        public final Object emit(T t, o40<? super k34> o40Var) {
            k34 k34Var;
            cd2<T> cd2Var = this.f23600a.element;
            if (cd2Var != null) {
                cd2Var.setValue(t);
                k34Var = k34.f23233a;
            } else {
                k34Var = null;
            }
            if (k34Var != null) {
                return k34.f23233a;
            }
            new n(s.a(t), eq1.i(this.f23601b.getCoroutineContext()));
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__ShareKt$launchSharingDeferred$1(ly0<Object> ly0Var, g00<fp3<Object>> g00Var, o40<? super FlowKt__ShareKt$launchSharingDeferred$1> o40Var) {
        super(2, o40Var);
        this.$upstream = ly0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        FlowKt__ShareKt$launchSharingDeferred$1 flowKt__ShareKt$launchSharingDeferred$1 = new FlowKt__ShareKt$launchSharingDeferred$1(this.$upstream, null, o40Var);
        flowKt__ShareKt$launchSharingDeferred$1.L$0 = obj;
        return flowKt__ShareKt$launchSharingDeferred$1;
    }

    @Override // defpackage.s31
    public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
        return ((FlowKt__ShareKt$launchSharingDeferred$1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        throw null;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            e50 e50Var = (e50) this.L$0;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ly0<Object> ly0Var = this.$upstream;
            a aVar = new a(ref$ObjectRef, e50Var, null);
            this.label = 1;
            if (ly0Var.collect(aVar, this) == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
        }
        return k34.f23233a;
    }
}
