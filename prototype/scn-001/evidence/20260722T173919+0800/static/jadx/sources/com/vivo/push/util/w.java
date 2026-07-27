package com.vivo.push.util;

import android.content.Context;
import com.facebook.stetho.dumpapp.Framer;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static w f19168b;

    public static synchronized w b() {
        if (f19168b == null) {
            f19168b = new w();
        }
        return f19168b;
    }

    public final synchronized void a(Context context) {
        if (this.f19144a == null) {
            this.f19144a = context;
            a(context, "com.vivo.push_preferences");
        }
    }

    public final byte[] c() {
        byte[] bArrC = c(b("com.vivo.push.secure_cache_iv", ""));
        return (bArrC == null || bArrC.length <= 0) ? new byte[]{34, 32, Framer.ENTER_FRAME_PREFIX, 37, Framer.ENTER_FRAME_PREFIX, 34, 32, Framer.ENTER_FRAME_PREFIX, Framer.ENTER_FRAME_PREFIX, Framer.ENTER_FRAME_PREFIX, 34, 41, 35, 32, 32, 32} : bArrC;
    }

    public final byte[] d() {
        byte[] bArrC = c(b("com.vivo.push.secure_cache_key", ""));
        return (bArrC == null || bArrC.length <= 0) ? new byte[]{Framer.ENTER_FRAME_PREFIX, 34, 35, 36, 37, 38, 39, 40, 41, 32, 38, 37, 36, 35, 34, Framer.ENTER_FRAME_PREFIX} : bArrC;
    }

    private static byte[] c(String str) {
        int length;
        byte[] bArr = null;
        try {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length > 0) {
                bArr = new byte[strArrSplit.length];
                length = strArrSplit.length;
            } else {
                length = 0;
            }
            for (int i = 0; i < length; i++) {
                bArr[i] = Byte.parseByte(strArrSplit[i].trim());
            }
        } catch (Exception e) {
            p.a("SharePreferenceManager", "getCodeBytes error:" + e.getMessage());
        }
        return bArr;
    }
}
