package kotlinx.coroutines.flow;

import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.rp;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.LintKt$retry$1", f = "Lint.kt", l = {}, m = "invokeSuspend")
public final class LintKt$retry$1 extends SuspendLambda implements s31<Throwable, o40<? super Boolean>, Object> {
    int label;

    public LintKt$retry$1(o40<? super LintKt$retry$1> o40Var) {
        super(2, o40Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        return new LintKt$retry$1(o40Var);
    }

    @Override // defpackage.s31
    public final Object invoke(Throwable th, o40<? super Boolean> o40Var) {
        return ((LintKt$retry$1) create(th, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p83.b(obj);
        return rp.a(true);
    }
}
