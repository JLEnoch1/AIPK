package kotlinx.coroutines.flow;

import defpackage.nz0;
import defpackage.o40;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ nz0 this$0;

    public FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$1(nz0 nz0Var, o40 o40Var) {
        super(o40Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
