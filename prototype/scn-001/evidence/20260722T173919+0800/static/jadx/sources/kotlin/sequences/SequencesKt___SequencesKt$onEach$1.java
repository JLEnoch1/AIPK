package kotlin.sequences;

import defpackage.e31;
import defpackage.k34;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class SequencesKt___SequencesKt$onEach$1 extends Lambda implements e31<Object, Object> {
    final /* synthetic */ e31<Object, k34> $action;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$onEach$1(e31<Object, k34> e31Var) {
        super(1);
        this.$action = e31Var;
    }

    @Override // defpackage.e31
    public final Object invoke(Object obj) {
        this.$action.invoke(obj);
        return obj;
    }
}
