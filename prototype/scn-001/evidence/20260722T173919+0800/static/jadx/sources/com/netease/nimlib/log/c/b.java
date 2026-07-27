package com.netease.nimlib.log.c;

import android.util.Log;
import com.baidu.mapapi.http.HttpClient;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f15388c;
    private static String d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final DateFormat f15386a = new SimpleDateFormat("MM-dd HH:mm:ss.SSS zzz", Locale.ENGLISH);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Date f15387b = new Date();
    private static final DateFormat e = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());

    static String a(long j) {
        if (j == f15388c) {
            return d;
        }
        Date date = f15387b;
        date.setTime(j);
        f15388c = j;
        String str = f15386a.format(date);
        d = str;
        return str;
    }

    static String a(String str, String str2, String str3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(": ");
        sb.append(str);
        sb.append(": ");
        sb.append(str3);
        sb.append(HttpClient.NEWLINE);
        if (th != null) {
            sb.append(Log.getStackTraceString(th));
            sb.append(HttpClient.NEWLINE);
        }
        return sb.toString();
    }
}
