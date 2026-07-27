package freemarker.ext.beans;

import java.lang.reflect.Array;
import java.util.AbstractList;

/* JADX INFO: loaded from: classes5.dex */
class k0 extends AbstractList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f21236a;

    k0(Object obj) {
        this.f21236a = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        return Array.get(this.f21236a, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return Array.getLength(this.f21236a);
    }
}
