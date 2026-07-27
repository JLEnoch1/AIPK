package okio.internal;

import kotlin.collections.i;
import kotlin.jvm.internal.l;
import okio.Buffer;
import okio.ByteString;
import okio.Segment;
import okio.SegmentedByteString;
import okio._UtilKt;
import p4.q;

/* JADX INFO: loaded from: classes.dex */
public final class _SegmentedByteStringKt {
    public static final int binarySearch(int[] iArr, int i6, int i7, int i8) {
        l.d(iArr, "<this>");
        int i9 = i8 - 1;
        while (i7 <= i9) {
            int i10 = (i7 + i9) >>> 1;
            int i11 = iArr[i10];
            if (i11 < i6) {
                i7 = i10 + 1;
            } else {
                if (i11 <= i6) {
                    return i10;
                }
                i9 = i10 - 1;
            }
        }
        return (-i7) - 1;
    }

    public static final void commonCopyInto(SegmentedByteString segmentedByteString, int i6, byte[] bArr, int i7, int i8) {
        l.d(segmentedByteString, "<this>");
        l.d(bArr, "target");
        long j6 = i8;
        _UtilKt.checkOffsetAndCount(segmentedByteString.size(), i6, j6);
        _UtilKt.checkOffsetAndCount(bArr.length, i7, j6);
        int i9 = i8 + i6;
        int iSegment = segment(segmentedByteString, i6);
        while (i6 < i9) {
            int i10 = iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1];
            int i11 = segmentedByteString.getDirectory$okio()[iSegment] - i10;
            int i12 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i9, i11 + i10) - i6;
            int i13 = i12 + (i6 - i10);
            i.d(segmentedByteString.getSegments$okio()[iSegment], bArr, i7, i13, i13 + iMin);
            i7 += iMin;
            i6 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(SegmentedByteString segmentedByteString, Object obj) {
        l.d(segmentedByteString, "<this>");
        if (obj == segmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == segmentedByteString.size() && segmentedByteString.rangeEquals(0, byteString, 0, segmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(SegmentedByteString segmentedByteString) {
        l.d(segmentedByteString, "<this>");
        return segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(SegmentedByteString segmentedByteString) {
        l.d(segmentedByteString, "<this>");
        int hashCode$okio = segmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = segmentedByteString.getSegments$okio().length;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1;
        while (i6 < length) {
            int i9 = segmentedByteString.getDirectory$okio()[length + i6];
            int i10 = segmentedByteString.getDirectory$okio()[i6];
            byte[] bArr = segmentedByteString.getSegments$okio()[i6];
            int i11 = (i10 - i7) + i9;
            while (i9 < i11) {
                i8 = (i8 * 31) + bArr[i9];
                i9++;
            }
            i6++;
            i7 = i10;
        }
        segmentedByteString.setHashCode$okio(i8);
        return i8;
    }

    public static final byte commonInternalGet(SegmentedByteString segmentedByteString, int i6) {
        l.d(segmentedByteString, "<this>");
        _UtilKt.checkOffsetAndCount(segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length - 1], i6, 1L);
        int iSegment = segment(segmentedByteString, i6);
        return segmentedByteString.getSegments$okio()[iSegment][(i6 - (iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1])) + segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment]];
    }

    public static final boolean commonRangeEquals(SegmentedByteString segmentedByteString, int i6, ByteString byteString, int i7, int i8) {
        l.d(segmentedByteString, "<this>");
        l.d(byteString, "other");
        if (i6 < 0 || i6 > segmentedByteString.size() - i8) {
            return false;
        }
        int i9 = i8 + i6;
        int iSegment = segment(segmentedByteString, i6);
        while (i6 < i9) {
            int i10 = iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1];
            int i11 = segmentedByteString.getDirectory$okio()[iSegment] - i10;
            int i12 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i9, i11 + i10) - i6;
            if (!byteString.rangeEquals(i7, segmentedByteString.getSegments$okio()[iSegment], i12 + (i6 - i10), iMin)) {
                return false;
            }
            i7 += iMin;
            i6 += iMin;
            iSegment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(SegmentedByteString segmentedByteString, int i6, int i7) {
        l.d(segmentedByteString, "<this>");
        int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(segmentedByteString, i7);
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException(("beginIndex=" + i6 + " < 0").toString());
        }
        if (!(iResolveDefaultParameter <= segmentedByteString.size())) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " > length(" + segmentedByteString.size() + ')').toString());
        }
        int i8 = iResolveDefaultParameter - i6;
        if (!(i8 >= 0)) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " < beginIndex=" + i6).toString());
        }
        if (i6 == 0 && iResolveDefaultParameter == segmentedByteString.size()) {
            return segmentedByteString;
        }
        if (i6 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(segmentedByteString, i6);
        int iSegment2 = segment(segmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) i.i(segmentedByteString.getSegments$okio(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i9 = iSegment;
            int i10 = 0;
            while (true) {
                iArr[i10] = Math.min(segmentedByteString.getDirectory$okio()[i9] - i6, i8);
                int i11 = i10 + 1;
                iArr[i10 + bArr.length] = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + i9];
                if (i9 == iSegment2) {
                    break;
                }
                i9++;
                i10 = i11;
            }
        }
        int i12 = iSegment != 0 ? segmentedByteString.getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i6 - i12);
        return new SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(SegmentedByteString segmentedByteString) {
        l.d(segmentedByteString, "<this>");
        byte[] bArr = new byte[segmentedByteString.size()];
        int length = segmentedByteString.getSegments$okio().length;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < length) {
            int i9 = segmentedByteString.getDirectory$okio()[length + i6];
            int i10 = segmentedByteString.getDirectory$okio()[i6];
            int i11 = i10 - i7;
            i.d(segmentedByteString.getSegments$okio()[i6], bArr, i8, i9, i9 + i11);
            i8 += i11;
            i6++;
            i7 = i10;
        }
        return bArr;
    }

    public static final void commonWrite(SegmentedByteString segmentedByteString, Buffer buffer, int i6, int i7) {
        l.d(segmentedByteString, "<this>");
        l.d(buffer, "buffer");
        int i8 = i6 + i7;
        int iSegment = segment(segmentedByteString, i6);
        while (i6 < i8) {
            int i9 = iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1];
            int i10 = segmentedByteString.getDirectory$okio()[iSegment] - i9;
            int i11 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i8, i10 + i9) - i6;
            int i12 = i11 + (i6 - i9);
            Segment segment = new Segment(segmentedByteString.getSegments$okio()[iSegment], i12, i12 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                l.b(segment2);
                Segment segment3 = segment2.prev;
                l.b(segment3);
                segment3.push(segment);
            }
            i6 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i7));
    }

    private static final void forEachSegment(SegmentedByteString segmentedByteString, int i6, int i7, q qVar) {
        int iSegment = segment(segmentedByteString, i6);
        while (i6 < i7) {
            int i8 = iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1];
            int i9 = segmentedByteString.getDirectory$okio()[iSegment] - i8;
            int i10 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i7, i9 + i8) - i6;
            qVar.b(segmentedByteString.getSegments$okio()[iSegment], Integer.valueOf(i10 + (i6 - i8)), Integer.valueOf(iMin));
            i6 += iMin;
            iSegment++;
        }
    }

    public static final int segment(SegmentedByteString segmentedByteString, int i6) {
        l.d(segmentedByteString, "<this>");
        int iBinarySearch = binarySearch(segmentedByteString.getDirectory$okio(), i6 + 1, 0, segmentedByteString.getSegments$okio().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public static final boolean commonRangeEquals(SegmentedByteString segmentedByteString, int i6, byte[] bArr, int i7, int i8) {
        l.d(segmentedByteString, "<this>");
        l.d(bArr, "other");
        if (i6 < 0 || i6 > segmentedByteString.size() - i8 || i7 < 0 || i7 > bArr.length - i8) {
            return false;
        }
        int i9 = i8 + i6;
        int iSegment = segment(segmentedByteString, i6);
        while (i6 < i9) {
            int i10 = iSegment == 0 ? 0 : segmentedByteString.getDirectory$okio()[iSegment - 1];
            int i11 = segmentedByteString.getDirectory$okio()[iSegment] - i10;
            int i12 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i9, i11 + i10) - i6;
            if (!_UtilKt.arrayRangeEquals(segmentedByteString.getSegments$okio()[iSegment], i12 + (i6 - i10), bArr, i7, iMin)) {
                return false;
            }
            i7 += iMin;
            i6 += iMin;
            iSegment++;
        }
        return true;
    }

    public static final void forEachSegment(SegmentedByteString segmentedByteString, q qVar) {
        l.d(segmentedByteString, "<this>");
        l.d(qVar, "action");
        int length = segmentedByteString.getSegments$okio().length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int i8 = segmentedByteString.getDirectory$okio()[length + i6];
            int i9 = segmentedByteString.getDirectory$okio()[i6];
            qVar.b(segmentedByteString.getSegments$okio()[i6], Integer.valueOf(i8), Integer.valueOf(i9 - i7));
            i6++;
            i7 = i9;
        }
    }
}
