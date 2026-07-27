package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okio.internal._SegmentedByteStringKt;

/* JADX INFO: loaded from: classes.dex */
public final class SegmentedByteString extends ByteString {
    private final transient int[] directory;
    private final transient byte[][] segments;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedByteString(byte[][] bArr, int[] iArr) {
        super(ByteString.EMPTY.getData$okio());
        kotlin.jvm.internal.l.d(bArr, "segments");
        kotlin.jvm.internal.l.d(iArr, "directory");
        this.segments = bArr;
        this.directory = iArr;
    }

    private final ByteString toByteString() {
        return new ByteString(toByteArray());
    }

    private final Object writeReplace() {
        return toByteString();
    }

    @Override // okio.ByteString
    public ByteBuffer asByteBuffer() {
        ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
        kotlin.jvm.internal.l.c(byteBufferAsReadOnlyBuffer, "wrap(toByteArray()).asReadOnlyBuffer()");
        return byteBufferAsReadOnlyBuffer;
    }

    @Override // okio.ByteString
    public String base64() {
        return toByteString().base64();
    }

    @Override // okio.ByteString
    public String base64Url() {
        return toByteString().base64Url();
    }

    @Override // okio.ByteString
    public void copyInto(int i6, byte[] bArr, int i7, int i8) {
        kotlin.jvm.internal.l.d(bArr, "target");
        long j6 = i8;
        _UtilKt.checkOffsetAndCount(size(), i6, j6);
        _UtilKt.checkOffsetAndCount(bArr.length, i7, j6);
        int i9 = i8 + i6;
        int iSegment = _SegmentedByteStringKt.segment(this, i6);
        while (i6 < i9) {
            int i10 = iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1];
            int i11 = getDirectory$okio()[iSegment] - i10;
            int i12 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i9, i11 + i10) - i6;
            int i13 = i12 + (i6 - i10);
            kotlin.collections.i.d(getSegments$okio()[iSegment], bArr, i7, i13, i13 + iMin);
            i7 += iMin;
            i6 += iMin;
            iSegment++;
        }
    }

    @Override // okio.ByteString
    public ByteString digest$okio(String str) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.l.d(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = getSegments$okio().length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int i8 = getDirectory$okio()[length + i6];
            int i9 = getDirectory$okio()[i6];
            messageDigest.update(getSegments$okio()[i6], i8, i9 - i7);
            i6++;
            i7 = i9;
        }
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.l.c(bArrDigest, "digestBytes");
        return new ByteString(bArrDigest);
    }

    @Override // okio.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == size() && rangeEquals(0, byteString, 0, size())) {
                return true;
            }
        }
        return false;
    }

    public final int[] getDirectory$okio() {
        return this.directory;
    }

    public final byte[][] getSegments$okio() {
        return this.segments;
    }

    @Override // okio.ByteString
    public int getSize$okio() {
        return getDirectory$okio()[getSegments$okio().length - 1];
    }

    @Override // okio.ByteString
    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = getSegments$okio().length;
        int i6 = 0;
        int i7 = 1;
        int i8 = 0;
        while (i6 < length) {
            int i9 = getDirectory$okio()[length + i6];
            int i10 = getDirectory$okio()[i6];
            byte[] bArr = getSegments$okio()[i6];
            int i11 = (i10 - i8) + i9;
            while (i9 < i11) {
                i7 = (i7 * 31) + bArr[i9];
                i9++;
            }
            i6++;
            i8 = i10;
        }
        setHashCode$okio(i7);
        return i7;
    }

    @Override // okio.ByteString
    public String hex() {
        return toByteString().hex();
    }

    @Override // okio.ByteString
    public ByteString hmac$okio(String str, ByteString byteString) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.l.d(str, "algorithm");
        kotlin.jvm.internal.l.d(byteString, "key");
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            int length = getSegments$okio().length;
            int i6 = 0;
            int i7 = 0;
            while (i6 < length) {
                int i8 = getDirectory$okio()[length + i6];
                int i9 = getDirectory$okio()[i6];
                mac.update(getSegments$okio()[i6], i8, i9 - i7);
                i6++;
                i7 = i9;
            }
            byte[] bArrDoFinal = mac.doFinal();
            kotlin.jvm.internal.l.c(bArrDoFinal, "mac.doFinal()");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    @Override // okio.ByteString
    public int indexOf(byte[] bArr, int i6) {
        kotlin.jvm.internal.l.d(bArr, "other");
        return toByteString().indexOf(bArr, i6);
    }

    @Override // okio.ByteString
    public byte[] internalArray$okio() {
        return toByteArray();
    }

    @Override // okio.ByteString
    public byte internalGet$okio(int i6) {
        _UtilKt.checkOffsetAndCount(getDirectory$okio()[getSegments$okio().length - 1], i6, 1L);
        int iSegment = _SegmentedByteStringKt.segment(this, i6);
        return getSegments$okio()[iSegment][(i6 - (iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1])) + getDirectory$okio()[getSegments$okio().length + iSegment]];
    }

    @Override // okio.ByteString
    public int lastIndexOf(byte[] bArr, int i6) {
        kotlin.jvm.internal.l.d(bArr, "other");
        return toByteString().lastIndexOf(bArr, i6);
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i6, ByteString byteString, int i7, int i8) {
        kotlin.jvm.internal.l.d(byteString, "other");
        if (i6 < 0 || i6 > size() - i8) {
            return false;
        }
        int i9 = i8 + i6;
        int iSegment = _SegmentedByteStringKt.segment(this, i6);
        while (i6 < i9) {
            int i10 = iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1];
            int i11 = getDirectory$okio()[iSegment] - i10;
            int i12 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i9, i11 + i10) - i6;
            if (!byteString.rangeEquals(i7, getSegments$okio()[iSegment], i12 + (i6 - i10), iMin)) {
                return false;
            }
            i7 += iMin;
            i6 += iMin;
            iSegment++;
        }
        return true;
    }

    @Override // okio.ByteString
    public String string(Charset charset) {
        kotlin.jvm.internal.l.d(charset, "charset");
        return toByteString().string(charset);
    }

    @Override // okio.ByteString
    public ByteString substring(int i6, int i7) {
        int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(this, i7);
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException(("beginIndex=" + i6 + " < 0").toString());
        }
        if (!(iResolveDefaultParameter <= size())) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " > length(" + size() + ')').toString());
        }
        int i8 = iResolveDefaultParameter - i6;
        if (!(i8 >= 0)) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " < beginIndex=" + i6).toString());
        }
        if (i6 == 0 && iResolveDefaultParameter == size()) {
            return this;
        }
        if (i6 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = _SegmentedByteStringKt.segment(this, i6);
        int iSegment2 = _SegmentedByteStringKt.segment(this, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) kotlin.collections.i.i(getSegments$okio(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i9 = iSegment;
            int i10 = 0;
            while (true) {
                iArr[i10] = Math.min(getDirectory$okio()[i9] - i6, i8);
                int i11 = i10 + 1;
                iArr[i10 + bArr.length] = getDirectory$okio()[getSegments$okio().length + i9];
                if (i9 == iSegment2) {
                    break;
                }
                i9++;
                i10 = i11;
            }
        }
        int i12 = iSegment != 0 ? getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i6 - i12);
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // okio.ByteString
    public ByteString toAsciiLowercase() {
        return toByteString().toAsciiLowercase();
    }

    @Override // okio.ByteString
    public ByteString toAsciiUppercase() {
        return toByteString().toAsciiUppercase();
    }

    @Override // okio.ByteString
    public byte[] toByteArray() {
        byte[] bArr = new byte[size()];
        int length = getSegments$okio().length;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < length) {
            int i9 = getDirectory$okio()[length + i6];
            int i10 = getDirectory$okio()[i6];
            int i11 = i10 - i7;
            kotlin.collections.i.d(getSegments$okio()[i6], bArr, i8, i9, i9 + i11);
            i8 += i11;
            i6++;
            i7 = i10;
        }
        return bArr;
    }

    @Override // okio.ByteString
    public String toString() {
        return toByteString().toString();
    }

    @Override // okio.ByteString
    public void write(OutputStream outputStream) throws IOException {
        kotlin.jvm.internal.l.d(outputStream, "out");
        int length = getSegments$okio().length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int i8 = getDirectory$okio()[length + i6];
            int i9 = getDirectory$okio()[i6];
            outputStream.write(getSegments$okio()[i6], i8, i9 - i7);
            i6++;
            i7 = i9;
        }
    }

    @Override // okio.ByteString
    public void write$okio(Buffer buffer, int i6, int i7) {
        kotlin.jvm.internal.l.d(buffer, "buffer");
        int i8 = i6 + i7;
        int iSegment = _SegmentedByteStringKt.segment(this, i6);
        while (i6 < i8) {
            int i9 = iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1];
            int i10 = getDirectory$okio()[iSegment] - i9;
            int i11 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i8, i10 + i9) - i6;
            int i12 = i11 + (i6 - i9);
            Segment segment = new Segment(getSegments$okio()[iSegment], i12, i12 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                kotlin.jvm.internal.l.b(segment2);
                Segment segment3 = segment2.prev;
                kotlin.jvm.internal.l.b(segment3);
                segment3.push(segment);
            }
            i6 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i7));
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i6, byte[] bArr, int i7, int i8) {
        kotlin.jvm.internal.l.d(bArr, "other");
        if (i6 < 0 || i6 > size() - i8 || i7 < 0 || i7 > bArr.length - i8) {
            return false;
        }
        int i9 = i8 + i6;
        int iSegment = _SegmentedByteStringKt.segment(this, i6);
        while (i6 < i9) {
            int i10 = iSegment == 0 ? 0 : getDirectory$okio()[iSegment - 1];
            int i11 = getDirectory$okio()[iSegment] - i10;
            int i12 = getDirectory$okio()[getSegments$okio().length + iSegment];
            int iMin = Math.min(i9, i11 + i10) - i6;
            if (!_UtilKt.arrayRangeEquals(getSegments$okio()[iSegment], i12 + (i6 - i10), bArr, i7, iMin)) {
                return false;
            }
            i7 += iMin;
            i6 += iMin;
            iSegment++;
        }
        return true;
    }
}
