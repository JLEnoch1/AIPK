package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
abstract class v {
    static int a(int i6, double d6) {
        int iMax = Math.max(i6, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d6 * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i7 = iHighestOneBit << 1;
        if (i7 > 0) {
            return i7;
        }
        return 1073741824;
    }

    static int b(int i6) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i6) * (-862048943)), 15)) * 461845907);
    }

    static int c(Object obj) {
        return b(obj == null ? 0 : obj.hashCode());
    }
}
