package kotlin.collections.unsigned;

import defpackage.c31;
import defpackage.n24;
import defpackage.o24;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class UArraysKt___UArraysKt$withIndex$3 extends Lambda implements c31<Iterator<? extends n24>> {
    final /* synthetic */ byte[] $this_withIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UArraysKt___UArraysKt$withIndex$3(byte[] bArr) {
        super(0);
        this.$this_withIndex = bArr;
    }

    @Override // defpackage.c31
    public final Iterator<? extends n24> invoke() {
        return o24.a(this.$this_withIndex);
    }
}
