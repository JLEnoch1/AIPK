package io.sentry;

import defpackage.jd1;
import defpackage.lh3;
import defpackage.od1;
import defpackage.qf3;
import defpackage.xp0;
import defpackage.yp0;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.hints.EventDropReason;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements yp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Long> f22633a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryOptions f22634b;

    public d(SentryOptions sentryOptions) {
        this.f22634b = sentryOptions;
    }

    @Override // defpackage.yp0
    public g1 b(g1 g1Var, jd1 jd1Var) {
        qf3 qf3VarW0;
        String type;
        Long lJ;
        if (!od1.h(jd1Var, UncaughtExceptionHandlerIntegration.a.class) || (qf3VarW0 = g1Var.w0()) == null || (type = qf3VarW0.getType()) == null || (lJ = qf3VarW0.j()) == null) {
            return g1Var;
        }
        Long l = this.f22633a.get(type);
        if (l == null || l.equals(lJ)) {
            this.f22633a.put(type, lJ);
            return g1Var;
        }
        this.f22634b.getLogger().c(SentryLevel.INFO, "Event %s has been dropped due to multi-threaded deduplication", g1Var.G());
        od1.r(jd1Var, EventDropReason.MULTITHREADED_DEDUPLICATION);
        return null;
    }

    @Override // defpackage.yp0
    public /* synthetic */ lh3 d(lh3 lh3Var, jd1 jd1Var) {
        return xp0.a(this, lh3Var, jd1Var);
    }

    @Override // defpackage.yp0
    public /* synthetic */ SentryReplayEvent g(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        return xp0.b(this, sentryReplayEvent, jd1Var);
    }
}
