package kotlin.text;

import defpackage.e31;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class StringsKt___StringsKt$windowedSequence$2 extends Lambda implements e31<Integer, Object> {
    final /* synthetic */ int $size;
    final /* synthetic */ CharSequence $this_windowedSequence;
    final /* synthetic */ e31<CharSequence, Object> $transform;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    StringsKt___StringsKt$windowedSequence$2(int i, CharSequence charSequence, e31<? super CharSequence, Object> e31Var) {
        super(1);
        this.$size = i;
        this.$this_windowedSequence = charSequence;
        this.$transform = e31Var;
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Object invoke(int i) {
        int length = this.$size + i;
        if (length < 0 || length > this.$this_windowedSequence.length()) {
            length = this.$this_windowedSequence.length();
        }
        return this.$transform.invoke(this.$this_windowedSequence.subSequence(i, length));
    }
}
