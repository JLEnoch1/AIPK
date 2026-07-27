package com.umeng.analytics.pro;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class cp implements cn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<Integer> f18373a;

    public cp(Set<Integer> set) {
        this.f18373a = set;
    }

    @Override // com.umeng.analytics.pro.cn
    public boolean a() {
        Set<Integer> set = this.f18373a;
        if (set == null || set.isEmpty()) {
            return true;
        }
        return !this.f18373a.contains(Integer.valueOf(cy.b()));
    }

    @Override // com.umeng.analytics.pro.cn
    public boolean b() {
        return !a();
    }

    @Override // com.umeng.analytics.pro.cn
    public long c() {
        return 0L;
    }
}
