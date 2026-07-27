package com.netease.mobsec.grow;

import android.content.Context;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14128a;

    public f(GrowDevice growDevice, Context context) {
        this.f14128a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        try {
            str = h.a(this.f14128a, 2000L).f14135a;
        } catch (Exception unused) {
            str = null;
        }
        GrowDevice.d = str;
        CountDownLatch countDownLatch = GrowDevice.f14106c;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }
}
