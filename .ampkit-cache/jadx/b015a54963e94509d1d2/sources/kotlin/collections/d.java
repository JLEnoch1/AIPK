package kotlin.collections;

import defpackage.ps1;
import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d<E> extends AbstractSet<E> implements Set<E>, ps1 {
    protected d() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean add(E e);

    public abstract int getSize();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return getSize();
    }
}
