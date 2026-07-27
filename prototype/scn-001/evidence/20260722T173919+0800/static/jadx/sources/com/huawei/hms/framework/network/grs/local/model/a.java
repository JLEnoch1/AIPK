package com.huawei.hms.framework.network.grs.local.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, c> f12302b = new HashMap(16);

    public c a(String str) {
        return this.f12302b.get(str);
    }

    public void a() {
        Map<String, c> map = this.f12302b;
        if (map != null) {
            map.clear();
        }
    }

    public void a(long j) {
    }

    public void a(String str, c cVar) {
        this.f12302b.put(str, cVar);
    }

    public String b() {
        return this.f12301a;
    }

    public void b(String str) {
        this.f12301a = str;
    }
}
