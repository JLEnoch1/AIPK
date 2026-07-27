package kotlin.collections;

import defpackage.c31;
import defpackage.cf;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class ArraysKt___ArraysKt$withIndex$3 extends Lambda implements c31<Iterator<? extends Short>> {
    final /* synthetic */ short[] $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ArraysKt___ArraysKt$withIndex$3(short[] sArr) {
        super(0);
        this.$this_withIndex = sArr;
    }

    @Override // defpackage.c31
    public final Iterator<? extends Short> invoke() {
        return cf.h(this.$this_withIndex);
    }
}
