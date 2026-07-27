package com.beizi.ad;

import android.content.Context;
import androidx.annotation.RequiresPermission;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static g f6306a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f6307b = false;

    @RequiresPermission("android.permission.INTERNET")
    public static void a(Context context, String str, g gVar) {
        f6306a = gVar;
        com.beizi.ad.internal.h.a().a(context, str);
    }

    public static boolean b() {
        return f6307b;
    }

    public static String c(String str) {
        return com.beizi.ad.internal.h.a().b(str);
    }

    public static void b(String str) {
        com.beizi.ad.internal.h.a().e = str;
    }

    public static g a() {
        return f6306a;
    }

    public static void a(boolean z) {
        f6307b = z;
    }

    public static void a(String str) {
        com.beizi.ad.internal.h.a().a(str);
    }

    public static void a(List<String> list) {
        com.beizi.ad.internal.h.a().a(list);
    }
}
