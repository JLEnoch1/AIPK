package okio.internal;

import java.io.EOFException;
import kotlin.collections.i;
import kotlin.jvm.internal.l;
import okhttp3.HttpUrl;
import okhttp3.dnsoverhttps.DnsOverHttps;
import okhttp3.internal.connection.RealConnection;
import okio.Buffer;
import okio.ByteString;
import okio.Options;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio.Utf8;
import okio._JvmPlatformKt;
import okio._UtilKt;
import p4.p;

/* JADX INFO: loaded from: classes.dex */
public final class _BufferKt {
    private static final byte[] HEX_DIGIT_BYTES = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");
    public static final long OVERFLOW_DIGIT_START = -7;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final int SEGMENTING_THRESHOLD = 4096;

    public static final void commonClear(Buffer buffer) throws EOFException {
        l.d(buffer, "<this>");
        buffer.skip(buffer.size());
    }

    public static final void commonClose(Buffer.UnsafeCursor unsafeCursor) {
        l.d(unsafeCursor, "<this>");
        if (!(unsafeCursor.buffer != null)) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        unsafeCursor.buffer = null;
        unsafeCursor.setSegment$okio(null);
        unsafeCursor.offset = -1L;
        unsafeCursor.data = null;
        unsafeCursor.start = -1;
        unsafeCursor.end = -1;
    }

    public static final long commonCompleteSegmentByteCount(Buffer buffer) {
        l.d(buffer, "<this>");
        long size = buffer.size();
        if (size == 0) {
            return 0L;
        }
        Segment segment = buffer.head;
        l.b(segment);
        Segment segment2 = segment.prev;
        l.b(segment2);
        int i6 = segment2.limit;
        return (i6 >= 8192 || !segment2.owner) ? size : size - ((long) (i6 - segment2.pos));
    }

