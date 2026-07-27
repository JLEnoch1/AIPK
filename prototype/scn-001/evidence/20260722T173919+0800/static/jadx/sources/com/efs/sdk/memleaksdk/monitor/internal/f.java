package com.efs.sdk.memleaksdk.monitor.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class f implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f8800a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8801b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8802c = "";
    private int d;
    private boolean e;

    private f() {
    }

    public static f a() {
        return f8800a;
    }

    public String b() {
        return TextUtils.isEmpty(this.f8802c) ? "null" : this.f8802c;
    }

    public boolean c() {
        return this.f8801b;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f8802c = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f8802c = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f8802c = activity.getComponentName().flattenToShortString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int i = this.d + 1;
        this.d = i;
        if (i == 1 && !this.e) {
            this.f8801b = true;
            y.f8830b.e();
        }
        this.f8802c = activity.getComponentName().flattenToShortString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        this.e = zIsChangingConfigurations;
        int i = this.d - 1;
        this.d = i;
        if (i == 0 && !zIsChangingConfigurations) {
            this.f8801b = false;
            y.f8830b.e();
        }
        this.f8802c = "";
    }

    public void a(Application application) {
        application.registerActivityLifecycleCallbacks(this);
    }
}
