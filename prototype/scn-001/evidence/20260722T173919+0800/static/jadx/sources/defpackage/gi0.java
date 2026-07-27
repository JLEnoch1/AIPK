package defpackage;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class gi0 implements mf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f21571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mf1 f21572b;

    public gi0(SentryOptions sentryOptions, mf1 mf1Var) {
        this.f21571a = (SentryOptions) tl2.c(sentryOptions, "SentryOptions is required.");
        this.f21572b = mf1Var;
    }

    @Override // defpackage.mf1
    public void a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
        if (this.f21572b == null || !d(sentryLevel)) {
            return;
        }
        this.f21572b.a(sentryLevel, th, str, objArr);
    }

    @Override // defpackage.mf1
    public void b(SentryLevel sentryLevel, String str, Throwable th) {
        if (this.f21572b == null || !d(sentryLevel)) {
            return;
        }
        this.f21572b.b(sentryLevel, str, th);
    }

    @Override // defpackage.mf1
    public void c(SentryLevel sentryLevel, String str, Object... objArr) {
        if (this.f21572b == null || !d(sentryLevel)) {
            return;
        }
        this.f21572b.c(sentryLevel, str, objArr);
    }

    @Override // defpackage.mf1
    public boolean d(SentryLevel sentryLevel) {
        return sentryLevel != null && this.f21571a.isDebug() && sentryLevel.ordinal() >= this.f21571a.getDiagnosticLevel().ordinal();
    }
}
