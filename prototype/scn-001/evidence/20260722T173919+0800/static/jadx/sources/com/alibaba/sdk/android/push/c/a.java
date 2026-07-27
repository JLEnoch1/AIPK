package com.alibaba.sdk.android.push.c;

import android.app.Application;
import android.content.Context;
import com.alibaba.sdk.android.ams.common.logger.AmsLogger;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AmsLogger f3498a = AmsLogger.getLogger("MPS:ReportManager");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile a f3499b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3500c;
    private boolean d = true;

    private a(Context context) {
        this.f3500c = 0L;
        if (context != null && (context.getApplicationContext() instanceof Application) && this.f3500c == 0) {
            this.f3500c = System.currentTimeMillis();
        }
    }

    public static a a() {
        return f3499b;
    }

    public static a a(Context context) {
        if (f3499b == null) {
            synchronized (a.class) {
                if (f3499b == null) {
                    f3499b = new a(context);
                }
            }
        }
        return f3499b;
    }

    public void a(String str) {
    }

    public void a(String str, String str2, int i) {
        if (this.d) {
            return;
        }
        f3498a.e("report switch turned off");
    }

    public void a(String str, String str2, long j) {
        if (this.d) {
            return;
        }
        f3498a.e("report switch turned off");
    }

    public void a(String str, String str2, String str3) {
        if (this.d) {
            return;
        }
        f3498a.e("report switch turned off");
    }

    public void a(String str, String str2, String str3, String str4) {
        if (this.d) {
            return;
        }
        f3498a.e("report switch turned off");
    }
}
