package com.builttoroam.flutter_device_calendar;

import com.builttoroam.flutter_device_calendar.models.Availability;
import defpackage.br1;
import defpackage.lr1;
import defpackage.qr1;
import defpackage.sr1;
import defpackage.zq1;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class AvailabilitySerializer implements sr1<Availability> {
    @Override // defpackage.sr1
    public zq1 serialize(Availability availability, Type type, qr1 qr1Var) {
        return availability != null ? new lr1(availability.name()) : new br1();
    }
}
