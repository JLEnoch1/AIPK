package org.dmfs.rfc5545.recur;

import defpackage.kp3;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class a0 extends ByExpander {
    private final int[] h;

    public a0(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar, long j) {
        super(f0Var, aVar, j);
        this.h = kp3.b(recurrenceRule.d(RecurrenceRule.Part.BYYEARDAY));
    }
}
