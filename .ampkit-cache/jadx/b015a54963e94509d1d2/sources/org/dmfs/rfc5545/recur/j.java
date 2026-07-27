package org.dmfs.rfc5545.recur;

import defpackage.kp3;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f25004a;

    public j(RecurrenceRule recurrenceRule) {
        this.f25004a = kp3.a(recurrenceRule.d(RecurrenceRule.Part.BYMINUTE));
    }
}
