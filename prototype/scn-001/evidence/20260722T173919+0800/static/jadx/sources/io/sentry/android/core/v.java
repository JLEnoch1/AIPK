package io.sentry.android.core;

import android.os.FileObserver;
import defpackage.b01;
import defpackage.gf1;
import defpackage.jd1;
import defpackage.js;
import defpackage.mf1;
import defpackage.mq3;
import defpackage.od1;
import defpackage.oe;
import defpackage.tl2;
import defpackage.x83;
import defpackage.z63;
import io.sentry.SentryLevel;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
final class v extends FileObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gf1 f22519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mf1 f22520c;
    private final long d;

    private static final class a implements js, x83, mq3, b01, oe, z63 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f22521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f22522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CountDownLatch f22523c;
        private final long d;
        private final mf1 e;

        public a(long j, mf1 mf1Var) {
            reset();
            this.d = j;
            this.e = (mf1) tl2.c(mf1Var, "ILogger is required.");
        }

        @Override // defpackage.x83
        public boolean a() {
            return this.f22521a;
        }

        @Override // defpackage.x83
        public void c(boolean z) {
            this.f22521a = z;
        }

        @Override // defpackage.b01
        public boolean g() {
            try {
                return this.f22523c.await(this.d, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                this.e.b(SentryLevel.ERROR, "Exception while awaiting on lock.", e);
                return false;
            }
        }

        @Override // defpackage.mq3
        public boolean isSuccess() {
            return this.f22522b;
        }

        @Override // defpackage.z63
        public void reset() {
            this.f22523c = new CountDownLatch(1);
            this.f22521a = false;
            this.f22522b = false;
        }

        @Override // defpackage.mq3
        public void setResult(boolean z) {
            this.f22522b = z;
            this.f22523c.countDown();
        }
    }

    v(String str, gf1 gf1Var, mf1 mf1Var, long j) {
        super(str);
        this.f22518a = str;
        this.f22519b = (gf1) tl2.c(gf1Var, "Envelope sender is required.");
        this.f22520c = (mf1) tl2.c(mf1Var, "Logger is required.");
        this.d = j;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        if (str == null || i != 8) {
            return;
        }
        this.f22520c.c(SentryLevel.DEBUG, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", Integer.valueOf(i), this.f22518a, str);
        jd1 jd1VarE = od1.e(new a(this.d, this.f22520c));
        this.f22519b.a(this.f22518a + File.separator + str, jd1VarE);
    }
}
