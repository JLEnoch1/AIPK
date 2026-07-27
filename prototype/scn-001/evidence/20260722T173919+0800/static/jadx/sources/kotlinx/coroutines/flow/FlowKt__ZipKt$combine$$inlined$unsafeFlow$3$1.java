package kotlinx.coroutines.flow;

import defpackage.o40;
import defpackage.zz0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowKt__ZipKt$combine$$inlined$unsafeFlow$3$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ zz0 this$0;

    public FlowKt__ZipKt$combine$$inlined$unsafeFlow$3$1(zz0 zz0Var, o40 o40Var) {
        super(o40Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
