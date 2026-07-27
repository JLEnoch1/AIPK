package com.xiaomi.mipush.sdk;

import com.xiaomi.mipush.sdk.MiTinyDataClient;

/* JADX INFO: loaded from: classes5.dex */
class aa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MiTinyDataClient.a.C0663a f19208a;

    aa(MiTinyDataClient.a.C0663a c0663a) {
        this.f19208a = c0663a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f19208a.f197a.size() != 0) {
            this.f19208a.b();
        } else if (this.f19208a.f198a != null) {
            this.f19208a.f198a.cancel(false);
            this.f19208a.f198a = null;
        }
    }
}