    public static final Buffer commonCopy(Buffer buffer) {
        l.d(buffer, "<this>");
        Buffer buffer2 = new Buffer();
        if (buffer.size() == 0) {
            return buffer2;
        }
        Segment segment = buffer.head;
        l.b(segment);
        Segment segmentSharedCopy = segment.sharedCopy();
        buffer2.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
            Segment segment3 = segmentSharedCopy.prev;
            l.b(segment3);
            l.b(segment2);
            segment3.push(segment2.sharedCopy());
        }
        buffer2.setSize$okio(buffer.size());
        return buffer2;
    }

    public static final Buffer commonCopyTo(Buffer buffer, Buffer buffer2, long j6, long j7) {
        l.d(buffer, "<this>");
        l.d(buffer2, "out");
        _UtilKt.checkOffsetAndCount(buffer.size(), j6, j7);
        if (j7 == 0) {
            return buffer;
        }
        buffer2.setSize$okio(buffer2.size() + j7);
        Segment segment = buffer.head;
        while (true) {
            l.b(segment);
            int i6 = segment.limit;
            int i7 = segment.pos;
            if (j6 < i6 - i7) {
                break;
            }
            j6 -= (long) (i6 - i7);
            segment = segment.next;
        }
        while (j7 > 0) {
            l.b(segment);
            Segment segmentSharedCopy = segment.sharedCopy();
            int i8 = segmentSharedCopy.pos + ((int) j6);
            segmentSharedCopy.pos = i8;
            segmentSharedCopy.limit = Math.min(i8 + ((int) j7), segmentSharedCopy.limit);
            Segment segment2 = buffer2.head;
            if (segment2 == null) {
                segmentSharedCopy.prev = segmentSharedCopy;
                segmentSharedCopy.next = segmentSharedCopy;
                buffer2.head = segmentSharedCopy;
            } else {
                l.b(segment2);
                Segment segment3 = segment2.prev;
                l.b(segment3);
                segment3.push(segmentSharedCopy);
            }
            j7 -= (long) (segmentSharedCopy.limit - segmentSharedCopy.pos);
            segment = segment.next;
            j6 = 0;
        }
        return buffer;
    }

    public static final boolean commonEquals(Buffer buffer, Object obj) {
        l.d(buffer, "<this>");
        if (buffer == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer buffer2 = (Buffer) obj;
        if (buffer.size() != buffer2.size()) {
            return false;
        }
        if (buffer.size() == 0) {
            return true;
        }
        Segment segment = buffer.head;
        l.b(segment);
        Segment segment2 = buffer2.head;
        l.b(segment2);
        int i6 = segment.pos;
        int i7 = segment2.pos;
        long j6 = 0;
        while (j6 < buffer.size()) {
            long jMin = Math.min(segment.limit - i6, segment2.limit - i7);
            long j7 = 0;
            while (j7 < jMin) {
                int i8 = i6 + 1;
                int i9 = i7 + 1;
                if (segment.data[i6] != segment2.data[i7]) {
                    return false;
                }
                j7++;
                i6 = i8;
                i7 = i9;
            }
            if (i6 == segment.limit) {
                segment = segment.next;
                l.b(segment);
                i6 = segment.pos;
            }
            if (i7 == segment2.limit) {
                segment2 = segment2.next;
                l.b(segment2);
                i7 = segment2.pos;
            }
            j6 += jMin;
        }
        return true;
    }

    public static final long commonExpandBuffer(Buffer.UnsafeCursor unsafeCursor, int i6) {
        l.d(unsafeCursor, "<this>");
        if (!(i6 > 0)) {
            throw new IllegalArgumentException(("minByteCount <= 0: " + i6).toString());
        }
        if (!(i6 <= 8192)) {
            throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + i6).toString());
        }
        Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (!unsafeCursor.readWrite) {
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers".toString());
        }
        long size = buffer.size();
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i6);
        int i7 = 8192 - segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = Segment.SIZE;
        long j6 = i7;
        buffer.setSize$okio(size + j6);
        unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
        unsafeCursor.offset = size;
        unsafeCursor.data = segmentWritableSegment$okio.data;
        unsafeCursor.start = 8192 - i7;
        unsafeCursor.end = Segment.SIZE;
        return j6;
    }

    public static final byte commonGet(Buffer buffer, long j6) {
        l.d(buffer, "<this>");
        _UtilKt.checkOffsetAndCount(buffer.size(), j6, 1L);
        Segment segment = buffer.head;
        if (segment == null) {
            l.b(null);
            throw null;
        }
        if (buffer.size() - j6 < j6) {
            long size = buffer.size();
            while (size > j6) {
                segment = segment.prev;
                l.b(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            l.b(segment);
            return segment.data[(int) ((((long) segment.pos) + j6) - size)];
        }
        long j7 = 0;
        while (true) {
            long j8 = ((long) (segment.limit - segment.pos)) + j7;
            if (j8 > j6) {
                l.b(segment);
                return segment.data[(int) ((((long) segment.pos) + j6) - j7)];
            }
            segment = segment.next;
            l.b(segment);
            j7 = j8;
        }
    }

    public static final int commonHashCode(Buffer buffer) {
        l.d(buffer, "<this>");
        Segment segment = buffer.head;
        if (segment == null) {
            return 0;
        }
        int i6 = 1;
        do {
            int i7 = segment.limit;
            for (int i8 = segment.pos; i8 < i7; i8++) {
                i6 = (i6 * 31) + segment.data[i8];
            }
            segment = segment.next;
            l.b(segment);
        } while (segment != buffer.head);
        return i6;
    }

    public static final long commonIndexOf(Buffer buffer, byte b6, long j6, long j7) {
        Segment segment;
        int i6;
        l.d(buffer, "<this>");
        boolean z5 = false;
        long size = 0;
        if (0 <= j6 && j6 <= j7) {
            z5 = true;
        }
        if (!z5) {
            throw new IllegalArgumentException(("size=" + buffer.size() + " fromIndex=" + j6 + " toIndex=" + j7).toString());
        }
        if (j7 > buffer.size()) {
            j7 = buffer.size();
        }
        if (j6 == j7 || (segment = buffer.head) == null) {
            return -1L;
        }
        if (buffer.size() - j6 < j6) {
            size = buffer.size();
            while (size > j6) {
                segment = segment.prev;
                l.b(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            while (size < j7) {
                byte[] bArr = segment.data;
                int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + j7) - size);
                i6 = (int) ((((long) segment.pos) + j6) - size);
                while (i6 < iMin) {
                    if (bArr[i6] != b6) {
                        i6++;
                    }
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                l.b(segment);
                j6 = size;
            }
            return -1L;
        }
        while (true) {
            long j8 = ((long) (segment.limit - segment.pos)) + size;
            if (j8 > j6) {
                break;
            }
            segment = segment.next;
            l.b(segment);
            size = j8;
        }
        while (size < j7) {
            byte[] bArr2 = segment.data;
            int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + j7) - size);
            i6 = (int) ((((long) segment.pos) + j6) - size);
            while (i6 < iMin2) {
                if (bArr2[i6] != b6) {
                    i6++;
                }
            }
            size += (long) (segment.limit - segment.pos);
            segment = segment.next;
            l.b(segment);
            j6 = size;
        }
        return -1L;
        return ((long) (i6 - segment.pos)) + size;
    }

    public static final long commonIndexOfElement(Buffer buffer, ByteString byteString, long j6) {
        int i6;
        l.d(buffer, "<this>");
        l.d(byteString, "targetBytes");
        long size = 0;
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j6).toString());
        }
        Segment segment = buffer.head;
        if (segment == null) {
            return -1L;
        }
        if (buffer.size() - j6 < j6) {
            size = buffer.size();
            while (size > j6) {
                segment = segment.prev;
                l.b(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            if (byteString.size() == 2) {
                byte b6 = byteString.getByte(0);
                byte b7 = byteString.getByte(1);
                while (size < buffer.size()) {
                    byte[] bArr = segment.data;
                    i6 = (int) ((((long) segment.pos) + j6) - size);
                    int i7 = segment.limit;
                    while (i6 < i7) {
                        byte b8 = bArr[i6];
                        if (b8 != b6 && b8 != b7) {
                            i6++;
                        }
                    }
                    size += (long) (segment.limit - segment.pos);
                    segment = segment.next;
                    l.b(segment);
                    j6 = size;
                }
                return -1L;
            }
            byte[] bArrInternalArray$okio = byteString.internalArray$okio();
            while (size < buffer.size()) {
                byte[] bArr2 = segment.data;
                i6 = (int) ((((long) segment.pos) + j6) - size);
                int i8 = segment.limit;
                while (i6 < i8) {
                    byte b9 = bArr2[i6];
                    for (byte b10 : bArrInternalArray$okio) {
                        if (b9 != b10) {
                        }
                    }
                    i6++;
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                l.b(segment);
                j6 = size;
            }
            return -1L;
        }
        while (true) {
            long j7 = ((long) (segment.limit - segment.pos)) + size;
            if (j7 > j6) {
                break;
            }
            segment = segment.next;
            l.b(segment);
            size = j7;
        }
        if (byteString.size() == 2) {
            byte b11 = byteString.getByte(0);
            byte b12 = byteString.getByte(1);
            while (size < buffer.size()) {
                byte[] bArr3 = segment.data;
                i6 = (int) ((((long) segment.pos) + j6) - size);
                int i9 = segment.limit;
                while (i6 < i9) {
                    byte b13 = bArr3[i6];
                    if (b13 != b11 && b13 != b12) {
                        i6++;
                    }
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                l.b(segment);
                j6 = size;
            }
            return -1L;
        }
        byte[] bArrInternalArray$okio2 = byteString.internalArray$okio();
        while (size < buffer.size()) {
            byte[] bArr4 = segment.data;
            i6 = (int) ((((long) segment.pos) + j6) - size);
            int i10 = segment.limit;
            while (i6 < i10) {
                byte b14 = bArr4[i6];
                for (byte b15 : bArrInternalArray$okio2) {
                    if (b14 != b15) {
                    }
                }
                i6++;
            }
            size += (long) (segment.limit - segment.pos);
            segment = segment.next;
            l.b(segment);
            j6 = size;
        }
        return -1L;
        return ((long) (i6 - segment.pos)) + size;
    }

    public static final int commonNext(Buffer.UnsafeCursor unsafeCursor) {
        l.d(unsafeCursor, "<this>");
        long j6 = unsafeCursor.offset;
        Buffer buffer = unsafeCursor.buffer;
        l.b(buffer);
        if (!(j6 != buffer.size())) {
            throw new IllegalStateException("no more bytes".toString());
        }
        long j7 = unsafeCursor.offset;
        return unsafeCursor.seek(j7 == -1 ? 0L : j7 + ((long) (unsafeCursor.end - unsafeCursor.start)));
    }

    public static final boolean commonRangeEquals(Buffer buffer, long j6, ByteString byteString, int i6, int i7) {
        l.d(buffer, "<this>");
        l.d(byteString, "bytes");
        if (j6 < 0 || i6 < 0 || i7 < 0 || buffer.size() - j6 < i7 || byteString.size() - i6 < i7) {
            return false;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            if (buffer.getByte(((long) i8) + j6) != byteString.getByte(i6 + i8)) {
                return false;
            }
        }
        return true;
    }

    public static final int commonRead(Buffer buffer, byte[] bArr) {
        l.d(buffer, "<this>");
        l.d(bArr, "sink");
        return buffer.read(bArr, 0, bArr.length);
    }

    public static final long commonReadAll(Buffer buffer, Sink sink) {
        l.d(buffer, "<this>");
        l.d(sink, "sink");
        long size = buffer.size();
        if (size > 0) {
            sink.write(buffer, size);
        }
        return size;
    }

    public static final Buffer.UnsafeCursor commonReadAndWriteUnsafe(Buffer buffer, Buffer.UnsafeCursor unsafeCursor) {
        l.d(buffer, "<this>");
        l.d(unsafeCursor, "unsafeCursor");
        Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = _UtilKt.resolveDefaultParameter(unsafeCursor);
        if (!(unsafeCursorResolveDefaultParameter.buffer == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = true;
        return unsafeCursorResolveDefaultParameter;
    }

    public static final byte commonReadByte(Buffer buffer) throws EOFException {
        l.d(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        l.b(segment);
        int i6 = segment.pos;
        int i7 = segment.limit;
        int i8 = i6 + 1;
        byte b6 = segment.data[i6];
        buffer.setSize$okio(buffer.size() - 1);
        if (i8 == i7) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i8;
        }
        return b6;
    }

    public static final byte[] commonReadByteArray(Buffer buffer) {
        l.d(buffer, "<this>");
        return buffer.readByteArray(buffer.size());
    }

    public static final ByteString commonReadByteString(Buffer buffer) {
        l.d(buffer, "<this>");
        return buffer.readByteString(buffer.size());
    }

    public static final long commonReadDecimalLong(Buffer buffer) throws EOFException {
        l.d(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        int i6 = 0;
        long j6 = 0;
        long j7 = -7;
        boolean z5 = false;
        boolean z6 = false;
        do {
            Segment segment = buffer.head;
            l.b(segment);
            byte[] bArr = segment.data;
            int i7 = segment.pos;
            int i8 = segment.limit;
            while (i7 < i8) {
                byte b6 = bArr[i7];
                byte b7 = (byte) 48;
                if (b6 >= b7 && b6 <= ((byte) 57)) {
                    int i9 = b7 - b6;
                    if (j6 < OVERFLOW_ZONE || (j6 == OVERFLOW_ZONE && i9 < j7)) {
                        Buffer bufferWriteByte = new Buffer().writeDecimalLong(j6).writeByte((int) b6);
                        if (!z5) {
                            bufferWriteByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + bufferWriteByte.readUtf8());
                    }
                    j6 = (j6 * 10) + ((long) i9);
                } else {
                    if (b6 != ((byte) 45) || i6 != 0) {
                        z6 = true;
                        break;
                    }
                    j7--;
                    z5 = true;
                }
                i7++;
                i6++;
            }
            if (i7 == i8) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i7;
            }
            if (z6) {
                break;
            }
        } while (buffer.head != null);
        buffer.setSize$okio(buffer.size() - ((long) i6));
        if (i6 >= (z5 ? 2 : 1)) {
            return z5 ? j6 : -j6;
        }
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        throw new NumberFormatException((z5 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + _UtilKt.toHexString(buffer.getByte(0L)));
    }

    public static final void commonReadFully(Buffer buffer, Buffer buffer2, long j6) throws EOFException {
        l.d(buffer, "<this>");
        l.d(buffer2, "sink");
        if (buffer.size() >= j6) {
            buffer2.write(buffer, j6);
        } else {
            buffer2.write(buffer, buffer.size());
            throw new EOFException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3 A[EDGE_INSN: B:43:0x00b3->B:37:0x00b3 BREAK  A[LOOP:0: B:5:0x0012->B:45:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long commonReadHexadecimalUnsignedLong(Buffer buffer) throws EOFException {
        int i6;
        l.d(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        int i7 = 0;
        long j6 = 0;
        boolean z5 = false;
        do {
            Segment segment = buffer.head;
            l.b(segment);
            byte[] bArr = segment.data;
            int i8 = segment.pos;
            int i9 = segment.limit;
            while (i8 < i9) {
                byte b6 = bArr[i8];
                byte b7 = (byte) 48;
                if (b6 < b7 || b6 > ((byte) 57)) {
                    byte b8 = (byte) 97;
                    if ((b6 >= b8 && b6 <= ((byte) 102)) || (b6 >= (b8 = (byte) 65) && b6 <= ((byte) 70))) {
                        i6 = (b6 - b8) + 10;
                    } else {
                        if (i7 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + _UtilKt.toHexString(b6));
                        }
                        z5 = true;
                        if (i8 != i9) {
                            buffer.head = segment.pop();
                            SegmentPool.recycle(segment);
                        } else {
                            segment.pos = i8;
                        }
                        if (!z5) {
                            break;
                        }
                    }
                } else {
                    i6 = b6 - b7;
                }
                if (((-1152921504606846976L) & j6) != 0) {
                    throw new NumberFormatException("Number too large: " + new Buffer().writeHexadecimalUnsignedLong(j6).writeByte((int) b6).readUtf8());
                }
                j6 = (j6 << 4) | ((long) i6);
                i8++;
                i7++;
            }
            if (i8 != i9) {
            }
            if (!z5) {
            }
        } while (buffer.head != null);
        buffer.setSize$okio(buffer.size() - ((long) i7));
        return j6;
    }

    public static final int commonReadInt(Buffer buffer) throws EOFException {
        l.d(buffer, "<this>");
        if (buffer.size() < 4) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        l.b(segment);
        int i6 = segment.pos;
        int i7 = segment.limit;
        if (i7 - i6 < 4) {
            return (buffer.readByte() & 255) | ((buffer.readByte() & 255) << 24) | ((buffer.readByte() & 255) << 16) | ((buffer.readByte() & 255) << 8);
        }
        byte[] bArr = segment.data;
        int i8 = i6 + 1;
        int i9 = i8 + 1;
        int i10 = ((bArr[i6] & 255) << 24) | ((bArr[i8] & 255) << 16);
        int i11 = i9 + 1;
        int i12 = i10 | ((bArr[i9] & 255) << 8);
        int i13 = i11 + 1;
        int i14 = i12 | (bArr[i11] & 255);
        buffer.setSize$okio(buffer.size() - 4);
        if (i13 == i7) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i13;
        }
        return i14;
    }

    public static final long commonReadLong(Buffer buffer) throws EOFException {
        l.d(buffer, "<this>");
        if (buffer.size() < 8) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        l.b(segment);
        int i6 = segment.pos;
        int i7 = segment.limit;
        if (i7 - i6 < 8) {
            return ((((long) buffer.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) buffer.readInt()));
        }
        byte[] bArr = segment.data;
        int i8 = i6 + 1;
        long j6 = (((long) bArr[i6]) & 255) << 56;
        int i9 = i8 + 1;
        long j7 = j6 | ((((long) bArr[i8]) & 255) << 48);
        int i10 = i9 + 1;
        long j8 = j7 | ((((long) bArr[i9]) & 255) << 40);
        int i11 = i10 + 1;
        long j9 = ((((long) bArr[i10]) & 255) << 32) | j8;
        int i12 = i11 + 1;
        long j10 = j9 | ((((long) bArr[i11]) & 255) << 24);
        int i13 = i12 + 1;
        long j11 = j10 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i13 + 1;
        long j12 = j11 | ((((long) bArr[i13]) & 255) << 8);
        int i15 = i14 + 1;
        long j13 = j12 | (((long) bArr[i14]) & 255);
        buffer.setSize$okio(buffer.size() - 8);
        if (i15 == i7) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i15;
        }
        return j13;
    }

    public static final short commonReadShort(Buffer buffer) throws EOFException {
        l.d(buffer, "<this>");
        if (buffer.size() < 2) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        l.b(segment);
        int i6 = segment.pos;
        int i7 = segment.limit;
        if (i7 - i6 < 2) {
            return (short) ((buffer.readByte() & 255) | ((buffer.readByte() & 255) << 8));
        }
        byte[] bArr = segment.data;
        int i8 = i6 + 1;
        int i9 = i8 + 1;
        int i10 = ((bArr[i6] & 255) << 8) | (bArr[i8] & 255);
        buffer.setSize$okio(buffer.size() - 2);
        if (i9 == i7) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i9;
        }
        return (short) i10;
    }

    public static final Buffer.UnsafeCursor commonReadUnsafe(Buffer buffer, Buffer.UnsafeCursor unsafeCursor) {
        l.d(buffer, "<this>");
        l.d(unsafeCursor, "unsafeCursor");
        Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = _UtilKt.resolveDefaultParameter(unsafeCursor);
        if (!(unsafeCursorResolveDefaultParameter.buffer == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = false;
        return unsafeCursorResolveDefaultParameter;
    }

    public static final String commonReadUtf8(Buffer buffer, long j6) throws EOFException {
        l.d(buffer, "<this>");
        if (!(j6 >= 0 && j6 <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j6).toString());
        }
        if (buffer.size() < j6) {
            throw new EOFException();
        }
        if (j6 == 0) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        Segment segment = buffer.head;
        l.b(segment);
        int i6 = segment.pos;
        if (((long) i6) + j6 > segment.limit) {
            return _Utf8Kt.commonToUtf8String$default(buffer.readByteArray(j6), 0, 0, 3, null);
        }
        int i7 = (int) j6;
        String strCommonToUtf8String = _Utf8Kt.commonToUtf8String(segment.data, i6, i6 + i7);
        segment.pos += i7;
        buffer.setSize$okio(buffer.size() - j6);
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return strCommonToUtf8String;
    }

    public static final int commonReadUtf8CodePoint(Buffer buffer) throws EOFException {
        int i6;
        int i7;
        int i8;
        l.d(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        byte b6 = buffer.getByte(0L);
        boolean z5 = false;
        if ((b6 & 128) == 0) {
            i6 = b6 & 127;
            i7 = 1;
            i8 = 0;
        } else if ((b6 & 224) == 192) {
            i6 = b6 & 31;
            i7 = 2;
            i8 = 128;
        } else if ((b6 & 240) == 224) {
            i6 = b6 & 15;
            i7 = 3;
            i8 = 2048;
        } else {
            if ((b6 & 248) != 240) {
                buffer.skip(1L);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i6 = b6 & 7;
            i7 = 4;
            i8 = DnsOverHttps.MAX_RESPONSE_SIZE;
        }
        long j6 = i7;
        if (buffer.size() < j6) {
            throw new EOFException("size < " + i7 + ": " + buffer.size() + " (to read code point prefixed 0x" + _UtilKt.toHexString(b6) + ')');
        }
        for (int i9 = 1; i9 < i7; i9++) {
            long j7 = i9;
            byte b7 = buffer.getByte(j7);
            if ((b7 & 192) != 128) {
                buffer.skip(j7);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i6 = (i6 << 6) | (b7 & Utf8.REPLACEMENT_BYTE);
        }
        buffer.skip(j6);
        if (i6 > 1114111) {
            return Utf8.REPLACEMENT_CODE_POINT;
        }
        if (55296 <= i6 && i6 < 57344) {
            z5 = true;
        }
        return (!z5 && i6 >= i8) ? i6 : Utf8.REPLACEMENT_CODE_POINT;
    }

    public static final String commonReadUtf8Line(Buffer buffer) {
        l.d(buffer, "<this>");
        long jIndexOf = buffer.indexOf((byte) 10);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (buffer.size() != 0) {
            return buffer.readUtf8(buffer.size());
        }
        return null;
    }

    public static final String commonReadUtf8LineStrict(Buffer buffer, long j6) throws EOFException {
        l.d(buffer, "<this>");
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j6).toString());
        }
        long j7 = j6 != Long.MAX_VALUE ? j6 + 1 : Long.MAX_VALUE;
        byte b6 = (byte) 10;
        long jIndexOf = buffer.indexOf(b6, 0L, j7);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (j7 < buffer.size() && buffer.getByte(j7 - 1) == ((byte) 13) && buffer.getByte(j7) == b6) {
            return readUtf8Line(buffer, j7);
        }
        Buffer buffer2 = new Buffer();
        buffer.copyTo(buffer2, 0L, Math.min(32, buffer.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(buffer.size(), j6) + " content=" + buffer2.readByteString().hex() + (char) 8230);
    }

    public static final long commonResizeBuffer(Buffer.UnsafeCursor unsafeCursor, long j6) {
        l.d(unsafeCursor, "<this>");
        Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (!unsafeCursor.readWrite) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
        }
        long size = buffer.size();
        int i6 = 1;
        if (j6 <= size) {
            if (!(j6 >= 0)) {
                throw new IllegalArgumentException(("newSize < 0: " + j6).toString());
            }
            long j7 = size - j6;
            while (true) {
                if (j7 <= 0) {
                    break;
                }
                Segment segment = buffer.head;
                l.b(segment);
                Segment segment2 = segment.prev;
                l.b(segment2);
                int i7 = segment2.limit;
                long j8 = i7 - segment2.pos;
                if (j8 > j7) {
                    segment2.limit = i7 - ((int) j7);
                    break;
                }
                buffer.head = segment2.pop();
                SegmentPool.recycle(segment2);
                j7 -= j8;
            }
            unsafeCursor.setSegment$okio(null);
            unsafeCursor.offset = j6;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
        } else if (j6 > size) {
            long j9 = j6 - size;
            boolean z5 = true;
            while (j9 > 0) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i6);
                int iMin = (int) Math.min(j9, 8192 - segmentWritableSegment$okio.limit);
                segmentWritableSegment$okio.limit += iMin;
                j9 -= (long) iMin;
                if (z5) {
                    unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
                    unsafeCursor.offset = size;
                    unsafeCursor.data = segmentWritableSegment$okio.data;
                    int i8 = segmentWritableSegment$okio.limit;
                    unsafeCursor.start = i8 - iMin;
                    unsafeCursor.end = i8;
                    i6 = 1;
                    z5 = false;
                } else {
                    i6 = 1;
                }
            }
        }
        buffer.setSize$okio(j6);
        return size;
    }

    public static final int commonSeek(Buffer.UnsafeCursor unsafeCursor, long j6) {
        Segment segmentPush;
        l.d(unsafeCursor, "<this>");
        Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (j6 < -1 || j6 > buffer.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + j6 + " > size=" + buffer.size());
        }
        if (j6 == -1 || j6 == buffer.size()) {
            unsafeCursor.setSegment$okio(null);
            unsafeCursor.offset = j6;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
            return -1;
        }
        long size = buffer.size();
        Segment segment$okio = buffer.head;
        long j7 = 0;
        if (unsafeCursor.getSegment$okio() != null) {
            long j8 = unsafeCursor.offset;
            int i6 = unsafeCursor.start;
            Segment segment$okio2 = unsafeCursor.getSegment$okio();
            l.b(segment$okio2);
            long j9 = j8 - ((long) (i6 - segment$okio2.pos));
            if (j9 > j6) {
                segmentPush = segment$okio;
                segment$okio = unsafeCursor.getSegment$okio();
                size = j9;
            } else {
                segmentPush = unsafeCursor.getSegment$okio();
                j7 = j9;
            }
        } else {
            segmentPush = segment$okio;
        }
        if (size - j6 > j6 - j7) {
            while (true) {
                l.b(segmentPush);
                int i7 = segmentPush.limit;
                int i8 = segmentPush.pos;
                if (j6 < ((long) (i7 - i8)) + j7) {
                    break;
                }
                j7 += (long) (i7 - i8);
                segmentPush = segmentPush.next;
            }
        } else {
            while (size > j6) {
                l.b(segment$okio);
                segment$okio = segment$okio.prev;
                l.b(segment$okio);
                size -= (long) (segment$okio.limit - segment$okio.pos);
            }
            j7 = size;
            segmentPush = segment$okio;
        }
        if (unsafeCursor.readWrite) {
            l.b(segmentPush);
            if (segmentPush.shared) {
                Segment segmentUnsharedCopy = segmentPush.unsharedCopy();
                if (buffer.head == segmentPush) {
                    buffer.head = segmentUnsharedCopy;
                }
                segmentPush = segmentPush.push(segmentUnsharedCopy);
                Segment segment = segmentPush.prev;
                l.b(segment);
                segment.pop();
            }
        }
        unsafeCursor.setSegment$okio(segmentPush);
        unsafeCursor.offset = j6;
        l.b(segmentPush);
        unsafeCursor.data = segmentPush.data;
        int i9 = segmentPush.pos + ((int) (j6 - j7));
        unsafeCursor.start = i9;
        int i10 = segmentPush.limit;
        unsafeCursor.end = i10;
        return i10 - i9;
    }

    public static final int commonSelect(Buffer buffer, Options options) throws EOFException {
        l.d(buffer, "<this>");
        l.d(options, "options");
        int iSelectPrefix$default = selectPrefix$default(buffer, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        buffer.skip(options.getByteStrings$okio()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public static final void commonSkip(Buffer buffer, long j6) throws EOFException {
        l.d(buffer, "<this>");
        while (j6 > 0) {
            Segment segment = buffer.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j6, segment.limit - segment.pos);
            long j7 = iMin;
            buffer.setSize$okio(buffer.size() - j7);
            j6 -= j7;
            int i6 = segment.pos + iMin;
            segment.pos = i6;
            if (i6 == segment.limit) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    public static final ByteString commonSnapshot(Buffer buffer) {
        l.d(buffer, "<this>");
        if (buffer.size() <= 2147483647L) {
            return buffer.snapshot((int) buffer.size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + buffer.size()).toString());
    }

    public static final Segment commonWritableSegment(Buffer buffer, int i6) {
        l.d(buffer, "<this>");
        if (!(i6 >= 1 && i6 <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        Segment segment = buffer.head;
        if (segment != null) {
            l.b(segment);
            Segment segment2 = segment.prev;
            l.b(segment2);
            return (segment2.limit + i6 > 8192 || !segment2.owner) ? segment2.push(SegmentPool.take()) : segment2;
        }
        Segment segmentTake = SegmentPool.take();
        buffer.head = segmentTake;
        segmentTake.prev = segmentTake;
        segmentTake.next = segmentTake;
        return segmentTake;
    }

    public static final Buffer commonWrite(Buffer buffer, ByteString byteString, int i6, int i7) {
        l.d(buffer, "<this>");
        l.d(byteString, "byteString");
        byteString.write$okio(buffer, i6, i7);
        return buffer;
    }

    public static /* synthetic */ Buffer commonWrite$default(Buffer buffer, ByteString byteString, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = byteString.size();
        }
        l.d(buffer, "<this>");
        l.d(byteString, "byteString");
        byteString.write$okio(buffer, i6, i7);
        return buffer;
    }

    public static final long commonWriteAll(Buffer buffer, Source source) {
        l.d(buffer, "<this>");
        l.d(source, "source");
        long j6 = 0;
        while (true) {
            long j7 = source.read(buffer, 8192L);
            if (j7 == -1) {
                return j6;
            }
            j6 += j7;
        }
    }

    public static final Buffer commonWriteByte(Buffer buffer, int i6) {
        l.d(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i7 = segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = i7 + 1;
        bArr[i7] = (byte) i6;
        buffer.setSize$okio(buffer.size() + 1);
        return buffer;
    }

    public static final Buffer commonWriteDecimalLong(Buffer buffer, long j6) {
        boolean z5;
        l.d(buffer, "<this>");
        if (j6 == 0) {
            return buffer.writeByte(48);
        }
        int i6 = 1;
        if (j6 < 0) {
            j6 = -j6;
            if (j6 < 0) {
                return buffer.writeUtf8("-9223372036854775808");
            }
            z5 = true;
        } else {
            z5 = false;
        }
        if (j6 >= 100000000) {
            i6 = j6 < 1000000000000L ? j6 < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j6 < 1000000000 ? 9 : 10 : j6 < 100000000000L ? 11 : 12 : j6 < 1000000000000000L ? j6 < 10000000000000L ? 13 : j6 < 100000000000000L ? 14 : 15 : j6 < 100000000000000000L ? j6 < 10000000000000000L ? 16 : 17 : j6 < 1000000000000000000L ? 18 : 19;
        } else if (j6 >= 10000) {
            i6 = j6 < 1000000 ? j6 < 100000 ? 5 : 6 : j6 < 10000000 ? 7 : 8;
        } else if (j6 >= 100) {
            i6 = j6 < 1000 ? 3 : 4;
        } else if (j6 >= 10) {
            i6 = 2;
        }
        if (z5) {
            i6++;
        }
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i6);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i7 = segmentWritableSegment$okio.limit + i6;
        while (j6 != 0) {
            long j7 = 10;
            i7--;
            bArr[i7] = getHEX_DIGIT_BYTES()[(int) (j6 % j7)];
            j6 /= j7;
        }
        if (z5) {
            bArr[i7 - 1] = (byte) 45;
        }
        segmentWritableSegment$okio.limit += i6;
        buffer.setSize$okio(buffer.size() + ((long) i6));
        return buffer;
    }

    public static final Buffer commonWriteHexadecimalUnsignedLong(Buffer buffer, long j6) {
        l.d(buffer, "<this>");
        if (j6 == 0) {
            return buffer.writeByte(48);
        }
        long j7 = (j6 >>> 1) | j6;
        long j8 = j7 | (j7 >>> 2);
        long j9 = j8 | (j8 >>> 4);
        long j10 = j9 | (j9 >>> 8);
        long j11 = j10 | (j10 >>> 16);
        long j12 = j11 | (j11 >>> 32);
        long j13 = j12 - ((j12 >>> 1) & 6148914691236517205L);
        long j14 = ((j13 >>> 2) & 3689348814741910323L) + (j13 & 3689348814741910323L);
        long j15 = ((j14 >>> 4) + j14) & 1085102592571150095L;
        long j16 = j15 + (j15 >>> 8);
        long j17 = j16 + (j16 >>> 16);
        int i6 = (int) ((((j17 & 63) + ((j17 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i6);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i7 = segmentWritableSegment$okio.limit;
        for (int i8 = (i7 + i6) - 1; i8 >= i7; i8--) {
            bArr[i8] = getHEX_DIGIT_BYTES()[(int) (15 & j6)];
            j6 >>>= 4;
        }
        segmentWritableSegment$okio.limit += i6;
        buffer.setSize$okio(buffer.size() + ((long) i6));
        return buffer;
    }

    public static final Buffer commonWriteInt(Buffer buffer, int i6) {
        l.d(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(4);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i7 = segmentWritableSegment$okio.limit;
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((i6 >>> 24) & 255);
        int i9 = i8 + 1;
        bArr[i8] = (byte) ((i6 >>> 16) & 255);
        int i10 = i9 + 1;
        bArr[i9] = (byte) ((i6 >>> 8) & 255);
        bArr[i10] = (byte) (i6 & 255);
        segmentWritableSegment$okio.limit = i10 + 1;
        buffer.setSize$okio(buffer.size() + 4);
        return buffer;
    }

    public static final Buffer commonWriteLong(Buffer buffer, long j6) {
        l.d(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(8);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i6 = segmentWritableSegment$okio.limit;
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j6 >>> 56) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j6 >>> 48) & 255);
        int i9 = i8 + 1;
        bArr[i8] = (byte) ((j6 >>> 40) & 255);
        int i10 = i9 + 1;
        bArr[i9] = (byte) ((j6 >>> 32) & 255);
        int i11 = i10 + 1;
        bArr[i10] = (byte) ((j6 >>> 24) & 255);
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((j6 >>> 16) & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((j6 >>> 8) & 255);
        bArr[i13] = (byte) (j6 & 255);
        segmentWritableSegment$okio.limit = i13 + 1;
        buffer.setSize$okio(buffer.size() + 8);
        return buffer;
    }

    public static final Buffer commonWriteShort(Buffer buffer, int i6) {
        l.d(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i7 = segmentWritableSegment$okio.limit;
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((i6 >>> 8) & 255);
        bArr[i8] = (byte) (i6 & 255);
        segmentWritableSegment$okio.limit = i8 + 1;
        buffer.setSize$okio(buffer.size() + 2);
        return buffer;
    }

    public static final Buffer commonWriteUtf8(Buffer buffer, String str, int i6, int i7) {
        char cCharAt;
        long size;
        long j6;
        l.d(buffer, "<this>");
        l.d(str, "string");
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i6).toString());
        }
        if (!(i7 >= i6)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i7 + " < " + i6).toString());
        }
        if (!(i7 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i7 + " > " + str.length()).toString());
        }
        while (i6 < i7) {
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 < 128) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                byte[] bArr = segmentWritableSegment$okio.data;
                int i8 = segmentWritableSegment$okio.limit - i6;
                int iMin = Math.min(i7, 8192 - i8);
                int i9 = i6 + 1;
                bArr[i6 + i8] = (byte) cCharAt2;
                while (true) {
                    i6 = i9;
                    if (i6 >= iMin || (cCharAt = str.charAt(i6)) >= 128) {
                        break;
                    }
                    i9 = i6 + 1;
                    bArr[i6 + i8] = (byte) cCharAt;
                }
                int i10 = segmentWritableSegment$okio.limit;
                int i11 = (i8 + i6) - i10;
                segmentWritableSegment$okio.limit = i10 + i11;
                buffer.setSize$okio(buffer.size() + ((long) i11));
            } else {
                if (cCharAt2 < 2048) {
                    Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(2);
                    byte[] bArr2 = segmentWritableSegment$okio2.data;
                    int i12 = segmentWritableSegment$okio2.limit;
                    bArr2[i12] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i12 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio2.limit = i12 + 2;
                    size = buffer.size();
                    j6 = 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(3);
                    byte[] bArr3 = segmentWritableSegment$okio3.data;
                    int i13 = segmentWritableSegment$okio3.limit;
                    bArr3[i13] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i13 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i13 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio3.limit = i13 + 3;
                    size = buffer.size();
                    j6 = 3;
                } else {
                    int i14 = i6 + 1;
                    char cCharAt3 = i14 < i7 ? str.charAt(i14) : (char) 0;
                    if (cCharAt2 <= 56319) {
                        if (56320 <= cCharAt3 && cCharAt3 < 57344) {
                            int i15 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + DnsOverHttps.MAX_RESPONSE_SIZE;
                            Segment segmentWritableSegment$okio4 = buffer.writableSegment$okio(4);
                            byte[] bArr4 = segmentWritableSegment$okio4.data;
                            int i16 = segmentWritableSegment$okio4.limit;
                            bArr4[i16] = (byte) ((i15 >> 18) | 240);
                            bArr4[i16 + 1] = (byte) (((i15 >> 12) & 63) | 128);
                            bArr4[i16 + 2] = (byte) (((i15 >> 6) & 63) | 128);
                            bArr4[i16 + 3] = (byte) ((i15 & 63) | 128);
                            segmentWritableSegment$okio4.limit = i16 + 4;
                            buffer.setSize$okio(buffer.size() + 4);
                            i6 += 2;
                        }
                    }
                    buffer.writeByte(63);
                    i6 = i14;
                }
                buffer.setSize$okio(size + j6);
                i6++;
            }
        }
        return buffer;
    }

    public static final Buffer commonWriteUtf8CodePoint(Buffer buffer, int i6) {
        long size;
        long j6;
        l.d(buffer, "<this>");
        if (i6 < 128) {
            buffer.writeByte(i6);
        } else {
            if (i6 < 2048) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
                byte[] bArr = segmentWritableSegment$okio.data;
                int i7 = segmentWritableSegment$okio.limit;
                bArr[i7] = (byte) ((i6 >> 6) | 192);
                bArr[i7 + 1] = (byte) ((i6 & 63) | 128);
                segmentWritableSegment$okio.limit = i7 + 2;
                size = buffer.size();
                j6 = 2;
            } else {
                boolean z5 = false;
                if (55296 <= i6 && i6 < 57344) {
                    z5 = true;
                }
                if (z5) {
                    buffer.writeByte(63);
                } else if (i6 < 65536) {
                    Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(3);
                    byte[] bArr2 = segmentWritableSegment$okio2.data;
                    int i8 = segmentWritableSegment$okio2.limit;
                    bArr2[i8] = (byte) ((i6 >> 12) | 224);
                    bArr2[i8 + 1] = (byte) (((i6 >> 6) & 63) | 128);
                    bArr2[i8 + 2] = (byte) ((i6 & 63) | 128);
                    segmentWritableSegment$okio2.limit = i8 + 3;
                    size = buffer.size();
                    j6 = 3;
                } else {
                    if (i6 > 1114111) {
                        throw new IllegalArgumentException("Unexpected code point: 0x" + _UtilKt.toHexString(i6));
                    }
                    Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(4);
                    byte[] bArr3 = segmentWritableSegment$okio3.data;
                    int i9 = segmentWritableSegment$okio3.limit;
                    bArr3[i9] = (byte) ((i6 >> 18) | 240);
                    bArr3[i9 + 1] = (byte) (((i6 >> 12) & 63) | 128);
                    bArr3[i9 + 2] = (byte) (((i6 >> 6) & 63) | 128);
                    bArr3[i9 + 3] = (byte) ((i6 & 63) | 128);
                    segmentWritableSegment$okio3.limit = i9 + 4;
                    size = buffer.size();
                    j6 = 4;
                }
            }
            buffer.setSize$okio(size + j6);
        }
        return buffer;
    }

    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static /* synthetic */ void getHEX_DIGIT_BYTES$annotations() {
    }

    public static final boolean rangeEquals(Segment segment, int i6, byte[] bArr, int i7, int i8) {
        l.d(segment, "segment");
        l.d(bArr, "bytes");
        int i9 = segment.limit;
        byte[] bArr2 = segment.data;
        while (i7 < i8) {
            if (i6 == i9) {
                segment = segment.next;
                l.b(segment);
                byte[] bArr3 = segment.data;
                bArr2 = bArr3;
                i6 = segment.pos;
                i9 = segment.limit;
            }
            if (bArr2[i6] != bArr[i7]) {
                return false;
            }
            i6++;
            i7++;
        }
        return true;
    }

    public static final String readUtf8Line(Buffer buffer, long j6) throws EOFException {
        l.d(buffer, "<this>");
        if (j6 > 0) {
            long j7 = j6 - 1;
            if (buffer.getByte(j7) == ((byte) 13)) {
                String utf8 = buffer.readUtf8(j7);
                buffer.skip(2L);
                return utf8;
            }
        }
        String utf82 = buffer.readUtf8(j6);
        buffer.skip(1L);
        return utf82;
    }

    public static final <T> T seek(Buffer buffer, long j6, p pVar) {
        l.d(buffer, "<this>");
        l.d(pVar, "lambda");
        Segment segment = buffer.head;
        if (segment == null) {
            return (T) pVar.invoke(null, -1L);
        }
        if (buffer.size() - j6 < j6) {
            long size = buffer.size();
            while (size > j6) {
                segment = segment.prev;
                l.b(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            return (T) pVar.invoke(segment, Long.valueOf(size));
        }
        long j7 = 0;
        while (true) {
            long j8 = ((long) (segment.limit - segment.pos)) + j7;
            if (j8 > j6) {
                return (T) pVar.invoke(segment, Long.valueOf(j7));
            }
            segment = segment.next;
            l.b(segment);
            j7 = j8;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if (r19 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int selectPrefix(Buffer buffer, Options options, boolean z5) {
        int i6;
        int i7;
        int i8;
        int i9;
        Segment segment;
        l.d(buffer, "<this>");
        l.d(options, "options");
        Segment segment2 = buffer.head;
        if (segment2 != null) {
            byte[] bArr = segment2.data;
            int i10 = segment2.pos;
            int i11 = segment2.limit;
            int[] trie$okio = options.getTrie$okio();
            Segment segment3 = segment2;
            int i12 = 0;
            int i13 = -1;
            loop0: while (true) {
                int i14 = i12 + 1;
                int i15 = trie$okio[i12];
                int i16 = i14 + 1;
                int i17 = trie$okio[i14];
                if (i17 != -1) {
                    i13 = i17;
                }
                if (segment3 == null) {
                    break;
                }
                if (i15 >= 0) {
                    i6 = i10 + 1;
                    int i18 = bArr[i10] & 255;
                    int i19 = i16 + i15;
                    while (i16 != i19) {
                        if (i18 == trie$okio[i16]) {
                            i7 = trie$okio[i16 + i15];
                            if (i6 == i11) {
                                segment3 = segment3.next;
                                l.b(segment3);
                                i6 = segment3.pos;
                                bArr = segment3.data;
                                i11 = segment3.limit;
                                if (segment3 == segment2) {
                                    segment3 = null;
                                }
                            }
                        } else {
                            i16++;
                        }
                    }
                    return i13;
                }
                int i20 = i16 + (i15 * (-1));
                while (true) {
                    int i21 = i10 + 1;
                    int i22 = i16 + 1;
                    if ((bArr[i10] & 255) != trie$okio[i16]) {
                        return i13;
                    }
                    boolean z6 = i22 == i20;
                    if (i21 == i11) {
                        l.b(segment3);
                        Segment segment4 = segment3.next;
                        l.b(segment4);
                        i9 = segment4.pos;
                        byte[] bArr2 = segment4.data;
                        i8 = segment4.limit;
                        if (segment4 != segment2) {
                            segment = segment4;
                            bArr = bArr2;
                        } else {
                            if (!z6) {
                                break loop0;
                            }
                            bArr = bArr2;
                            segment = null;
                        }
                    } else {
                        Segment segment5 = segment3;
                        i8 = i11;
                        i9 = i21;
                        segment = segment5;
                    }
                    if (z6) {
                        i7 = trie$okio[i22];
                        i6 = i9;
                        i11 = i8;
                        segment3 = segment;
                        break;
                    }
                    i10 = i9;
                    i11 = i8;
                    i16 = i22;
                    segment3 = segment;
                }
                if (i7 >= 0) {
                    return i7;
                }
                i12 = -i7;
                i10 = i6;
            }
        } else {
            return z5 ? -2 : -1;
        }
    }

    public static /* synthetic */ int selectPrefix$default(Buffer buffer, Options options, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return selectPrefix(buffer, options, z5);
    }

    public static final long commonIndexOf(Buffer buffer, ByteString byteString, long j6) {
        long size;
        long j7;
        long j8 = j6;
        l.d(buffer, "<this>");
        l.d(byteString, "bytes");
        if (!(byteString.size() > 0)) {
            throw new IllegalArgumentException("bytes is empty".toString());
        }
        long j9 = 0;
        if (!(j8 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j8).toString());
        }
        Segment segment = buffer.head;
        if (segment == null) {
            return -1L;
        }
        if (buffer.size() - j8 < j8) {
            size = buffer.size();
            while (size > j8) {
                segment = segment.prev;
                l.b(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            byte[] bArrInternalArray$okio = byteString.internalArray$okio();
            byte b6 = bArrInternalArray$okio[0];
            int size2 = byteString.size();
            long size3 = (buffer.size() - ((long) size2)) + 1;
            while (size < size3) {
                byte[] bArr = segment.data;
                int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + size3) - size);
                for (int i6 = (int) ((((long) segment.pos) + j8) - size); i6 < iMin; i6++) {
                    if (bArr[i6] == b6 && rangeEquals(segment, i6 + 1, bArrInternalArray$okio, 1, size2)) {
                        j7 = i6 - segment.pos;
                    }
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                l.b(segment);
                j8 = size;
            }
            return -1L;
        }
        while (true) {
            long j10 = ((long) (segment.limit - segment.pos)) + j9;
            if (j10 > j8) {
                break;
            }
            segment = segment.next;
            l.b(segment);
            j9 = j10;
        }
        byte[] bArrInternalArray$okio2 = byteString.internalArray$okio();
        byte b7 = bArrInternalArray$okio2[0];
        int size4 = byteString.size();
        long size5 = (buffer.size() - ((long) size4)) + 1;
        size = j9;
        while (size < size5) {
            byte[] bArr2 = segment.data;
            long j11 = j8;
            int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + size5) - size);
            for (int i7 = (int) ((((long) segment.pos) + j11) - size); i7 < iMin2; i7++) {
                if (bArr2[i7] == b7 && rangeEquals(segment, i7 + 1, bArrInternalArray$okio2, 1, size4)) {
                    j7 = i7 - segment.pos;
                }
            }
            size += (long) (segment.limit - segment.pos);
            segment = segment.next;
            l.b(segment);
            j8 = size;
        }
        return -1L;
        return j7 + size;
    }

    public static final int commonRead(Buffer buffer, byte[] bArr, int i6, int i7) {
        l.d(buffer, "<this>");
        l.d(bArr, "sink");
        _UtilKt.checkOffsetAndCount(bArr.length, i6, i7);
        Segment segment = buffer.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i7, segment.limit - segment.pos);
        byte[] bArr2 = segment.data;
        int i8 = segment.pos;
        i.d(bArr2, bArr, i6, i8, i8 + iMin);
        segment.pos += iMin;
        buffer.setSize$okio(buffer.size() - ((long) iMin));
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    public static final byte[] commonReadByteArray(Buffer buffer, long j6) throws EOFException {
        l.d(buffer, "<this>");
        if (!(j6 >= 0 && j6 <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j6).toString());
        }
        if (buffer.size() < j6) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j6];
        buffer.readFully(bArr);
        return bArr;
    }

    public static final ByteString commonReadByteString(Buffer buffer, long j6) throws EOFException {
        l.d(buffer, "<this>");
        if (!(j6 >= 0 && j6 <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j6).toString());
        }
        if (buffer.size() < j6) {
            throw new EOFException();
        }
        if (j6 < 4096) {
            return new ByteString(buffer.readByteArray(j6));
        }
        ByteString byteStringSnapshot = buffer.snapshot((int) j6);
        buffer.skip(j6);
        return byteStringSnapshot;
    }

    public static final void commonReadFully(Buffer buffer, byte[] bArr) throws EOFException {
        l.d(buffer, "<this>");
        l.d(bArr, "sink");
        int i6 = 0;
        while (i6 < bArr.length) {
            int i7 = buffer.read(bArr, i6, bArr.length - i6);
            if (i7 == -1) {
                throw new EOFException();
            }
            i6 += i7;
        }
    }

    public static final ByteString commonSnapshot(Buffer buffer, int i6) {
        l.d(buffer, "<this>");
        if (i6 == 0) {
            return ByteString.EMPTY;
        }
        _UtilKt.checkOffsetAndCount(buffer.size(), 0L, i6);
        Segment segment = buffer.head;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i6) {
            l.b(segment);
            int i10 = segment.limit;
            int i11 = segment.pos;
            if (i10 == i11) {
                throw new AssertionError("s.limit == s.pos");
            }
            i8 += i10 - i11;
            i9++;
            segment = segment.next;
        }
        byte[][] bArr = new byte[i9][];
        int[] iArr = new int[i9 * 2];
        Segment segment2 = buffer.head;
        int i12 = 0;
        while (i7 < i6) {
            l.b(segment2);
            bArr[i12] = segment2.data;
            i7 += segment2.limit - segment2.pos;
            iArr[i12] = Math.min(i7, i6);
            iArr[i12 + i9] = segment2.pos;
            segment2.shared = true;
            i12++;
            segment2 = segment2.next;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    public static final Buffer commonWrite(Buffer buffer, Source source, long j6) throws EOFException {
        l.d(buffer, "<this>");
        l.d(source, "source");
        while (j6 > 0) {
            long j7 = source.read(buffer, j6);
            if (j7 == -1) {
                throw new EOFException();
            }
            j6 -= j7;
        }
        return buffer;
    }

    public static final long commonRead(Buffer buffer, Buffer buffer2, long j6) {
        l.d(buffer, "<this>");
        l.d(buffer2, "sink");
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (buffer.size() == 0) {
            return -1L;
        }
        if (j6 > buffer.size()) {
            j6 = buffer.size();
        }
        buffer2.write(buffer, j6);
        return j6;
    }

    public static final Buffer commonWrite(Buffer buffer, byte[] bArr) {
        l.d(buffer, "<this>");
        l.d(bArr, "source");
        return buffer.write(bArr, 0, bArr.length);
    }

    public static final Buffer commonWrite(Buffer buffer, byte[] bArr, int i6, int i7) {
        l.d(buffer, "<this>");
        l.d(bArr, "source");
        long j6 = i7;
        _UtilKt.checkOffsetAndCount(bArr.length, i6, j6);
        int i8 = i7 + i6;
        while (i6 < i8) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
            int iMin = Math.min(i8 - i6, 8192 - segmentWritableSegment$okio.limit);
            int i9 = i6 + iMin;
            i.d(bArr, segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, i6, i9);
            segmentWritableSegment$okio.limit += iMin;
            i6 = i9;
        }
        buffer.setSize$okio(buffer.size() + j6);
        return buffer;
    }

    public static final void commonWrite(Buffer buffer, Buffer buffer2, long j6) {
        Segment segment;
        l.d(buffer, "<this>");
        l.d(buffer2, "source");
        if (!(buffer2 != buffer)) {
            throw new IllegalArgumentException("source == this".toString());
        }
        _UtilKt.checkOffsetAndCount(buffer2.size(), 0L, j6);
        while (j6 > 0) {
            Segment segment2 = buffer2.head;
            l.b(segment2);
            int i6 = segment2.limit;
            l.b(buffer2.head);
            if (j6 < i6 - r2.pos) {
                Segment segment3 = buffer.head;
                if (segment3 != null) {
                    l.b(segment3);
                    segment = segment3.prev;
                } else {
                    segment = null;
                }
                if (segment != null && segment.owner) {
                    if ((((long) segment.limit) + j6) - ((long) (segment.shared ? 0 : segment.pos)) <= 8192) {
                        Segment segment4 = buffer2.head;
                        l.b(segment4);
                        segment4.writeTo(segment, (int) j6);
                        buffer2.setSize$okio(buffer2.size() - j6);
                        buffer.setSize$okio(buffer.size() + j6);
                        return;
                    }
                }
                Segment segment5 = buffer2.head;
                l.b(segment5);
                buffer2.head = segment5.split((int) j6);
            }
            Segment segment6 = buffer2.head;
            l.b(segment6);
            long j7 = segment6.limit - segment6.pos;
            buffer2.head = segment6.pop();
            Segment segment7 = buffer.head;
            if (segment7 == null) {
                buffer.head = segment6;
                segment6.prev = segment6;
                segment6.next = segment6;
            } else {
                l.b(segment7);
                Segment segment8 = segment7.prev;
                l.b(segment8);
                segment8.push(segment6).compact();
            }
            buffer2.setSize$okio(buffer2.size() - j7);
            buffer.setSize$okio(buffer.size() + j7);
            j6 -= j7;
        }
    }
}
