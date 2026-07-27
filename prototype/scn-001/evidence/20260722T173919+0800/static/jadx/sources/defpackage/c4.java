package defpackage;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.umeng.analytics.pro.f;

/* JADX INFO: loaded from: classes.dex */
public final class c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2397a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final boolean a(Context context, Class<?> cls) {
            pn1.f(context, f.X);
            try {
                ComponentName componentNameResolveActivity = new Intent(context, cls).resolveActivity(context.getPackageManager());
                if (componentNameResolveActivity == null) {
                    return false;
                }
                Object systemService = context.getSystemService("activity");
                pn1.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                for (ActivityManager.RunningTaskInfo runningTaskInfo : ((ActivityManager) systemService).getRunningTasks(10)) {
                    if (pn1.a(runningTaskInfo.topActivity, componentNameResolveActivity) || pn1.a(runningTaskInfo.baseActivity, componentNameResolveActivity)) {
                        return true;
                    }
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }
}
