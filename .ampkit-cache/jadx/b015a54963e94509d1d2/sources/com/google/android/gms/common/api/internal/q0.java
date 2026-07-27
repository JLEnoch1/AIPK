package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
final class q0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f10416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f10417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzb f10418c;

    q0(zzb zzbVar, LifecycleCallback lifecycleCallback, String str) {
        this.f10418c = zzbVar;
        this.f10416a = lifecycleCallback;
        this.f10417b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        zzb zzbVar = this.f10418c;
        if (zzbVar.f10445b > 0) {
            LifecycleCallback lifecycleCallback = this.f10416a;
            if (zzbVar.f10446c != null) {
                bundle = zzbVar.f10446c.getBundle(this.f10417b);
            } else {
                bundle = null;
            }
            lifecycleCallback.e(bundle);
        }
        if (this.f10418c.f10445b >= 2) {
            this.f10416a.i();
        }
        if (this.f10418c.f10445b >= 3) {
            this.f10416a.g();
        }
        if (this.f10418c.f10445b >= 4) {
            this.f10416a.j();
        }
        if (this.f10418c.f10445b >= 5) {
            this.f10416a.f();
        }
    }
}
