package kotlinx.coroutines.flow;

import defpackage.e31;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class FlowKt__DelayKt$debounce$2 extends Lambda implements e31<Object, Long> {
    final /* synthetic */ long $timeoutMillis;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$debounce$2(long j) {
        super(1);
        this.$timeoutMillis = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.e31
    public final Long invoke(Object obj) {
        return Long.valueOf(this.$timeoutMillis);
    }
}
