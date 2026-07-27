package com.google.common.base;

import defpackage.nz2;
import defpackage.o31;
import defpackage.sl2;
import java.io.Serializable;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
class Functions$ForMapWithDefault<K, V> implements o31<K, V>, Serializable {
    private static final long serialVersionUID = 0;
    final V defaultValue;
    final Map<K, ? extends V> map;

    Functions$ForMapWithDefault(Map<K, ? extends V> map, V v) {
        this.map = (Map) nz2.p(map);
        this.defaultValue = v;
    }

    @Override // defpackage.o31
    public V apply(K k) {
        V v = this.map.get(k);
        return (v != null || this.map.containsKey(k)) ? (V) e.a(v) : this.defaultValue;
    }

    @Override // defpackage.o31
    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof Functions$ForMapWithDefault)) {
            return false;
        }
        Functions$ForMapWithDefault functions$ForMapWithDefault = (Functions$ForMapWithDefault) obj;
        return this.map.equals(functions$ForMapWithDefault.map) && sl2.a(this.defaultValue, functions$ForMapWithDefault.defaultValue);
    }

    public int hashCode() {
        return sl2.b(this.map, this.defaultValue);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.map);
        String strValueOf2 = String.valueOf(this.defaultValue);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length());
        sb.append("Functions.forMap(");
        sb.append(strValueOf);
        sb.append(", defaultValue=");
        sb.append(strValueOf2);
        sb.append(")");
        return sb.toString();
    }
}
