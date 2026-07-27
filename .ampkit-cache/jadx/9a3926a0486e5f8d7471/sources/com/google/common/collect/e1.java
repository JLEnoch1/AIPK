package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
class e1 extends y {
    static final y EMPTY = new e1(new Object[0], 0);
    final transient Object[] array;
    private final transient int size;

    e1(Object[] objArr, int i6) {
        this.array = objArr;
        this.size = i6;
    }

    @Override // com.google.common.collect.y, com.google.common.collect.w
    int copyIntoArray(Object[] objArr, int i6) {
        System.arraycopy(this.array, 0, objArr, i6, this.size);
        return i6 + this.size;
    }

    @Override // java.util.List
    public Object get(int i6) {
        com.google.common.base.j.h(i6, this.size);
        return this.array[i6];
    }

    @Override // com.google.common.collect.w
    Object[] internalArray() {
        return this.array;
    }

    @Override // com.google.common.collect.w
    int internalArrayEnd() {
        return this.size;
    }

    @Override // com.google.common.collect.w
    int internalArrayStart() {
        return 0;
    }

    @Override // com.google.common.collect.w
    boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }
}
