package com.umeng.analytics.pro;

import android.content.Context;
import defpackage.nh1;

/* JADX INFO: loaded from: classes5.dex */
public class bp implements be {
    @Override // com.umeng.analytics.pro.be
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        boolean zA = nh1.a(context);
        bs.a("getOAID", "isSupported", Boolean.valueOf(zA));
        if (zA) {
            return nh1.b(context);
        }
        return null;
    }
}
