package com.huawei.updatesdk.b.h;

import android.content.Context;
import android.content.res.Resources;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f12846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Resources f12847b;

    public static int a(Context context, String str) {
        return a(context, str, "id");
    }

    private static int a(Context context, String str, String str2) {
        if (f12847b == null) {
            f12847b = context.getResources();
        }
        return f12847b.getIdentifier(str, str2, a(context));
    }

    private static String a(Context context) {
        if (f12846a == null) {
            f12846a = context.getPackageName();
        }
        return f12846a;
    }

    public static int b(Context context, String str) {
        return a(context, str, ResIdentify.RES_TYPE_LAYOUT);
    }

    public static int c(Context context, String str) {
        return a(context, str, ResIdentify.RES_TYPE_STRING);
    }

    public static String d(Context context, String str) {
        try {
            return context.getResources().getString(a(context, str, ResIdentify.RES_TYPE_STRING));
        } catch (Resources.NotFoundException unused) {
            com.huawei.updatesdk.a.a.a.a("UpdateSDK", "recource get error name: " + str);
            return "";
        }
    }
}
