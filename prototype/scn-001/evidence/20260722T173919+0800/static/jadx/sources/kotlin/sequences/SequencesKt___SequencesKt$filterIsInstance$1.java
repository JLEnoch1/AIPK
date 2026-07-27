package kotlin.sequences;

import defpackage.e31;
import defpackage.pn1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
public final class SequencesKt___SequencesKt$filterIsInstance$1 extends Lambda implements e31<Object, Boolean> {
    public static final SequencesKt___SequencesKt$filterIsInstance$1 INSTANCE = new SequencesKt___SequencesKt$filterIsInstance$1();

    public SequencesKt___SequencesKt$filterIsInstance$1() {
        super(1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.e31
    public final Boolean invoke(Object obj) {
        pn1.l(3, "R");
        return Boolean.valueOf(obj instanceof Object);
    }
}
