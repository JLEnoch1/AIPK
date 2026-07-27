package com.baidu.bmfmap.utils.converter;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TypeConverter<T> {
    public T getValue(Map<String, Object> map, String str) {
        T t;
        if (map == null || (t = (T) map.get(str)) == null) {
            return null;
        }
        return t;
    }
}
