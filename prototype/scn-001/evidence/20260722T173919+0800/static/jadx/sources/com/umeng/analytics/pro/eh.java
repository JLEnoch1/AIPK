package com.umeng.analytics.pro;

import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public final class eh extends dv {

    public static class a implements ed {
        @Override // com.umeng.analytics.pro.ed
        public eb a(ep epVar) {
            return new eh(epVar);
        }
    }

    public eh(ep epVar) {
        super(epVar);
    }

    @Override // com.umeng.analytics.pro.eb
    public Class<? extends ej> D() {
        return em.class;
    }

    public void a(BitSet bitSet, int i) throws di {
        for (byte b2 : b(bitSet, i)) {
            a(b2);
        }
    }

    public BitSet b(int i) throws di {
        int iCeil = (int) Math.ceil(((double) i) / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i2 = 0; i2 < iCeil; i2++) {
            bArr[i2] = u();
        }
        return a(bArr);
    }

    public static BitSet a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i = 0; i < bArr.length * 8; i++) {
            if ((bArr[(bArr.length - (i / 8)) - 1] & (1 << (i % 8))) > 0) {
                bitSet.set(i);
            }
        }
        return bitSet;
    }

    public static byte[] b(BitSet bitSet, int i) {
        int iCeil = (int) Math.ceil(((double) i) / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i2 = 0; i2 < bitSet.length(); i2++) {
            if (bitSet.get(i2)) {
                int i3 = (iCeil - (i2 / 8)) - 1;
                bArr[i3] = (byte) ((1 << (i2 % 8)) | bArr[i3]);
            }
        }
        return bArr;
    }
}
