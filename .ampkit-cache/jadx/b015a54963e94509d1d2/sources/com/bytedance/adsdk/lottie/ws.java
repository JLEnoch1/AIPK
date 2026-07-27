package com.bytedance.adsdk.lottie;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ws<K, V> {
    private int ae;
    private int cw;
    private final LinkedHashMap<K, V> j;
    private int m;
    private int r;
    private int tl;
    private int up;
    private int xt;

    public ws(int i) {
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
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v = this.j.get(k);
            if (v != null) {
                this.ae++;
                return v;
            }
            this.tl++;
            V vXt = xt(k);
            if (vXt == null) {
                return null;
            }
            synchronized (this) {
                this.up++;
                vPut = this.j.put(k, vXt);
                if (vPut != null) {
                    this.j.put(k, vPut);
                } else {
                    this.xt += cw(k, vXt);
                }
            }
            if (vPut != null) {
                return vPut;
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
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.cw), Integer.valueOf(this.ae), Integer.valueOf(this.tl), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    protected int xt(K k, V v) {
        return 1;
    }

    protected V xt(K k) {
        return null;
    }

    public final V j(K k, V v) {
        V vPut;
        if (k != null && v != null) {
            synchronized (this) {
                this.r++;
                this.xt += cw(k, v);
                vPut = this.j.put(k, v);
                if (vPut != null) {
                    this.xt -= cw(k, vPut);
                }
            }
            j(this.cw);
            return vPut;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(int i) {
        while (true) {
            synchronized (this) {
                if (this.xt >= 0 && (!this.j.isEmpty() || this.xt == 0)) {
                    if (this.xt <= i || this.j.isEmpty()) {
                        break;
                    }
                    Map.Entry<K, V> next = this.j.entrySet().iterator().next();
                    K key = next.getKey();
                    V value = next.getValue();
                    this.j.remove(key);
                    this.xt -= cw(key, value);
                    this.m++;
                } else {
                    break;
                }
            }
        }
    }
}
