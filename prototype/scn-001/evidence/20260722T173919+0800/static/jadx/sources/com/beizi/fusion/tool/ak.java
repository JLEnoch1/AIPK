package com.beizi.fusion.tool;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ak f7370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Long> f7371b = new HashMap();

    public static ak a() {
        if (f7370a == null) {
            synchronized (ak.class) {
                if (f7370a == null) {
                    f7370a = new ak();
                }
            }
        }
        return f7370a;
    }

    public long b(String str) {
        if (this.f7371b.containsKey(str)) {
            return this.f7371b.get(str).longValue();
        }
        return 0L;
    }

    public void a(String str, long j) {
        this.f7371b.put(str, Long.valueOf(j));
    }

    public void a(String str) {
        if (this.f7371b.containsKey(str)) {
            this.f7371b.remove(str);
        }
    }
}
