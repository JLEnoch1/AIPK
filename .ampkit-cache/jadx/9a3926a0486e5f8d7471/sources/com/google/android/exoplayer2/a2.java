package com.google.android.exoplayer2;

import android.content.Context;
import android.net.wifi.WifiManager;

/* JADX INFO: loaded from: classes.dex */
final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WifiManager f3436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WifiManager.WifiLock f3437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3439d;

    public a2(Context context) {
        this.f3436a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    private void c() {
        WifiManager.WifiLock wifiLock = this.f3437b;
        if (wifiLock == null) {
            return;
        }
        if (this.f3438c && this.f3439d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void a(boolean z5) {
        if (z5 && this.f3437b == null) {
            WifiManager wifiManager = this.f3436a;
            if (wifiManager == null) {
                com.google.android.exoplayer2.util.n.h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f3437b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f3438c = z5;
        c();
    }

    public void b(boolean z5) {
        this.f3439d = z5;
        c();
    }
}
