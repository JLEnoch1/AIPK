package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final char[] f19266a = "0123456789ABCDEF".toCharArray();

    public static String a(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder(i2 * 2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = bArr[i + i3] & 255;
            char[] cArr = f19266a;
            sb.append(cArr[i4 >> 4]);
            sb.append(cArr[i4 & 15]);
        }
        return sb.toString();
    }

    public static boolean a(Context context) {
        return ae.f248a;
    }
}
