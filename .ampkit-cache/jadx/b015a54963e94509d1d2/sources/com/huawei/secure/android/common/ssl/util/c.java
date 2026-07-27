package com.huawei.secure.android.common.ssl.util;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f12692a;

    public static Context a() {
        return f12692a;
    }

    public static void a(Context context) {
        if (context == null || f12692a != null) {
            return;
        }
        f12692a = context.getApplicationContext();
    }
}
