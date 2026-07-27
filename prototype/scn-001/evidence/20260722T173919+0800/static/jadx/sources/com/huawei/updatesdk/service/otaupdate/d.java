package com.huawei.updatesdk.service.otaupdate;

import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f12888b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static d f12889c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CheckUpdateCallBack f12890a;

    public static d a() {
        d dVar;
        synchronized (f12888b) {
            if (f12889c == null) {
                f12889c = new d();
            }
            dVar = f12889c;
        }
        return dVar;
    }

    public void a(int i) {
        CheckUpdateCallBack checkUpdateCallBack = this.f12890a;
        if (checkUpdateCallBack != null) {
            checkUpdateCallBack.onMarketStoreError(i);
        }
    }

    public void a(Intent intent) {
        CheckUpdateCallBack checkUpdateCallBack = this.f12890a;
        if (checkUpdateCallBack != null) {
            checkUpdateCallBack.onMarketInstallInfo(intent);
        }
    }

    public void a(CheckUpdateCallBack checkUpdateCallBack) {
        this.f12890a = checkUpdateCallBack;
    }

    public void b(Intent intent) {
        CheckUpdateCallBack checkUpdateCallBack = this.f12890a;
        if (checkUpdateCallBack != null) {
            checkUpdateCallBack.onUpdateInfo(intent);
        }
    }
}
