package kotlin.collections;

import defpackage.pn1;
import java.util.Collection;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class p extends o {
    public static <T> int s(Iterable<? extends T> iterable, int i) {
        pn1.f(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }

    public static final <T> Integer t(Iterable<? extends T> iterable) {
        pn1.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return Integer.valueOf(((Collection) iterable).size());
        }
        return null;
    }
}
