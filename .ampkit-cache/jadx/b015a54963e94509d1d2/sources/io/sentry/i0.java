package io.sentry;

import defpackage.lf1;
import defpackage.mf1;
import defpackage.ne3;
import defpackage.oe3;
import defpackage.pe3;
import defpackage.tl2;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class i0 implements pe3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oe3 f22669a;

    public i0(oe3 oe3Var) {
        this.f22669a = (oe3) tl2.c(oe3Var, "SendFireAndForgetDirPath is required");
    }

    @Override // defpackage.pe3
    public ne3 a(lf1 lf1Var, SentryOptions sentryOptions) {
        tl2.c(lf1Var, "Hub is required");
        tl2.c(sentryOptions, "SentryOptions is required");
        String strA = this.f22669a.a();
        if (strA != null && b(strA, sentryOptions.getLogger())) {
            return c(new y(lf1Var, sentryOptions.getEnvelopeReader(), sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis(), sentryOptions.getMaxQueueSize()), strA, sentryOptions.getLogger());
        }
        sentryOptions.getLogger().c(SentryLevel.ERROR, "No outbox dir path is defined in options.", new Object[0]);
        return null;
    }

    @Override // defpackage.pe3
    public /* synthetic */ boolean b(String str, mf1 mf1Var) {
        return g0.a(this, str, mf1Var);
    }

    public /* synthetic */ ne3 c(f fVar, String str, mf1 mf1Var) {
        return g0.b(this, fVar, str, mf1Var);
    }
}
