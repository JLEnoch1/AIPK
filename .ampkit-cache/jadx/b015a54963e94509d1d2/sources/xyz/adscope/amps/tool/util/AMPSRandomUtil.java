package xyz.adscope.amps.tool.util;

import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSRandomUtil {
    public static int getNegativeToPositiveRandomNum(int i) {
        return new Random().nextInt((i * 2) + 1) - i;
    }

    public static int getRandomNum(int i) {
        return new Random().nextInt(i) + 1;
    }

    public static boolean isHitRandomNum(int i) {
        return i >= ((int) (Math.random() * 100.0d)) + 1 || i == 100;
    }

    public static boolean isHitRandomNum(int i, int i2, int i3) {
        return i3 >= i && i3 <= i2;
    }

    public static int getRandomNum(int i, int i2) {
        return new Random().nextInt((i2 - i) + 1) + i;
    }
}
