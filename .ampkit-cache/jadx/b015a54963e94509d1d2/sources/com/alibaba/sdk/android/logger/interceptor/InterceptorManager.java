package com.alibaba.sdk.android.logger.interceptor;

import com.alibaba.sdk.android.logger.LogLevel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class InterceptorManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<ILogInterceptor> f3352a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<c> f3353b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f3354c;
    private b d;

    public InterceptorManager(a aVar, b bVar) {
        this.f3354c = aVar;
        this.d = bVar;
    }

    public InterceptorManager a() {
        InterceptorManager interceptorManager = new InterceptorManager(this.f3354c, this.d);
        interceptorManager.f3352a.addAll(this.f3352a);
        interceptorManager.f3353b.addAll(this.f3353b);
        return interceptorManager;
    }

    public void a(LogLevel logLevel, String str, Object[] objArr) {
        toNextLogInterceptor(-1, logLevel, str, objArr);
    }

    public void a(ILogInterceptor iLogInterceptor) {
        this.f3352a.add(iLogInterceptor);
    }

    public void a(c cVar) {
        this.f3353b.add(cVar);
    }

    public void toNextLogInterceptor(int i, LogLevel logLevel, String str, Object[] objArr) {
        int i2 = i + 1;
        if (i2 >= this.f3352a.size()) {
            this.f3354c.handle(this, i2, logLevel, str, objArr);
        } else {
            this.f3352a.get(i2).handle(this, i2, logLevel, str, objArr);
        }
    }

    public void toNextLoggerInterceptor(int i, LogLevel logLevel, String str, String str2) {
        int i2 = i + 1;
        if (i2 >= this.f3353b.size()) {
            this.d.a(this, i2, logLevel, str, str2);
        } else {
            this.f3353b.get(i2).a(this, i2, logLevel, str, str2);
        }
    }
}
