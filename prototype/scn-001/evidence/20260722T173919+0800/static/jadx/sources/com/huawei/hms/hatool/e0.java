package com.huawei.hms.hatool;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e0 f12319b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Map<String, f0> f12320a = new HashMap();

    public static e0 a() {
        if (f12319b == null) {
            b();
        }
        return f12319b;
    }

    public static synchronized void b() {
        if (f12319b == null) {
            f12319b = new e0();
        }
    }

    public final f0 a(String str) {
        if (!this.f12320a.containsKey(str)) {
            this.f12320a.put(str, new f0());
        }
        return this.f12320a.get(str);
    }

    public f0 a(String str, long j) {
        f0 f0VarA = a(str);
        f0VarA.a(j);
        return f0VarA;
    }
}
