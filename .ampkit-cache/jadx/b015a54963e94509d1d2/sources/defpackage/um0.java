package defpackage;

import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes5.dex */
class um0 {
    public static final long a(long j, DurationUnit durationUnit, DurationUnit durationUnit2) {
        pn1.f(durationUnit, "sourceUnit");
        pn1.f(durationUnit2, "targetUnit");
        return durationUnit2.getTimeUnit$kotlin_stdlib().convert(j, durationUnit.getTimeUnit$kotlin_stdlib());
    }
}
