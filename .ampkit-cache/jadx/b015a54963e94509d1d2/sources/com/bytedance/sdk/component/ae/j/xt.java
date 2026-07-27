package com.bytedance.sdk.component.ae.j;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public Map<String, Object> j(Map<String, Object> map, com.bytedance.sdk.component.r.j.j jVar, boolean z) {
        if (jVar == null) {
            return map;
        }
        Map<String, Object> concurrentHashMap = z ? new ConcurrentHashMap<>() : map;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (z) {
                key = (String) jVar.xt(key);
            }
            concurrentHashMap.put(key, jVar.xt(value.toString()));
        }
        return concurrentHashMap;
    }

    public Map<String, Object> xt(Map<String, Object> map, com.bytedance.sdk.component.r.j.j jVar, boolean z) {
        if (jVar == null) {
            return map;
        }
        Map<String, Object> concurrentHashMap = z ? new ConcurrentHashMap<>() : map;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (z) {
                key = jVar.j(key);
            }
            concurrentHashMap.put(key, jVar.j(value.toString()));
        }
        return concurrentHashMap;
    }
}
