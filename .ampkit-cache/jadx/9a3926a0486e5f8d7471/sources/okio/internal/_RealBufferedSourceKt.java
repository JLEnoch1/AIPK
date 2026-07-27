package okio.internal;

import java.io.EOFException;
import kotlin.jvm.internal.l;
import kotlin.text.b;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Options;
import okio.PeekSource;
import okio.RealBufferedSource;
import okio.Sink;
import okio.Timeout;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class _RealBufferedSourceKt {
    public static final void commonClose(RealBufferedSource realBufferedSource) throws EOFException {
        l.d(realBufferedSource, "<this>");
        if (realBufferedSource.closed) {
            return;
        }
        realBufferedSource.closed = true;
        realBufferedSource.source.close();
        realBufferedSource.bufferField.clear();
    }

    public static final boolean commonExhausted(RealBufferedSource realBufferedSource) {
        l.d(realBufferedSource, "<this>");
        if (!realBufferedSource.closed) {
            return realBufferedSource.bufferField.exhausted() && realBufferedSource.source.read(realBufferedSource.bufferField, 8192L) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    public static final long commonIndexOf(RealBufferedSource realBufferedSource, byte b6, long j6, long j7) {
        l.d(realBufferedSource, "<this>");
        if (!(!realBufferedSource.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!(0 <= j6 && j6 <= j7)) {
            throw new IllegalArgumentException(("fromIndex=" + j6 + " toIndex=" + j7).toString());
        }
        while (j6 < j7) {
            long jIndexOf = realBufferedSource.bufferField.indexOf(b6, j6, j7);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            long size = realBufferedSource.bufferField.size();
            if (size >= j7 || realBufferedSource.source.read(realBufferedSource.bufferField, 8192L) == -1) {
                break;
            }
            j6 = Math.max(j6, size);
        }
        return -1L;
    }

    public static final long commonIndexOfElement(RealBufferedSource realBufferedSource, ByteString byteString, long j6) {
        l.d(realBufferedSource, "<this>");
        l.d(byteString, "targetBytes");
        if (!(!realBufferedSource.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long jIndexOfElement = realBufferedSource.bufferField.indexOfElement(byteString, j6);
            if (jIndexOfElement != -1) {
                return jIndexOfElement;
            }
            long size = realBufferedSource.bufferField.size();
            if (realBufferedSource.source.read(realBufferedSource.bufferField, 8192L) == -1) {
                return -1L;
            }
            j6 = Math.max(j6, size);
        }
    }

    public static final BufferedSource commonPeek(RealBufferedSource realBufferedSource) {
        l.d(realBufferedSource, "<this>");
        return Okio.buffer(new PeekSource(realBufferedSource));
    }

    public static final boolean commonRangeEquals(RealBufferedSource realBufferedSource, long j6, ByteString byteString, int i6, int i7) {
        l.d(realBufferedSource, "<this>");
        l.d(byteString, "bytes");
        if (!(!realBufferedSource.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j6 < 0 || i6 < 0 || i7 < 0 || byteString.size() - i6 < i7) {
            return false;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            long j7 = ((long) i8) + j6;
            if (!realBufferedSource.request(1 + j7) || realBufferedSource.bufferField.getByte(j7) != byteString.getByte(i6 + i8)) {
                return false;
            }
        }
        return true;
    }

    public static final int commonRead(RealBufferedSource realBufferedSource, byte[] bArr, int i6, int i7) {
        l.d(realBufferedSource, "<this>");
        l.d(bArr, "sink");
        long j6 = i7;
        _UtilKt.checkOffsetAndCount(bArr.length, i6, j6);
        if (realBufferedSource.bufferField.size() == 0 && realBufferedSource.source.read(realBufferedSource.bufferField, 8192L) == -1) {
            return -1;
        }
        return realBufferedSource.bufferField.read(bArr, i6, (int) Math.min(j6, realBufferedSource.bufferField.size()));
    }

    public static final long commonReadAll(RealBufferedSource realBufferedSource, Sink sink) {
        Buffer buffer;
        l.d(realBufferedSource, "<this>");
        l.d(sink, "sink");
        long j6 = 0;
        while (true) {
            long j7 = realBufferedSource.source.read(realBufferedSource.bufferField, 8192L);
            buffer = realBufferedSource.bufferField;
            if (j7 == -1) {
                break;
            }
            long jCompleteSegmentByteCount = buffer.completeSegmentByteCount();
            if (jCompleteSegmentByteCount > 0) {
                j6 += jCompleteSegmentByteCount;
                sink.write(realBufferedSource.bufferField, jCompleteSegmentByteCount);
            }
        }
        if (buffer.size() <= 0) {
            return j6;
        }
        long size = j6 + realBufferedSource.bufferField.size();
        Buffer buffer2 = realBufferedSource.bufferField;
        sink.write(buffer2, buffer2.size());
        return size;
    }

    public static final byte commonReadByte(RealBufferedSource realBufferedSource) throws EOFException {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(1L);
        return realBufferedSource.bufferField.readByte();
    }

    public static final byte[] commonReadByteArray(RealBufferedSource realBufferedSource) {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.bufferField.writeAll(realBufferedSource.source);
        return realBufferedSource.bufferField.readByteArray();
    }

    public static final ByteString commonReadByteString(RealBufferedSource realBufferedSource) {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.bufferField.writeAll(realBufferedSource.source);
        return realBufferedSource.bufferField.readByteString();
    }

    public static final long commonReadDecimalLong(RealBufferedSource realBufferedSource) throws EOFException {
        byte b6;
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(1L);
        long j6 = 0;
        while (true) {
            long j7 = j6 + 1;
            if (!realBufferedSource.request(j7)) {
                break;
            }
            b6 = realBufferedSource.bufferField.getByte(j6);
            if ((b6 < ((byte) 48) || b6 > ((byte) 57)) && !(j6 == 0 && b6 == ((byte) 45))) {
                break;
            }
            j6 = j7;
        }
        if (j6 == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected a digit or '-' but was 0x");
            String string = Integer.toString(b6, b.a(b.a(16)));
            l.c(string, "toString(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return realBufferedSource.bufferField.readDecimalLong();
    }

    public static final void commonReadFully(RealBufferedSource realBufferedSource, Buffer buffer, long j6) throws EOFException {
        l.d(realBufferedSource, "<this>");
        l.d(buffer, "sink");
        try {
            realBufferedSource.require(j6);
            realBufferedSource.bufferField.readFully(buffer, j6);
        } catch (EOFException e6) {
            buffer.writeAll(realBufferedSource.bufferField);
            throw e6;
        }
    }

    public static final long commonReadHexadecimalUnsignedLong(RealBufferedSource realBufferedSource) throws EOFException {
        byte b6;
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(1L);
        int i6 = 0;
        while (true) {
            int i7 = i6 + 1;
            if (!realBufferedSource.request(i7)) {
                break;
            }
            b6 = realBufferedSource.bufferField.getByte(i6);
            if ((b6 < ((byte) 48) || b6 > ((byte) 57)) && ((b6 < ((byte) 97) || b6 > ((byte) 102)) && (b6 < ((byte) 65) || b6 > ((byte) 70)))) {
                break;
            }
            i6 = i7;
        }
        if (i6 == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            String string = Integer.toString(b6, b.a(b.a(16)));
            l.c(string, "toString(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return realBufferedSource.bufferField.readHexadecimalUnsignedLong();
    }

    public static final int commonReadInt(RealBufferedSource realBufferedSource) throws EOFException {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(4L);
        return realBufferedSource.bufferField.readInt();
    }

    public static final int commonReadIntLe(RealBufferedSource realBufferedSource) throws EOFException {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(4L);
        return realBufferedSource.bufferField.readIntLe();
    }

    public static final long commonReadLong(RealBufferedSource realBufferedSource) throws EOFException {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(8L);
        return realBufferedSource.bufferField.readLong();
    }

    public static final long commonReadLongLe(RealBufferedSource realBufferedSource) throws EOFException {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(8L);
        return realBufferedSource.bufferField.readLongLe();
    }

    public static final short commonReadShort(RealBufferedSource realBufferedSource) throws EOFException {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(2L);
        return realBufferedSource.bufferField.readShort();
    }

    public static final short commonReadShortLe(RealBufferedSource realBufferedSource) throws EOFException {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(2L);
        return realBufferedSource.bufferField.readShortLe();
    }

    public static final String commonReadUtf8(RealBufferedSource realBufferedSource) {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.bufferField.writeAll(realBufferedSource.source);
        return realBufferedSource.bufferField.readUtf8();
    }

    public static final int commonReadUtf8CodePoint(RealBufferedSource realBufferedSource) throws EOFException {
        long j6;
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(1L);
        byte b6 = realBufferedSource.bufferField.getByte(0L);
        if ((b6 & 224) == 192) {
            j6 = 2;
        } else {
            if ((b6 & 240) != 224) {
                if ((b6 & 248) == 240) {
                    j6 = 4;
                }
                return realBufferedSource.bufferField.readUtf8CodePoint();
            }
            j6 = 3;
        }
        realBufferedSource.require(j6);
        return realBufferedSource.bufferField.readUtf8CodePoint();
    }

    public static final String commonReadUtf8Line(RealBufferedSource realBufferedSource) {
        l.d(realBufferedSource, "<this>");
        long jIndexOf = realBufferedSource.indexOf((byte) 10);
        if (jIndexOf != -1) {
            return _BufferKt.readUtf8Line(realBufferedSource.bufferField, jIndexOf);
        }
        if (realBufferedSource.bufferField.size() != 0) {
            return realBufferedSource.readUtf8(realBufferedSource.bufferField.size());
        }
        return null;
    }

    public static final String commonReadUtf8LineStrict(RealBufferedSource realBufferedSource, long j6) throws EOFException {
        l.d(realBufferedSource, "<this>");
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j6).toString());
        }
        long j7 = j6 == Long.MAX_VALUE ? Long.MAX_VALUE : j6 + 1;
        byte b6 = (byte) 10;
        long jIndexOf = realBufferedSource.indexOf(b6, 0L, j7);
        if (jIndexOf != -1) {
            return _BufferKt.readUtf8Line(realBufferedSource.bufferField, jIndexOf);
        }
        if (j7 < Long.MAX_VALUE && realBufferedSource.request(j7) && realBufferedSource.bufferField.getByte(j7 - 1) == ((byte) 13) && realBufferedSource.request(1 + j7) && realBufferedSource.bufferField.getByte(j7) == b6) {
            return _BufferKt.readUtf8Line(realBufferedSource.bufferField, j7);
        }
        Buffer buffer = new Buffer();
        Buffer buffer2 = realBufferedSource.bufferField;
        buffer2.copyTo(buffer, 0L, Math.min(32, buffer2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(realBufferedSource.bufferField.size(), j6) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    public static final boolean commonRequest(RealBufferedSource realBufferedSource, long j6) {
        l.d(realBufferedSource, "<this>");
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (!(!realBufferedSource.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (realBufferedSource.bufferField.size() < j6) {
            if (realBufferedSource.source.read(realBufferedSource.bufferField, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    public static final void commonRequire(RealBufferedSource realBufferedSource, long j6) throws EOFException {
        l.d(realBufferedSource, "<this>");
        if (!realBufferedSource.request(j6)) {
            throw new EOFException();
        }
    }

    public static final int commonSelect(RealBufferedSource realBufferedSource, Options options) throws EOFException {
        l.d(realBufferedSource, "<this>");
        l.d(options, "options");
        if (!(!realBufferedSource.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            int iSelectPrefix = _BufferKt.selectPrefix(realBufferedSource.bufferField, options, true);
            if (iSelectPrefix != -2) {
                if (iSelectPrefix == -1) {
                    return -1;
                }
                realBufferedSource.bufferField.skip(options.getByteStrings$okio()[iSelectPrefix].size());
                return iSelectPrefix;
            }
        } while (realBufferedSource.source.read(realBufferedSource.bufferField, 8192L) != -1);
        return -1;
    }

    public static final void commonSkip(RealBufferedSource realBufferedSource, long j6) throws EOFException {
        l.d(realBufferedSource, "<this>");
        if (!(!realBufferedSource.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j6 > 0) {
            if (realBufferedSource.bufferField.size() == 0 && realBufferedSource.source.read(realBufferedSource.bufferField, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j6, realBufferedSource.bufferField.size());
            realBufferedSource.bufferField.skip(jMin);
            j6 -= jMin;
        }
    }

    public static final Timeout commonTimeout(RealBufferedSource realBufferedSource) {
        l.d(realBufferedSource, "<this>");
        return realBufferedSource.source.timeout();
    }

    public static final String commonToString(RealBufferedSource realBufferedSource) {
        l.d(realBufferedSource, "<this>");
        return "buffer(" + realBufferedSource.source + ')';
    }

    public static final long commonIndexOf(RealBufferedSource realBufferedSource, ByteString byteString, long j6) {
        l.d(realBufferedSource, "<this>");
        l.d(byteString, "bytes");
        if (!(!realBufferedSource.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long jIndexOf = realBufferedSource.bufferField.indexOf(byteString, j6);
            if (jIndexOf != -1) {
                return jIndexOf;
            }
            long size = realBufferedSource.bufferField.size();
            if (realBufferedSource.source.read(realBufferedSource.bufferField, 8192L) == -1) {
                return -1L;
            }
            j6 = Math.max(j6, (size - ((long) byteString.size())) + 1);
        }
    }

    public static final long commonRead(RealBufferedSource realBufferedSource, Buffer buffer, long j6) {
        l.d(realBufferedSource, "<this>");
        l.d(buffer, "sink");
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (!(true ^ realBufferedSource.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        if (realBufferedSource.bufferField.size() == 0 && realBufferedSource.source.read(realBufferedSource.bufferField, 8192L) == -1) {
            return -1L;
        }
        return realBufferedSource.bufferField.read(buffer, Math.min(j6, realBufferedSource.bufferField.size()));
    }

    public static final byte[] commonReadByteArray(RealBufferedSource realBufferedSource, long j6) throws EOFException {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(j6);
        return realBufferedSource.bufferField.readByteArray(j6);
    }

    public static final ByteString commonReadByteString(RealBufferedSource realBufferedSource, long j6) throws EOFException {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(j6);
        return realBufferedSource.bufferField.readByteString(j6);
    }

    public static final void commonReadFully(RealBufferedSource realBufferedSource, byte[] bArr) throws EOFException {
        l.d(realBufferedSource, "<this>");
        l.d(bArr, "sink");
        try {
            realBufferedSource.require(bArr.length);
            realBufferedSource.bufferField.readFully(bArr);
        } catch (EOFException e6) {
            int i6 = 0;
            while (realBufferedSource.bufferField.size() > 0) {
                Buffer buffer = realBufferedSource.bufferField;
                int i7 = buffer.read(bArr, i6, (int) buffer.size());
                if (i7 == -1) {
                    throw new AssertionError();
                }
                i6 += i7;
            }
            throw e6;
        }
    }

    public static final String commonReadUtf8(RealBufferedSource realBufferedSource, long j6) throws EOFException {
        l.d(realBufferedSource, "<this>");
        realBufferedSource.require(j6);
        return realBufferedSource.bufferField.readUtf8(j6);
    }
}
