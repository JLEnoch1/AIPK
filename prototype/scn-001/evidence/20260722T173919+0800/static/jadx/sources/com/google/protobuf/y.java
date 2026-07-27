package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class y extends z {
    private final k0 f;

    static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry<K, y> f11781a;

        public y a() {
            return this.f11781a.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f11781a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            y value = this.f11781a.getValue();
            if (value == null) {
                return null;
            }
            return value.f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof k0) {
                return this.f11781a.getValue().d((k0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<K, y> entry) {
            this.f11781a = entry;
        }
    }

    static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<Map.Entry<K, Object>> f11782a;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f11782a = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f11782a.next();
            return next.getValue() instanceof y ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11782a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f11782a.remove();
        }
    }

    @Override // com.google.protobuf.z
    public boolean equals(Object obj) {
        return f().equals(obj);
    }

    public k0 f() {
        return c(this.f);
    }

    @Override // com.google.protobuf.z
    public int hashCode() {
        return f().hashCode();
    }

    public String toString() {
        return f().toString();
    }
}
