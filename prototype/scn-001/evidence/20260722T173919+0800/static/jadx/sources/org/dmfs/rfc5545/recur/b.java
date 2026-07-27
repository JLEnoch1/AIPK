package org.dmfs.rfc5545.recur;

import java.util.List;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class b extends ByExpander {
    private final int[] h;

    public b(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar, long j) {
        super(f0Var, aVar, j);
        List<RecurrenceRule.l> listC = recurrenceRule.c();
        this.h = new int[listC.size()];
        int size = listC.size();
        for (int i = 0; i < size; i++) {
            RecurrenceRule.l lVar = listC.get(i);
            this.h[i] = a(lVar.f24987a, lVar.f24988b.ordinal());
        }
    }

    private static int a(int i, int i2) {
        return (i << 8) + i2;
    }
}
