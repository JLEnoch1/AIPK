package kotlin.enums;

import defpackage.c31;
import defpackage.pn1;
import defpackage.xo0;
import java.io.Serializable;
import java.lang.Enum;
import kotlin.collections.b;
import kotlin.collections.k;

/* JADX INFO: loaded from: classes5.dex */
final class EnumEntriesList<T extends Enum<T>> extends b<T> implements xo0<T>, Serializable {
    private volatile T[] _entries;
    private final c31<T[]> entriesProvider;

    public EnumEntriesList(c31<T[]> c31Var) {
        pn1.f(c31Var, "entriesProvider");
        this.entriesProvider = c31Var;
    }

    private final T[] getEntries() {
        T[] tArr = this._entries;
        if (tArr != null) {
            return tArr;
        }
        T[] tArrInvoke = this.entriesProvider.invoke();
        this._entries = tArrInvoke;
        return tArrInvoke;
    }

    private final Object writeReplace() {
        return new EnumEntriesSerializationProxy(getEntries());
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return contains((Enum) obj);
        }
        return false;
    }

    @Override // kotlin.collections.b, kotlin.collections.AbstractCollection
    public int getSize() {
        return getEntries().length;
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((Enum) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return lastIndexOf((Enum) obj);
        }
        return -1;
    }

    public boolean contains(T t) {
        pn1.f(t, "element");
        return ((Enum) k.w(getEntries(), t.ordinal())) == t;
    }

    @Override // kotlin.collections.b, java.util.List
    public T get(int i) {
        Enum[] entries = getEntries();
        b.Companion.a(i, entries.length);
        return (T) entries[i];
    }

    public int indexOf(T t) {
        pn1.f(t, "element");
        int iOrdinal = t.ordinal();
        if (((Enum) k.w(getEntries(), iOrdinal)) == t) {
            return iOrdinal;
        }
        return -1;
    }

    public int lastIndexOf(T t) {
        pn1.f(t, "element");
        return indexOf((Object) t);
    }
}
