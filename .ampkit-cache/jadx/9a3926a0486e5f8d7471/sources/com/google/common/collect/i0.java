package com.google.common.collect;

import com.google.common.collect.a0;
import com.google.common.collect.e0;
import com.google.common.collect.h0;
import com.google.common.collect.j0;
import com.google.common.collect.l1;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public class i0 extends e0 {
    private static final long serialVersionUID = 0;
    private final transient h0 emptySet;

    @MonotonicNonNullDecl
    private transient h0 entries;

    @RetainedWith
    @LazyInit
    @MonotonicNonNullDecl
    private transient i0 inverse;

    public static final class a extends e0.c {
        @Override // com.google.common.collect.e0.c
        Collection b() {
            return d1.c();
        }

        public i0 h() {
            Collection collectionEntrySet = this.f5767a.entrySet();
            Comparator comparator = this.f5768b;
            if (comparator != null) {
                collectionEntrySet = c1.from(comparator).onKeys().immutableSortedCopy(collectionEntrySet);
            }
            return i0.fromMapEntries(collectionEntrySet, this.f5769c);
        }

        @Override // com.google.common.collect.e0.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a c(Object obj, Object obj2) {
            super.c(obj, obj2);
            return this;
        }

        @Override // com.google.common.collect.e0.c
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public a d(Map.Entry entry) {
            super.d(entry);
            return this;
        }

        public a k(Iterable iterable) {
            super.e(iterable);
            return this;
        }

        @Override // com.google.common.collect.e0.c
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a f(Object obj, Iterable iterable) {
            super.f(obj, iterable);
            return this;
        }
    }

    private static final class b extends h0 {

        @Weak
        private final transient i0 multimap;

        b(i0 i0Var) {
            this.multimap = i0Var;
        }

        @Override // com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.multimap.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.w
        boolean isPartialView() {
            return false;
        }

        @Override // com.google.common.collect.h0, com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public s1 iterator() {
            return this.multimap.m0entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.multimap.size();
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l1.b f5781a = l1.a(i0.class, "emptySet");
    }

    i0(a0 a0Var, int i6, @NullableDecl Comparator<Object> comparator) {
        super(a0Var, i6);
        this.emptySet = emptySet(comparator);
    }

    public static <K, V> a builder() {
        return new a();
    }

    public static <K, V> i0 copyOf(t0 t0Var) {
        return copyOf(t0Var, null);
    }

    private static <V> h0 emptySet(@NullableDecl Comparator<? super V> comparator) {
        return comparator == null ? h0.of() : j0.emptySet(comparator);
    }

    static <K, V> i0 fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, @NullableDecl Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        a0.b bVar = new a0.b(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            h0 h0VarValueSet = valueSet(comparator, entry.getValue());
            if (!h0VarValueSet.isEmpty()) {
                bVar.c(key, h0VarValueSet);
                size += h0VarValueSet.size();
            }
        }
        return new i0(bVar.a(), size, comparator);
    }

    private i0 invert() {
        a aVarBuilder = builder();
        s1 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVarBuilder.c(entry.getValue(), entry.getKey());
        }
        i0 i0VarH = aVarBuilder.h();
        i0VarH.inverse = this;
        return i0VarH;
    }

    public static <K, V> i0 of() {
        return q.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i6 = objectInputStream.readInt();
        if (i6 < 0) {
            throw new InvalidObjectException("Invalid key count " + i6);
        }
        a0.b bVarBuilder = a0.builder();
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object object = objectInputStream.readObject();
            int i9 = objectInputStream.readInt();
            if (i9 <= 0) {
                throw new InvalidObjectException("Invalid value count " + i9);
            }
            h0.a aVarValuesBuilder = valuesBuilder(comparator);
            for (int i10 = 0; i10 < i9; i10++) {
                aVarValuesBuilder.a(objectInputStream.readObject());
            }
            h0 h0VarL = aVarValuesBuilder.l();
            if (h0VarL.size() != i9) {
                throw new InvalidObjectException("Duplicate key-value pairs exist for key " + object);
            }
            bVarBuilder.c(object, h0VarL);
            i7 += i9;
        }
        try {
            e0.e.f5770a.b(this, bVarBuilder.a());
            e0.e.f5771b.a(this, i7);
            c.f5781a.b(this, emptySet(comparator));
        } catch (IllegalArgumentException e6) {
            throw ((InvalidObjectException) new InvalidObjectException(e6.getMessage()).initCause(e6));
        }
    }

    private static <V> h0 valueSet(@NullableDecl Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? h0.copyOf((Collection) collection) : j0.copyOf((Comparator) comparator, (Collection) collection);
    }

    private static <V> h0.a valuesBuilder(@NullableDecl Comparator<? super V> comparator) {
        return comparator == null ? new h0.a() : new j0.a(comparator);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        l1.d(this, objectOutputStream);
    }

    @Override // com.google.common.collect.e0
    @CanIgnoreReturnValue
    @Deprecated
    public /* bridge */ /* synthetic */ w replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @NullableDecl
    Comparator<Object> valueComparator() {
        h0 h0Var = this.emptySet;
        if (h0Var instanceof j0) {
            return ((j0) h0Var).comparator();
        }
        return null;
    }

    private static <K, V> i0 copyOf(t0 t0Var, Comparator<? super V> comparator) {
        com.google.common.base.j.j(t0Var);
        if (t0Var.isEmpty() && comparator == null) {
            return of();
        }
        if (t0Var instanceof i0) {
            i0 i0Var = (i0) t0Var;
            if (!i0Var.isPartialView()) {
                return i0Var;
            }
        }
        return fromMapEntries(t0Var.asMap().entrySet(), comparator);
    }

    public static <K, V> i0 of(K k6, V v5) {
        a aVarBuilder = builder();
        aVarBuilder.c(k6, v5);
        return aVarBuilder.h();
    }

    @Override // com.google.common.collect.e0, com.google.common.collect.d
    public h0 entries() {
        h0 h0Var = this.entries;
        if (h0Var != null) {
            return h0Var;
        }
        b bVar = new b(this);
        this.entries = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.e0
    /* JADX INFO: renamed from: get */
    public h0 mo1get(@NullableDecl Object obj) {
        return (h0) com.google.common.base.g.a((h0) this.map.get(obj), this.emptySet);
    }

    @Override // com.google.common.collect.e0
    public i0 inverse() {
        i0 i0Var = this.inverse;
        if (i0Var != null) {
            return i0Var;
        }
        i0 i0VarInvert = invert();
        this.inverse = i0VarInvert;
        return i0VarInvert;
    }

    @Override // com.google.common.collect.e0
    @CanIgnoreReturnValue
    @Deprecated
    /* JADX INFO: renamed from: removeAll */
    public h0 mo3removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.e0
    @CanIgnoreReturnValue
    @Deprecated
    public h0 replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> i0 copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new a().k(iterable).h();
    }

    public static <K, V> i0 of(K k6, V v5, K k7, V v6) {
        a aVarBuilder = builder();
        aVarBuilder.c(k6, v5);
        aVarBuilder.c(k7, v6);
        return aVarBuilder.h();
    }

    @Override // com.google.common.collect.e0
    @CanIgnoreReturnValue
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */
    public /* bridge */ /* synthetic */ Collection mo4replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    public static <K, V> i0 of(K k6, V v5, K k7, V v6, K k8, V v7) {
        a aVarBuilder = builder();
        aVarBuilder.c(k6, v5);
        aVarBuilder.c(k7, v6);
        aVarBuilder.c(k8, v7);
        return aVarBuilder.h();
    }

    @Override // com.google.common.collect.e0
    @CanIgnoreReturnValue
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */
    public /* bridge */ /* synthetic */ Set mo4replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    public static <K, V> i0 of(K k6, V v5, K k7, V v6, K k8, V v7, K k9, V v8) {
        a aVarBuilder = builder();
        aVarBuilder.c(k6, v5);
        aVarBuilder.c(k7, v6);
        aVarBuilder.c(k8, v7);
        aVarBuilder.c(k9, v8);
        return aVarBuilder.h();
    }

    public static <K, V> i0 of(K k6, V v5, K k7, V v6, K k8, V v7, K k9, V v8, K k10, V v9) {
        a aVarBuilder = builder();
        aVarBuilder.c(k6, v5);
        aVarBuilder.c(k7, v6);
        aVarBuilder.c(k8, v7);
        aVarBuilder.c(k9, v8);
        aVarBuilder.c(k10, v9);
        return aVarBuilder.h();
    }
}
