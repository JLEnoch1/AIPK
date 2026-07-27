package defpackage;

import io.sentry.SentryReplayEvent;
import io.sentry.Session;
import io.sentry.a0;
import io.sentry.g1;
import io.sentry.o;
import io.sentry.t1;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public interface fg1 {
    void a(Session session, jd1 jd1Var);

    mg3 b(g1 g1Var, o oVar, jd1 jd1Var);

    @ApiStatus.Internal
    mg3 c(lh3 lh3Var, t1 t1Var, o oVar, jd1 jd1Var, a0 a0Var);

    mg3 d(SentryReplayEvent sentryReplayEvent, o oVar, jd1 jd1Var);

    @ApiStatus.Internal
    boolean k();

    void l(boolean z);

    @ApiStatus.Internal
    c43 n();

    void o(long j);

    mg3 u(if3 if3Var, jd1 jd1Var);
}
