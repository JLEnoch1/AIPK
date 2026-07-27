package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Boolean> f18655a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f18656b = new Object();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f18657a = new b();

        private a() {
        }
    }

    public static b b() {
        return a.f18657a;
    }

    public void a() {
        synchronized (f18656b) {
            f18655a.clear();
        }
    }

    private b() {
    }

    public static boolean a(String str) {
        if (!d.a(str)) {
            return false;
        }
        synchronized (f18656b) {
            if (!f18655a.containsKey(str)) {
                return true;
            }
            return f18655a.get(str).booleanValue();
        }
    }

    @Override // com.umeng.commonsdk.config.f
    public void a(String str, Boolean bool) {
        if (d.a(str)) {
            synchronized (f18656b) {
                Map<String, Boolean> map = f18655a;
                if (map != null) {
                    map.put(str, bool);
                }
            }
        }
    }
}
