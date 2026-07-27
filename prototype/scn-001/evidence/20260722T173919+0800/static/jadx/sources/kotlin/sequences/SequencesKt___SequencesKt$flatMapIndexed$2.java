package kotlin.sequences;

import defpackage.e31;
import defpackage.nh3;
import defpackage.pn1;
import java.util.Iterator;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class SequencesKt___SequencesKt$flatMapIndexed$2 extends FunctionReferenceImpl implements e31<nh3<Object>, Iterator<Object>> {
    public static final SequencesKt___SequencesKt$flatMapIndexed$2 INSTANCE = new SequencesKt___SequencesKt$flatMapIndexed$2();

    SequencesKt___SequencesKt$flatMapIndexed$2() {
        super(1, nh3.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
    }

    @Override // defpackage.e31
    public final Iterator<Object> invoke(nh3<Object> nh3Var) {
        pn1.f(nh3Var, "p0");
        return nh3Var.iterator();
    }
}
