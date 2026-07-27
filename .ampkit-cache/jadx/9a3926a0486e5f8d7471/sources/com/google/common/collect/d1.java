package com.google.common.collect;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class d1 {
    static Object[] a(Object[] objArr, int i6, int i7, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i6, i7, objArr2.getClass());
    }

    static Object[] b(Object[] objArr, int i6) {
        return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
    }

    static Set c() {
        return l.create();
    }

    static Map d() {
        return k.create();
    }

    static q0 e(q0 q0Var) {
        return q0Var.l();
    }
}
