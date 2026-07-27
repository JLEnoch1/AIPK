package kotlinx.coroutines.internal;

import defpackage.e31;
import defpackage.p83;
import java.lang.reflect.Constructor;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
public final class ExceptionsConstructorKt$createSafeConstructor$$inlined$safeCtor$3 extends Lambda implements e31<Throwable, Throwable> {
    final /* synthetic */ Constructor $constructor$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExceptionsConstructorKt$createSafeConstructor$$inlined$safeCtor$3(Constructor constructor) {
        super(1);
        this.$constructor$inlined = constructor;
    }

    @Override // defpackage.e31
    public final Throwable invoke(Throwable th) {
        Object objM788constructorimpl;
        Object objNewInstance;
        try {
            Result.a aVar = Result.Companion;
            objNewInstance = this.$constructor$inlined.newInstance(th.getMessage());
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th2));
        }
        if (objNewInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
        }
        Throwable th3 = (Throwable) objNewInstance;
        th3.initCause(th);
        objM788constructorimpl = Result.m788constructorimpl(th3);
        if (Result.m794isFailureimpl(objM788constructorimpl)) {
            objM788constructorimpl = null;
        }
        return (Throwable) objM788constructorimpl;
    }
}
