package com.mob.mcl.c;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static g f13600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Map<String, Object>> f13601b;

    private g() {
    }

    public static g a() {
        if (f13600a == null) {
            synchronized (g.class) {
                if (f13600a == null) {
                    f13600a = new g();
                }
            }
        }
        return f13600a;
    }

    public boolean b() {
        List<Map<String, Object>> list = this.f13601b;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public List<Map<String, Object>> c() {
        return this.f13601b;
    }

    public void b(Map<String, Object> map) {
        List<Map<String, Object>> list = this.f13601b;
        if (list == null || !list.contains(map)) {
            return;
        }
        this.f13601b.remove(map);
    }

    public void a(Map<String, Object> map) {
        if (this.f13601b == null) {
            this.f13601b = new ArrayList();
        }
        this.f13601b.add(map);
    }
}
