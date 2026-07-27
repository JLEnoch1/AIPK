package cn.sharesdk.loopshare.utils;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f2932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Intent f2933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2934c;

    public b(Activity activity, Intent intent, boolean z) {
        this.f2932a = activity;
        this.f2933b = intent;
        this.f2934c = z;
    }

    public Activity a() {
        return this.f2932a;
    }

    public Intent b() {
        return this.f2933b;
    }

    public boolean c() {
        return this.f2934c;
    }
}
