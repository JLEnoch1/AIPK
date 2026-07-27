package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes5.dex */
public class cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f19344a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static SimpleDateFormat f331a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f331a = simpleDateFormat;
        f19344a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static hj a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        hj hjVar = new hj();
        hjVar.d("category_push_stat");
        hjVar.a("push_sdk_stat_channel");
        hjVar.a(1L);
        hjVar.b(str);
        hjVar.a(true);
        hjVar.b(System.currentTimeMillis());
        hjVar.g(bu.a(context).m271a());
        hjVar.e("com.xiaomi.xmsf");
        hjVar.f("");
        hjVar.c("push_stat");
        return hjVar;
    }
}
