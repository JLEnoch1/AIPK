package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.content.Context;
import defpackage.gm1;
import defpackage.hm1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.od1;
import defpackage.rz3;
import defpackage.tl2;
import defpackage.z12;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.c;
import io.sentry.exception.ExceptionMechanismException;
import io.sentry.g1;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class AnrIntegration implements gm1, Closeable {

    @SuppressLint({"StaticFieldLeak"})
    private static c e;
    private static final Object f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22382b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f22383c = new Object();
    private SentryOptions d;

    static final class a implements defpackage.o, rz3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f22384a;

        a(boolean z) {
            this.f22384a = z;
        }

        @Override // defpackage.o
        public Long e() {
            return null;
        }

        @Override // defpackage.o
        public boolean f() {
            return true;
        }

        @Override // defpackage.o
        public String h() {
            return this.f22384a ? "anr_background" : "anr_foreground";
        }
    }

    public AnrIntegration(Context context) {
        this.f22381a = p.h(context);
    }

    private void A(final lf1 lf1Var, final SentryAndroidOptions sentryAndroidOptions) {
        synchronized (f) {
            if (e == null) {
                mf1 logger = sentryAndroidOptions.getLogger();
                SentryLevel sentryLevel = SentryLevel.DEBUG;
                logger.c(sentryLevel, "ANR timeout in milliseconds: %d", Long.valueOf(sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                c cVar = new c(sentryAndroidOptions.getAnrTimeoutIntervalMillis(), sentryAndroidOptions.isAnrReportInDebug(), new c.a() { // from class: io.sentry.android.core.m
                    @Override // io.sentry.android.core.c.a
                    public final void a(ApplicationNotResponding applicationNotResponding) {
                        this.f22492a.q(lf1Var, sentryAndroidOptions, applicationNotResponding);
                    }
                }, sentryAndroidOptions.getLogger(), this.f22381a);
                e = cVar;
                cVar.start();
                sentryAndroidOptions.getLogger().c(sentryLevel, "AnrIntegration installed.", new Object[0]);
            }
        }
    }

    private Throwable g(boolean z, SentryAndroidOptions sentryAndroidOptions, ApplicationNotResponding applicationNotResponding) {
        String str = "ANR for at least " + sentryAndroidOptions.getAnrTimeoutIntervalMillis() + " ms.";
        if (z) {
            str = "Background " + str;
        }
        ApplicationNotResponding applicationNotResponding2 = new ApplicationNotResponding(str, applicationNotResponding.getThread());
        z12 z12Var = new z12();
        z12Var.j("ANR");
        return new ExceptionMechanismException(z12Var, applicationNotResponding2, applicationNotResponding2.getThread(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(lf1 lf1Var, SentryAndroidOptions sentryAndroidOptions) {
        synchronized (this.f22383c) {
            if (!this.f22382b) {
                A(lf1Var, sentryAndroidOptions);
            }
        }
    }

    private void r(final lf1 lf1Var, final SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isAnrEnabled()));
        if (sentryAndroidOptions.isAnrEnabled()) {
            hm1.a("Anr");
            try {
                sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: b9
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f2032a.h(lf1Var, sentryAndroidOptions);
                    }
                });
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().b(SentryLevel.DEBUG, "Failed to start AnrIntegration on executor thread.", th);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f22383c) {
            this.f22382b = true;
        }
        synchronized (f) {
            c cVar = e;
            if (cVar != null) {
                cVar.interrupt();
                e = null;
                SentryOptions sentryOptions = this.d;
                if (sentryOptions != null) {
                    sentryOptions.getLogger().c(SentryLevel.DEBUG, "AnrIntegration removed.", new Object[0]);
                }
            }
        }
    }

    @Override // defpackage.gm1
    public final void m(lf1 lf1Var, SentryOptions sentryOptions) {
        this.d = (SentryOptions) tl2.c(sentryOptions, "SentryOptions is required");
        r(lf1Var, (SentryAndroidOptions) sentryOptions);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void q(lf1 lf1Var, SentryAndroidOptions sentryAndroidOptions, ApplicationNotResponding applicationNotResponding) {
        sentryAndroidOptions.getLogger().c(SentryLevel.INFO, "ANR triggered with message: %s", applicationNotResponding.getMessage());
        boolean zEquals = Boolean.TRUE.equals(o.a().b());
        g1 g1Var = new g1(g(zEquals, sentryAndroidOptions, applicationNotResponding));
        g1Var.B0(SentryLevel.ERROR);
        lf1Var.B(g1Var, od1.e(new a(zEquals)));
    }
}
