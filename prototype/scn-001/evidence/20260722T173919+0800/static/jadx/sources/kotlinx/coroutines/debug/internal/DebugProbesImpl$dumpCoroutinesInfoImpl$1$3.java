package kotlinx.coroutines.debug.internal;

import defpackage.e31;
import defpackage.s31;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.debug.internal.b;

/* JADX INFO: loaded from: classes5.dex */
public final class DebugProbesImpl$dumpCoroutinesInfoImpl$1$3 extends Lambda implements e31<b.a<?>, Object> {
    final /* synthetic */ s31<b.a<?>, CoroutineContext, Object> $create;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DebugProbesImpl$dumpCoroutinesInfoImpl$1$3(s31<? super b.a<?>, ? super CoroutineContext, Object> s31Var) {
        super(1);
        this.$create = s31Var;
    }

    @Override // defpackage.e31
    public final Object invoke(b.a<?> aVar) {
        CoroutineContext context;
        if (b.f23548a.e(aVar) || (context = aVar.f23552b.getContext()) == null) {
            return null;
        }
        return this.$create.invoke(aVar, context);
    }
}
