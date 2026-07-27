package com.alibaba.sdk.android.man.crashreporter.a.a.a.a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import com.alibaba.sdk.android.man.crashreporter.MotuCrashReporter;
import com.alibaba.sdk.android.man.crashreporter.e.i;
import com.alibaba.sdk.android.man.crashreporter.global.BaseDataContent;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.alibaba.sdk.android.man.crashreporter.a.a.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ComponentName f3367a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f90a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    com.alibaba.sdk.android.man.crashreporter.a.b f91a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    com.alibaba.sdk.android.man.crashreporter.d.c f92a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Object f93a = new Object();
    private String q;

    /* JADX INFO: renamed from: com.alibaba.sdk.android.man.crashreporter.a.a.a.a.a$a, reason: collision with other inner class name */
    @TargetApi(14)
    class C0042a implements Application.ActivityLifecycleCallbacks {
        C0042a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            a.this.f3367a = activity.getComponentName();
            a.this.q = "onActivityCreated";
            a.this.q = String.format("%s:%s", "onActivityCreated", Long.valueOf(System.currentTimeMillis()));
            com.alibaba.sdk.android.man.crashreporter.b.a.e("onActivityCreated");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            a.this.f3367a = activity.getComponentName();
            a.this.q = "onActivityDestroyed";
            a.this.q = String.format("%s:%s", "onActivityDestroyed", Long.valueOf(System.currentTimeMillis()));
            com.alibaba.sdk.android.man.crashreporter.b.a.e("onActivityDestroyed");
            synchronized (a.this.f93a) {
                a aVar = a.this;
                if (aVar.f92a != null) {
                    aVar.a(2);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            a.this.f3367a = activity.getComponentName();
            a.this.q = String.format("%s:%s", "onActivityPaused", Long.valueOf(System.currentTimeMillis()));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            a.this.f3367a = activity.getComponentName();
            a.this.q = "onActivityResumed";
            a.this.q = String.format("%s:%s", "onActivityResumed", Long.valueOf(System.currentTimeMillis()));
            com.alibaba.sdk.android.man.crashreporter.b.a.e("onActivityResumed");
            synchronized (a.this.f93a) {
                a aVar = a.this;
                if (aVar.f92a != null) {
                    aVar.a(1);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            a.this.f3367a = activity.getComponentName();
            a.this.q = String.format("%s:%s", "onActivitySaveInstanceState", Long.valueOf(System.currentTimeMillis()));
            com.alibaba.sdk.android.man.crashreporter.b.a.e("onActivitySaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            a.this.f3367a = activity.getComponentName();
            a.this.q = String.format("%s:%s", "onActivityStarted", Long.valueOf(System.currentTimeMillis()));
            com.alibaba.sdk.android.man.crashreporter.b.a.e("onActivityStarted");
            synchronized (a.this.f93a) {
                a aVar = a.this;
                if (aVar.f92a != null) {
                    aVar.a(1);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            a.this.f3367a = activity.getComponentName();
            a.this.q = "onActivityStopped";
            a.this.q = String.format("%s:%s", "onActivityStopped", Long.valueOf(System.currentTimeMillis()));
            com.alibaba.sdk.android.man.crashreporter.b.a.e("onActivityStopped");
            synchronized (a.this.f93a) {
                a aVar = a.this;
                if (aVar.f92a != null) {
                    aVar.a(2);
                }
            }
        }
    }

    public a(Context context, com.alibaba.sdk.android.man.crashreporter.d.c cVar, com.alibaba.sdk.android.man.crashreporter.a.b bVar) {
        this.f92a = null;
        this.f91a = null;
        this.f90a = context;
        a();
        this.f92a = cVar;
        this.f91a = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String c() {
        /*
            r4 = this;
            android.content.Context r0 = r4.f90a
            java.lang.String r1 = ""
            if (r0 == 0) goto L30
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Exception -> L2a
            if (r0 == 0) goto L30
            android.content.ComponentName r2 = r4.f3367a     // Catch: java.lang.Exception -> L2a
            if (r2 == 0) goto L30
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.ActivityInfo r0 = r0.getActivityInfo(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23 java.lang.Exception -> L2a
            if (r0 == 0) goto L30
            android.os.Bundle r0 = r0.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23 java.lang.Exception -> L2a
            if (r0 == 0) goto L30
            java.lang.String r2 = "bundleLocation"
            java.lang.String r0 = r0.getString(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23 java.lang.Exception -> L2a
            goto L31
        L23:
            r0 = move-exception
            java.lang.String r2 = "get bundle failed."
            com.alibaba.sdk.android.man.crashreporter.b.a.d(r2, r0)     // Catch: java.lang.Exception -> L2a
            goto L30
        L2a:
            r0 = move-exception
            java.lang.String r2 = "system error, getBundle failed"
            com.alibaba.sdk.android.man.crashreporter.b.a.d(r2, r0)
        L30:
            r0 = r1
        L31:
            if (r0 == 0) goto L34
            r1 = r0
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.sdk.android.man.crashreporter.a.a.a.a.a.c():java.lang.String");
    }

    private String d() {
        ComponentName componentName = this.f3367a;
        return componentName != null ? componentName.getClassName() : "";
    }

    public String b() {
        return !i.a((CharSequence) this.q) ? this.q : "";
    }

    @TargetApi(14)
    private void a() {
        if (this.f90a.getApplicationContext() instanceof Application) {
            ((Application) this.f90a.getApplicationContext()).registerActivityLifecycleCallbacks(new C0042a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        try {
            BaseDataContent baseDataContentA = this.f92a.a();
            if (baseDataContentA == null) {
                baseDataContentA = new BaseDataContent();
            }
            if (i == 2) {
                this.f91a.a(MotuCrashReporter.getInstance().getConfigure(), baseDataContentA, 2);
            } else if (i == 1) {
                this.f91a.a(MotuCrashReporter.getInstance().getConfigure(), baseDataContentA, 1);
            }
        } catch (Exception e) {
            com.alibaba.sdk.android.man.crashreporter.b.a.d("write app status err", e);
        }
    }

    @Override // com.alibaba.sdk.android.man.crashreporter.a.a.a.c
    public void a(Map<com.alibaba.sdk.android.man.crashreporter.global.a, String> map) {
        map.put(com.alibaba.sdk.android.man.crashreporter.global.a.ACTIVITY, d());
        map.put(com.alibaba.sdk.android.man.crashreporter.global.a.ACTIVITY_STATUS, b());
        map.put(com.alibaba.sdk.android.man.crashreporter.global.a.BUNDLE, c());
    }
}
