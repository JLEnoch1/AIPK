package org.dmfs.rfc5545.recur;

import java.util.List;
import org.dmfs.rfc5545.recur.ByExpander;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByExpander.Scope f24989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f24991c;
    final org.dmfs.rfc5545.calendarmetrics.a d;

    public a(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar) {
        this.d = aVar;
        List<RecurrenceRule.l> listC = recurrenceRule.c();
        boolean zJ = recurrenceRule.j(RecurrenceRule.Part.BYMONTH);
        Freq freqF = recurrenceRule.f();
        this.f24989a = (recurrenceRule.j(RecurrenceRule.Part.BYWEEKNO) || freqF == Freq.WEEKLY) ? (zJ || freqF == Freq.MONTHLY) ? ByExpander.Scope.WEEKLY_AND_MONTHLY : ByExpander.Scope.WEEKLY : (zJ || freqF == Freq.MONTHLY) ? ByExpander.Scope.MONTHLY : ByExpander.Scope.YEARLY;
        this.f24991c = new int[listC.size()];
        boolean z = false;
        int i = 0;
        for (RecurrenceRule.l lVar : listC) {
            int i2 = lVar.f24987a;
            if (i2 != 0) {
                z = true;
            }
            this.f24991c[i] = a(i2, lVar.f24988b.ordinal());
            i++;
        }
        this.f24990b = z;
    }

    private static int a(int i, int i2) {
        return (i << 8) + i2;
    }
}
