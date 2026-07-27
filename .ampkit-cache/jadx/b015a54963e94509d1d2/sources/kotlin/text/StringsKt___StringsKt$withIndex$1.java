package kotlin.text;

import defpackage.c31;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class StringsKt___StringsKt$withIndex$1 extends Lambda implements c31<Iterator<? extends Character>> {
    final /* synthetic */ CharSequence $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StringsKt___StringsKt$withIndex$1(CharSequence charSequence) {
        super(0);
        this.$this_withIndex = charSequence;
    }

    @Override // defpackage.c31
    public final Iterator<? extends Character> invoke() {
        return StringsKt__StringsKt.N(this.$this_withIndex);
    }
}
