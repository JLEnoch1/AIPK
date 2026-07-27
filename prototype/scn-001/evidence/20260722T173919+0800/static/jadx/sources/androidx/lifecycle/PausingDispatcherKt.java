package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import defpackage.e50;
import defpackage.j90;
import defpackage.jj0;
import defpackage.jq;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.wp1;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
public final class PausingDispatcherKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2, reason: invalid class name */
    @j90(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", l = {203}, m = "invokeSuspend")
    static final class AnonymousClass2<T> extends SuspendLambda implements s31<e50, o40<? super T>, Object> {
        final /* synthetic */ s31<e50, o40<? super T>, Object> $block;
        final /* synthetic */ Lifecycle.State $minState;
        final /* synthetic */ Lifecycle $this_whenStateAtLeast;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Lifecycle lifecycle, Lifecycle.State state, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var, o40<? super AnonymousClass2> o40Var) {
            super(2, o40Var);
            this.$this_whenStateAtLeast = lifecycle;
            this.$minState = state;
            this.$block = s31Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final o40<k34> create(Object obj, o40<?> o40Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_whenStateAtLeast, this.$minState, this.$block, o40Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.s31
        public final Object invoke(e50 e50Var, o40<? super T> o40Var) {
            return ((AnonymousClass2) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            LifecycleController lifecycleController;
            Object objD = b.d();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lifecycleController = (LifecycleController) this.L$0;
                try {
                    p83.b(obj);
                    lifecycleController.finish();
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    lifecycleController.finish();
                    throw th;
                }
            }
            p83.b(obj);
            wp1 wp1Var = (wp1) ((e50) this.L$0).getCoroutineContext().get(wp1.e0);
            if (wp1Var == null) {
                throw new IllegalStateException("when[State] methods should have a parent job".toString());
            }
            PausingDispatcher pausingDispatcher = new PausingDispatcher();
            LifecycleController lifecycleController2 = new LifecycleController(this.$this_whenStateAtLeast, this.$minState, pausingDispatcher.dispatchQueue, wp1Var);
            try {
                s31<e50, o40<? super T>, Object> s31Var = this.$block;
                this.L$0 = lifecycleController2;
                this.label = 1;
                obj = jq.e(pausingDispatcher, s31Var, this);
                if (obj == objD) {
                    return objD;
                }
                lifecycleController = lifecycleController2;
                lifecycleController.finish();
                return obj;
            } catch (Throwable th2) {
                th = th2;
                lifecycleController = lifecycleController2;
                lifecycleController.finish();
                throw th;
            }
        }
    }

    public static final <T> Object whenCreated(LifecycleOwner lifecycleOwner, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var, o40<? super T> o40Var) {
        return whenCreated(lifecycleOwner.getLifecycle(), s31Var, o40Var);
    }

    public static final <T> Object whenResumed(LifecycleOwner lifecycleOwner, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var, o40<? super T> o40Var) {
        return whenResumed(lifecycleOwner.getLifecycle(), s31Var, o40Var);
    }

    public static final <T> Object whenStarted(LifecycleOwner lifecycleOwner, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var, o40<? super T> o40Var) {
        return whenStarted(lifecycleOwner.getLifecycle(), s31Var, o40Var);
    }

    public static final <T> Object whenStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var, o40<? super T> o40Var) {
        return jq.e(jj0.c().J(), new AnonymousClass2(lifecycle, state, s31Var, null), o40Var);
    }

    public static final <T> Object whenCreated(Lifecycle lifecycle, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var, o40<? super T> o40Var) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.CREATED, s31Var, o40Var);
    }

    public static final <T> Object whenResumed(Lifecycle lifecycle, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var, o40<? super T> o40Var) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.RESUMED, s31Var, o40Var);
    }

    public static final <T> Object whenStarted(Lifecycle lifecycle, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var, o40<? super T> o40Var) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.STARTED, s31Var, o40Var);
    }
}
