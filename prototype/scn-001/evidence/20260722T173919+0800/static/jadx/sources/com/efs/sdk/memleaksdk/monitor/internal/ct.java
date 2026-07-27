package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class ct {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f8763a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        pn1.e(charsetForName, "Charset.forName(\"UTF-8\")");
        f8763a = charsetForName;
    }

    public static final String a(String str, char c2) {
        pn1.f(str, "$this$lastSegment");
        int iQ = StringsKt__StringsKt.Q(str, c2, 0, false, 6, null);
        if (iQ == -1) {
            return str;
        }
        String strSubstring = str.substring(iQ + 1);
        pn1.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static final byte[] b(String str) {
        pn1.f(str, "$this$getBytes");
        byte[] bytes = str.getBytes(f8763a);
        pn1.e(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final String a(String str) {
        pn1.f(str, "$this$createSHA1Hash");
        return a(str, "SHA-1");
    }

    private static final String a(String str, String str2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            messageDigest.update(b(str));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                sb.append(Integer.toHexString(b2 & 255));
            }
            String string = sb.toString();
            pn1.e(string, "hexString.toString()");
            return string;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError("Unable to construct MessageDigest for " + str2);
        }
    }
}
