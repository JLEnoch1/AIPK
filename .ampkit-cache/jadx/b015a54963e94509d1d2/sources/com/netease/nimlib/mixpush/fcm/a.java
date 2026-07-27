package com.netease.nimlib.mixpush.fcm;

import android.content.Context;
import com.netease.nimlib.c;
import com.netease.nimlib.log.b;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f15444a = -1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x002a A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:10:0x000f, B:19:0x0027, B:20:0x002a, B:21:0x002e), top: B:28:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002e A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:10:0x000f, B:19:0x0027, B:20:0x002a, B:21:0x002e), top: B:28:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a() {
        int i = f15444a;
        if (i >= 0) {
            return i;
        }
        Context contextB = c.b();
        if (contextB == null) {
            return f15444a;
        }
        try {
            int iG = com.google.android.gms.common.a.m().g(contextB);
            if (iG == 0) {
                f15444a = 2;
            } else if (iG == 9) {
                f15444a = 1;
            } else if (iG != 18 && iG != 2) {
                if (iG != 3) {
                    f15444a = 0;
                }
            }
        } catch (Throwable th) {
            f15444a = 0;
            b.l("check Google Play Service exception = " + th);
        }
        b.l("check Google Play Service status = " + f15444a);
        return f15444a;
    }
}
