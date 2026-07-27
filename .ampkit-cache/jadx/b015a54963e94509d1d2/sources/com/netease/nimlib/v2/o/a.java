package com.netease.nimlib.v2.o;

import android.util.LruCache;
import com.netease.nimlib.net.a.b.a;
import com.netease.nimlib.v2.q.b;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static a d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, a.c> f17490a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, b.RunnableC0593b> f17491b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LruCache<String, String> f17492c = new LruCache<>(100);

    private a() {
    }

    public static a a() {
        return d;
    }

    public b.RunnableC0593b b(String str) {
        return this.f17491b.remove(str);
    }

    public String c(String str) {
        return this.f17492c.get(str);
    }

    public void a(String str, a.c cVar) {
        this.f17490a.put(str, cVar);
    }

    public a.c a(String str) {
        return this.f17490a.remove(str);
    }

    public void a(String str, b.RunnableC0593b runnableC0593b) {
        this.f17491b.put(str, runnableC0593b);
    }

    public void a(String str, String str2) {
        this.f17492c.put(str, str2);
    }
}
