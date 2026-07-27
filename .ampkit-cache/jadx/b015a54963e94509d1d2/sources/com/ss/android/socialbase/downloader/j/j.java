package com.ss.android.socialbase.downloader.j;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.az.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class j {
    private volatile boolean ae;
    private final List<InterfaceC0618j> cw;
    private Application j;
    private volatile int m;
    private int r;
    private final Application.ActivityLifecycleCallbacks tl;
    private WeakReference<Activity> up;
    private cw xt;

    public interface cw {
    }

    /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.j.j$j, reason: collision with other inner class name */
    public interface InterfaceC0618j {
        @MainThread
        void cw();

        @MainThread
        void xt();
    }

    private static class xt {
        private static final j j = new j();
    }

    private boolean ae() {
        try {
            Application application = this.j;
            if (application == null) {
                return false;
            }
            application.getSystemService("activity");
            return TextUtils.equals(application.getPackageName(), m.r(application));
        } catch (Throwable th) {
            vl.j(th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.m = 0;
        Object[] objArrR = r();
        if (objArrR != null) {
            for (Object obj : objArrR) {
                ((InterfaceC0618j) obj).cw();
            }
        }
    }

    private Object[] r() {
        Object[] array;
        synchronized (this.cw) {
            array = this.cw.size() > 0 ? this.cw.toArray() : null;
        }
        return array;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up() {
        this.m = 1;
        Object[] objArrR = r();
        if (objArrR != null) {
            for (Object obj : objArrR) {
                ((InterfaceC0618j) obj).xt();
            }
        }
    }

    private j() {
        this.cw = new ArrayList();
        this.m = -1;
        this.ae = false;
        this.tl = new Application.ActivityLifecycleCallbacks() { // from class: com.ss.android.socialbase.downloader.j.j.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                j.this.ae = true;
                if (j.this.r != 0 || activity == null) {
                    return;
                }
                j.this.r = activity.hashCode();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                int i = j.this.r;
                j.this.ae = false;
                j.this.r = activity != null ? activity.hashCode() : i;
                if (i == 0) {
                    j.this.up();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                j.this.up = new WeakReference(activity);
                int i = j.this.r;
                j.this.r = activity != null ? activity.hashCode() : i;
                j.this.ae = false;
                if (i == 0) {
                    j.this.up();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                if (activity != null && activity.hashCode() == j.this.r) {
                    j.this.r = 0;
                    j.this.m();
                }
                j.this.ae = false;
            }
        };
    }

    public boolean cw() {
        return xt() && !this.ae;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public boolean xt() {
        int i = this.m;
        ?? r0 = i;
        if (i == -1) {
            ?? Ae = ae();
            this.m = Ae;
            r0 = Ae;
        }
        return r0 == 1;
    }

    public static j j() {
        return xt.j;
    }

    public void xt(InterfaceC0618j interfaceC0618j) {
        synchronized (this.cw) {
            this.cw.remove(interfaceC0618j);
        }
    }

    public void j(Context context) {
        if (this.j == null && (context instanceof Application)) {
            synchronized (this) {
                if (this.j == null) {
                    Application application = (Application) context;
                    this.j = application;
                    application.registerActivityLifecycleCallbacks(this.tl);
                }
            }
        }
    }

    public void j(cw cwVar) {
        this.xt = cwVar;
    }

    public void j(InterfaceC0618j interfaceC0618j) {
        if (interfaceC0618j == null) {
            return;
        }
        synchronized (this.cw) {
            if (!this.cw.contains(interfaceC0618j)) {
                this.cw.add(interfaceC0618j);
            }
        }
    }
}
