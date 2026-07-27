package kotlinx.coroutines.flow;

import defpackage.az0;
import defpackage.o40;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowKt__CollectKt$collect$3$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ az0 this$0;

    public FlowKt__CollectKt$collect$3$emit$1(az0 az0Var, o40<? super FlowKt__CollectKt$collect$3$emit$1> o40Var) {
        super(o40Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
