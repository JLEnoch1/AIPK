package com.efs.sdk.memleaksdk.monitor.internal;

import com.alibaba.mtl.appmonitor.AppMonitorDelegate;
import defpackage.c31;
import defpackage.pn1;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f8488a = new LinkedHashMap();

    public final <T> T a(String str, c31<? extends T> c31Var) {
        pn1.f(str, "key");
        pn1.f(c31Var, AppMonitorDelegate.DEFAULT_VALUE);
        Map<String, Object> map = this.f8488a;
        T t = (T) map.get(str);
        if (t != null) {
            return t;
        }
        T tInvoke = c31Var.invoke();
        map.put(str, tInvoke);
        return tInvoke;
    }
}
