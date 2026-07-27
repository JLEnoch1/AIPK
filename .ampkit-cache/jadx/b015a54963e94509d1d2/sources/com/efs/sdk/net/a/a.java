package com.efs.sdk.net.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f8874c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, c> f8875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, d> f8876b;

    private a() {
        b();
    }

    public static a a() {
        if (f8874c == null) {
            f8874c = new a();
        }
        return f8874c;
    }

    private void b() {
        if (this.f8875a == null) {
            this.f8875a = new HashMap<>();
        }
        this.f8875a.clear();
    }

    public final d c(String str) {
        if (this.f8876b == null) {
            this.f8876b = new HashMap<>();
        }
        if (this.f8876b.containsKey(str)) {
            return this.f8876b.get(str);
        }
        d dVar = new d();
        dVar.A = str;
        dVar.D = System.currentTimeMillis();
        this.f8876b.put(str, dVar);
        return dVar;
    }

    public final void d(String str) {
        HashMap<String, d> map = this.f8876b;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        this.f8876b.remove(str);
    }

    public final c a(String str) {
        if (this.f8875a == null) {
            b();
        }
        c cVar = this.f8875a.get(str);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        cVar2.f8896a = str;
        cVar2.f8897b = System.currentTimeMillis();
        this.f8875a.put(str, cVar2);
        return cVar2;
    }

    public final void b(String str) {
        HashMap<String, c> map = this.f8875a;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        this.f8875a.remove(str);
    }
}
