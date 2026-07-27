package kotlin.collections;

import defpackage.e31;
import defpackage.pn1;
import java.util.Map;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class AbstractMap$toString$1 extends Lambda implements e31<Map.Entry<Object, Object>, CharSequence> {
    final /* synthetic */ defpackage.x<Object, Object> this$0;

    AbstractMap$toString$1(defpackage.x<Object, Object> xVar) {
        super(1);
    }

    @Override // defpackage.e31
    public final CharSequence invoke(Map.Entry<Object, Object> entry) {
        pn1.f(entry, "it");
        return defpackage.x.a(null, entry);
    }
}
