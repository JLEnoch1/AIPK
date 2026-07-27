package kotlin.text;

import defpackage.e31;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
public final class RegexKt$fromInt$1$1 extends Lambda implements e31<Enum<Object>, Boolean> {
    final /* synthetic */ int $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegexKt$fromInt$1$1(int i) {
        super(1);
        this.$value = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e31
    public final Boolean invoke(Enum<Object> r3) {
        e eVar = (e) r3;
        return Boolean.valueOf((this.$value & eVar.getMask()) == eVar.getValue());
    }
}
