package com.taobao.accs.utl;

import com.alibaba.sdk.android.logger.BaseSdkLogApi;
import com.alibaba.sdk.android.logger.ILog;
import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;

/* JADX INFO: loaded from: classes5.dex */
public class AccsLogger {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final BaseSdkLogApi f18054a = new BaseSdkLogApi("EMASNAccs", false);

        private a() {
        }
    }

    public static void addILogger(ILogger iLogger) {
        a.f18054a.addILogger(iLogger);
    }

    public static void enable(boolean z) {
        a.f18054a.enable(z);
    }

    public static ILog getLogger(Object obj) {
        return a.f18054a.getLogger(obj);
    }

    public static void removeILogger(ILogger iLogger) {
        a.f18054a.removeILogger(iLogger);
    }

    public static void setILogger(ILogger iLogger) {
        a.f18054a.setILogger(iLogger);
    }

    public static void setLevel(LogLevel logLevel) {
        a.f18054a.setLevel(logLevel);
    }
}
