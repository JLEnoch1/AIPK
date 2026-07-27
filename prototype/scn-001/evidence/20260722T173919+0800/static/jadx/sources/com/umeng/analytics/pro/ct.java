package com.umeng.analytics.pro;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class ct implements cn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f18378b;

    public ct(String str, String str2) {
        this.f18377a = str;
        this.f18378b = str2;
    }

    @Override // com.umeng.analytics.pro.cn
    public boolean a() {
        try {
            if (!TextUtils.isEmpty(this.f18377a) && !TextUtils.isEmpty(this.f18378b)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                return jCurrentTimeMillis >= cy.a(this.f18377a) && jCurrentTimeMillis <= cy.a(this.f18378b);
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
