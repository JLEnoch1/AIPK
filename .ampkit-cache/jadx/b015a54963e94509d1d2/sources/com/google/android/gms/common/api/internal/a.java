package com.google.android.gms.common.api.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import defpackage.ax2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    private static final a e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f10360a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f10361b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("instance")
    private final ArrayList f10362c = new ArrayList();

    @GuardedBy("instance")
    private boolean d = false;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.a$a, reason: collision with other inner class name */
    public interface InterfaceC0445a {
        void a(boolean z);
    }

    private a() {
    }

    @NonNull
    public static a b() {
        return e;
    }

    public static void c(@NonNull Application application) {
        a aVar = e;
        synchronized (aVar) {
            if (!aVar.d) {
                application.registerActivityLifecycleCallbacks(aVar);
                application.registerComponentCallbacks(aVar);
                aVar.d = true;
            }
        }
    }

    private final void f(boolean z) {
        synchronized (e) {
            Iterator it = this.f10362c.iterator();
            while (it.hasNext()) {
                ((InterfaceC0445a) it.next()).a(z);
            }
        }
    }

    public void a(@NonNull InterfaceC0445a interfaceC0445a) {
        synchronized (e) {
            this.f10362c.add(interfaceC0445a);
        }
    }

    public boolean d() {
        return this.f10360a.get();
    }

    @TargetApi(16)
    public boolean e(boolean z) {
        if (!this.f10361b.get()) {
            if (!ax2.a()) {
                return z;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.f10361b.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f10360a.set(true);
            }
        }
        return d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f10361b;
        boolean zCompareAndSet = this.f10360a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NonNull Activity activity) {
        AtomicBoolean atomicBoolean = this.f10361b;
        boolean zCompareAndSet = this.f10360a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.f10360a.compareAndSet(false, true)) {
            this.f10361b.set(true);
            f(true);
        }
    }
}
