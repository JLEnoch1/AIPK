package com.baidu.platform.comapi.util;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6028a;

    public b(String str) {
        this.f6028a = "BaiduMapSDK-" + str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.f6028a);
    }
}
