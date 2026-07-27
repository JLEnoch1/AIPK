package com.cntrust.securecore.utils;

import com.bouncycastle.util.a;
import com.umeng.analytics.pro.ei;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.ko4;
import java.math.BigInteger;
import xyz.adscope.common.v2.encrypt.ILinkedEncrypt;

/* JADX INFO: loaded from: classes3.dex */
public class Util {
    private static final char[] DIGITS_LOWER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final char[] DIGITS_UPPER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String AsciiStringToString(String str) {
        int length = str.length() / 2;
        String strA = "";
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            strA = a.a(strA, String.valueOf((char) hexStringToAlgorism(str.substring(i2, i2 + 2))));
        }
        return strA;
    }

    public static String StringToAsciiString(String str) {
        int length = str.length();
        String strA = "";
        for (int i = 0; i < length; i++) {
            strA = a.a(strA, Integer.toHexString(str.charAt(i)));
        }
        return strA;
    }

    public static String algorismToHEXString(int i) {
        String hexString = Integer.toHexString(i);
        if (hexString.length() % 2 == 1) {
            hexString = a.a("0", hexString);
        }
        return hexString.toUpperCase();
    }

    public static String algorismToHexString(int i, int i2) {
        String hexString = Integer.toHexString(i);
        if (hexString.length() % 2 == 1) {
            hexString = a.a("0", hexString);
        }
        return patchHexString(hexString.toUpperCase(), i2);
    }

    public static int binaryToAlgorism(String str) {
        int iPow = 0;
        for (int length = str.length(); length > 0; length--) {
            iPow = (int) ((Math.pow(2.0d, r0 - length) * ((double) (str.charAt(length - 1) - '0'))) + iPow);
        }
        return iPow;
    }

    public static byte[] byteConvert32Bytes(BigInteger bigInteger) {
        if (bigInteger == null) {
            return null;
        }
        if (bigInteger.toByteArray().length == 33) {
            byte[] bArr = new byte[32];
            System.arraycopy(bigInteger.toByteArray(), 1, bArr, 0, 32);
            return bArr;
        }
        if (bigInteger.toByteArray().length == 32) {
            return bigInteger.toByteArray();
        }
        byte[] bArr2 = new byte[32];
        for (int i = 0; i < 32 - bigInteger.toByteArray().length; i++) {
            bArr2[i] = 0;
        }
        System.arraycopy(bigInteger.toByteArray(), 0, bArr2, 32 - bigInteger.toByteArray().length, bigInteger.toByteArray().length);
        return bArr2;
    }

    public static BigInteger byteConvertInteger(byte[] bArr) {
        if (bArr[0] >= 0) {
            return new BigInteger(bArr);
        }
        byte[] bArr2 = new byte[bArr.length + 1];
        bArr2[0] = 0;
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        return new BigInteger(bArr2);
    }

    public static String byteToHex(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
        }
        String strA = "";
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            strA = hexString.length() == 1 ? com.bouncycastle.math.a.a(strA, "0", hexString) : a.a(strA, hexString);
        }
        return strA.toUpperCase();
    }

    public static int byteToInt(byte[] bArr) {
        return ((bArr[3] & 255) << 24) | 0 | ((bArr[0] & 255) << 0) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    public static String byteToString(byte[] bArr) {
        String str = "";
        for (byte b2 : bArr) {
            str = str + ((char) b2);
        }
        return str;
    }

    public static byte charToByte(char c2) {
        return (byte) "0123456789ABCDEF".indexOf(c2);
    }

    public static byte[] decodeHex(char[] cArr) {
        int length = cArr.length;
        if ((length & 1) != 0) {
            throw new RuntimeException("Odd number of characters.");
        }
        byte[] bArr = new byte[length >> 1];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int digit = toDigit(cArr[i], i) << 4;
            int i3 = i + 1;
            int digit2 = digit | toDigit(cArr[i3], i3);
            i = i3 + 1;
            bArr[i2] = (byte) (digit2 & 255);
            i2++;
        }
        return bArr;
    }

    public static char[] encodeHex(byte[] bArr) {
        return encodeHex(bArr, true);
    }

    public static String encodeHexString(byte[] bArr) {
        return encodeHexString(bArr, true);
    }

    public static String getHexString(byte[] bArr) {
        return getHexString(bArr, true);
    }

    public static int hexStringToAlgorism(String str) {
        String upperCase = str.toUpperCase();
        int iPow = 0;
        for (int length = upperCase.length(); length > 0; length--) {
            char cCharAt = upperCase.charAt(length - 1);
            iPow = (int) ((Math.pow(16.0d, r0 - length) * ((double) ((cCharAt < '0' || cCharAt > '9') ? cCharAt - '7' : cCharAt - '0'))) + ((double) iPow));
        }
        return iPow;
    }

    public static String hexStringToBinary(String str) {
        String upperCase = str.toUpperCase();
        int length = upperCase.length();
        String strA = "";
        for (int i = 0; i < length; i++) {
            char cCharAt = upperCase.charAt(i);
            switch (cCharAt) {
                case '0':
                    strA = a.a(strA, "0000");
                    break;
                case '1':
                    strA = a.a(strA, "0001");
                    break;
                case '2':
                    strA = a.a(strA, "0010");
                    break;
                case '3':
                    strA = a.a(strA, "0011");
                    break;
                case '4':
                    strA = a.a(strA, "0100");
                    break;
                case '5':
                    strA = a.a(strA, "0101");
                    break;
                case '6':
                    strA = a.a(strA, "0110");
                    break;
                case '7':
                    strA = a.a(strA, "0111");
                    break;
                case '8':
                    strA = a.a(strA, "1000");
                    break;
                case '9':
                    strA = a.a(strA, ILinkedEncrypt.DEFAULT_DEF_CFG_PATTERN);
                    break;
                default:
                    switch (cCharAt) {
                        case 'A':
                            strA = a.a(strA, "1010");
                            break;
                        case 'B':
                            strA = a.a(strA, "1011");
                            break;
                        case 'C':
                            strA = a.a(strA, "1100");
                            break;
                        case 'D':
                            strA = a.a(strA, "1101");
                            break;
                        case 'E':
                            strA = a.a(strA, "1110");
                            break;
                        case 'F':
                            strA = a.a(strA, "1111");
                            break;
                    }
                    break;
            }
        }
        return strA;
    }

    public static byte[] hexStringToBytes(String str) {
        if (str == null || str.equals("")) {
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

    public static String hexStringToString(String str, int i) {
        int length = str.length() / i;
        String str2 = "";
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 * i;
            i2++;
            str2 = str2 + ((char) hexStringToAlgorism(str.substring(i3, i2 * i)));
        }
        return str2;
    }

    public static byte[] hexToByte(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException();
        }
        char[] charArray = str.toCharArray();
        byte[] bArr = new byte[str.length() / 2];
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            StringBuilder sbA = ko4.a("");
            int i3 = i + 1;
            sbA.append(charArray[i]);
            sbA.append(charArray[i3]);
            bArr[i2] = new Integer(Integer.parseInt(sbA.toString(), 16) & 255).byteValue();
            i = i3 + 1;
            i2++;
        }
        return bArr;
    }

    public static byte[] intToBytes(int i) {
        return new byte[]{(byte) ((i >> 0) & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255)};
    }

    public static byte[] longToBytes(long j) {
        byte[] bArr = new byte[8];
        for (int i = 0; i < 8; i++) {
            bArr[i] = (byte) ((j >> (i * 8)) & 255);
        }
        return bArr;
    }

    public static int parseToInt(String str, int i, int i2) {
        try {
            return Integer.parseInt(str, i2);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static String patchHexString(String str, int i) {
        String strA = "";
        for (int i2 = 0; i2 < i - str.length(); i2++) {
            strA = a.a("0", strA);
        }
        return (strA + str).substring(0, i);
    }

    public static void printHexString(byte[] bArr) {
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                hexString = '0' + hexString;
            }
            StringBuilder sbA = ko4.a("0x");
            sbA.append(hexString.toUpperCase());
            sbA.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            PHlog.d(sbA.toString());
        }
        PHlog.d("");
    }

    public static byte[] subByte(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr2[i3] = bArr[i3 + i];
        }
        return bArr2;
    }

    public static int toDigit(char c2, int i) {
        int iDigit = Character.digit(c2, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new RuntimeException("Illegal hexadecimal character " + c2 + " at index " + i);
    }

    public static char[] encodeHex(byte[] bArr, boolean z) {
        return encodeHex(bArr, z ? DIGITS_LOWER : DIGITS_UPPER);
    }

    public static String encodeHexString(byte[] bArr, boolean z) {
        return encodeHexString(bArr, z ? DIGITS_LOWER : DIGITS_UPPER);
    }

    public static String getHexString(byte[] bArr, boolean z) {
        String string = "";
        for (byte b2 : bArr) {
            StringBuilder sbA = ko4.a(string);
            sbA.append(Integer.toString((b2 & 255) + 256, 16).substring(1));
            string = sbA.toString();
        }
        return z ? string.toUpperCase() : string;
    }

    public static int parseToInt(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static char[] encodeHex(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b2 & 240) >>> 4];
            i = i2 + 1;
            cArr2[i2] = cArr[b2 & ei.m];
        }
        return cArr2;
    }

    public static String encodeHexString(byte[] bArr, char[] cArr) {
        return new String(encodeHex(bArr, cArr));
    }
}
