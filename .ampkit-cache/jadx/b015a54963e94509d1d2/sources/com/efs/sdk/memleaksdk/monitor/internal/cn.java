package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.fq3;
import defpackage.pn1;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class cn<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f8724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f8725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedHashMap<K, V> f8726c;
    private int d;
    private int e;
    private int f;

    public cn(int i) {
        this.f8725b = i;
        boolean z = true;
        if (i > 0) {
            this.f8726c = new LinkedHashMap<K, V>(i, 0.75f, z) { // from class: com.efs.sdk.memleaksdk.monitor.internal.cn.1
                public Set a() {
                    return super.entrySet();
                }

                public Set b() {
                    return super.keySet();
                }

                public Collection c() {
                    return super.values();
                }

                public int d() {
                    return super.size();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final Set<Map.Entry<K, V>> entrySet() {
                    return a();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final Set<K> keySet() {
                    return b();
                }

                @Override // java.util.LinkedHashMap
                protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
                    int size = size();
                    cn cnVar = cn.this;
                    if (size <= cnVar.f8725b) {
                        return false;
                    }
                    cnVar.f8724a++;
                    return true;
                }

                @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final int size() {
                    return d();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final Collection<V> values() {
                    return c();
                }
            };
            return;
        }
        throw new IllegalArgumentException(("maxSize=" + i + " <= 0").toString());
    }

    public final V a(K k) {
        V v = this.f8726c.get(k);
        if (v != null) {
            this.e++;
            return v;
        }
        this.f++;
        return null;
    }

    public String toString() {
        int i = this.e;
        int i2 = this.f + i;
        int i3 = i2 != 0 ? (i * 100) / i2 : 0;
        fq3 fq3Var = fq3.f20885a;
        String str = String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Arrays.copyOf(new Object[]{Integer.valueOf(this.f8725b), Integer.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(i3)}, 4));
        pn1.e(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public final V a(K k, V v) {
        this.d++;
        return this.f8726c.put(k, v);
    }
}
