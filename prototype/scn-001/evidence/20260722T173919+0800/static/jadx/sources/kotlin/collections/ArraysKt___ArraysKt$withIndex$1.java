package kotlin.collections;

import defpackage.bf;
import defpackage.c31;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class ArraysKt___ArraysKt$withIndex$1 extends Lambda implements c31<Iterator<Object>> {
    final /* synthetic */ Object[] $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ArraysKt___ArraysKt$withIndex$1(Object[] objArr) {
        super(0);
        this.$this_withIndex = objArr;
    }

    @Override // defpackage.c31
    public final Iterator<Object> invoke() {
        return bf.a(this.$this_withIndex);
    }
}
