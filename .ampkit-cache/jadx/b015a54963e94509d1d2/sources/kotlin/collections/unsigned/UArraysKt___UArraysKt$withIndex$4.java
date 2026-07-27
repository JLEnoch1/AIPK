package kotlin.collections.unsigned;

import defpackage.b34;
import defpackage.c31;
import defpackage.c34;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class UArraysKt___UArraysKt$withIndex$4 extends Lambda implements c31<Iterator<? extends b34>> {
    final /* synthetic */ short[] $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UArraysKt___UArraysKt$withIndex$4(short[] sArr) {
        super(0);
        this.$this_withIndex = sArr;
    }

    @Override // defpackage.c31
    public final Iterator<? extends b34> invoke() {
        return c34.a(this.$this_withIndex);
    }
}
