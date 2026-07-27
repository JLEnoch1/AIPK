package com.baidu.location.b;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f4155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f4156b;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static w f4157a = new w();
    }

    private w() {
        this.f4155a = null;
        this.f4156b = null;
    }

    public static w a() {
        return a.f4157a;
    }

    public synchronized ExecutorService b() {
        return this.f4155a;
    }

    public synchronized ExecutorService c() {
        return this.f4156b;
    }

    public void d() {
        ExecutorService executorService = this.f4155a;
        if (executorService != null) {
            executorService.shutdown();
        }
        ExecutorService executorService2 = this.f4156b;
        if (executorService2 != null) {
            executorService2.shutdown();
        }
    }
}
