package com.bouncycastle.util.encoders;

import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes2.dex */
public class HexTranslator implements Translator {
    private static final byte[] hexTable = {48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    @Override // com.bouncycastle.util.encoders.Translator
    public int decode(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i2 / 2;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = (i5 * 2) + i;
            byte b2 = bArr[i6];
            byte b3 = bArr[i6 + 1];
            if (b2 < 97) {
                bArr2[i3] = (byte) ((b2 - 48) << 4);
            } else {
                bArr2[i3] = (byte) (((b2 - 97) + 10) << 4);
            }
            if (b3 < 97) {
                bArr2[i3] = (byte) (bArr2[i3] + ((byte) (b3 - 48)));
            } else {
                bArr2[i3] = (byte) (bArr2[i3] + ((byte) ((b3 - 97) + 10)));
            }
            i3++;
        }
        return i4;
    }

    @Override // com.bouncycastle.util.encoders.Translator
    public int encode(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            int i6 = i3 + i5;
            byte[] bArr3 = hexTable;
            bArr2[i6] = bArr3[(bArr[i] >> 4) & 15];
            bArr2[i6 + 1] = bArr3[bArr[i] & ei.m];
            i++;
            i4++;
            i5 += 2;
        }
        return i2 * 2;
    }

    @Override // com.bouncycastle.util.encoders.Translator
    public int getDecodedBlockSize() {
        return 1;
    }

    @Override // com.bouncycastle.util.encoders.Translator
    public int getEncodedBlockSize() {
        return 2;
    }
}
