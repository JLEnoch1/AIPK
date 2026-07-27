package kotlin.collections;

import defpackage.pn1;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class s extends r {
    public static <T extends Comparable<? super T>> void u(List<T> list) {
        pn1.f(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static <T> void v(List<T> list, Comparator<? super T> comparator) {
        pn1.f(list, "<this>");
        pn1.f(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
