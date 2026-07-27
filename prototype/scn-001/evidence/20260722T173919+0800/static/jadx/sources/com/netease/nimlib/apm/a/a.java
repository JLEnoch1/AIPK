package com.netease.nimlib.apm.a;

import com.netease.nimlib.apm.event.c.b;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f14213a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Object> f14214b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f14215c = null;

    public String a() {
        b bVar = this.f14215c;
        if (bVar == null) {
            return null;
        }
        return bVar.a();
    }

    public Map<String, String> b() {
        return this.f14213a;
    }

    public Map<String, Object> c() {
        return this.f14214b;
    }

    public b d() {
        return this.f14215c;
    }

    public void b(Map<String, Object> map) {
        this.f14214b = map;
    }

    public void a(Map<String, String> map) {
        this.f14213a = map;
    }

    public void a(b bVar) {
        this.f14215c = bVar;
    }
}
