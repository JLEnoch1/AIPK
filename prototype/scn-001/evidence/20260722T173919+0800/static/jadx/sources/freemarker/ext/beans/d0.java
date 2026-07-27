package freemarker.ext.beans;

import java.util.AbstractList;

/* JADX INFO: loaded from: classes5.dex */
class d0 extends AbstractList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f21214a;

    d0(Object[] objArr) {
        this.f21214a = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        return this.f21214a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21214a.length;
    }
}
