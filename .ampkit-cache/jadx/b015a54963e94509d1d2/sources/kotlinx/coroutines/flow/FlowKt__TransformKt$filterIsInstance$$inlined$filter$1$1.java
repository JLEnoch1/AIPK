package kotlinx.coroutines.flow;

import defpackage.o40;
import defpackage.pz0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ pz0 this$0;

    public FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$1(pz0 pz0Var, o40 o40Var) {
        super(o40Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
