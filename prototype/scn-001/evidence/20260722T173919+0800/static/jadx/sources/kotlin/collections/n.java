package kotlin.collections;

import defpackage.pn1;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class n {
    public static <E> List<E> a(List<E> list) {
        pn1.f(list, "builder");
        return ((ListBuilder) list).build();
    }

    public static final <T> Object[] b(T[] tArr, boolean z) {
        pn1.f(tArr, "<this>");
        if (z && pn1.a(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        pn1.e(objArrCopyOf, "copyOf(this, this.size, Array<Any?>::class.java)");
        return objArrCopyOf;
    }

    public static <E> List<E> c() {
        return new ListBuilder();
    }

    public static <E> List<E> d(int i) {
        return new ListBuilder(i);
    }

    public static <T> List<T> e(T t) {
        List<T> listSingletonList = Collections.singletonList(t);
        pn1.e(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }
}
