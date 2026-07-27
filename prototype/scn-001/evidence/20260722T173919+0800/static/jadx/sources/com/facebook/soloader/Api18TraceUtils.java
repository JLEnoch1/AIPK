package com.facebook.soloader;

import android.annotation.TargetApi;
import android.os.Trace;
import defpackage.ek0;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(18)
@ek0
class Api18TraceUtils {
    Api18TraceUtils() {
    }

    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }
}
