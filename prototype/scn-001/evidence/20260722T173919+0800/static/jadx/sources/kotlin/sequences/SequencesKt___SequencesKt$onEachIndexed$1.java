package kotlin.sequences;

import defpackage.k34;
import defpackage.s31;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class SequencesKt___SequencesKt$onEachIndexed$1 extends Lambda implements s31<Integer, Object, Object> {
    final /* synthetic */ s31<Integer, Object, k34> $action;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SequencesKt___SequencesKt$onEachIndexed$1(s31<? super Integer, Object, k34> s31Var) {
        super(2);
        this.$action = s31Var;
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Object obj) {
        return invoke(num.intValue(), obj);
    }

    public final Object invoke(int i, Object obj) {
        this.$action.invoke(Integer.valueOf(i), obj);
        return obj;
    }
}
