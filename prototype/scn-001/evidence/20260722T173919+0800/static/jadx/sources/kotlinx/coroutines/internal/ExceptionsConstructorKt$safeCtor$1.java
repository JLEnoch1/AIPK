package kotlinx.coroutines.internal;

import defpackage.e31;
import defpackage.p83;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
public final class ExceptionsConstructorKt$safeCtor$1 extends Lambda implements e31<Throwable, Throwable> {
    final /* synthetic */ e31<Throwable, Throwable> $block;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExceptionsConstructorKt$safeCtor$1(e31<? super Throwable, ? extends Throwable> e31Var) {
        super(1);
        this.$block = e31Var;
    }

    @Override // defpackage.e31
    public final Throwable invoke(Throwable th) {
        Object objM788constructorimpl;
        e31<Throwable, Throwable> e31Var = this.$block;
        try {
            Result.a aVar = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(e31Var.invoke(th));
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th2));
        }
        if (Result.m794isFailureimpl(objM788constructorimpl)) {
            objM788constructorimpl = null;
        }
        return (Throwable) objM788constructorimpl;
    }
}
