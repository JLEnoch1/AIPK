package com.secret.prettyhezi.Server;

import c.abc;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static String a(byte[] bArr, int i6) {
        try {
            return new String(abc.da5(bArr, i6), "UTF-8");
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(String str) {
        try {
            return abc.da2(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] c(String str, int i6) {
        try {
            return abc.ea5(str.getBytes("UTF-8"), i6);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String d(String str) {
        try {
            return abc.ea2(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
