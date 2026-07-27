package io.sentry;

import defpackage.jd1;
import defpackage.lh3;
import defpackage.xp0;
import defpackage.yp0;

/* JADX INFO: loaded from: classes5.dex */
final class i1 implements yp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22671b;

    public i1(String str, String str2) {
        this.f22670a = str;
        this.f22671b = str2;
    }

    private <T extends l0> T a(T t) {
        if (t.C().getRuntime() == null) {
            t.C().setRuntime(new io.sentry.protocol.h());
        }
        io.sentry.protocol.h runtime = t.C().getRuntime();
        if (runtime != null && runtime.d() == null && runtime.e() == null) {
            runtime.f(this.f22671b);
            runtime.h(this.f22670a);
        }
        return t;
    }

    @Override // defpackage.yp0
    public g1 b(g1 g1Var, jd1 jd1Var) {
        return (g1) a(g1Var);
    }

    @Override // defpackage.yp0
    public lh3 d(lh3 lh3Var, jd1 jd1Var) {
        return (lh3) a(lh3Var);
    }

    @Override // defpackage.yp0
    public /* synthetic */ SentryReplayEvent g(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        return xp0.b(this, sentryReplayEvent, jd1Var);
    }

    public i1() {
        this(System.getProperty("java.version"), System.getProperty("java.vendor"));
    }
}
