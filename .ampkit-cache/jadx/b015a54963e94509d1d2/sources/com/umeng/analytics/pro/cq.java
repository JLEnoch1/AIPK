package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.HelperUtils;

/* JADX INFO: loaded from: classes5.dex */
public class cq implements cn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18375b;

    public cq(String str, long j) {
        this.f18374a = str;
        this.f18375b = j;
    }

    @Override // com.umeng.analytics.pro.cn
    public boolean a() {
        SharedPreferences sharedPreferencesA;
        try {
            Context appContext = UMGlobalContext.getAppContext();
            if (appContext == null || this.f18374a == null || (sharedPreferencesA = cx.a(appContext)) == null) {
                return false;
            }
            long j = sharedPreferencesA.getLong("interval_" + HelperUtils.getMD5(this.f18374a), 0L);
            if (j == 0) {
                return true;
            }
            return (System.currentTimeMillis() - j) / 1000 >= this.f18375b;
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

    public void d() {
        SharedPreferences sharedPreferencesA;
        try {
            Context appContext = UMGlobalContext.getAppContext();
            if (appContext == null || this.f18374a == null || (sharedPreferencesA = cx.a(appContext)) == null) {
                return;
            }
            sharedPreferencesA.edit().putLong("interval_" + HelperUtils.getMD5(this.f18374a), System.currentTimeMillis()).apply();
        } catch (Throwable unused) {
        }
    }
}
