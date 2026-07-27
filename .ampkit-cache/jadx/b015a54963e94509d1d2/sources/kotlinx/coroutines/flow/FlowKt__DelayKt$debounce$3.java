package kotlinx.coroutines.flow;

import defpackage.e31;
import defpackage.rm0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes5.dex */
final class FlowKt__DelayKt$debounce$3 extends Lambda implements e31<Object, Long> {
    final /* synthetic */ e31<Object, rm0> $timeout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$debounce$3(e31<Object, rm0> e31Var) {
        super(1);
        this.$timeout = e31Var;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.e31
    public final Long invoke(Object obj) {
        return Long.valueOf(DelayKt.d(this.$timeout.invoke(obj).C()));
    }
}
