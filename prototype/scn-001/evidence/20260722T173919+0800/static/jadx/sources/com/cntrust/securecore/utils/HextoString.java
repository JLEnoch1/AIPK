package com.cntrust.securecore.utils;

import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import defpackage.ko4;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes3.dex */
public class HextoString {
    private static char[] digits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String Bytes2HexString(byte[] bArr) {
        String string = "";
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                hexString = '0' + hexString;
            }
            StringBuilder sbA = ko4.a(string);
            sbA.append(hexString.toUpperCase());
            string = sbA.toString();
        }
        return string;
    }

    public static byte[] HexString2Bytes(String str) {
        byte[] bArr = new byte[str.length() / 2];
        for (int i = 0; i < str.length() / 2; i++) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            bArr[i] = uniteBytes(str.substring(i2, i3), str.substring(i3, i2 + 2));
        }
        return bArr;
    }

    public static byte[] byteMerger(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static String bytes2string(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            char[] cArr2 = digits;
            cArr[i] = cArr2[(b2 & 240) >>> 4];
            i = i2 + 1;
            cArr[i2] = cArr2[b2 & ei.m];
        }
        return new String(cArr);
    }

    private static byte charToByte(char c2) {
        return (byte) "0123456789ABCDEF".indexOf(c2);
    }

    public static void main(String[] strArr) {
        PHlog.d(Bytes2HexString(new byte[]{Framer.STDOUT_FRAME_PREFIX, 82}));
        printHexString("", HexString2Bytes("3082"));
    }

    public static void printHexString(String str, byte[] bArr) {
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                hexString = '0' + hexString;
            }
            PHlog.d(hexString.toUpperCase() + " ");
        }
    }

    public static byte[] string2bytes(String str) {
        if (str == null || str.equals("")) {
            return new byte[0];
        }
        byte[] bytes = str.toLowerCase().toLowerCase().getBytes();
        if (bytes.length % 2 == 1) {
            return new byte[0];
        }
        int length = bytes.length / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            byte b2 = bytes[i2 + 0];
            byte b3 = bytes[i2 + 1];
            int i3 = -48;
            byte b4 = (byte) (b2 + ((byte) (b2 < 97 ? -48 : -87)));
            if (b3 >= 97) {
                i3 = -87;
            }
            bArr[i] = (byte) ((b4 * 16) + ((byte) (b3 + ((byte) i3))));
        }
        return bArr;
    }

    public static byte uniteBytes(byte b2, byte b3) {
        try {
            return (byte) (Byte.decode("0x" + new String(new byte[]{b3}, "UTF-8")).byteValue() ^ ((byte) (Byte.decode("0x" + new String(new byte[]{b2}, "UTF-8")).byteValue() << 4)));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return b2;
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return b2;
        }
    }

    public static byte uniteBytes(String str, String str2) {
        return (byte) (((byte) (Byte.decode("0x" + str).byteValue() << 4)) ^ Byte.decode("0x" + str2).byteValue());
    }
}
