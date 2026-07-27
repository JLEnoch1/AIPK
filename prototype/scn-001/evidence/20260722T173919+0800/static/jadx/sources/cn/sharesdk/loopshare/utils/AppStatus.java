package cn.sharesdk.loopshare.utils;

import android.app.Activity;
import android.os.Bundle;
import com.mob.MobSDK;
import com.mob.tools.utils.ActivityTracker;

/* JADX INFO: loaded from: classes.dex */
public class AppStatus {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile AppStatus f2902b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2903a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2904c = -1;
    private int d = -1;
    private ActivityTracker.Tracker e = new ActivityTracker.Tracker() { // from class: cn.sharesdk.loopshare.utils.AppStatus.1
        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onCreated(Activity activity, Bundle bundle) {
            OnAppStatusListener onAppStatusListener = AppStatus.this.f;
            if (onAppStatusListener != null) {
                onAppStatusListener.onCreated(activity, bundle);
            }
        }

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onDestroyed(Activity activity) {
            OnAppStatusListener onAppStatusListener = AppStatus.this.f;
            if (onAppStatusListener != null) {
                onAppStatusListener.onDestroyed(activity);
            }
        }

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onPaused(Activity activity) {
            OnAppStatusListener onAppStatusListener = AppStatus.this.f;
            if (onAppStatusListener != null) {
                onAppStatusListener.onPaused(activity);
            }
        }

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onResumed(Activity activity) {
            AppStatus.this.b(false);
            OnAppStatusListener onAppStatusListener = AppStatus.this.f;
            if (onAppStatusListener != null) {
                onAppStatusListener.onResumed(activity);
            }
        }

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onSaveInstanceState(Activity activity, Bundle bundle) {
            OnAppStatusListener onAppStatusListener = AppStatus.this.f;
            if (onAppStatusListener != null) {
                onAppStatusListener.onSaveInstanceState(activity, bundle);
            }
        }

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onStarted(Activity activity) {
            OnAppStatusListener onAppStatusListener = AppStatus.this.f;
            if (onAppStatusListener != null) {
                onAppStatusListener.onStarted(activity);
            }
        }

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onStopped(Activity activity) {
            AppStatus.this.b(true);
            OnAppStatusListener onAppStatusListener = AppStatus.this.f;
            if (onAppStatusListener != null) {
                onAppStatusListener.onStopped(activity);
            }
        }
    };
    private OnAppStatusListener f;

    public static abstract class OnAppStatusListener implements ActivityTracker.Tracker {
        public abstract void onAppStatusChanged(boolean z);

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onDestroyed(Activity activity) {
        }

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onPaused(Activity activity) {
        }

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onResumed(Activity activity) {
        }

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onSaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onStarted(Activity activity) {
        }

        @Override // com.mob.tools.utils.ActivityTracker.Tracker
        public void onStopped(Activity activity) {
        }
    }

    private AppStatus() {
        ActivityTracker.getInstance(MobSDK.getContext()).addTracker(this.e);
    }

    private void d() {
        if (f.a()) {
            this.f2904c = 0;
        } else {
            this.f2904c = 1;
            f.a(true);
        }
    }

    public boolean b() {
        if (-1 == this.f2904c) {
            synchronized (this) {
                if (-1 == this.f2904c) {
                    d();
                }
            }
        }
        return 1 == this.f2904c;
    }

    public int c() {
        int i = this.f2903a;
        if (i == 0) {
            int i2 = b() ? 1 : 2;
            this.f2903a = i2;
            return i2;
        }
        if (1 != i && 2 != i) {
            return i;
        }
        this.f2903a = 3;
        return 3;
    }

    public static AppStatus a() {
        if (f2902b == null) {
            synchronized (AppStatus.class) {
                if (f2902b == null) {
                    f2902b = new AppStatus();
                }
            }
        }
        return f2902b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        boolean z2;
        int i = this.d;
        if (-1 == i) {
            boolean z3 = !a(MobSDK.getContext());
            this.d = !z3 ? 1 : 0;
            a(z3);
        } else {
            if ((1 == i) == z || z == (!a(MobSDK.getContext()))) {
                return;
            }
            this.d = z ? 1 : 0;
            a(z2);
        }
    }

    protected void a(boolean z) {
        OnAppStatusListener onAppStatusListener = this.f;
        if (onAppStatusListener != null) {
            onAppStatusListener.onAppStatusChanged(z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r3.importance != 100) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        r1 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(android.content.Context r6) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            int r2 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r3 = "activity"
            java.lang.Object r6 = r6.getSystemService(r3)     // Catch: java.lang.Throwable -> L2e
            android.app.ActivityManager r6 = (android.app.ActivityManager) r6     // Catch: java.lang.Throwable -> L2e
            java.util.List r6 = r6.getRunningAppProcesses()     // Catch: java.lang.Throwable -> L2e
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L2e
        L16:
            boolean r3 = r6.hasNext()     // Catch: java.lang.Throwable -> L2e
            if (r3 == 0) goto L36
            java.lang.Object r3 = r6.next()     // Catch: java.lang.Throwable -> L2e
            android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3     // Catch: java.lang.Throwable -> L2e
            int r4 = r3.pid     // Catch: java.lang.Throwable -> L2e
            if (r4 != r2) goto L16
            int r6 = r3.importance     // Catch: java.lang.Throwable -> L2e
            r2 = 100
            if (r6 != r2) goto L36
            r1 = 1
            goto L36
        L2e:
            r6 = move-exception
            com.mob.tools.log.NLog r2 = cn.sharesdk.loopshare.utils.MobLinkLog.getInstance()
            r2.d(r6)
        L36:
            r6 = r1 ^ 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.sharesdk.loopshare.utils.AppStatus.a(android.content.Context):boolean");
    }

    public void a(OnAppStatusListener onAppStatusListener) {
        this.f = onAppStatusListener;
    }
}
