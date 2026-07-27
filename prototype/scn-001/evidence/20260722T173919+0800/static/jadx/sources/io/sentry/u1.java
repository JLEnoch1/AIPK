package io.sentry;

import defpackage.ch3;
import defpackage.ob3;
import defpackage.oy3;
import defpackage.tl2;
import io.sentry.util.Random;

/* JADX INFO: loaded from: classes5.dex */
final class u1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Double f22794c = Double.valueOf(1.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Random f22796b;

    public u1(SentryOptions sentryOptions) {
        this((SentryOptions) tl2.c(sentryOptions, "options are required"), null);
    }

    private Random a() {
        Random random = this.f22796b;
        return random == null ? ch3.a() : random;
    }

    private boolean c(Double d) {
        return d.doubleValue() >= a().nextDouble();
    }

    oy3 b(ob3 ob3Var) {
        oy3 oy3VarG = ob3Var.a().g();
        if (oy3VarG != null) {
            return oy3VarG;
        }
        this.f22795a.getProfilesSampler();
        Double profilesSampleRate = this.f22795a.getProfilesSampleRate();
        Boolean boolValueOf = Boolean.valueOf(profilesSampleRate != null && c(profilesSampleRate));
        this.f22795a.getTracesSampler();
        oy3 oy3VarU = ob3Var.a().u();
        if (oy3VarU != null) {
            return oy3VarU;
        }
        Double tracesSampleRate = this.f22795a.getTracesSampleRate();
        Double d = Boolean.TRUE.equals(this.f22795a.getEnableTracing()) ? f22794c : null;
        if (tracesSampleRate == null) {
            tracesSampleRate = d;
        }
        Double dValueOf = tracesSampleRate == null ? null : Double.valueOf(tracesSampleRate.doubleValue() / Double.valueOf(Math.pow(2.0d, this.f22795a.getBackpressureMonitor().a())).doubleValue());
        if (dValueOf != null) {
            return new oy3(Boolean.valueOf(c(dValueOf)), dValueOf, boolValueOf, profilesSampleRate);
        }
        Boolean bool = Boolean.FALSE;
        return new oy3(bool, null, bool, null);
    }

    u1(SentryOptions sentryOptions, Random random) {
        this.f22795a = sentryOptions;
        this.f22796b = random;
    }
}
