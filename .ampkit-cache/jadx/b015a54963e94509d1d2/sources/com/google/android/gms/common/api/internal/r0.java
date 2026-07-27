package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
final class r0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f10420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f10421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzd f10422c;

    r0(zzd zzdVar, LifecycleCallback lifecycleCallback, String str) {
        this.f10422c = zzdVar;
        this.f10420a = lifecycleCallback;
        this.f10421b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        zzd zzdVar = this.f10422c;
        if (zzdVar.e > 0) {
            LifecycleCallback lifecycleCallback = this.f10420a;
            if (zzdVar.f != null) {
                bundle = zzdVar.f.getBundle(this.f10421b);
            } else {
                bundle = null;
            }
            lifecycleCallback.e(bundle);
        }
        if (this.f10422c.e >= 2) {
            this.f10420a.i();
        }
        if (this.f10422c.e >= 3) {
            this.f10420a.g();
        }
        if (this.f10422c.e >= 4) {
            this.f10420a.j();
        }
        if (this.f10422c.e >= 5) {
            this.f10420a.f();
        }
    }
}
