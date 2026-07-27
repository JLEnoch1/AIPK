package com.alibaba.sdk.android.logger;

import com.alibaba.sdk.android.logger.a.a;
import com.alibaba.sdk.android.logger.b.b;
import com.alibaba.sdk.android.logger.b.c;
import com.alibaba.sdk.android.logger.b.e;
import com.alibaba.sdk.android.logger.b.f;
import com.alibaba.sdk.android.logger.b.g;
import com.alibaba.sdk.android.logger.b.h;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;

/* JADX INFO: loaded from: classes.dex */
public class BaseSdkLogApi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f3334a;
    private InterceptorManager d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f3336c = new a();
    private b e = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f3335b = new e(this.e);

    public BaseSdkLogApi(String str, boolean z) {
        this.f3334a = new g(str);
        InterceptorManager interceptorManager = new InterceptorManager(new com.alibaba.sdk.android.logger.interceptor.a(new h(this.f3336c)), new com.alibaba.sdk.android.logger.interceptor.b(this.f3335b));
        this.d = interceptorManager;
        interceptorManager.a(new c(this.f3335b));
        if (z) {
            this.e.a(LogLevel.DEBUG);
            this.d.a(new com.alibaba.sdk.android.logger.b.a());
        }
    }

    public void addILogger(ILogger iLogger) {
        this.f3335b.b(iLogger);
    }

    public <T> void addObjectFormat(Class<T> cls, IObjectLogFormat<T> iObjectLogFormat) {
        this.f3336c.a(cls, iObjectLogFormat);
    }

    public void enable(boolean z) {
        this.e.a(z);
    }

    public LogBuilder getLogBuilder(Object obj) {
        return new LogBuilder(this.d, obj, this.f3334a);
    }

    public ILog getLogger(Object obj) {
        return new f(this.f3334a.a(obj), this.d);
    }

    public void removeILogger(ILogger iLogger) {
        this.f3335b.c(iLogger);
    }

    public void setILogger(ILogger iLogger) {
        this.f3335b.a(iLogger);
    }

    public void setLevel(LogLevel logLevel) {
        this.e.a(logLevel);
    }
}
