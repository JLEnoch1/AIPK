package kotlin.collections;

import defpackage.c31;
import defpackage.cf;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class ArraysKt___ArraysKt$withIndex$6 extends Lambda implements c31<Iterator<? extends Float>> {
    final /* synthetic */ float[] $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ArraysKt___ArraysKt$withIndex$6(float[] fArr) {
        super(0);
        this.$this_withIndex = fArr;
    }

    @Override // defpackage.c31
    public final Iterator<? extends Float> invoke() {
        return cf.e(this.$this_withIndex);
    }
}
