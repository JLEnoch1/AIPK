package com.bytedance.pangle.res.j;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class vl {
    public static void j(ae aeVar) throws IOException {
        aeVar.xt(1835009, 0);
        int i = aeVar.readInt();
        int i2 = aeVar.readInt();
        int i3 = aeVar.readInt();
        aeVar.j();
        int i4 = aeVar.readInt();
        int i5 = aeVar.readInt();
        aeVar.skipBytes(i2 * 4);
        if (i3 != 0) {
            aeVar.skipBytes(i3 * 4);
        }
        aeVar.skipBytes((i5 == 0 ? i : i5) - i4);
        if (i5 == 0) {
            return;
        }
        int i6 = i - i5;
        aeVar.skipBytes(i6);
        int i7 = i6 % 4;
        if (i7 <= 0) {
            return;
        }
        while (true) {
            int i8 = i7 - 1;
            if (i7 <= 0) {
                return;
            }
            aeVar.readByte();
            i7 = i8;
        }
    }
}
