package com.icinfo.hxcertcore.utils;

import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes4.dex */
public class TimeUtils {
    public static String a() {
        return new SimpleDateFormat("yyyy-MM-dd").format(Long.valueOf(System.currentTimeMillis()));
    }
}
