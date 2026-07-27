package kotlin.sequences;

import defpackage.e31;
import kotlin.collections.k;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class SequencesKt___SequencesKt$minus$2$iterator$1 extends Lambda implements e31<Object, Boolean> {
    final /* synthetic */ Object[] $elements;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$minus$2$iterator$1(Object[] objArr) {
        super(1);
        this.$elements = objArr;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.e31
    public final Boolean invoke(Object obj) {
        return Boolean.valueOf(k.p(this.$elements, obj));
    }
}
