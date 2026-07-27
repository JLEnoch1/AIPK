package com.bytedance.sdk.openadsdk.core.rn;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class la<K, V> extends HashMap<K, V> {
    /* JADX WARN: Multi-variable type inference failed */
    public la<String, Object> j(K k, V v) {
        put(k, v);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public la<String, Object> j(Map<? extends K, ? extends V> map) {
        putAll(map);
        return this;
    }
}
