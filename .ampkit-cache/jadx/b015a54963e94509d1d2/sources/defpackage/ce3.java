package defpackage;

import okio.SegmentedByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ce3 {
    public static final int a(int[] iArr, int i, int i2, int i3) {
        pn1.f(iArr, "$this$binarySearch");
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else {
                if (i6 <= i) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return (-i2) - 1;
    }

    public static final int b(SegmentedByteString segmentedByteString, int i) {
        pn1.f(segmentedByteString, "$this$segment");
        int iA = a(segmentedByteString.getDirectory$okio(), i + 1, 0, segmentedByteString.getSegments$okio().length);
        return iA >= 0 ? iA : ~iA;
    }
}
