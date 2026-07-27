package com.netease.nim.highavailable.lava.base.http;

import com.umeng.analytics.pro.ei;
import java.io.UnsupportedEncodingException;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class URIUtils {
    static final BitSet allowed_query;
    static final BitSet alpha;
    static final BitSet alphanum;
    static final BitSet digit = new BitSet(256);
    static final BitSet escaped;
    static final BitSet hex;
    static final BitSet mark;
    static final BitSet percent;
    static final BitSet reserved;
    static final BitSet unreserved;
    static final BitSet uric;

    static {
        for (int i = 48; i <= 57; i++) {
            digit.set(i);
        }
        alpha = new BitSet(256);
        for (int i2 = 97; i2 <= 122; i2++) {
            alpha.set(i2);
        }
        for (int i3 = 65; i3 <= 90; i3++) {
            alpha.set(i3);
        }
        BitSet bitSet = new BitSet(256);
        reserved = bitSet;
        bitSet.set(59);
        bitSet.set(47);
        bitSet.set(63);
        bitSet.set(58);
        bitSet.set(64);
        bitSet.set(38);
        bitSet.set(61);
        bitSet.set(43);
        bitSet.set(36);
        bitSet.set(44);
        BitSet bitSet2 = new BitSet(256);
        mark = bitSet2;
        bitSet2.set(45);
        bitSet2.set(95);
        bitSet2.set(46);
        bitSet2.set(33);
        bitSet2.set(126);
        bitSet2.set(42);
        bitSet2.set(39);
        bitSet2.set(40);
        bitSet2.set(41);
        BitSet bitSet3 = new BitSet(256);
        alphanum = bitSet3;
        bitSet3.or(alpha);
        BitSet bitSet4 = digit;
        bitSet3.or(bitSet4);
        BitSet bitSet5 = new BitSet(256);
        unreserved = bitSet5;
        bitSet5.or(bitSet3);
        bitSet5.or(bitSet2);
        BitSet bitSet6 = new BitSet(256);
        percent = bitSet6;
        bitSet6.set(37);
        BitSet bitSet7 = new BitSet(256);
        hex = bitSet7;
        bitSet7.or(bitSet4);
        for (int i4 = 97; i4 <= 102; i4++) {
            hex.set(i4);
        }
        for (int i5 = 65; i5 <= 70; i5++) {
            hex.set(i5);
        }
        BitSet bitSet8 = new BitSet(256);
        escaped = bitSet8;
        bitSet8.or(percent);
        bitSet8.or(hex);
        BitSet bitSet9 = new BitSet(256);
        uric = bitSet9;
        bitSet9.or(reserved);
        bitSet9.or(unreserved);
        bitSet9.or(bitSet8);
        BitSet bitSet10 = new BitSet(256);
        allowed_query = bitSet10;
        bitSet10.or(bitSet9);
        bitSet10.clear(37);
    }

    static char[] encode(String str, BitSet bitSet, String str2) throws Exception {
        if (str == null) {
            throw new Exception("original is null");
        }
        if (bitSet == null) {
            throw new Exception("null allowed characters");
        }
        try {
            byte[] bytes = str.getBytes(str2);
            StringBuffer stringBuffer = new StringBuffer(bytes.length);
            for (int i = 0; i < bytes.length; i++) {
                char c2 = (char) bytes[i];
                if (bitSet.get(c2)) {
                    stringBuffer.append(c2);
                } else {
                    stringBuffer.append('%');
                    byte b2 = bytes[i];
                    stringBuffer.append(Character.toUpperCase(Character.forDigit((b2 >> 4) & 15, 16)));
                    stringBuffer.append(Character.toUpperCase(Character.forDigit(b2 & ei.m, 16)));
                }
            }
            return stringBuffer.toString().toCharArray();
        } catch (UnsupportedEncodingException e) {
            throw new Exception(e.getMessage());
        }
    }

    public static String encodeQuery(String str, String str2) throws Exception {
        return new String(encode(str, allowed_query, str2));
    }
}
