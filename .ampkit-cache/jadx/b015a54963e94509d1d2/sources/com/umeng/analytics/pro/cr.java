package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.service.UMGlobalContext;

/* JADX INFO: loaded from: classes5.dex */
public class cr implements cn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18376a;

    public cr(int i) {
        this.f18376a = i;
    }

    @Override // com.umeng.analytics.pro.cn
    public boolean a() {
        SharedPreferences sharedPreferencesA;
        try {
            Context appContext = UMGlobalContext.getAppContext();
            if (appContext == null || (sharedPreferencesA = cx.a(appContext)) == null) {
                return false;
            }
            return sharedPreferencesA.getInt("cl_count", 0) >= this.f18376a;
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
