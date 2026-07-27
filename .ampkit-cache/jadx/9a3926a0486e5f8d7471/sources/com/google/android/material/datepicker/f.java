package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
abstract class f {
    static String a(long j6) {
        return b(j6, Locale.getDefault());
    }

    static String b(long j6, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? s.b(locale).format(new Date(j6)) : s.f(locale).format(new Date(j6));
    }

    static String c(Context context, long j6) {
        return DateUtils.formatDateTime(context, j6 - ((long) TimeZone.getDefault().getOffset(j6)), 36);
    }

    static String d(long j6) {
        return e(j6, Locale.getDefault());
    }

    static String e(long j6, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? s.m(locale).format(new Date(j6)) : s.f(locale).format(new Date(j6));
    }
}
