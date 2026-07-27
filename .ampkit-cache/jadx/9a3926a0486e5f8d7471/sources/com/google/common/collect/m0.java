package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {
    private static Collection a(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : p0.i(iterable.iterator());
    }

    public static Object b(Iterable iterable, Object obj) {
        return n0.h(iterable.iterator(), obj);
    }

    public static Object c(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return n0.g(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return d(list);
    }

    private static Object d(List list) {
        return list.get(list.size() - 1);
    }

    static Object[] e(Iterable iterable) {
        return a(iterable).toArray();
    }

    static Object[] f(Iterable iterable, Object[] objArr) {
        return a(iterable).toArray(objArr);
    }

    public static String g(Iterable iterable) {
        return n0.k(iterable.iterator());
    }
}
