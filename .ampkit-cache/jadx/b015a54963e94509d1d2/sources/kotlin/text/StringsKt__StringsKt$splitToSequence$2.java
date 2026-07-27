package kotlin.text;

import defpackage.e31;
import defpackage.em1;
import defpackage.pn1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class StringsKt__StringsKt$splitToSequence$2 extends Lambda implements e31<em1, String> {
    final /* synthetic */ CharSequence $this_splitToSequence;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StringsKt__StringsKt$splitToSequence$2(CharSequence charSequence) {
        super(1);
        this.$this_splitToSequence = charSequence;
    }

    @Override // defpackage.e31
    public final String invoke(em1 em1Var) {
        pn1.f(em1Var, "it");
        return StringsKt__StringsKt.p0(this.$this_splitToSequence, em1Var);
    }
}
