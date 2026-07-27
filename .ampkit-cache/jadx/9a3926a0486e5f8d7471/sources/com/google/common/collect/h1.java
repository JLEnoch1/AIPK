package com.google.common.collect;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class h1 extends h0 {
    static final h1 EMPTY = new h1(new Object[0], 0, null, 0, 0);
    final transient Object[] elements;
    private final transient int hashCode;
    private final transient int mask;
    private final transient int size;
    final transient Object[] table;

    h1(Object[] objArr, int i6, Object[] objArr2, int i7, int i8) {
        this.elements = objArr;
        this.table = objArr2;
        this.mask = i7;
        this.hashCode = i6;
        this.size = i8;
    }

    @Override // com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.table;
        if (obj == null || objArr == null) {
            return false;
        }
        int iC = v.c(obj);
        while (true) {
            int i6 = iC & this.mask;
            Object obj2 = objArr[i6];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iC = i6 + 1;
        }
    }

    @Override // com.google.common.collect.w
    int copyIntoArray(Object[] objArr, int i6) {
        System.arraycopy(this.elements, 0, objArr, i6, this.size);
        return i6 + this.size;
    }

    @Override // com.google.common.collect.h0
    y createAsList() {
        return y.asImmutableList(this.elements, this.size);
    }

    @Override // com.google.common.collect.h0, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.hashCode;
    }

    @Override // com.google.common.collect.w
    Object[] internalArray() {
        return this.elements;
    }

    @Override // com.google.common.collect.w
    int internalArrayEnd() {
        return this.size;
    }

    @Override // com.google.common.collect.w
    int internalArrayStart() {
        return 0;
    }

    @Override // com.google.common.collect.h0
    boolean isHashCodeFast() {
        return true;
    }

    @Override // com.google.common.collect.w
    boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.h0, com.google.common.collect.w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public s1 iterator() {
        return asList().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.size;
    }
}
