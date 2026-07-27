package com.icinfo.fastjson.serializer;

import com.icinfo.fastjson.annotation.JSONType;
import com.icinfo.fastjson.util.FieldInfo;

/* JADX INFO: loaded from: classes4.dex */
public class SerializeBeanInfo {
    public final Class<?> beanType;
    public int features;
    public final FieldInfo[] fields;
    public final JSONType jsonType;
    public final FieldInfo[] sortedFields;
    public final String typeKey;
    public final String typeName;

    public SerializeBeanInfo(Class<?> cls, JSONType jSONType, String str, String str2, int i, FieldInfo[] fieldInfoArr, FieldInfo[] fieldInfoArr2) {
        this.beanType = cls;
        this.jsonType = jSONType;
        this.typeName = str;
        this.typeKey = str2;
        this.features = i;
        this.fields = fieldInfoArr;
        this.sortedFields = fieldInfoArr2;
    }
}
