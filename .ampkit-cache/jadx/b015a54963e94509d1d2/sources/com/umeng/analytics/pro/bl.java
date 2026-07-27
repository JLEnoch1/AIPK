package com.umeng.analytics.pro;

import android.content.Context;
import defpackage.kn2;

/* JADX INFO: loaded from: classes5.dex */
class bl implements be {
    bl() {
    }

    @Override // com.umeng.analytics.pro.be
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        boolean zA = kn2.a();
        bs.a("getOAID", "isSupported", Boolean.valueOf(zA));
        if (zA) {
            return kn2.b(context);
        }
        return null;
    }
}
