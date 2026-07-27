package cn.sharesdk.framework.authorize;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f2665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f2666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2667c;

    public static b c() {
        synchronized (b.class) {
            if (f2665a == null) {
                synchronized (b.class) {
                    if (f2665a == null) {
                        f2665a = new b();
                    }
                }
            }
        }
        return f2665a;
    }

    public boolean a() {
        return this.f2667c;
    }

    public Activity b() {
        return this.f2666b;
    }

    public void a(boolean z) {
        this.f2667c = z;
    }

    public void a(Activity activity) {
        this.f2666b = activity;
    }
}
