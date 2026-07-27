package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;

/* JADX INFO: loaded from: classes.dex */
abstract class d implements t0 {

    @MonotonicNonNullDecl
    private transient Map<Object, Collection<Object>> asMap;

    @MonotonicNonNullDecl
    private transient Collection<Map.Entry<Object, Object>> entries;

    @MonotonicNonNullDecl
    private transient Set<Object> keySet;

    @MonotonicNonNullDecl
    private transient v0 keys;

    @MonotonicNonNullDecl
    private transient Collection<Object> values;

    d() {
    }

    @Override // com.google.common.collect.t0
    public abstract Map asMap();

    public boolean containsEntry(Object obj, Object obj2) {
        Collection collection = (Collection) asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean containsValue(Object obj) {
        Iterator it = asMap().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    abstract Collection createEntries();

    abstract v0 createKeys();

    abstract Collection createValues();

    public Collection entries() {
        Collection<Map.Entry<Object, Object>> collection = this.entries;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<Object, Object>> collectionCreateEntries = createEntries();
        this.entries = collectionCreateEntries;
        return collectionCreateEntries;
    }

    public boolean equals(Object obj) {
        return u0.a(this, obj);
    }

    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // com.google.common.collect.t0
    public boolean isEmpty() {
        return size() == 0;
    }

    public v0 keys() {
        v0 v0Var = this.keys;
        if (v0Var != null) {
            return v0Var;
        }
        v0 v0VarCreateKeys = createKeys();
        this.keys = v0VarCreateKeys;
        return v0VarCreateKeys;
    }

    public String toString() {
        return asMap().toString();
    }

    public Collection values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }
}
