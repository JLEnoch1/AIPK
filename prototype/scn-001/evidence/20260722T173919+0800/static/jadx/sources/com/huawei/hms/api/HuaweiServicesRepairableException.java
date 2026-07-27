package com.huawei.hms.api;

import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public class HuaweiServicesRepairableException extends UserRecoverableException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12137b;

    public HuaweiServicesRepairableException(int i, String str, Intent intent) {
        super(str, intent);
        this.f12137b = i;
    }

    public int getConnectionStatusCode() {
        return this.f12137b;
    }
}
