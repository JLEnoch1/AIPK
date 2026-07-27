package org.dmfs.rfc5545.recur;

import defpackage.z80;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
final class j0 extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f25005b;

    public j0(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar, TimeZone timeZone) {
        super(f0Var);
        z80 z80VarI = recurrenceRule.i();
        this.f25005b = (z80VarI.e() ? z80VarI : z80VarI.j(timeZone)).b();
    }
}
