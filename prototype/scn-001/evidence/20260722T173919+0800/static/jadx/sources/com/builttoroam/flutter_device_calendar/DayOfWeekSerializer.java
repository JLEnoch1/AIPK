package com.builttoroam.flutter_device_calendar;

import com.builttoroam.flutter_device_calendar.common.DayOfWeek;
import defpackage.br1;
import defpackage.lr1;
import defpackage.qr1;
import defpackage.sr1;
import defpackage.zq1;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class DayOfWeekSerializer implements sr1<DayOfWeek> {
    @Override // defpackage.sr1
    public zq1 serialize(DayOfWeek dayOfWeek, Type type, qr1 qr1Var) {
        return dayOfWeek != null ? new lr1(Integer.valueOf(dayOfWeek.ordinal())) : new br1();
    }
}
