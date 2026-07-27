package org.dmfs.rfc5545.recur;

import defpackage.kp3;
import defpackage.sl1;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class y extends ByExpander {
    private final int[] h;
    private final int i;

    public y(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar, long j) {
        super(f0Var, aVar, j);
        this.h = kp3.b(recurrenceRule.d(RecurrenceRule.Part.BYWEEKNO));
        this.i = aVar.c(sl1.p(j), sl1.e(j), sl1.a(j));
    }
}
