package com.beizi.ad.lance.a;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    public static String a(Context context) {
        String strB;
        if (context == null) {
            return "";
        }
        String strD = com.beizi.ad.f.a() != null ? com.beizi.ad.f.a().d() : null;
        return !TextUtils.isEmpty(strD) ? strD : ((com.beizi.ad.f.a() == null || (!com.beizi.ad.f.b() && com.beizi.ad.f.a().c())) && (strB = com.beizi.ad.internal.h.m.b(context, "__OAID__")) != null) ? strB : "";
    }

    public static String b(Context context) {
        String strB;
        return context == null ? "" : ((com.beizi.ad.f.a() == null || (!com.beizi.ad.f.b() && com.beizi.ad.f.a().c())) && (strB = com.beizi.ad.internal.h.m.b(context, "__HONOROAID__")) != null) ? strB : "";
    }
}
