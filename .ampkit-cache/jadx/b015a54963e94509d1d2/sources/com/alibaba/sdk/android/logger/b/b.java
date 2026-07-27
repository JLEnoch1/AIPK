package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.LogLevel;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final LogLevel f3338a = LogLevel.WARN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3339b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LogLevel f3340c = f3338a;

    public void a(LogLevel logLevel) {
        this.f3340c = logLevel;
    }

    public void a(boolean z) {
        this.f3339b = z;
    }

    public boolean b(LogLevel logLevel) {
        return this.f3339b && logLevel.ordinal() >= this.f3340c.ordinal();
    }
}
