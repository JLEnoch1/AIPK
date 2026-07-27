package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.h56;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
class h2 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f10805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10806b;
    private boolean d;
    private volatile g2 e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f10807c = Collections.emptyMap();
    private Map f = Collections.emptyMap();

    private h2() {
    }

    private final int l(Comparable comparable) {
        int i = this.f10806b - 1;
        int i2 = 0;
        if (i >= 0) {
            int iCompareTo = comparable.compareTo(((e2) this.f10805a[i]).a());
            if (iCompareTo > 0) {
                return -(i + 2);
            }
            if (iCompareTo == 0) {
                return i;
            }
        }
        while (i2 <= i) {
            int i3 = (i2 + i) / 2;
            int iCompareTo2 = comparable.compareTo(((e2) this.f10805a[i3]).a());
            if (iCompareTo2 < 0) {
                i = i3 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i3;
                }
                i2 = i3 + 1;
            }
        }
        return -(i2 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object m(int i) {
        o();
        Object value = ((e2) this.f10805a[i]).getValue();
        Object[] objArr = this.f10805a;
        System.arraycopy(objArr, i + 1, objArr, i, (this.f10806b - i) - 1);
        this.f10806b--;
        if (!this.f10807c.isEmpty()) {
            Iterator it = n().entrySet().iterator();
            Object[] objArr2 = this.f10805a;
            int i2 = this.f10806b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new e2(this, (Comparable) entry.getKey(), entry.getValue());
            this.f10806b++;
            it.remove();
        }
        return value;
    }

    private final SortedMap n() {
        o();
        if (this.f10807c.isEmpty() && !(this.f10807c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f10807c = treeMap;
            this.f = treeMap.descendingMap();
        }
        return (SortedMap) this.f10807c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        if (this.d) {
            throw new UnsupportedOperationException();
        }
    }

    public void a() {
        if (this.d) {
            return;
        }
        this.f10807c = this.f10807c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f10807c);
        this.f = this.f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f);
        this.d = true;
    }

    public final int c() {
        return this.f10806b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        o();
        if (this.f10806b != 0) {
            this.f10805a = null;
            this.f10806b = 0;
        }
        if (this.f10807c.isEmpty()) {
            return;
        }
        this.f10807c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return l(comparable) >= 0 || this.f10807c.containsKey(comparable);
    }

    public final Iterable d() {
        return this.f10807c.isEmpty() ? Collections.emptySet() : this.f10807c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.e == null) {
            this.e = new g2(this, null);
        }
        return this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return super.equals(obj);
        }
        h2 h2Var = (h2) obj;
        int size = size();
        if (size != h2Var.size()) {
            return false;
        }
        int i = this.f10806b;
        if (i != h2Var.f10806b) {
            return entrySet().equals(h2Var.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!g(i2).equals(h2Var.g(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.f10807c.equals(h2Var.f10807c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        o();
        int iL = l(comparable);
        if (iL >= 0) {
            return ((e2) this.f10805a[iL]).setValue(obj);
        }
        o();
        if (this.f10805a == null) {
            this.f10805a = new Object[16];
        }
        int i = -(iL + 1);
        if (i >= 16) {
            return n().put(comparable, obj);
        }
        if (this.f10806b == 16) {
            e2 e2Var = (e2) this.f10805a[15];
            this.f10806b = 15;
            n().put(e2Var.a(), e2Var.getValue());
        }
        Object[] objArr = this.f10805a;
        int length = objArr.length;
        System.arraycopy(objArr, i, objArr, i + 1, (16 - i) - 1);
        this.f10805a[i] = new e2(this, comparable, obj);
        this.f10806b++;
        return null;
    }

    public final Map.Entry g(int i) {
        if (i < this.f10806b) {
            return (e2) this.f10805a[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        return iL >= 0 ? ((e2) this.f10805a[iL]).getValue() : this.f10807c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.f10806b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.f10805a[i2].hashCode();
        }
        return this.f10807c.size() > 0 ? iHashCode + this.f10807c.hashCode() : iHashCode;
    }

    public final boolean j() {
        return this.d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        o();
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        if (iL >= 0) {
            return m(iL);
        }
        if (this.f10807c.isEmpty()) {
            return null;
        }
        return this.f10807c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f10806b + this.f10807c.size();
    }

    /* synthetic */ h2(h56 h56Var) {
    }
}
