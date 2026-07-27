package org.dmfs.rfc5545.recur;

/* JADX INFO: loaded from: classes4.dex */
final class h0 extends f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e0 f25001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f25002c;
    private final e0 d;
    private final boolean e;

    public h0(RecurrenceRule recurrenceRule, f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar) {
        super(f0Var);
        this.f25001b = null;
        this.f25002c = new e0();
        this.d = new e0();
        this.e = recurrenceRule.f() == Freq.YEARLY;
    }
}
