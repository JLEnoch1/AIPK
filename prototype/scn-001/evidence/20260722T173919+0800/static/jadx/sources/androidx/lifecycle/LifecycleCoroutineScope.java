package androidx.lifecycle;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.e50;
import defpackage.j90;
import defpackage.k34;
import defpackage.lq;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import defpackage.wp1;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
public abstract class LifecycleCoroutineScope implements e50 {

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1, reason: invalid class name */
    @j90(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", f = "Lifecycle.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_END_TIME}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
        final /* synthetic */ s31<e50, o40<? super k34>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(s31<? super e50, ? super o40<? super k34>, ? extends Object> s31Var, o40<? super AnonymousClass1> o40Var) {
            super(2, o40Var);
            this.$block = s31Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            return LifecycleCoroutineScope.this.new AnonymousClass1(this.$block, o40Var);
        }

        @Override // defpackage.s31
        public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
            return ((AnonymousClass1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                s31<e50, o40<? super k34>, Object> s31Var = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenCreated(lifecycle$lifecycle_common, s31Var, this) == objD) {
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

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", f = "Lifecycle.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS}, m = "invokeSuspend")
    static final class C07501 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
        final /* synthetic */ s31<e50, o40<? super k34>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C07501(s31<? super e50, ? super o40<? super k34>, ? extends Object> s31Var, o40<? super C07501> o40Var) {
            super(2, o40Var);
            this.$block = s31Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            return LifecycleCoroutineScope.this.new C07501(this.$block, o40Var);
        }

        @Override // defpackage.s31
        public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
            return ((C07501) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                s31<e50, o40<? super k34>, Object> s31Var = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenResumed(lifecycle$lifecycle_common, s31Var, this) == objD) {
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

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1, reason: invalid class name and case insensitive filesystem */
    @j90(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", f = "Lifecycle.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU}, m = "invokeSuspend")
    static final class C07511 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
        final /* synthetic */ s31<e50, o40<? super k34>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C07511(s31<? super e50, ? super o40<? super k34>, ? extends Object> s31Var, o40<? super C07511> o40Var) {
            super(2, o40Var);
            this.$block = s31Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            return LifecycleCoroutineScope.this.new C07511(this.$block, o40Var);
        }

        @Override // defpackage.s31
        public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
            return ((C07511) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                s31<e50, o40<? super k34>, Object> s31Var = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenStarted(lifecycle$lifecycle_common, s31Var, this) == objD) {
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

    @Override // defpackage.e50
    public abstract /* synthetic */ CoroutineContext getCoroutineContext();

    public abstract Lifecycle getLifecycle$lifecycle_common();

    public final wp1 launchWhenCreated(s31<? super e50, ? super o40<? super k34>, ? extends Object> s31Var) {
        pn1.f(s31Var, "block");
        return lq.b(this, null, null, new AnonymousClass1(s31Var, null), 3, null);
    }

    public final wp1 launchWhenResumed(s31<? super e50, ? super o40<? super k34>, ? extends Object> s31Var) {
        pn1.f(s31Var, "block");
        return lq.b(this, null, null, new C07501(s31Var, null), 3, null);
    }

    public final wp1 launchWhenStarted(s31<? super e50, ? super o40<? super k34>, ? extends Object> s31Var) {
        pn1.f(s31Var, "block");
        return lq.b(this, null, null, new C07511(s31Var, null), 3, null);
    }
}
