package com.google.common.collect;

import defpackage.cv1;
import defpackage.dr3;
import defpackage.nz2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MultimapBuilder<K0, V0> {

    private static final class ArrayListSupplier<V> implements dr3<List<V>>, Serializable {
        private final int expectedValuesPerKey;

        ArrayListSupplier(int i) {
            this.expectedValuesPerKey = k.b(i, "expectedValuesPerKey");
        }

        @Override // defpackage.dr3
        public List<V> get() {
            return new ArrayList(this.expectedValuesPerKey);
        }
    }

    private static final class EnumSetSupplier<V extends Enum<V>> implements dr3<Set<V>>, Serializable {
        private final Class<V> clazz;

        EnumSetSupplier(Class<V> cls) {
            this.clazz = (Class) nz2.p(cls);
        }

        @Override // defpackage.dr3
        public Set<V> get() {
            return EnumSet.noneOf(this.clazz);
        }
    }

    private static final class HashSetSupplier<V> implements dr3<Set<V>>, Serializable {
        private final int expectedValuesPerKey;

        HashSetSupplier(int i) {
            this.expectedValuesPerKey = k.b(i, "expectedValuesPerKey");
        }

        @Override // defpackage.dr3
        public Set<V> get() {
            return h0.d(this.expectedValuesPerKey);
        }
    }

    private static final class LinkedHashSetSupplier<V> implements dr3<Set<V>>, Serializable {
        private final int expectedValuesPerKey;

        LinkedHashSetSupplier(int i) {
            this.expectedValuesPerKey = k.b(i, "expectedValuesPerKey");
        }

        @Override // defpackage.dr3
        public Set<V> get() {
            return h0.f(this.expectedValuesPerKey);
        }
    }

    private enum LinkedListSupplier implements dr3<List<?>> {
        INSTANCE;

        public static <V> dr3<List<V>> instance() {
            return INSTANCE;
        }

        @Override // defpackage.dr3
        public List<?> get() {
            return new LinkedList();
        }
    }

    private static final class TreeSetSupplier<V> implements dr3<SortedSet<V>>, Serializable {
        private final Comparator<? super V> comparator;

        TreeSetSupplier(Comparator<? super V> comparator) {
            this.comparator = (Comparator) nz2.p(comparator);
        }

        @Override // defpackage.dr3
        public SortedSet<V> get() {
            return new TreeSet(this.comparator);
        }
    }

    class a extends d<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f11315a;

        a(int i) {
            this.f11315a = i;
        }

        @Override // com.google.common.collect.MultimapBuilder.d
        <K, V> Map<K, Collection<V>> c() {
            return h0.c(this.f11315a);
        }
    }

    class b extends d<K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f11316a;

        b(Comparator comparator) {
            this.f11316a = comparator;
        }

        @Override // com.google.common.collect.MultimapBuilder.d
        <K extends K0, V> Map<K, Collection<V>> c() {
            return new TreeMap(this.f11316a);
        }
    }

    public static abstract class c<K0, V0> extends MultimapBuilder<K0, V0> {
        c() {
            super(null);
        }

        public abstract <K extends K0, V extends V0> cv1<K, V> e();
    }

    public static abstract class d<K0> {

        class a extends c<K0, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f11317a;

            a(int i) {
                this.f11317a = i;
            }

            @Override // com.google.common.collect.MultimapBuilder.c
            public <K extends K0, V> cv1<K, V> e() {
                return Multimaps.d(d.this.c(), new ArrayListSupplier(this.f11317a));
            }
        }

        d() {
        }

        public c<K0, Object> a() {
            return b(2);
        }

        public c<K0, Object> b(int i) {
            k.b(i, "expectedValuesPerKey");
            return new a(i);
        }

        abstract <K extends K0, V> Map<K, Collection<V>> c();
    }

    private MultimapBuilder() {
    }

    /* synthetic */ MultimapBuilder(a aVar) {
        this();
    }

    public static d<Object> a() {
        return b(8);
    }

    public static d<Object> b(int i) {
        k.b(i, "expectedKeys");
        return new a(i);
    }

    public static d<Comparable> c() {
        return d(Ordering.natural());
    }

    public static <K0> d<K0> d(Comparator<K0> comparator) {
        nz2.p(comparator);
        return new b(comparator);
    }
}
