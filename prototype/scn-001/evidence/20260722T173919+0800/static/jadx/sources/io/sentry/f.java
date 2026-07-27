package io.sentry;

import defpackage.b01;
import defpackage.c43;
import defpackage.jd1;
import defpackage.js;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.mq3;
import defpackage.od1;
import defpackage.to0;
import defpackage.x83;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lf1 f22648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mf1 f22649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22650c;
    private final Queue<String> d;

    private static final class a implements js, x83, mq3, b01, to0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f22651a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f22652b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CountDownLatch f22653c = new CountDownLatch(1);
        private final long d;
        private final mf1 e;
        private final String f;
        private final Queue<String> g;

        public a(long j, mf1 mf1Var, String str, Queue<String> queue) {
            this.d = j;
            this.f = str;
            this.g = queue;
            this.e = mf1Var;
        }

        @Override // defpackage.x83
        public boolean a() {
            return this.f22651a;
        }

        @Override // defpackage.to0
        public void b() {
            this.g.add(this.f);
        }

        @Override // defpackage.x83
        public void c(boolean z) {
            this.f22651a = z;
        }

        @Override // defpackage.b01
        public boolean g() {
            try {
                return this.f22653c.await(this.d, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                this.e.b(SentryLevel.ERROR, "Exception while awaiting on lock.", e);
                return false;
            }
        }

        @Override // defpackage.mq3
        public boolean isSuccess() {
            return this.f22652b;
        }

        @Override // defpackage.mq3
        public void setResult(boolean z) {
            this.f22652b = z;
            this.f22653c.countDown();
        }
    }

    f(lf1 lf1Var, mf1 mf1Var, long j, int i) {
        this.f22648a = lf1Var;
        this.f22649b = mf1Var;
        this.f22650c = j;
        this.d = SynchronizedQueue.synchronizedQueue(new CircularFifoQueue(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean d(File file, String str) {
        return c(str);
    }

    protected abstract boolean c(String str);

    public void e(File file) {
        try {
            mf1 mf1Var = this.f22649b;
            SentryLevel sentryLevel = SentryLevel.DEBUG;
            mf1Var.c(sentryLevel, "Processing dir. %s", file.getAbsolutePath());
            if (!file.exists()) {
                this.f22649b.c(SentryLevel.WARNING, "Directory '%s' doesn't exist. No cached events to send.", file.getAbsolutePath());
                return;
            }
            if (!file.isDirectory()) {
                this.f22649b.c(SentryLevel.ERROR, "Cache dir %s is not a directory.", file.getAbsolutePath());
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                this.f22649b.c(SentryLevel.ERROR, "Cache dir %s is null.", file.getAbsolutePath());
                return;
            }
            File[] fileArrListFiles2 = file.listFiles(new FilenameFilter() { // from class: io.sentry.e
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str) {
                    return this.f22637a.d(file2, str);
                }
            });
            mf1 mf1Var2 = this.f22649b;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(fileArrListFiles2 != null ? fileArrListFiles2.length : 0);
            objArr[1] = file.getAbsolutePath();
            mf1Var2.c(sentryLevel, "Processing %d items from cache dir %s", objArr);
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String absolutePath = file2.getAbsolutePath();
                    if (this.d.contains(absolutePath)) {
                        this.f22649b.c(SentryLevel.DEBUG, "File '%s' has already been processed so it will not be processed again.", absolutePath);
                    } else {
                        c43 c43VarN = this.f22648a.n();
                        if (c43VarN != null && c43VarN.w(DataCategory.All)) {
                            this.f22649b.c(SentryLevel.INFO, "DirectoryProcessor, rate limiting active.", new Object[0]);
                            return;
                        } else {
                            this.f22649b.c(SentryLevel.DEBUG, "Processing file: %s", absolutePath);
                            f(file2, od1.e(new a(this.f22650c, this.f22649b, absolutePath, this.d)));
                            Thread.sleep(100L);
                        }
                    }
                } else {
                    this.f22649b.c(SentryLevel.DEBUG, "File %s is not a File.", file2.getAbsolutePath());
                }
            }
        } catch (Throwable th) {
            this.f22649b.a(SentryLevel.ERROR, th, "Failed processing '%s'", file.getAbsolutePath());
        }
    }

    protected abstract void f(File file, jd1 jd1Var);
}
