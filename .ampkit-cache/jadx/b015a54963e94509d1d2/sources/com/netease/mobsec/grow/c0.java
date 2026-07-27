package com.netease.mobsec.grow;

import android.content.Context;
import android.content.SharedPreferences;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f14117a = a(new char[]{247, 217, '=', ' '}, "˴˂ͮʐʏ͒");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f14118b = a(new char[]{'G', 'i', 2, 't'}, "ɫɛʁʩ͡ʸ");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f14119c = a(new char[]{184, 'I', 4, 249}, "˞̷͘˖ɢˏ");
    public static c0 d = null;
    public final SharedPreferences e;

    public c0(Context context) {
        this.e = context.getSharedPreferences(a(new char[]{220, 220, 231, 3, 177, 205, 133, 162, 'N', 204, 145, 179, 'O'}, "ʾʫ̼̽̿ʢ"), 0);
    }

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
}
