package com.umeng.analytics.pro;

import android.content.Context;
import defpackage.oh1;

/* JADX INFO: loaded from: classes5.dex */
class bq implements be {
    bq() {
    }

    @Override // com.umeng.analytics.pro.be
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        boolean zB = oh1.b();
        bs.a("getOAID", "isSupported", Boolean.valueOf(zB));
        if (zB) {
            return oh1.c(context);
        }
        return null;
    }
}
