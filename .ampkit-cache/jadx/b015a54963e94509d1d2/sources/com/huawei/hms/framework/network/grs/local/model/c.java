package com.huawei.hms.framework.network.grs.local.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, d> f12306b = new HashMap(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<b> f12307c = new ArrayList(16);

    public d a(String str) {
        return this.f12306b.get(str);
    }

    public List<b> a() {
        return this.f12307c;
    }

    public void a(String str, d dVar) {
        this.f12306b.put(str, dVar);
    }

    public void a(List<b> list) {
        this.f12307c = list;
    }

    public String b() {
        return this.f12305a;
    }

    public void b(String str) {
    }

    public void c(String str) {
        this.f12305a = str;
    }
}
