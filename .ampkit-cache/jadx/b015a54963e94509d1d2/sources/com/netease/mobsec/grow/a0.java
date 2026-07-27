package com.netease.mobsec.grow;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements w {
    public static String a(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 70) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public String a(String str) {
        return (str.startsWith(a(new char[]{'g', '^', 251}, "͢ʜː̅ˠʂ")) && str.endsWith(a(new char[]{182, 156, '~'}, "ʦʤɸɬʇɨ"))) ? str : System.mapLibraryName(str);
    }
}
