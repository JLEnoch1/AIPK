package kotlinx.coroutines.flow;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.c31;
import defpackage.cl1;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import defpackage.t31;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6", f = "Zip.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR}, m = "invokeSuspend")
public final class FlowKt__ZipKt$combineTransform$6 extends SuspendLambda implements s31<my0<Object>, o40<? super k34>, Object> {
    final /* synthetic */ ly0<Object>[] $flows;
    final /* synthetic */ t31<my0<Object>, Object[], o40<? super k34>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$1, reason: invalid class name */
    public static final class AnonymousClass1 extends Lambda implements c31<Object[]> {
        final /* synthetic */ ly0<Object>[] $flows;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ly0<Object>[] ly0VarArr) {
            super(0);
            this.$flows = ly0VarArr;
        }

        @Override // defpackage.c31
        public final Object[] invoke() {
            int length = this.$flows.length;
            pn1.l(0, "T?");
            return new Object[length];
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$2, reason: invalid class name */
    @j90(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$2", f = "Zip.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements t31<my0<Object>, Object[], o40<? super k34>, Object> {
        final /* synthetic */ t31<my0<Object>, Object[], o40<? super k34>, Object> $transform;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(t31<? super my0<Object>, ? super Object[], ? super o40<? super k34>, ? extends Object> t31Var, o40<? super AnonymousClass2> o40Var) {
            super(3, o40Var);
            this.$transform = t31Var;
        }

        @Override // defpackage.t31
        public final Object invoke(my0<Object> my0Var, Object[] objArr, o40<? super k34> o40Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$transform, o40Var);
            anonymousClass2.L$0 = my0Var;
            anonymousClass2.L$1 = objArr;
            return anonymousClass2.invokeSuspend(k34.f23233a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i = this.label;
            if (i == 0) {
                p83.b(obj);
                my0<Object> my0Var = (my0) this.L$0;
                Object[] objArr = (Object[]) this.L$1;
                t31<my0<Object>, Object[], o40<? super k34>, Object> t31Var = this.$transform;
                this.L$0 = null;
                this.label = 1;
                if (t31Var.invoke(my0Var, objArr, this) == objD) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            this.$transform.invoke((my0) this.L$0, (Object[]) this.L$1, this);
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ZipKt$combineTransform$6(ly0<Object>[] ly0VarArr, t31<? super my0<Object>, ? super Object[], ? super o40<? super k34>, ? extends Object> t31Var, o40<? super FlowKt__ZipKt$combineTransform$6> o40Var) {
        super(2, o40Var);
        this.$flows = ly0VarArr;
        this.$transform = t31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        FlowKt__ZipKt$combineTransform$6 flowKt__ZipKt$combineTransform$6 = new FlowKt__ZipKt$combineTransform$6(this.$flows, this.$transform, o40Var);
        flowKt__ZipKt$combineTransform$6.L$0 = obj;
        return flowKt__ZipKt$combineTransform$6;
    }

    @Override // defpackage.s31
    public final Object invoke(my0<Object> my0Var, o40<? super k34> o40Var) {
        return ((FlowKt__ZipKt$combineTransform$6) create(my0Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            my0 my0Var = (my0) this.L$0;
            ly0<Object>[] ly0VarArr = this.$flows;
            pn1.k();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$flows);
            pn1.k();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$transform, null);
            this.label = 1;
            if (CombineKt.a(my0Var, ly0VarArr, anonymousClass1, anonymousClass2, this) == objD) {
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

    public final Object invokeSuspend$$forInline(Object obj) {
        my0 my0Var = (my0) this.L$0;
        ly0<Object>[] ly0VarArr = this.$flows;
        pn1.k();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$flows);
        pn1.k();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$transform, null);
        cl1.c(0);
        CombineKt.a(my0Var, ly0VarArr, anonymousClass1, anonymousClass2, this);
        cl1.c(1);
        return k34.f23233a;
    }
}
