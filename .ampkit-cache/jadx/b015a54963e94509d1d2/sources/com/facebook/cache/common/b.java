package com.facebook.cache.common;

import com.facebook.cache.common.CacheErrorLogger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class b implements CacheErrorLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f8985a;

    private b() {
    }

    public static synchronized b b() {
        if (f8985a == null) {
            f8985a = new b();
        }
        return f8985a;
    }

    @Override // com.facebook.cache.common.CacheErrorLogger
    public void a(CacheErrorLogger.CacheErrorCategory cacheErrorCategory, Class<?> cls, String str, @Nullable Throwable th) {
    }
}
