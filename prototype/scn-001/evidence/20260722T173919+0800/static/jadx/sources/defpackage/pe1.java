package defpackage;

import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.a0;
import io.sentry.c;
import io.sentry.g1;
import io.sentry.j0;
import io.sentry.t1;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class pe1 implements lf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final pe1 f25225a = new pe1();

    private pe1() {
    }

    public static pe1 g() {
        return f25225a;
    }

    @Override // defpackage.lf1
    public /* synthetic */ mg3 A(lh3 lh3Var, t1 t1Var, jd1 jd1Var) {
        return kf1.b(this, lh3Var, t1Var, jd1Var);
    }

    @Override // defpackage.lf1
    public mg3 B(g1 g1Var, jd1 jd1Var) {
        return j0.h(g1Var, jd1Var);
    }

    @Override // defpackage.lf1
    public mg3 C(lh3 lh3Var, t1 t1Var, jd1 jd1Var, a0 a0Var) {
        return j0.o().C(lh3Var, t1Var, jd1Var, a0Var);
    }

    @Override // defpackage.lf1
    public /* synthetic */ mg3 D(if3 if3Var) {
        return kf1.a(this, if3Var);
    }

    @Override // defpackage.lf1
    public void a(String str) {
        j0.A(str);
    }

    @Override // defpackage.lf1
    public void b(String str) {
        j0.B(str);
    }

    @Override // defpackage.lf1
    public void c(String str, String str2) {
        j0.E(str, str2);
    }

    @Override // defpackage.lf1
    public void d(String str, String str2) {
        j0.D(str, str2);
    }

    @Override // defpackage.lf1
    public void e(y44 y44Var) {
        j0.F(y44Var);
    }

    public void f() {
        j0.j();
    }

    @Override // defpackage.lf1
    public SentryOptions getOptions() {
        return j0.o().getOptions();
    }

    @Override // defpackage.lf1
    public boolean isEnabled() {
        return j0.t();
    }

    @Override // defpackage.lf1
    public boolean k() {
        return j0.u();
    }

    @Override // defpackage.lf1
    public void l(boolean z) {
        j0.j();
    }

    @Override // defpackage.lf1
    @ApiStatus.Internal
    public c43 n() {
        return j0.o().n();
    }

    @Override // defpackage.lf1
    public void o(long j) {
        j0.n(j);
    }

    @Override // defpackage.lf1
    public void p() {
        j0.i();
    }

    @Override // defpackage.lf1
    @ApiStatus.Internal
    public lg1 q() {
        return j0.o().q();
    }

    @Override // defpackage.lf1
    public void r(c cVar) {
        t(cVar, new jd1());
    }

    @Override // defpackage.lf1
    public void s() {
        j0.l();
    }

    @Override // defpackage.lf1
    public void t(c cVar, jd1 jd1Var) {
        j0.f(cVar, jd1Var);
    }

    @Override // defpackage.lf1
    @ApiStatus.Internal
    public mg3 u(if3 if3Var, jd1 jd1Var) {
        return j0.o().u(if3Var, jd1Var);
    }

    @Override // defpackage.lf1
    public void v() {
        j0.G();
    }

    @Override // defpackage.lf1
    public void w(Throwable th, ig1 ig1Var, String str) {
        j0.o().w(th, ig1Var, str);
    }

    @Override // defpackage.lf1
    public void x(xc3 xc3Var) {
        j0.k(xc3Var);
    }

    @Override // defpackage.lf1
    public lg1 y(qz3 qz3Var, uz3 uz3Var) {
        return j0.H(qz3Var, uz3Var);
    }

    @Override // defpackage.lf1
    public mg3 z(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        return j0.o().z(sentryReplayEvent, jd1Var);
    }

    @Override // defpackage.lf1
    public lf1 clone() {
        return j0.o().clone();
    }
}
