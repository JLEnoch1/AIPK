package com.google.common.collect;

import com.google.common.collect.a0;
import com.google.common.collect.e0;
import com.google.common.collect.y;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public class z extends e0 {
    private static final long serialVersionUID = 0;

    @RetainedWith
    @LazyInit
    private transient z inverse;

    public static final class a extends e0.c {
        public z h() {
            return (z) super.a();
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

        public a m(Object obj, Object... objArr) {
            super.g(obj, objArr);
            return this;
        }
    }

    z(a0 a0Var, int i6) {
        super(a0Var, i6);
    }

    public static <K, V> a builder() {
        return new a();
    }

    public static <K, V> z copyOf(t0 t0Var) {
        if (t0Var.isEmpty()) {
            return of();
        }
        if (t0Var instanceof z) {
            z zVar = (z) t0Var;
            if (!zVar.isPartialView()) {
                return zVar;
            }
        }
        return fromMapEntries(t0Var.asMap().entrySet(), null);
    }

    static <K, V> z fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, @NullableDecl Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        a0.b bVar = new a0.b(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            y yVarCopyOf = comparator == null ? y.copyOf((Collection) value) : y.sortedCopyOf(comparator, value);
            if (!yVarCopyOf.isEmpty()) {
                bVar.c(key, yVarCopyOf);
                size += yVarCopyOf.size();
            }
        }
        return new z(bVar.a(), size);
    }

    private z invert() {
        a aVarBuilder = builder();
        s1 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVarBuilder.c(entry.getValue(), entry.getKey());
        }
        z zVarH = aVarBuilder.h();
        zVarH.inverse = this;
        return zVarH;
    }

    public static <K, V> z of() {
        return p.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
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
            y.a aVarBuilder = y.builder();
            for (int i10 = 0; i10 < i9; i10++) {
                aVarBuilder.a(objectInputStream.readObject());
            }
            bVarBuilder.c(object, aVarBuilder.j());
            i7 += i9;
        }
        try {
            e0.e.f5770a.b(this, bVarBuilder.a());
            e0.e.f5771b.a(this, i7);
        } catch (IllegalArgumentException e6) {
            throw ((InvalidObjectException) new InvalidObjectException(e6.getMessage()).initCause(e6));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        l1.d(this, objectOutputStream);
    }

    @Override // com.google.common.collect.e0
    public z inverse() {
        z zVar = this.inverse;
        if (zVar != null) {
            return zVar;
        }
        z zVarInvert = invert();
        this.inverse = zVarInvert;
        return zVarInvert;
    }

    @Override // com.google.common.collect.e0
    @CanIgnoreReturnValue
    @Deprecated
    public /* bridge */ /* synthetic */ w replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    public static <K, V> z copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new a().k(iterable).h();
    }

    public static <K, V> z of(K k6, V v5) {
        a aVarBuilder = builder();
        aVarBuilder.c(k6, v5);
        return aVarBuilder.h();
    }

    @Override // com.google.common.collect.e0
    /* JADX INFO: renamed from: get */
    public y mo1get(@NullableDecl Object obj) {
        y yVar = (y) this.map.get(obj);
        return yVar == null ? y.of() : yVar;
    }

    @Override // com.google.common.collect.e0
    @CanIgnoreReturnValue
    @Deprecated
    /* JADX INFO: renamed from: removeAll */
    public y mo3removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.e0
    @CanIgnoreReturnValue
    @Deprecated
    public y replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> z of(K k6, V v5, K k7, V v6) {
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

    public static <K, V> z of(K k6, V v5, K k7, V v6, K k8, V v7) {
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
    public /* bridge */ /* synthetic */ List mo4replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    public static <K, V> z of(K k6, V v5, K k7, V v6, K k8, V v7, K k9, V v8) {
        a aVarBuilder = builder();
        aVarBuilder.c(k6, v5);
        aVarBuilder.c(k7, v6);
        aVarBuilder.c(k8, v7);
        aVarBuilder.c(k9, v8);
        return aVarBuilder.h();
    }

    public static <K, V> z of(K k6, V v5, K k7, V v6, K k8, V v7, K k9, V v8, K k10, V v9) {
        a aVarBuilder = builder();
        aVarBuilder.c(k6, v5);
        aVarBuilder.c(k7, v6);
        aVarBuilder.c(k8, v7);
        aVarBuilder.c(k9, v8);
        aVarBuilder.c(k10, v9);
        return aVarBuilder.h();
    }
}
