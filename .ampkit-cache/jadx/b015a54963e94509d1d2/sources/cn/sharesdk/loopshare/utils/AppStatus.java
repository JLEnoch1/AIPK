package cn.sharesdk.loopshare.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import com.mob.MobSDK;
import com.mob.tools.utils.ActivityTracker;
import java.util.Iterator;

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
    */
    private boolean a(Context context) {
        boolean z = false;
        try {
            int iMyPid = Process.myPid();
            Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    break;
                }
            }
        } catch (Throwable th) {
            MobLinkLog.getInstance().d(th);
        }
        return !z;
    }

    public void a(OnAppStatusListener onAppStatusListener) {
        this.f = onAppStatusListener;
    }
}
