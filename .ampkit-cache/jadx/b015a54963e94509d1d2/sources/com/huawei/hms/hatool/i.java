package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map<String, m> f12337b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static i f12338c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f12339a = new l();

    public static i c() {
        if (f12338c == null) {
            d();
        }
        return f12338c;
    }

    public static synchronized void d() {
        if (f12338c == null) {
            f12338c = new i();
        }
    }

    public m a(String str) {
        return f12337b.get(str);
    }

    public Set<String> a() {
        return f12337b.keySet();
    }

    public void a(String str, m mVar) {
        f12337b.put(str, mVar);
    }

    public l b() {
        return this.f12339a;
    }
}
