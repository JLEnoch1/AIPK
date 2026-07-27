package com.huawei.hms.support.api.client;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public class BundleResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f12517b;

    public BundleResult(int i, Bundle bundle) {
        this.f12516a = i;
        this.f12517b = bundle;
    }

    public int getResultCode() {
        return this.f12516a;
    }

    public Bundle getRspBody() {
        return this.f12517b;
    }

    public void setResultCode(int i) {
        this.f12516a = i;
    }

    public void setRspBody(Bundle bundle) {
        this.f12517b = bundle;
    }
}
