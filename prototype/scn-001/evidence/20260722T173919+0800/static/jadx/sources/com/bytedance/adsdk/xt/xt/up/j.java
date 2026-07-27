package com.bytedance.adsdk.xt.xt.up;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static boolean cw(char c2) {
        return c2 >= '0' && c2 <= '9';
    }

    public static boolean j(char c2) {
        return c2 == ' ';
    }

    public static boolean r(char c2) {
        return '+' == c2 || '-' == c2 || '*' == c2 || '/' == c2 || '%' == c2 || '=' == c2 || '>' == c2 || '<' == c2 || '!' == c2 || '&' == c2 || '|' == c2 || '?' == c2 || ':' == c2;
    }

    public static boolean xt(char c2) {
        if (c2 < 'A' || c2 > 'Z') {
            return c2 >= 'a' && c2 <= 'z';
        }
        return true;
    }
}
