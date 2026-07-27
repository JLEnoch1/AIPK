package defpackage;

import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.a0;
import io.sentry.c;
import io.sentry.g1;
import io.sentry.t1;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public interface lf1 {
    @ApiStatus.Internal
    mg3 A(lh3 lh3Var, t1 t1Var, jd1 jd1Var);

    mg3 B(g1 g1Var, jd1 jd1Var);

    @ApiStatus.Internal
    mg3 C(lh3 lh3Var, t1 t1Var, jd1 jd1Var, a0 a0Var);

    mg3 D(if3 if3Var);

    void a(String str);

    void b(String str);

    void c(String str, String str2);

    /* JADX INFO: renamed from: clone */
    lf1 mo786clone();

    void d(String str, String str2);

    void e(y44 y44Var);

    SentryOptions getOptions();

    boolean isEnabled();

    boolean k();

    void l(boolean z);

    @ApiStatus.Internal
    c43 n();

    void o(long j);

    void p();

    @ApiStatus.Internal
    lg1 q();

    void r(c cVar);

    void s();

    void t(c cVar, jd1 jd1Var);

    mg3 u(if3 if3Var, jd1 jd1Var);

    void v();

    @ApiStatus.Internal
    void w(Throwable th, ig1 ig1Var, String str);

    void x(xc3 xc3Var);

    lg1 y(qz3 qz3Var, uz3 uz3Var);

    mg3 z(SentryReplayEvent sentryReplayEvent, jd1 jd1Var);
}
