package io.sentry;

import defpackage.gf2;
import defpackage.gf3;
import defpackage.ig1;
import defpackage.jd1;
import defpackage.lg1;
import defpackage.mg3;
import defpackage.ug3;
import io.sentry.protocol.TransactionNameSource;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements lg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x f22805a = new x();

    private x() {
    }

    public static x q() {
        return f22805a;
    }

    @Override // defpackage.ig1
    public ig1 a(String str, String str2, gf3 gf3Var, Instrumenter instrumenter) {
        return gf2.q();
    }

    @Override // defpackage.ig1
    public void b(SpanStatus spanStatus, gf3 gf3Var) {
    }

    @Override // defpackage.ig1
    public boolean c(gf3 gf3Var) {
        return false;
    }

    @Override // defpackage.lg1
    public mg3 d() {
        return mg3.f24224b;
    }

    @Override // defpackage.ig1
    public void e(String str, Number number) {
    }

    @Override // defpackage.lg1
    public TransactionNameSource f() {
        return TransactionNameSource.CUSTOM;
    }

    @Override // defpackage.ig1
    public void finish() {
    }

    @Override // defpackage.lg1
    public void g(SpanStatus spanStatus, boolean z, jd1 jd1Var) {
    }

    @Override // defpackage.ig1
    public String getDescription() {
        return null;
    }

    @Override // defpackage.lg1
    public String getName() {
        return "";
    }

    @Override // defpackage.ig1
    public SpanStatus getStatus() {
        return null;
    }

    @Override // defpackage.ig1
    public t1 h() {
        return new t1(mg3.f24224b, "");
    }

    @Override // defpackage.ig1
    public void i(String str, Object obj) {
    }

    @Override // defpackage.ig1
    public boolean isFinished() {
        return true;
    }

    @Override // defpackage.ig1
    public void j(SpanStatus spanStatus) {
    }

    @Override // defpackage.ig1
    public void k(String str, Number number, MeasurementUnit measurementUnit) {
    }

    @Override // defpackage.lg1
    public o1 l() {
        return null;
    }

    @Override // defpackage.lg1
    public void m() {
    }

    @Override // defpackage.ig1
    public p1 n() {
        return new p1(mg3.f24224b, r1.f22766b, "op", null, null);
    }

    @Override // defpackage.ig1
    public gf3 o() {
        return new ug3();
    }

    @Override // defpackage.ig1
    public gf3 p() {
        return new ug3();
    }

    @Override // defpackage.ig1
    public void setDescription(String str) {
    }
}
