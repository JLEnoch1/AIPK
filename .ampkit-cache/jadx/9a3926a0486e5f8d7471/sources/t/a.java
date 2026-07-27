package t;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends u.c {

    /* JADX INFO: renamed from: t.a$a, reason: collision with other inner class name */
    class RunnableC0214a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f13567a;

        RunnableC0214a(Activity activity) {
            this.f13567a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f13567a.isFinishing() || t.b.i(this.f13567a)) {
                return;
            }
            this.f13567a.recreate();
        }
    }

    public interface b {
    }

    public static void i(Activity activity) {
        activity.finishAffinity();
    }

    public static b j() {
        return null;
    }

    public static void k(Activity activity) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 28) {
            if (i6 <= 23) {
                new Handler(activity.getMainLooper()).post(new RunnableC0214a(activity));
                return;
            } else if (t.b.i(activity)) {
                return;
            }
        }
        activity.recreate();
    }
}
