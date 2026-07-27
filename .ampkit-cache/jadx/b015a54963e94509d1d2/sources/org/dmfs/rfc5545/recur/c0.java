package org.dmfs.rfc5545.recur;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends ByExpander {
    private final Freq h;
    private final int i;
    private final e0 j;
    private final org.dmfs.rfc5545.calendarmetrics.a k;
    private long l;

    public c0(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar, long j) {
        super(null, aVar, j);
        this.j = new e0(1);
        this.h = recurrenceRule.f();
        this.i = recurrenceRule.g();
        this.k = aVar;
        this.l = j;
    }
}
