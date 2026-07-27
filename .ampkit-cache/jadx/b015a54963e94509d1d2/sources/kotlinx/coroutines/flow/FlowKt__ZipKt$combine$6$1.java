package kotlinx.coroutines.flow;

import defpackage.c31;
import defpackage.ly0;
import defpackage.pn1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowKt__ZipKt$combine$6$1 extends Lambda implements c31<Object[]> {
    final /* synthetic */ ly0<Object>[] $flowArray;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ZipKt$combine$6$1(ly0<Object>[] ly0VarArr) {
        super(0);
        this.$flowArray = ly0VarArr;
    }

    @Override // defpackage.c31
    public final Object[] invoke() {
        int length = this.$flowArray.length;
        pn1.l(0, "T?");
        return new Object[length];
    }
}
