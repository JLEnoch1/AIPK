package com.google.common.primitives;

import defpackage.nz2;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class SignedBytes {

    private enum LexicographicalComparator implements Comparator<byte[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "SignedBytes.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(byte[] bArr, byte[] bArr2) {
            int iMin = Math.min(bArr.length, bArr2.length);
            for (int i = 0; i < iMin; i++) {
                int iB = SignedBytes.b(bArr[i], bArr2[i]);
                if (iB != 0) {
                    return iB;
                }
            }
            return bArr.length - bArr2.length;
        }
    }

    public static byte a(long j) {
        byte b2 = (byte) j;
        nz2.h(((long) b2) == j, "Out of range: %s", j);
        return b2;
    }

    public static int b(byte b2, byte b3) {
        return b2 - b3;
    }
}
