package com.huawei.hms.availableupdate;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f12191c = new m();
    public static final Object d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f12192a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<Activity> f12193b = new ArrayList(1);

    public void a(Activity activity) {
        synchronized (d) {
            for (Activity activity2 : this.f12193b) {
                if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                    activity2.finish();
                }
            }
            this.f12193b.add(activity);
        }
    }

    public void b(Activity activity) {
        synchronized (d) {
            this.f12193b.remove(activity);
        }
    }

    public void a(boolean z) {
        this.f12192a.set(z);
    }

    public AtomicBoolean a() {
        return this.f12192a;
    }
}
