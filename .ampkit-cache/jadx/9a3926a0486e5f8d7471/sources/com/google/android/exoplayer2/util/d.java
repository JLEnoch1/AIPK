package com.google.android.exoplayer2.util;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f4718a = {0, 0, 0, 1};

    public static String a(int i6, int i7, int i8) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8));
    }

    public static List b(boolean z5) {
        return Collections.singletonList(z5 ? new byte[]{1} : new byte[]{0});
    }

    public static byte[] c(byte[] bArr, int i6, int i7) {
        byte[] bArr2 = f4718a;
        byte[] bArr3 = new byte[bArr2.length + i7];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i6, bArr3, bArr2.length, i7);
        return bArr3;
    }

    private static int d(byte[] bArr, int i6) {
        int length = bArr.length - f4718a.length;
        while (i6 <= length) {
            if (e(bArr, i6)) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    private static boolean e(byte[] bArr, int i6) {
        if (bArr.length - i6 <= f4718a.length) {
            return false;
        }
        int i7 = 0;
        while (true) {
            byte[] bArr2 = f4718a;
            if (i7 >= bArr2.length) {
                return true;
            }
            if (bArr[i6 + i7] != bArr2[i7]) {
                return false;
            }
            i7++;
        }
    }

    public static Pair f(byte[] bArr) {
        y yVar = new y(bArr);
        yVar.M(9);
        int iA = yVar.A();
        yVar.M(20);
        return Pair.create(Integer.valueOf(yVar.E()), Integer.valueOf(iA));
    }

    public static boolean g(List list) {
        return list.size() == 1 && ((byte[]) list.get(0)).length == 1 && ((byte[]) list.get(0))[0] == 1;
    }

    public static byte[][] h(byte[] bArr) {
        if (!e(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iD = 0;
        do {
            arrayList.add(Integer.valueOf(iD));
            iD = d(bArr, iD + f4718a.length);
        } while (iD != -1);
        byte[][] bArr2 = new byte[arrayList.size()][];
        int i6 = 0;
        while (i6 < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i6)).intValue();
            int iIntValue2 = (i6 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i6 + 1)).intValue() : bArr.length) - iIntValue;
            byte[] bArr3 = new byte[iIntValue2];
            System.arraycopy(bArr, iIntValue, bArr3, 0, iIntValue2);
            bArr2[i6] = bArr3;
            i6++;
        }
        return bArr2;
    }
}
