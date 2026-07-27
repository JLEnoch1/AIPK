package com.netease.nimlib.v2.l;

import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static byte a(boolean z) {
        return z ? (byte) 30 : (byte) 7;
    }

    public static byte b(boolean z) {
        return z ? (byte) 31 : (byte) 8;
    }

    public static byte c(boolean z) {
        return z ? (byte) 32 : (byte) 21;
    }

    public static byte d(boolean z) {
        if (z) {
            return Framer.ENTER_FRAME_PREFIX;
        }
        return (byte) 23;
    }

    public static byte e(boolean z) {
        return z ? (byte) 29 : (byte) 6;
    }

    public static byte f(boolean z) {
        return z ? (byte) 34 : (byte) 3;
    }

    public static byte g(boolean z) {
        return z ? (byte) 35 : (byte) 12;
    }

    public static byte h(boolean z) {
        if (z) {
            return (byte) 36;
        }
        return ei.k;
    }
}
