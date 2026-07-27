package com.netease.mobsec.grow;

import android.content.Context;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14131a;

    public g(GrowDevice growDevice, Context context) {
        this.f14131a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        CountDownLatch countDownLatch;
        try {
            GrowDevice.e = n.a(this.f14131a);
            countDownLatch = GrowDevice.f14106c;
            if (countDownLatch == null) {
                return;
            }
        } catch (Exception unused) {
            countDownLatch = GrowDevice.f14106c;
            if (countDownLatch == null) {
                return;
            }
        } catch (Throwable th) {
            CountDownLatch countDownLatch2 = GrowDevice.f14106c;
            if (countDownLatch2 != null) {
                countDownLatch2.countDown();
            }
            throw th;
        }
        countDownLatch.countDown();
    }
}
