package org.dmfs.rfc5545.recur;

import defpackage.kp3;
import org.dmfs.rfc5545.recur.RecurrenceRule;

/* JADX INFO: loaded from: classes4.dex */
final class u extends f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f25015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f25016c;
    private final long d;

    public u(RecurrenceRule recurrenceRule, f0 f0Var, long j) {
        super(f0Var);
        this.f25016c = new e0();
        this.f25015b = kp3.b(recurrenceRule.d(RecurrenceRule.Part.BYSETPOS));
        this.d = j - 1;
    }
}
