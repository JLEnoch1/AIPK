package com.netease.nimlib.app;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.netease.nimlib.app.AppForegroundWatcherCompat;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(14)
class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f14254a;
    private Runnable e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14255b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14256c = true;
    private Handler d = new Handler();
    private long f = 0;
    private long g = 0;
    private List<AppForegroundWatcherCompat.a> h = new CopyOnWriteArrayList();

    a() {
    }

    public static long d() {
        if (e()) {
            return 0L;
        }
        return f14254a.g;
    }

    private static boolean e() {
        return f14254a == null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f14256c = true;
        Runnable runnable = this.e;
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
        } else {
            this.e = new Runnable() { // from class: com.netease.nimlib.app.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.f14255b && a.this.f14256c) {
                        a.this.f14255b = false;
                        if (com.netease.nimlib.n.f.a.a()) {
                            a.this.g = com.netease.nimlib.n.f.a.a(true);
                        }
                        com.netease.nimlib.log.c.b.a.d("AppForegroundWatcher", "app in background");
                        Iterator it = a.this.h.iterator();
                        while (it.hasNext()) {
                            try {
                                ((AppForegroundWatcherCompat.a) it.next()).b();
                            } catch (Exception e) {
                                com.netease.nimlib.log.c.b.a.d("AppForegroundWatcher", "AppForegroundObserver threw exception!", e);
                            }
                        }
                    }
                }
            };
        }
        this.d.postDelayed(this.e, 500L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f14256c = false;
        boolean z = !this.f14255b;
        this.f14255b = true;
        Runnable runnable = this.e;
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
        }
        if (z) {
            if (com.netease.nimlib.n.f.a.a()) {
                this.f = com.netease.nimlib.n.f.a.a(true);
            }
            com.netease.nimlib.log.c.b.a.d("AppForegroundWatcher", "app on foreground");
            Iterator<AppForegroundWatcherCompat.a> it = this.h.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a();
                } catch (Exception e) {
                    com.netease.nimlib.log.c.b.a.d("AppForegroundWatcher", "AppForegroundObserver threw exception!", e);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public static void b(AppForegroundWatcherCompat.a aVar) {
        if (e() || aVar == null) {
            return;
        }
        f14254a.h.remove(aVar);
        com.netease.nimlib.log.c.b.a.c("AppForegroundWatcher", "remove AppForegroundObserver");
    }

    public static long c() {
        if (e()) {
            return 0L;
        }
        return f14254a.f;
    }

    @TargetApi(14)
    public static void a(Context context) {
        int i = Build.VERSION.SDK_INT;
        if ((context instanceof Application) && f14254a == null) {
            a aVar = new a();
            f14254a = aVar;
            ((Application) context).registerActivityLifecycleCallbacks(aVar);
            com.netease.nimlib.log.c.b.a.c("AppForegroundWatcher", "app register activity lifecycle callbacks success");
            return;
        }
        com.netease.nimlib.log.c.b.a.f("AppForegroundWatcher", "app can not register activity lifecycle callbacks, sdk version=" + i);
    }

    public static boolean b() {
        if (e()) {
            return false;
        }
        return !f14254a.f14255b;
    }

    public static void a(AppForegroundWatcherCompat.a aVar) {
        if (e() || aVar == null || f14254a.h.contains(aVar)) {
            return;
        }
        f14254a.h.add(aVar);
        com.netease.nimlib.log.c.b.a.c("AppForegroundWatcher", "add AppForegroundObserver");
    }

    public static boolean a() {
        if (e()) {
            return false;
        }
        return f14254a.f14255b;
    }
}
