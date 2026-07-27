package kotlinx.coroutines.flow;

import defpackage.j90;
import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.t31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {178, 180, 182, 183, 185}, m = "invokeSuspend")
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements t31<my0<? super SharingCommand>, Integer, o40<? super k34>, Object> {
    /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ r this$0;

    StartedWhileSubscribed$command$1(r rVar, o40<? super StartedWhileSubscribed$command$1> o40Var) {
        super(3, o40Var);
    }

    @Override // defpackage.t31
    public /* bridge */ /* synthetic */ Object invoke(my0<? super SharingCommand> my0Var, Integer num, o40<? super k34> o40Var) {
        return invoke(my0Var, num.intValue(), o40Var);
    }

    public final Object invoke(my0<? super SharingCommand> my0Var, int i, o40<? super k34> o40Var) {
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(null, o40Var);
        startedWhileSubscribed$command$1.L$0 = my0Var;
        startedWhileSubscribed$command$1.I$0 = i;
        return startedWhileSubscribed$command$1.invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r10.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L3d
            if (r1 == r6) goto L39
            if (r1 == r5) goto L31
            if (r1 == r4) goto L29
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            goto L39
        L19:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L21:
            java.lang.Object r1 = r10.L$0
            my0 r1 = (defpackage.my0) r1
            defpackage.p83.b(r11)
            goto L89
        L29:
            java.lang.Object r1 = r10.L$0
            my0 r1 = (defpackage.my0) r1
            defpackage.p83.b(r11)
            goto L7a
        L31:
            java.lang.Object r1 = r10.L$0
            my0 r1 = (defpackage.my0) r1
            defpackage.p83.b(r11)
            goto L63
        L39:
            defpackage.p83.b(r11)
            goto L96
        L3d:
            defpackage.p83.b(r11)
            java.lang.Object r11 = r10.L$0
            r1 = r11
            my0 r1 = (defpackage.my0) r1
            int r11 = r10.I$0
            if (r11 <= 0) goto L54
            kotlinx.coroutines.flow.SharingCommand r11 = kotlinx.coroutines.flow.SharingCommand.START
            r10.label = r6
            java.lang.Object r11 = r1.emit(r11, r10)
            if (r11 != r0) goto L96
            return r0
        L54:
            long r8 = kotlinx.coroutines.flow.r.c(r7)
            r10.L$0 = r1
            r10.label = r5
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.b(r8, r10)
            if (r11 != r0) goto L63
            return r0
        L63:
            long r5 = kotlinx.coroutines.flow.r.b(r7)
            r8 = 0
            int r11 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r11 <= 0) goto L89
            kotlinx.coroutines.flow.SharingCommand r11 = kotlinx.coroutines.flow.SharingCommand.STOP
            r10.L$0 = r1
            r10.label = r4
            java.lang.Object r11 = r1.emit(r11, r10)
            if (r11 != r0) goto L7a
            return r0
        L7a:
            long r4 = kotlinx.coroutines.flow.r.b(r7)
            r10.L$0 = r1
            r10.label = r3
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.b(r4, r10)
            if (r11 != r0) goto L89
            return r0
        L89:
            kotlinx.coroutines.flow.SharingCommand r11 = kotlinx.coroutines.flow.SharingCommand.STOP_AND_RESET_REPLAY_CACHE
            r10.L$0 = r7
            r10.label = r2
            java.lang.Object r11 = r1.emit(r11, r10)
            if (r11 != r0) goto L96
            return r0
        L96:
            k34 r11 = defpackage.k34.f23233a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StartedWhileSubscribed$command$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
