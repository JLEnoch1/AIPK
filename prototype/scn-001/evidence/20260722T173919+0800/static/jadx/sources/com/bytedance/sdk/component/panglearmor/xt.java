package com.bytedance.sdk.component.panglearmor;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.bytedance.pangle.annotations.ForbidWrapParam;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements Application.ActivityLifecycleCallbacks {
    private static volatile xt j;
    private final cw xt;

    private xt(Application application) {
        this.xt = cw.j(application);
    }

    public static xt j(Application application) {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new xt(application);
                    application.registerActivityLifecycleCallbacks(j);
                }
            }
        }
        return j;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@ForbidWrapParam Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@ForbidWrapParam Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@ForbidWrapParam Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        View decorView;
        if (Build.VERSION.SDK_INT < 29 || activity == null || activity.getWindow() == null || (decorView = activity.getWindow().getDecorView()) == null) {
            return;
        }
        j.j(decorView);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        View decorView;
        if (Build.VERSION.SDK_INT >= 29 || activity == null || activity.getWindow() == null || (decorView = activity.getWindow().getDecorView()) == null) {
            return;
        }
        j.j(decorView);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@ForbidWrapParam Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@ForbidWrapParam Activity activity) {
        cw cwVar = this.xt;
        if (cwVar != null) {
            cwVar.j(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@ForbidWrapParam Activity activity) {
        cw cwVar = this.xt;
        if (cwVar != null) {
            cwVar.xt(activity);
        }
    }

    public void xt(Application application) {
        application.unregisterActivityLifecycleCallbacks(this);
    }

    public String j(String str, long j2, int i, boolean z) {
        cw cwVar = this.xt;
        if (cwVar != null) {
            return cwVar.j(str, j2, i, z);
        }
        return null;
    }
}
