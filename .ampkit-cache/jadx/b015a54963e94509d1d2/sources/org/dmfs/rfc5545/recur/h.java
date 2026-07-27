package org.dmfs.rfc5545.recur;

import defpackage.kp3;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f25000a;

    public h(RecurrenceRule recurrenceRule) {
        this.f25000a = kp3.a(recurrenceRule.d(RecurrenceRule.Part.BYHOUR));
    }
}
