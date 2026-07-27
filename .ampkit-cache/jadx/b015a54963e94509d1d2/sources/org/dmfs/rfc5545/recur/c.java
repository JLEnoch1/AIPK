package org.dmfs.rfc5545.recur;

import defpackage.kp3;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class c extends ByExpander {
    private final int h;
    private final int[] i;

    public c(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar, long j) {
        super(f0Var, aVar, j);
        int iOrdinal = 0;
        for (RecurrenceRule.l lVar : recurrenceRule.c()) {
            if (lVar.f24987a == 0) {
                iOrdinal |= 1 << lVar.f24988b.ordinal();
            }
        }
        this.h = iOrdinal;
        RecurrenceRule.Part part = RecurrenceRule.Part.BYMONTH;
        if (recurrenceRule.j(part)) {
            this.i = kp3.a(recurrenceRule.d(part));
        } else {
            this.i = null;
        }
    }
}
