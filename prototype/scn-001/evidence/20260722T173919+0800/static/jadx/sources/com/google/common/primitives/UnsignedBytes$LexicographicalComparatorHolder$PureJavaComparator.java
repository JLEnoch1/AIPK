package com.google.common.primitives;

import defpackage.z34;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
enum UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator implements Comparator<byte[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }

    @Override // java.util.Comparator
    public int compare(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i = 0; i < iMin; i++) {
            int iB = z34.b(bArr[i], bArr2[i]);
            if (iB != 0) {
                return iB;
            }
        }
        return bArr.length - bArr2.length;
    }
}
