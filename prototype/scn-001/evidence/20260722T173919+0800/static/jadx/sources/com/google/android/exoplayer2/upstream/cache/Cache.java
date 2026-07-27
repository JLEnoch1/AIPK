package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import defpackage.ds;
import defpackage.r30;
import defpackage.s30;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface Cache {

    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(Throwable th) {
            super(th);
        }

        public CacheException(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface a {
        void a(Cache cache, ds dsVar, ds dsVar2);

        void c(Cache cache, ds dsVar);

        void f(Cache cache, ds dsVar);
    }

    @WorkerThread
    File a(String str, long j, long j2) throws CacheException;

    r30 b(String str);

    void c(ds dsVar);

    @Nullable
    @WorkerThread
    ds d(String str, long j, long j2) throws CacheException;

    @WorkerThread
    void e(ds dsVar);

    @WorkerThread
    ds f(String str, long j, long j2) throws InterruptedException, CacheException;

    @WorkerThread
    void g(File file, long j) throws CacheException;

    @WorkerThread
    void h(String str, s30 s30Var) throws CacheException;
}
