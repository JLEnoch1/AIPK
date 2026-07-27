package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class kp3 {
    public static int[] a(List<Integer> list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = list.get(i).intValue();
        }
        return iArr;
    }

    public static int[] b(List<Integer> list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        int[] iArr = new int[size];
        int i = Integer.MIN_VALUE;
        int i2 = 0;
        boolean z = false;
        while (i2 < size) {
            int iIntValue = list.get(i2).intValue();
            iArr[i2] = iIntValue;
            z |= i > iIntValue;
            i2++;
            i = iIntValue;
        }
        if (z) {
            Arrays.sort(iArr);
        }
        return iArr;
    }
}
