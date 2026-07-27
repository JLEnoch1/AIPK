package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final o f5342c = new o(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f5343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f5344b;

    private o(Long l6, TimeZone timeZone) {
        this.f5343a = l6;
        this.f5344b = timeZone;
    }

    static o c() {
        return f5342c;
    }

    Calendar a() {
        return b(this.f5344b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l6 = this.f5343a;
        if (l6 != null) {
            calendar.setTimeInMillis(l6.longValue());
        }
        return calendar;
    }
}
