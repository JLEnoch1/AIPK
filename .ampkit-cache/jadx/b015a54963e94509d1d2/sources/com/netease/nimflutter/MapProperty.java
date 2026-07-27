package com.netease.nimflutter;

import defpackage.pn1;
import defpackage.ws1;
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
    */
    public T getValue(Object obj, ws1<?> ws1Var) {
        T t;
        pn1.f(ws1Var, "property");
        if (this.value == null) {
            Map<String, ?> map = this.map;
            if (map == null) {
                t = this.orElse;
                pn1.d(t, "null cannot be cast to non-null type T of com.netease.nimflutter.MapProperty");
                this.value = t;
            } else {
                t = (T) map.get(ws1Var.getName());
                if (t == null) {
                    t = this.orElse;
                }
                if (t == null) {
                }
                pn1.d(t, "null cannot be cast to non-null type T of com.netease.nimflutter.MapProperty");
                this.value = t;
            }
        }
        T t2 = this.value;
        pn1.c(t2);
        return t2;
    }
}
