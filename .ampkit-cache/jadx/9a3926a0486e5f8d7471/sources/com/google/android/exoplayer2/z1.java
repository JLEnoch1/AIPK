package com.google.android.exoplayer2;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes.dex */
final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PowerManager f4988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PowerManager.WakeLock f4989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4991d;

    public z1(Context context) {
        this.f4988a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    private void c() {
        PowerManager.WakeLock wakeLock = this.f4989b;
        if (wakeLock == null) {
            return;
        }
        if (this.f4990c && this.f4991d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void a(boolean z5) {
        if (z5 && this.f4989b == null) {
            PowerManager powerManager = this.f4988a;
            if (powerManager == null) {
                com.google.android.exoplayer2.util.n.h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f4989b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f4990c = z5;
        c();
    }

    public void b(boolean z5) {
        this.f4991d = z5;
        c();
    }
}
