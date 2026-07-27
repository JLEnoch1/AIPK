package com.bytedance.pangle.res.j;

import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class qv {
    static int j(ae aeVar) {
        return (int) aeVar.j.j().xt();
    }

    static byte[] j(int i) {
        return new byte[]{(byte) (i >> 0), (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
    }

    static int j(byte[] bArr, int i, int i2, tl tlVar) {
        if (i < 2130706432) {
            return i;
        }
        int iJ = tlVar.j(i);
        byte[] bArrJ = j(iJ);
        bArr[i2] = bArrJ[0];
        bArr[i2 + 1] = bArrJ[1];
        bArr[i2 + 2] = bArrJ[2];
        bArr[i2 + 3] = bArrJ[3];
        return iJ;
    }

    static void j(byte[] bArr, tl tlVar) throws IOException {
        xt xtVar = new xt(bArr, tlVar);
        xtVar.xt(new ByteArrayInputStream(bArr));
        while (xtVar.cw() != 1) {
        }
    }

    static void j(String str, byte[] bArr, tl tlVar) throws Throwable {
        if (!TextUtils.isEmpty(str) && tlVar.j(str)) {
            if (str.equals("AndroidManifest.xml")) {
                j(bArr, tlVar);
                return;
            }
            if ((str.endsWith(".xml") && str.startsWith("res/")) || TextUtils.equals(str, "AndroidManifest.xml")) {
                j(bArr, tlVar);
            } else if (str.equals("resources.arsc")) {
                new j(bArr, tlVar).j();
            }
        }
    }

    public static void j(int i, byte[] bArr, int[] iArr, int i2, HashMap<Integer, Integer> map) {
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i4 * 5;
            int i6 = iArr[i5 + 1];
            if (map.containsKey(Integer.valueOf(i6))) {
                if (i3 == -1) {
                    i3 = i4;
                }
                int i7 = (i5 * 4) + i;
                map2.put(Integer.valueOf(i4), Arrays.copyOfRange(bArr, i7, i7 + 20));
                map3.put(Integer.valueOf(map.get(Integer.valueOf(i6)).intValue()), Integer.valueOf(i4));
            }
        }
        ArrayList arrayList = new ArrayList(map3.keySet());
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) map2.get(Integer.valueOf(((Integer) map3.get((Integer) it.next())).intValue()));
            System.arraycopy(bArr2, 0, bArr, ((i8 + i3) * 5 * 4) + i, bArr2.length);
            i8++;
        }
    }
}
