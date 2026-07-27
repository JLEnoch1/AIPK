package com.icinfo.fastjson.util;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes4.dex */
public class GenericArrayTypeImpl implements GenericArrayType {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Type genericComponentType;

    public GenericArrayTypeImpl(Type type) {
        this.genericComponentType = type;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return this.genericComponentType.equals(((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.genericComponentType;
    }

    public int hashCode() {
        return this.genericComponentType.hashCode();
    }

    public String toString() {
        Type genericComponentType = getGenericComponentType();
        StringBuilder sb = new StringBuilder();
        if (genericComponentType instanceof Class) {
            sb.append(((Class) genericComponentType).getName());
        } else {
            sb.append(genericComponentType.toString());
        }
        sb.append(StringUtil.EMPTY_LIST_STRING);
        return sb.toString();
    }
}
