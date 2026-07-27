package kotlin.sequences;

import defpackage.e31;
import defpackage.pn1;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class SequencesKt__SequencesKt$flatten$2 extends Lambda implements e31<Iterable<Object>, Iterator<Object>> {
    public static final SequencesKt__SequencesKt$flatten$2 INSTANCE = new SequencesKt__SequencesKt$flatten$2();

    SequencesKt__SequencesKt$flatten$2() {
        super(1);
    }

    @Override // defpackage.e31
    public final Iterator<Object> invoke(Iterable<Object> iterable) {
        pn1.f(iterable, "it");
        return iterable.iterator();
    }
}
