package kotlin.collections;

import defpackage.c31;
import defpackage.cf;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class ArraysKt___ArraysKt$withIndex$8 extends Lambda implements c31<Iterator<? extends Boolean>> {
    final /* synthetic */ boolean[] $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ArraysKt___ArraysKt$withIndex$8(boolean[] zArr) {
        super(0);
        this.$this_withIndex = zArr;
    }

    @Override // defpackage.c31
    public final Iterator<? extends Boolean> invoke() {
        return cf.a(this.$this_withIndex);
    }
}
