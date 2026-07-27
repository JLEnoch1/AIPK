package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.ILoggerWithControl;
import com.alibaba.sdk.android.logger.LogLevel;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e implements ILogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ILogger f3343a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ILogger f3344b = f3343a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<ILogger> f3345c = new ArrayList<>();
    private b d;

    public e(b bVar) {
        this.d = bVar;
    }

    private boolean a(ILogger iLogger, LogLevel logLevel) {
        if (iLogger == null || !(iLogger instanceof ILoggerWithControl)) {
            return this.d.b(logLevel);
        }
        try {
            if (((ILoggerWithControl) iLogger).isEnabled()) {
                return ((ILoggerWithControl) iLogger).isPrint(logLevel);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void a(ILogger iLogger) {
        if (iLogger == null) {
            iLogger = f3343a;
        }
        this.f3344b = iLogger;
    }

    public boolean a(LogLevel logLevel) {
        if (a(this.f3344b, logLevel)) {
            return true;
        }
        try {
            Iterator<ILogger> it = this.f3345c.iterator();
            while (it.hasNext()) {
                if (a(it.next(), logLevel)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void b(ILogger iLogger) {
        if (iLogger != null) {
            this.f3345c.add(iLogger);
        }
    }

    public void c(ILogger iLogger) {
        if (iLogger != null) {
            this.f3345c.remove(iLogger);
        }
    }

    @Override // com.alibaba.sdk.android.logger.ILogger
    public void print(LogLevel logLevel, String str, String str2) {
        if (a(this.f3344b, logLevel)) {
            try {
                this.f3344b.print(logLevel, str, str2);
            } catch (Throwable unused) {
            }
        }
        try {
            for (ILogger iLogger : this.f3345c) {
                if (a(iLogger, logLevel)) {
                    try {
                        iLogger.print(logLevel, str, str2);
                    } catch (Throwable unused2) {
                    }
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
