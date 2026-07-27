package kotlin.sequences;

import defpackage.e31;
import java.util.List;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class SequencesKt___SequencesKt$minus$4$iterator$1 extends Lambda implements e31<Object, Boolean> {
    final /* synthetic */ List<Object> $other;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$minus$4$iterator$1(List<Object> list) {
        super(1);
        this.$other = list;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.e31
    public final Boolean invoke(Object obj) {
        return Boolean.valueOf(this.$other.contains(obj));
    }
}
