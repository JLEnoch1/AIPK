package com.baidu.location.b;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HandlerThread f4154a;

    public static synchronized HandlerThread a() {
        if (f4154a == null) {
            try {
                HandlerThread handlerThread = new HandlerThread("ServiceStartArguments", 10);
                f4154a = handlerThread;
                handlerThread.start();
            } catch (Throwable th) {
                th.printStackTrace();
                f4154a = null;
            }
        }
        return f4154a;
    }
}
