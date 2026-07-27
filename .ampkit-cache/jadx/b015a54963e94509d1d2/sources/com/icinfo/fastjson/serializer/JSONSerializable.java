package com.icinfo.fastjson.serializer;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public interface JSONSerializable {
    void write(JSONSerializer jSONSerializer, Object obj, Type type, int i);
}
