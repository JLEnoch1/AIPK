package com.netease.nimflutter;

import defpackage.pn1;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class MapProperty<T> {
    private final Map<String, ?> map;
    private final T orElse;
    private T value;

    public MapProperty(Map<String, ?> map, T t) {
        pn1.f(t, "orElse");
        this.map = map;
        this.orElse = t;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public T getValue(java.lang.Object r1, defpackage.ws1<?> r2) {
        /*
            r0 = this;
            java.lang.String r1 = "property"
            defpackage.pn1.f(r2, r1)
            T r1 = r0.value
            if (r1 != 0) goto L24
            java.util.Map<java.lang.String, ?> r1 = r0.map
            if (r1 == 0) goto L1b
            java.lang.String r2 = r2.getName()
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L19
            T r1 = r0.orElse
        L19:
            if (r1 != 0) goto L1d
        L1b:
            T r1 = r0.orElse
        L1d:
            java.lang.String r2 = "null cannot be cast to non-null type T of com.netease.nimflutter.MapProperty"
            defpackage.pn1.d(r1, r2)
            r0.value = r1
        L24:
            T r1 = r0.value
            defpackage.pn1.c(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimflutter.MapProperty.getValue(java.lang.Object, ws1):java.lang.Object");
    }
}
