package com.huawei.hms.api;

import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public class UserRecoverableException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Intent f12146a;

    public UserRecoverableException(String str, Intent intent) {
        super(str);
        this.f12146a = intent;
    }

    public Intent getIntent() {
        return new Intent(this.f12146a);
    }
}
