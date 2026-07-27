package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ch implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18343a = "ForegroundBackgroundListener";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f18344b = 500;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<a> f18345c = new ArrayList();
    private boolean d = false;
    private int e = 0;
    private Handler f = new Handler(Looper.getMainLooper());
    private Runnable g = new Runnable() { // from class: com.umeng.analytics.pro.ch.1
        @Override // java.lang.Runnable
        public void run() {
            if (ch.this.e == 0) {
                if (ch.this.d) {
                    ch.this.d = false;
                    ch.this.c();
                    return;
                }
                return;
            }
            if (ch.this.d) {
                return;
            }
            ch.this.d = true;
            ch.this.b();
        }
    };

    public interface a {
        void a();

        void b();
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
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.e++;
        this.f.removeCallbacks(this.g);
        this.f.postDelayed(this.g, f18344b);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.e--;
        this.f.removeCallbacks(this.g);
        this.f.postDelayed(this.g, f18344b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Iterator<a> it = this.f18345c.iterator();
        while (it.hasNext()) {
            try {
                it.next().b();
            } catch (Throwable th) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: Error in onSwitchBackground callback: " + th.getMessage());
            }
        }
    }

    public void b(a aVar) {
        if (aVar != null) {
            this.f18345c.remove(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        Iterator<a> it = this.f18345c.iterator();
        while (it.hasNext()) {
            try {
                it.next().a();
            } catch (Throwable th) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[ncc]: Error in onSwitchForeground callback: " + th.getMessage());
            }
        }
    }

    public void a(a aVar) {
        if (aVar == null || this.f18345c.contains(aVar)) {
            return;
        }
        this.f18345c.add(aVar);
    }

    public boolean a() {
        return this.d;
    }
}
