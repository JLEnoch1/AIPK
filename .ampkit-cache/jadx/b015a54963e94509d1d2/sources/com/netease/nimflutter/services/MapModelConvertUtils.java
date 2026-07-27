package com.netease.nimflutter.services;

import defpackage.sb1;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MapModelConvertUtils<T> {
    T toModel(Map map, Class<T> cls) {
        if (map == null) {
            return null;
        }
        return (T) new sb1().i(new JSONObject(map).toString(), cls);
    }
}
