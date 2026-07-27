package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.Nullable;
import defpackage.yy1;

/* JADX INFO: loaded from: classes3.dex */
final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final PowerManager f9489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private PowerManager.WakeLock f9490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9491c;
    private boolean d;

    public j2(Context context) {
        this.f9489a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @SuppressLint({"WakelockTimeout"})
    private void c() {
        PowerManager.WakeLock wakeLock = this.f9490b;
        if (wakeLock == null) {
            return;
        }
        if (this.f9491c && this.d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void a(boolean z) {
        if (z && this.f9490b == null) {
            PowerManager powerManager = this.f9489a;
            if (powerManager == null) {
                yy1.i("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f9490b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f9491c = z;
        c();
    }

    public void b(boolean z) {
        this.d = z;
        c();
    }
}
