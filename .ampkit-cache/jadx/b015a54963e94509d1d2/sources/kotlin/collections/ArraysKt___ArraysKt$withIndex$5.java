package kotlin.collections;

import defpackage.c31;
import defpackage.cf;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class ArraysKt___ArraysKt$withIndex$5 extends Lambda implements c31<Iterator<? extends Long>> {
    final /* synthetic */ long[] $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ArraysKt___ArraysKt$withIndex$5(long[] jArr) {
        super(0);
        this.$this_withIndex = jArr;
    }

    @Override // defpackage.c31
    public final Iterator<? extends Long> invoke() {
        return cf.g(this.$this_withIndex);
    }
}
