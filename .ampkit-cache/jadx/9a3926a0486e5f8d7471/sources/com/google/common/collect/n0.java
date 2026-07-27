package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    static class a extends s1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f5805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f5806b;

        a(Object obj) {
            this.f5806b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f5805a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f5805a) {
                throw new NoSuchElementException();
            }
            this.f5805a = true;
            return this.f5806b;
        }
    }

    private static final class b extends com.google.common.collect.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final t1 f5807e = new b(new Object[0], 0, 0, 0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object[] f5808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f5809d;

        b(Object[] objArr, int i6, int i7, int i8) {
            super(i7, i8);
            this.f5808c = objArr;
            this.f5809d = i6;
        }

        @Override // com.google.common.collect.a
        protected Object a(int i6) {
            return this.f5808c[this.f5809d + i6];
        }
    }

    public static boolean a(Collection collection, Iterator it) {
        com.google.common.base.j.j(collection);
        com.google.common.base.j.j(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    static void b(Iterator it) {
        com.google.common.base.j.j(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static boolean c(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !com.google.common.base.h.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    static s1 e() {
        return f();
    }

    static t1 f() {
        return b.f5807e;
    }

    public static Object g(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static Object h(Iterator it, Object obj) {
        return it.hasNext() ? it.next() : obj;
    }

    public static boolean i(Iterator it, Collection collection) {
        com.google.common.base.j.j(collection);
        boolean z5 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z5 = true;
            }
        }
        return z5;
    }

    public static s1 j(Object obj) {
        return new a(obj);
    }

    public static String k(Iterator it) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        boolean z5 = true;
        while (it.hasNext()) {
            if (!z5) {
                sb.append(", ");
            }
            sb.append(it.next());
            z5 = false;
        }
        sb.append(']');
        return sb.toString();
    }
}
