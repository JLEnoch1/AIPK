package kotlin.text;

import defpackage.e31;
import defpackage.pn1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class StringsKt___StringsKt$windowedSequence$1 extends Lambda implements e31<CharSequence, String> {
    public static final StringsKt___StringsKt$windowedSequence$1 INSTANCE = new StringsKt___StringsKt$windowedSequence$1();

    StringsKt___StringsKt$windowedSequence$1() {
        super(1);
    }

    @Override // defpackage.e31
    public final String invoke(CharSequence charSequence) {
        pn1.f(charSequence, "it");
        return charSequence.toString();
    }
}
