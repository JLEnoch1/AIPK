package com.bytedance.sdk.component.m.cw.j;

import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class cw<K, V> {
    private int ae;
    private int cw;
    private final LinkedHashMap<K, SoftReference<V>> j;
    private int m;
    private int r;
    private int tl;
    private int up;
    private int xt;

    public cw(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.cw = i;
        this.j = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int cw(K k, V v) {
        int iXt = xt(k, v);
        if (iXt >= 0) {
            return iXt;
        }
        throw new IllegalStateException("Negative size: " + k + ContainerUtils.KEY_VALUE_DELIMITER + v);
    }

    public final V j(K k) {
        V v;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            SoftReference<V> softReference = this.j.get(k);
            if (softReference != null) {
                v = softReference.get();
                if (v != null) {
                    this.ae++;
                    return v;
                }
                this.j.remove(k);
            } else {
                v = null;
            }
            this.tl++;
            V vXt = xt(k);
            if (vXt == null) {
                return null;
            }
            synchronized (this) {
                this.up++;
                SoftReference<V> softReferencePut = this.j.put(k, new SoftReference<>(vXt));
                if (softReferencePut != null) {
                    v = softReferencePut.get();
                }
                if (v != null) {
                    this.j.put(k, softReferencePut);
                } else {
                    this.xt += cw(k, vXt);
                }
            }
            if (v != null) {
                return v;
            }
            j(this.cw);
            return vXt;
        }
    }

    public final synchronized String toString() {
        int i;
        int i2;
        i = this.ae;
        i2 = this.tl + i;
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.cw), Integer.valueOf(this.ae), Integer.valueOf(this.tl), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    protected int xt(K k, V v) {
        return 1;
    }

    protected V xt(K k) {
        return null;
    }

    public final V j(K k, V v) {
        V v2;
        if (k != null && v != null) {
            synchronized (this) {
                this.r++;
                this.xt += cw(k, v);
                SoftReference<V> softReferencePut = this.j.put(k, new SoftReference<>(v));
                if (softReferencePut != null) {
                    v2 = softReferencePut.get();
                    if (v2 != null) {
                        this.xt -= cw(k, v2);
                    }
                } else {
                    v2 = null;
                }
            }
            j(this.cw);
            return v2;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        com.bytedance.sdk.component.utils.vl.r("LruCache", "oom maybe occured, clear cache. size= " + r3.xt + ", maxSize: " + r4);
        r3.xt = 0;
        r3.j.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.xt     // Catch: java.lang.Throwable -> L79
            if (r0 < 0) goto L52
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.j     // Catch: java.lang.Throwable -> L79
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L12
            int r0 = r3.xt     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L12
            goto L52
        L12:
            int r0 = r3.xt     // Catch: java.lang.Throwable -> L79
            if (r0 > r4) goto L18
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L79
            return
        L18:
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.j     // Catch: java.lang.Throwable -> L79
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L79
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L79
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L79
            if (r0 != 0) goto L2c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L79
            return
        L2c:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L79
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0     // Catch: java.lang.Throwable -> L79
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r2 = r3.j     // Catch: java.lang.Throwable -> L79
            r2.remove(r1)     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L79
            int r2 = r3.xt     // Catch: java.lang.Throwable -> L79
            int r0 = r3.cw(r1, r0)     // Catch: java.lang.Throwable -> L79
            int r2 = r2 - r0
            r3.xt = r2     // Catch: java.lang.Throwable -> L79
        L4a:
            int r0 = r3.m     // Catch: java.lang.Throwable -> L79
            int r0 = r0 + 1
            r3.m = r0     // Catch: java.lang.Throwable -> L79
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L79
            goto L0
        L52:
            java.lang.String r0 = "LruCache"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = "oom maybe occured, clear cache. size= "
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L79
            int r2 = r3.xt     // Catch: java.lang.Throwable -> L79
            r1.append(r2)     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = ", maxSize: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L79
            r1.append(r4)     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L79
            com.bytedance.sdk.component.utils.vl.r(r0, r4)     // Catch: java.lang.Throwable -> L79
            r4 = 0
            r3.xt = r4     // Catch: java.lang.Throwable -> L79
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r4 = r3.j     // Catch: java.lang.Throwable -> L79
            r4.clear()     // Catch: java.lang.Throwable -> L79
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L79
            return
        L79:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L79
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.m.cw.j.cw.j(int):void");
    }

    public final void j() {
        j(-1);
    }
}
