package org.dmfs.rfc5545.recur;

/* JADX INFO: loaded from: classes4.dex */
abstract class ByExpander extends f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f24975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e0 f24976c;
    private final e0 d;
    final org.dmfs.rfc5545.calendarmetrics.a e;
    private final f[] f;
    int g;

    protected enum Scope {
        WEEKLY,
        MONTHLY,
        WEEKLY_AND_MONTHLY,
        YEARLY
    }

    public ByExpander(f0 f0Var, org.dmfs.rfc5545.calendarmetrics.a aVar, long j) {
        super(f0Var);
        this.f24976c = null;
        this.d = new e0();
        this.f = new f[8];
        this.g = 0;
        this.f24975b = j;
        this.e = aVar;
    }
}
