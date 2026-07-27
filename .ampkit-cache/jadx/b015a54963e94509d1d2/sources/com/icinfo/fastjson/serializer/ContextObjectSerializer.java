package com.icinfo.fastjson.serializer;

/* JADX INFO: loaded from: classes4.dex */
public interface ContextObjectSerializer extends ObjectSerializer {
    void write(JSONSerializer jSONSerializer, Object obj, BeanContext beanContext);
}
