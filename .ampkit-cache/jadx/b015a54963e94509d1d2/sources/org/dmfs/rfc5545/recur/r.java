package org.dmfs.rfc5545.recur;

import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class r extends f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.dmfs.rfc5545.calendarmetrics.a f25012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecurrenceRule.Skip f25013c;
    private e0 d;
    private final e0 e;

    public r(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar, long j) {
        super(f0Var);
        this.d = null;
        this.e = new e0();
        this.f25012b = aVar;
        this.f25013c = recurrenceRule.h();
    }
}
