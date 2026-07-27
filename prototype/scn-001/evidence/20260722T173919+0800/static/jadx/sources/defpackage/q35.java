package defpackage;

import defpackage.on4;

/* JADX INFO: loaded from: classes4.dex */
public class q35 {
    public static byte[] a(rx4 rx4Var, int i) {
        byte[] bArr = new byte[i];
        int i2 = i * 8;
        on4.a aVar = (on4.a) rx4Var;
        int i3 = aVar.f24880a;
        if (i2 <= i3) {
            System.arraycopy(aVar.b(), 0, bArr, 0, i);
        } else {
            int i4 = i3 / 8;
            for (int i5 = 0; i5 < i; i5 += i4) {
                byte[] bArrB = aVar.b();
                int i6 = i - i5;
                if (bArrB.length <= i6) {
                    System.arraycopy(bArrB, 0, bArr, i5, bArrB.length);
                } else {
                    System.arraycopy(bArrB, 0, bArr, i5, i6);
                }
            }
        }
        return bArr;
    }
}
