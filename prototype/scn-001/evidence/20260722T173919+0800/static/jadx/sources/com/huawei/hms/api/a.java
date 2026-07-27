package com.huawei.hms.api;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final a f12147b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f12148c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<Activity> f12149a = new ArrayList(1);

    a() {
    }

    void a(Activity activity) {
        synchronized (f12148c) {
            for (Activity activity2 : this.f12149a) {
                if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                    activity2.finish();
                }
            }
            this.f12149a.add(activity);
        }
    }

    void b(Activity activity) {
        synchronized (f12148c) {
            this.f12149a.remove(activity);
        }
    }
}
