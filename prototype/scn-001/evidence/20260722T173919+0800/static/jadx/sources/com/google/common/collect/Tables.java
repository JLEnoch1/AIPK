package com.google.common.collect;

import com.google.common.collect.o0;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.nz2;
import defpackage.o31;
import defpackage.sl2;
import defpackage.t93;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class Tables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o31<? extends Map<?, ?>, ? extends Map<?, ?>> f11376a = new a();

    static final class ImmutableCell<R, C, V> extends b<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final C columnKey;
        private final R rowKey;
        private final V value;

        ImmutableCell(R r, C c2, V v) {
            this.rowKey = r;
            this.columnKey = c2;
            this.value = v;
        }

        @Override // com.google.common.collect.o0.a
        public C getColumnKey() {
            return this.columnKey;
        }

        @Override // com.google.common.collect.o0.a
        public R getRowKey() {
            return this.rowKey;
        }

        @Override // com.google.common.collect.o0.a
        public V getValue() {
            return this.value;
        }
    }

    static final class UnmodifiableRowSortedMap<R, C, V> extends UnmodifiableTable<R, C, V> implements t93<R, C, V> {
        private static final long serialVersionUID = 0;

        public UnmodifiableRowSortedMap(t93<R, ? extends C, ? extends V> t93Var) {
            super(t93Var);
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.z, com.google.common.collect.o0
        public SortedSet<R> rowKeySet() {
            return Collections.unmodifiableSortedSet(delegate().rowKeySet());
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.z, com.google.common.collect.o0
        public SortedMap<R, Map<C, V>> rowMap() {
            return Collections.unmodifiableSortedMap(Maps.E(delegate().rowMap(), Tables.d()));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.z, com.google.common.collect.u
        public t93<R, C, V> delegate() {
            return (t93) super.delegate();
        }
    }

    private static class UnmodifiableTable<R, C, V> extends z<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;
        final o0<? extends R, ? extends C, ? extends V> delegate;

        UnmodifiableTable(o0<? extends R, ? extends C, ? extends V> o0Var) {
            this.delegate = (o0) nz2.p(o0Var);
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        public Set<o0.a<R, C, V>> cellSet() {
            return Collections.unmodifiableSet(super.cellSet());
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        public Map<R, V> column(C c2) {
            return Collections.unmodifiableMap(super.column(c2));
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        public Set<C> columnKeySet() {
            return Collections.unmodifiableSet(super.columnKeySet());
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        public Map<C, Map<R, V>> columnMap() {
            return Collections.unmodifiableMap(Maps.D(super.columnMap(), Tables.d()));
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        @CheckForNull
        public V put(R r, C c2, V v) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        public void putAll(o0<? extends R, ? extends C, ? extends V> o0Var) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        @CheckForNull
        public V remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        public Map<C, V> row(R r) {
            return Collections.unmodifiableMap(super.row(r));
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        public Set<R> rowKeySet() {
            return Collections.unmodifiableSet(super.rowKeySet());
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        public Map<R, Map<C, V>> rowMap() {
            return Collections.unmodifiableMap(Maps.D(super.rowMap(), Tables.d()));
        }

        @Override // com.google.common.collect.z, com.google.common.collect.o0
        public Collection<V> values() {
            return Collections.unmodifiableCollection(super.values());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.z, com.google.common.collect.u
        public o0<R, C, V> delegate() {
            return this.delegate;
        }
    }

    class a implements o31<Map<Object, Object>, Map<Object, Object>> {
        a() {
        }

        @Override // defpackage.o31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<Object, Object> apply(Map<Object, Object> map) {
            return Collections.unmodifiableMap(map);
        }
    }

    static abstract class b<R, C, V> implements o0.a<R, C, V> {
        b() {
        }

        public boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof o0.a)) {
                return false;
            }
            o0.a aVar = (o0.a) obj;
            return sl2.a(getRowKey(), aVar.getRowKey()) && sl2.a(getColumnKey(), aVar.getColumnKey()) && sl2.a(getValue(), aVar.getValue());
        }

        public int hashCode() {
            return sl2.b(getRowKey(), getColumnKey(), getValue());
        }

        public String toString() {
            String strValueOf = String.valueOf(getRowKey());
            String strValueOf2 = String.valueOf(getColumnKey());
            String strValueOf3 = String.valueOf(getValue());
            StringBuilder sb = new StringBuilder(strValueOf.length() + 4 + strValueOf2.length() + strValueOf3.length());
            sb.append("(");
            sb.append(strValueOf);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(strValueOf2);
            sb.append(")=");
            sb.append(strValueOf3);
            return sb.toString();
        }
    }

    static boolean b(o0<?, ?, ?> o0Var, @CheckForNull Object obj) {
        if (obj == o0Var) {
            return true;
        }
        if (obj instanceof o0) {
            return o0Var.cellSet().equals(((o0) obj).cellSet());
        }
        return false;
    }

    public static <R, C, V> o0.a<R, C, V> c(R r, C c2, V v) {
        return new ImmutableCell(r, c2, v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> o31<Map<K, V>, Map<K, V>> d() {
        return (o31<Map<K, V>, Map<K, V>>) f11376a;
    }
}
