package com.xiaomi.push.service;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f19753a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f1043a = "";

    public static String a() {
        if (TextUtils.isEmpty(f1043a)) {
            f1043a = com.xiaomi.push.bm.a(4);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f1043a);
        long j = f19753a;
        f19753a = 1 + j;
        sb.append(j);
        return sb.toString();
    }
}
