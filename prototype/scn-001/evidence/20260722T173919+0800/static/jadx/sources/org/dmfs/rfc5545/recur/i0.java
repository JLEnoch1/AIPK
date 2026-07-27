package org.dmfs.rfc5545.recur;

import defpackage.kp3;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class i0 implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f25003a;

    public i0(RecurrenceRule recurrenceRule) {
        this.f25003a = kp3.a(recurrenceRule.d(RecurrenceRule.Part.BYMONTH));
    }
}
