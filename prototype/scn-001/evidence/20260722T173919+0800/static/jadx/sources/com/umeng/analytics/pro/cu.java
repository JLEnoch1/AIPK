package com.umeng.analytics.pro;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class cu implements cn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<Integer> f18379a;

    public cu(Set<Integer> set) {
        this.f18379a = set;
    }

    @Override // com.umeng.analytics.pro.cn
    public boolean a() {
        try {
            Set<Integer> set = this.f18379a;
            if (set != null && !set.isEmpty()) {
                return !this.f18379a.contains(Integer.valueOf(cy.a()));
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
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
