package kotlin.collections;

import defpackage.c31;
import defpackage.cf;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class ArraysKt___ArraysKt$withIndex$4 extends Lambda implements c31<Iterator<? extends Integer>> {
    final /* synthetic */ int[] $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ArraysKt___ArraysKt$withIndex$4(int[] iArr) {
        super(0);
        this.$this_withIndex = iArr;
    }

    @Override // defpackage.c31
    public final Iterator<? extends Integer> invoke() {
        return cf.f(this.$this_withIndex);
    }
}
