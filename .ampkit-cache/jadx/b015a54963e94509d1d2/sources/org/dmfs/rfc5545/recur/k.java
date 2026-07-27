package org.dmfs.rfc5545.recur;

import defpackage.kp3;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f25006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.dmfs.rfc5545.calendarmetrics.a f25007b;

    public k(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar) {
        this.f25007b = aVar;
        this.f25006a = kp3.a(recurrenceRule.d(RecurrenceRule.Part.BYMONTHDAY));
    }
}
