package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
class aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static int f19289a;

    public static ar a(Context context) {
        if (av.m231a(context)) {
            f19289a = 1;
            return new av(context);
        }
        if (ap.m226a(context)) {
            f19289a = 2;
            return new ap(context);
        }
        if (ay.a(context)) {
            f19289a = 4;
            return new ay(context);
        }
        if (bc.a(context)) {
            f19289a = 5;
            return new bc(context);
        }
        if (au.a(context)) {
            f19289a = 3;
            return new as(context);
        }
        f19289a = 0;
        return new bb();
    }
}
