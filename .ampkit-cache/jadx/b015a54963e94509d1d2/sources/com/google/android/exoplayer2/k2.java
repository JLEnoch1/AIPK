package com.google.android.exoplayer2;

import android.content.Context;
import android.net.wifi.WifiManager;
import androidx.annotation.Nullable;
import defpackage.yy1;

/* JADX INFO: loaded from: classes3.dex */
final class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final WifiManager f9499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private WifiManager.WifiLock f9500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9501c;
    private boolean d;

    public k2(Context context) {
        this.f9499a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    private void c() {
        WifiManager.WifiLock wifiLock = this.f9500b;
        if (wifiLock == null) {
            return;
        }
        if (this.f9501c && this.d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void a(boolean z) {
        if (z && this.f9500b == null) {
            WifiManager wifiManager = this.f9499a;
            if (wifiManager == null) {
                yy1.i("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f9500b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f9501c = z;
        c();
    }

    public void b(boolean z) {
        this.d = z;
        c();
    }
}
