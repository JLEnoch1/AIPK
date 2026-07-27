package org.dmfs.rfc5545.recur;

import defpackage.kp3;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f25017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.dmfs.rfc5545.calendarmetrics.a f25018b;

    public v(RecurrenceRule recurrenceRule, org.dmfs.rfc5545.calendarmetrics.a aVar) {
        this.f25018b = aVar;
        this.f25017a = kp3.b(recurrenceRule.d(RecurrenceRule.Part.BYWEEKNO));
    }
}
