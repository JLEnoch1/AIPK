package kotlin.collections.unsigned;

import defpackage.c31;
import defpackage.q24;
import defpackage.r24;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class UArraysKt___UArraysKt$withIndex$1 extends Lambda implements c31<Iterator<? extends q24>> {
    final /* synthetic */ int[] $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UArraysKt___UArraysKt$withIndex$1(int[] iArr) {
        super(0);
        this.$this_withIndex = iArr;
    }

    @Override // defpackage.c31
    public final Iterator<? extends q24> invoke() {
        return r24.a(this.$this_withIndex);
    }
}
