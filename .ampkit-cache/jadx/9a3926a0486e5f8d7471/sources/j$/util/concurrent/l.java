package j$.util.concurrent;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class l implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f11294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f11295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile Object f11296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile l f11297d;

    l(int i6, Object obj, Object obj2, l lVar) {
        this.f11294a = i6;
        this.f11295b = obj;
        this.f11296c = obj2;
        this.f11297d = lVar;
    }

    l a(int i6, Object obj) {
        Object obj2;
        if (obj == null) {
            return null;
        }
        l lVar = this;
        do {
            if (lVar.f11294a == i6 && ((obj2 = lVar.f11295b) == obj || (obj2 != null && obj.equals(obj2)))) {
                return lVar;
            }
            lVar = lVar.f11297d;
        } while (lVar != null);
        return null;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        Object obj2;
        Object obj3;
        return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (value = entry.getValue()) != null && (key == (obj2 = this.f11295b) || key.equals(obj2)) && (value == (obj3 = this.f11296c) || value.equals(obj3));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f11295b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f11296c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f11295b.hashCode() ^ this.f11296c.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return this.f11295b + "=" + this.f11296c;
    }
}
