package com.baidu.mapapi;

import android.app.Application;
import android.content.Context;
import com.baidu.vi.VIContext;

/* JADX INFO: loaded from: classes.dex */
public class JNIInitializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f4563a;

    public static Context getCachedContext() {
        return f4563a;
    }

    public static void setContext(Application application) {
        if (application == null) {
            throw new RuntimeException();
        }
        if (f4563a == null) {
            f4563a = application;
        }
        VIContext.init(application);
    }
}
