package com.netease.nimlib.mixpush.fcm;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f15444a = -1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x002a A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:10:0x000f, B:19:0x0027, B:20:0x002a, B:21:0x002e), top: B:28:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002e A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:10:0x000f, B:19:0x0027, B:20:0x002a, B:21:0x002e), top: B:28:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a() {
        /*
            int r0 = com.netease.nimlib.mixpush.fcm.a.f15444a
            if (r0 < 0) goto L5
            return r0
        L5:
            android.content.Context r0 = com.netease.nimlib.c.b()
            if (r0 != 0) goto Le
            int r0 = com.netease.nimlib.mixpush.fcm.a.f15444a
            return r0
        Le:
            r1 = 0
            com.google.android.gms.common.a r2 = com.google.android.gms.common.a.m()     // Catch: java.lang.Throwable -> L31
            int r0 = r2.g(r0)     // Catch: java.lang.Throwable -> L31
            r2 = 2
            if (r0 == 0) goto L2e
            r3 = 9
            if (r0 == r3) goto L2a
            r3 = 18
            if (r0 == r3) goto L2e
            if (r0 == r2) goto L2e
            r2 = 3
            if (r0 == r2) goto L2a
            com.netease.nimlib.mixpush.fcm.a.f15444a = r1     // Catch: java.lang.Throwable -> L31
            goto L48
        L2a:
            r0 = 1
            com.netease.nimlib.mixpush.fcm.a.f15444a = r0     // Catch: java.lang.Throwable -> L31
            goto L48
        L2e:
            com.netease.nimlib.mixpush.fcm.a.f15444a = r2     // Catch: java.lang.Throwable -> L31
            goto L48
        L31:
            r0 = move-exception
            com.netease.nimlib.mixpush.fcm.a.f15444a = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "check Google Play Service exception = "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.netease.nimlib.log.b.l(r0)
        L48:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "check Google Play Service status = "
            r0.append(r1)
            int r1 = com.netease.nimlib.mixpush.fcm.a.f15444a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.netease.nimlib.log.b.l(r0)
            int r0 = com.netease.nimlib.mixpush.fcm.a.f15444a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.mixpush.fcm.a.a():int");
    }
}
