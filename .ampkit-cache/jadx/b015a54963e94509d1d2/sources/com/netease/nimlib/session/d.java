package com.netease.nimlib.session;

import com.netease.nimlib.net.a.b.a;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static d e = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<String> f16685a = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<String> f16686b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, a.c> f16687c = new ConcurrentHashMap<>();
    private i d = new i();

    private d() {
    }

    public static d a() {
        return e;
    }

    public void b() {
        com.netease.nimlib.biz.b.b.a().f();
        com.netease.nimlib.net.a.a.g.a().b();
        if (com.netease.nimlib.net.a.b.a.f()) {
            com.netease.nimlib.net.a.b.a.a().b();
        }
        com.netease.nimlib.l.d.a();
        this.f16685a.clear();
        this.f16686b.clear();
    }

    public boolean c(String str) {
        return this.f16685a.contains(str);
    }

    public void d(String str) {
        this.f16686b.add(str);
    }

    public void e(String str) {
        this.f16686b.remove(str);
    }

    public boolean f(String str) {
        return this.f16686b.contains(str);
    }

    public a.c g(String str) {
        return this.f16687c.remove(str);
    }

    public boolean h(String str) {
        return this.f16687c.containsKey(str);
    }

    public void a(String str) {
        this.f16685a.add(str);
    }

    public i c() {
        return this.d;
    }

    public void a(String str, a.c cVar) {
        this.f16687c.put(str, cVar);
    }

    public void b(String str) {
        this.f16685a.remove(str);
    }
}
