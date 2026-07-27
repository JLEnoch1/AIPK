package com.xiaomi.push;

import android.util.Log;
import com.xiaomi.push.fe;

/* JADX INFO: loaded from: classes5.dex */
class fb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f19468a = Log.isLoggable("BCompressed", 3);

    static byte[] a(fa faVar, byte[] bArr) {
        try {
            byte[] bArrA = fe.a.a(bArr);
            if (f19468a) {
                com.xiaomi.channel.commonutils.logger.b.m149a("BCompressed", "decompress " + bArr.length + " to " + bArrA.length + " for " + faVar);
                if (faVar.f503a == 1) {
                    com.xiaomi.channel.commonutils.logger.b.m149a("BCompressed", "decompress not support upStream");
                }
            }
            return bArrA;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m149a("BCompressed", "decompress error " + e);
            return bArr;
        }
    }
}
