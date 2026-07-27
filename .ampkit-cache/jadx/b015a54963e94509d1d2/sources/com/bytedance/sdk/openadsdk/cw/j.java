package com.bytedance.sdk.openadsdk.cw;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
class j implements Application.ActivityLifecycleCallbacks {
    private static volatile boolean j = false;
    private volatile WeakReference<Activity> cw;
    private InterfaceC0377j r;
    private int xt = 0;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.cw.j$j, reason: collision with other inner class name */
    public interface InterfaceC0377j {
        void j();

        void xt();
    }

    j() {
    }

    public Boolean j() {
        return Boolean.valueOf(j);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.cw = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.xt++;
        j = false;
        InterfaceC0377j interfaceC0377j = this.r;
        if (interfaceC0377j != null) {
            interfaceC0377j.xt();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = this.xt - 1;
        this.xt = i;
        if (i == 0) {
            j = true;
            InterfaceC0377j interfaceC0377j = this.r;
            if (interfaceC0377j != null) {
                interfaceC0377j.j();
            }
        }
    }

    public Activity xt() {
        if (this.cw == null) {
            return null;
        }
        return this.cw.get();
    }

    public void j(InterfaceC0377j interfaceC0377j) {
        this.r = interfaceC0377j;
    }
}
