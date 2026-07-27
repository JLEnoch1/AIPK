package com.netease.mobsec.grow;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14133b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedBlockingQueue<IBinder> f14134c = new LinkedBlockingQueue<>(1);

    public i(long j) {
        this.f14132a = j;
    }

    public IBinder a() {
        if (this.f14133b) {
            throw new IllegalStateException();
        }
        this.f14133b = true;
        return this.f14134c.poll(this.f14132a, TimeUnit.MILLISECONDS);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f14134c.put(iBinder);
        } catch (InterruptedException unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
