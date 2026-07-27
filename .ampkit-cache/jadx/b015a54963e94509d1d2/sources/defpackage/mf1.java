package defpackage;

import io.sentry.SentryLevel;

/* JADX INFO: loaded from: classes5.dex */
public interface mf1 {
    void a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr);

    void b(SentryLevel sentryLevel, String str, Throwable th);

    void c(SentryLevel sentryLevel, String str, Object... objArr);

    boolean d(SentryLevel sentryLevel);
}
