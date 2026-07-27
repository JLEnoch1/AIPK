package kotlin.collections.unsigned;

import defpackage.c31;
import defpackage.s24;
import defpackage.t24;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class UArraysKt___UArraysKt$withIndex$2 extends Lambda implements c31<Iterator<? extends s24>> {
    final /* synthetic */ long[] $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UArraysKt___UArraysKt$withIndex$2(long[] jArr) {
        super(0);
        this.$this_withIndex = jArr;
    }

    @Override // defpackage.c31
    public final Iterator<? extends s24> invoke() {
        return t24.a(this.$this_withIndex);
    }
}
