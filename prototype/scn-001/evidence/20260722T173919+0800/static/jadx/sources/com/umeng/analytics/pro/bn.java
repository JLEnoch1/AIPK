package com.umeng.analytics.pro;

import android.content.Context;
import defpackage.in2;

/* JADX INFO: loaded from: classes5.dex */
public class bn implements be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18297a = false;

    @Override // com.umeng.analytics.pro.be
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f18297a) {
            in2.a(context);
            this.f18297a = true;
        }
        boolean zB = in2.b();
        bs.a("getOAID", "isSupported", Boolean.valueOf(zB));
        if (zB) {
            return in2.c(context);
        }
        return null;
    }
}
