package com.google.common.base;

import defpackage.nz2;
import defpackage.o31;
import java.io.Serializable;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
class Functions$FunctionForMapNoDefault<K, V> implements o31<K, V>, Serializable {
    private static final long serialVersionUID = 0;
    final Map<K, V> map;

    Functions$FunctionForMapNoDefault(Map<K, V> map) {
        this.map = (Map) nz2.p(map);
    }

    @Override // defpackage.o31
    public V apply(K k) {
        V v = this.map.get(k);
        nz2.k(v != null || this.map.containsKey(k), "Key '%s' not present in map", k);
        return (V) e.a(v);
    }

    @Override // defpackage.o31
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Functions$FunctionForMapNoDefault) {
            return this.map.equals(((Functions$FunctionForMapNoDefault) obj).map);
        }
        return false;
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.map);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 18);
        sb.append("Functions.forMap(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
