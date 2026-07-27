package com.cntrust.securecore.utils;

import defpackage.ko4;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class StringUtils {
    private static final String TAG = "StringUtils";

    public static String GenerateRandom(int i) {
        String string = "";
        for (int i2 = 0; i2 < 100; i2++) {
            int iRandom = (int) (Math.random() * 100.0d);
            if (iRandom % 3 == 0) {
                iRandom = 0;
            }
            StringBuilder sbA = ko4.a(string);
            sbA.append(Integer.toHexString(iRandom));
            string = sbA.toString();
        }
        if (string.length() > 128) {
            return string.substring(0, i);
        }
        GenerateRandom(i);
        return string;
    }

    public static String bytes2HexString(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer("");
        for (byte b2 : bArr) {
            int i = b2 & 255;
            if (i <= 15) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Integer.toHexString(i));
        }
        return stringBuffer.toString().toUpperCase(Locale.ENGLISH);
    }

    public static String bytesToHexString(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder("");
        if (bArr == null) {
            return "";
        }
        int iMin = Math.min(i2, bArr.length);
        while (i < iMin) {
            String hexString = Integer.toHexString(bArr[i] & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString.toLowerCase());
            i++;
        }
        return sb.toString();
    }

    private static byte charToByte(char c2) {
        return (byte) "0123456789ABCDEF".indexOf(c2);
    }

    public static byte[] hexStringToBytes(String str) {
        if (str == null || str.length() % 2 != 0) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (charToByte(charArray[i2 + 1]) | (charToByte(charArray[i2]) << 4));
        }
        return bArr;
    }

    public static String bytesToHexString(byte[] bArr) {
        return bArr == null ? "" : bytesToHexString(bArr, 0, bArr.length);
    }
}
