package kotlin.sequences;

import defpackage.e31;
import defpackage.nh3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class SequencesKt___SequencesKt$requireNoNulls$1 extends Lambda implements e31<Object, Object> {
    final /* synthetic */ nh3<Object> $this_requireNoNulls;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$requireNoNulls$1(nh3<Object> nh3Var) {
        super(1);
        this.$this_requireNoNulls = nh3Var;
    }

    @Override // defpackage.e31
    public final Object invoke(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new IllegalArgumentException("null element found in " + this.$this_requireNoNulls + '.');
    }
}
