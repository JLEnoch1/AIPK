package kotlinx.coroutines;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.iq1;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.oh3;
import defpackage.s31;
import defpackage.wp1;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2b
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r1 = r7.L$2
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            java.lang.Object r3 = r7.L$1
            ty1 r3 = (defpackage.ty1) r3
            java.lang.Object r4 = r7.L$0
            oh3 r4 = (defpackage.oh3) r4
            defpackage.p83.b(r8)
            r8 = r7
            goto L7e
        L1f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L27:
            defpackage.p83.b(r8)
            goto L83
        L2b:
            defpackage.p83.b(r8)
            java.lang.Object r8 = r7.L$0
            oh3 r8 = (defpackage.oh3) r8
            iq1 r1 = r7.this$0
            java.lang.Object r1 = r1.a0()
            boolean r4 = r1 instanceof defpackage.ow
            if (r4 == 0) goto L49
            ow r1 = (defpackage.ow) r1
            pw r1 = r1.e
            r7.label = r3
            java.lang.Object r8 = r8.a(r1, r7)
            if (r8 != r0) goto L83
            return r0
        L49:
            boolean r3 = r1 instanceof defpackage.qk1
            if (r3 == 0) goto L83
            qk1 r1 = (defpackage.qk1) r1
            of2 r1 = r1.e()
            if (r1 == 0) goto L83
            java.lang.Object r3 = r1.E()
            kotlinx.coroutines.internal.LockFreeLinkedListNode r3 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r3
            r4 = r8
            r8 = r7
            r6 = r3
            r3 = r1
            r1 = r6
        L60:
            boolean r5 = defpackage.pn1.a(r1, r3)
            if (r5 != 0) goto L83
            boolean r5 = r1 instanceof defpackage.ow
            if (r5 == 0) goto L7e
            r5 = r1
            ow r5 = (defpackage.ow) r5
            pw r5 = r5.e
            r8.L$0 = r4
            r8.L$1 = r3
            r8.L$2 = r1
            r8.label = r2
            java.lang.Object r5 = r4.a(r5, r8)
            if (r5 != r0) goto L7e
            return r0
        L7e:
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = r1.F()
            goto L60
        L83:
            k34 r8 = defpackage.k34.f23233a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
