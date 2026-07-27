package com.bytedance.sdk.component.m.cw.j;

import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;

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
    */
    public void j(int i) {
        while (true) {
            synchronized (this) {
                if (this.xt < 0 || (this.j.isEmpty() && this.xt != 0)) {
                    break;
                }
                if (this.xt <= i) {
                    return;
                }
                Map.Entry<K, SoftReference<V>> next = this.j.entrySet().iterator().next();
                if (next == null) {
                    return;
                }
                K key = next.getKey();
                SoftReference<V> value = next.getValue();
                this.j.remove(key);
                if (value != null) {
                    this.xt -= cw(key, value.get());
                }
                this.m++;
            }
        }
    }

    public final void j() {
        j(-1);
    }
}
