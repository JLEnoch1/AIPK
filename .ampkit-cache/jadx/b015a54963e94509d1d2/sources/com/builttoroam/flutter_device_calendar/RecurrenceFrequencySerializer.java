package com.builttoroam.flutter_device_calendar;

import com.builttoroam.flutter_device_calendar.common.RecurrenceFrequency;
import defpackage.br1;
import defpackage.lr1;
import defpackage.qr1;
import defpackage.sr1;
import defpackage.zq1;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class RecurrenceFrequencySerializer implements sr1<RecurrenceFrequency> {
    @Override // defpackage.sr1
    public zq1 serialize(RecurrenceFrequency recurrenceFrequency, Type type, qr1 qr1Var) {
        return recurrenceFrequency != null ? new lr1(Integer.valueOf(recurrenceFrequency.ordinal())) : new br1();
    }
}
