package com.xiaomi.mipush.sdk;

import com.xiaomi.mipush.sdk.MiTinyDataClient;
import com.xiaomi.push.hj;

/* JADX INFO: loaded from: classes5.dex */
class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ MiTinyDataClient.a.C0663a f19260a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ hj f243a;

    z(MiTinyDataClient.a.C0663a c0663a, hj hjVar) {
        this.f19260a = c0663a;
        this.f243a = hjVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f19260a.f197a.add(this.f243a);
        this.f19260a.a();
    }
}
