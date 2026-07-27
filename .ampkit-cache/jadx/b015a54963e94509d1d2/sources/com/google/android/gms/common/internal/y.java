package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import defpackage.ax2;
import defpackage.wk6;
import defpackage.zr6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class y implements ServiceConnection, zr6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10519a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10520b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10521c;

    @Nullable
    private IBinder d;
    private final wk6 e;
    private ComponentName f;
    final /* synthetic */ a0 g;

    public y(a0 a0Var, wk6 wk6Var) {
        this.g = a0Var;
        this.e = wk6Var;
    }

    public final int a() {
        return this.f10520b;
    }

    public final ComponentName b() {
        return this.f;
    }

    @Nullable
    public final IBinder c() {
        return this.d;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f10519a.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, @Nullable Executor executor) {
        this.f10520b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (ax2.i()) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            a0 a0Var = this.g;
            boolean zB = a0Var.j.b(a0Var.g, str, this.e.b(a0Var.g), this, 4225, executor);
            this.f10521c = zB;
            if (zB) {
                this.g.h.sendMessageDelayed(this.g.h.obtainMessage(1, this.e), this.g.l);
            } else {
                this.f10520b = 2;
                try {
                    a0 a0Var2 = this.g;
                    a0Var2.j.unbindService(a0Var2.g, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.f10519a.remove(serviceConnection);
    }

    public final void g(String str) {
        this.g.h.removeMessages(1, this.e);
        a0 a0Var = this.g;
        a0Var.j.unbindService(a0Var.g, this);
        this.f10521c = false;
        this.f10520b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.f10519a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.f10519a.isEmpty();
    }

    public final boolean j() {
        return this.f10521c;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.g.f) {
            this.g.h.removeMessages(1, this.e);
            this.d = iBinder;
            this.f = componentName;
            Iterator it = this.f10519a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.f10520b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.g.f) {
            this.g.h.removeMessages(1, this.e);
            this.d = null;
            this.f = componentName;
            Iterator it = this.f10519a.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
            }
            this.f10520b = 2;
        }
    }
}
