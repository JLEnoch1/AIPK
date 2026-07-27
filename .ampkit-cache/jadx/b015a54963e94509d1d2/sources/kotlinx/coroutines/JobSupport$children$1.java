package kotlinx.coroutines;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.iq1;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.of2;
import defpackage.oh3;
import defpackage.ow;
import defpackage.p83;
import defpackage.pn1;
import defpackage.pw;
import defpackage.qk1;
import defpackage.s31;
import defpackage.ty1;
import defpackage.wp1;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_STOP_TIMEOUT, 954}, m = "invokeSuspend")
final class JobSupport$children$1 extends RestrictedSuspendLambda implements s31<oh3<? super wp1>, o40<? super k34>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ iq1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JobSupport$children$1(iq1 iq1Var, o40<? super JobSupport$children$1> o40Var) {
        super(2, o40Var);
        this.this$0 = iq1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(this.this$0, o40Var);
        jobSupport$children$1.L$0 = obj;
        return jobSupport$children$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<? super wp1> oh3Var, o40<? super k34> o40Var) {
        return ((JobSupport$children$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0068 -> B:27:0x007e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007b -> B:27:0x007e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        of2 of2VarE;
        oh3 oh3Var;
        JobSupport$children$1 jobSupport$children$1;
        ty1 ty1Var;
        LockFreeLinkedListNode lockFreeLinkedListNodeF;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            oh3 oh3Var2 = (oh3) this.L$0;
            Object objA0 = this.this$0.a0();
            if (objA0 instanceof ow) {
                pw pwVar = ((ow) objA0).e;
                this.label = 1;
                if (oh3Var2.a(pwVar, this) == objD) {
                    return objD;
                }
            } else if ((objA0 instanceof qk1) && (of2VarE = ((qk1) objA0).e()) != null) {
                oh3Var = oh3Var2;
                jobSupport$children$1 = this;
                ty1Var = of2VarE;
                lockFreeLinkedListNodeF = (LockFreeLinkedListNode) of2VarE.E();
                if (!pn1.a(lockFreeLinkedListNodeF, ty1Var)) {
                }
            }
        } else if (i == 1) {
            p83.b(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lockFreeLinkedListNodeF = (LockFreeLinkedListNode) this.L$2;
            ty1Var = (ty1) this.L$1;
            oh3Var = (oh3) this.L$0;
            p83.b(obj);
            jobSupport$children$1 = this;
            lockFreeLinkedListNodeF = lockFreeLinkedListNodeF.F();
            if (!pn1.a(lockFreeLinkedListNodeF, ty1Var)) {
                if (lockFreeLinkedListNodeF instanceof ow) {
                    pw pwVar2 = ((ow) lockFreeLinkedListNodeF).e;
                    jobSupport$children$1.L$0 = oh3Var;
                    jobSupport$children$1.L$1 = ty1Var;
                    jobSupport$children$1.L$2 = lockFreeLinkedListNodeF;
                    jobSupport$children$1.label = 2;
                    if (oh3Var.a(pwVar2, jobSupport$children$1) == objD) {
                        return objD;
                    }
                }
                lockFreeLinkedListNodeF = lockFreeLinkedListNodeF.F();
                if (!pn1.a(lockFreeLinkedListNodeF, ty1Var)) {
                }
            }
        }
        return k34.f23233a;
    }
}
