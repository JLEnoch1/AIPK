package com.google.common.reflect;

import defpackage.nz2;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
abstract class b<T> {
    b() {
    }

    final Type capture() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        nz2.k(genericSuperclass instanceof ParameterizedType, "%s isn't parameterized", genericSuperclass);
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }
}
