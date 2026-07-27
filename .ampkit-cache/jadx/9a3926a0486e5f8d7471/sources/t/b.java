package t;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Class f13568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Field f13569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Field f13570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Method f13571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Method f13572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Method f13573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Handler f13574g = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f13575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f13576b;

        a(d dVar, Object obj) {
            this.f13575a = dVar;
            this.f13576b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13575a.f13581a = this.f13576b;
        }
    }

    /* JADX INFO: renamed from: t.b$b, reason: collision with other inner class name */
    class RunnableC0215b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f13577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f13578b;

        RunnableC0215b(Application application, d dVar) {
            this.f13577a = application;
            this.f13578b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13577a.unregisterActivityLifecycleCallbacks(this.f13578b);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f13579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f13580b;

        c(Object obj, Object obj2) {
            this.f13579a = obj;
            this.f13580b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = b.f13571d;
                if (method != null) {
                    method.invoke(this.f13579a, this.f13580b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    b.f13572e.invoke(this.f13579a, this.f13580b, Boolean.FALSE);
                }
            } catch (RuntimeException e6) {
                if (e6.getClass() == RuntimeException.class && e6.getMessage() != null && e6.getMessage().startsWith("Unable to stop")) {
                    throw e6;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    private static final class d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f13581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Activity f13582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13583c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f13584d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f13585e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f13586f = false;

        d(Activity activity) {
            this.f13582b = activity;
            this.f13583c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f13582b == activity) {
                this.f13582b = null;
                this.f13585e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f13585e || this.f13586f || this.f13584d || !b.h(this.f13581a, this.f13583c, activity)) {
                return;
            }
            this.f13586f = true;
            this.f13581a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f13582b == activity) {
                this.f13584d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class clsA = a();
        f13568a = clsA;
        f13569b = b();
        f13570c = f();
        f13571d = d(clsA);
        f13572e = c(clsA);
        f13573f = e(clsA);
    }

    private static Class a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class cls) {
        if (g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i6 = Build.VERSION.SDK_INT;
        return i6 == 26 || i6 == 27;
    }

    protected static boolean h(Object obj, int i6, Activity activity) {
        try {
            Object obj2 = f13570c.get(activity);
            if (obj2 == obj && activity.hashCode() == i6) {
                f13574g.postAtFrontOfQueue(new c(f13569b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f13573f == null) {
            return false;
        }
        if (f13572e == null && f13571d == null) {
            return false;
        }
        try {
            Object obj2 = f13570c.get(activity);
            if (obj2 == null || (obj = f13569b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            d dVar = new d(activity);
            application.registerActivityLifecycleCallbacks(dVar);
            Handler handler = f13574g;
            handler.post(new a(dVar, obj2));
            try {
                if (g()) {
                    Method method = f13573f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new RunnableC0215b(application, dVar));
                return true;
            } catch (Throwable th) {
                f13574g.post(new RunnableC0215b(application, dVar));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
