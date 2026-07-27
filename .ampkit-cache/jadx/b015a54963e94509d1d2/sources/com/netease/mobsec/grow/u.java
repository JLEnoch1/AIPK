package com.netease.mobsec.grow;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class u extends RuntimeException {
    public u(String str, String[] strArr, String[] strArr2) {
        super(a(new char[]{224, 'G', 133, 11, 'w', 163, 'C', '7', 171, 'p', 15, 128, 'C', 28, '#', 'P'}, "̝̑͜ʼʷ͵") + str + a(new char[]{',', 'W', 24, 'f', 'e', 205, 163, ',', 'p', 187, 'B', 181, 130, 167, 233}, "ɞ˜˸̧͌ʙ") + Arrays.toString(strArr) + a(new char[]{198, '\t', 194, 174, 'y', '8', 134, 162, 5, 21, 214, 128, 'n', 'k', '=', 'l', 255, 'H'}, "͢ɠ͌˘̰ɺ") + Arrays.toString(strArr2) + a(new char[]{')'}, "͓ͯˁ̉ɽ̋"));
    }

    public static String a(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 43) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 213) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }
}
