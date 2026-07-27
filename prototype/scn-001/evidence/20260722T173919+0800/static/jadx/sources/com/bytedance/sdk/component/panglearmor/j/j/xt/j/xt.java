package com.bytedance.sdk.component.panglearmor.j.j.xt.j;

import com.bytedance.sdk.component.panglearmor.j.j.j.xt;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static byte[] cw(ByteBuffer byteBuffer) throws Exception {
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new Exception("Negative length");
        }
        if (i <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return bArr;
        }
        throw new Exception("Underflow while reading length-prefixed value. Length: " + i + ", available: " + byteBuffer.remaining());
    }

    public static cw j(com.bytedance.sdk.component.panglearmor.j.xt.xt xtVar, com.bytedance.sdk.component.panglearmor.j.j.cw.xt xtVar2, int i) throws Exception {
        try {
            xt.j jVarJ = com.bytedance.sdk.component.panglearmor.j.j.j.xt.j(xtVar, xtVar2);
            long j = jVarJ.j();
            com.bytedance.sdk.component.panglearmor.j.xt.xt xtVarXt = jVarJ.xt();
            ByteBuffer byteBufferJ = xtVarXt.j(0L, (int) xtVarXt.j());
            byteBufferJ.order(ByteOrder.LITTLE_ENDIAN);
            return new cw(j(byteBufferJ, i), j, xtVar2.j(), xtVar2.r(), xtVar2.up());
        } catch (Exception e) {
            throw new Exception(e.getMessage(), e);
        }
    }

    private static ByteBuffer xt(ByteBuffer byteBuffer, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("size: ".concat(String.valueOf(i)));
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (i2 < iPosition || i2 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i2);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i2);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    public static ByteBuffer xt(ByteBuffer byteBuffer) throws Exception {
        if (byteBuffer.remaining() >= 4) {
            int i = byteBuffer.getInt();
            if (i >= 0) {
                if (i <= byteBuffer.remaining()) {
                    return xt(byteBuffer, i);
                }
                throw new Exception("Length-prefixed field longer than remaining buffer. Field length: " + i + ", remaining: " + byteBuffer.remaining());
            }
            throw new IllegalArgumentException("Negative length");
        }
        throw new Exception("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
    }

    public static ByteBuffer j(ByteBuffer byteBuffer, int i) throws Exception {
        j(byteBuffer);
        ByteBuffer byteBufferJ = j(byteBuffer, 8, byteBuffer.capacity() - 24);
        int i2 = 0;
        while (byteBufferJ.hasRemaining()) {
            i2++;
            if (byteBufferJ.remaining() >= 8) {
                long j = byteBufferJ.getLong();
                if (j >= 4 && j <= 2147483647L) {
                    int i3 = (int) j;
                    int iPosition = byteBufferJ.position() + i3;
                    if (i3 <= byteBufferJ.remaining()) {
                        if (byteBufferJ.getInt() == i) {
                            return xt(byteBufferJ, i3 - 4);
                        }
                        byteBufferJ.position(iPosition);
                    } else {
                        throw new Exception("APK Signing Block entry #" + i2 + " size out of range: " + i3 + ", available: " + byteBufferJ.remaining());
                    }
                } else {
                    throw new Exception("APK Signing Block entry #" + i2 + " size out of range: " + j);
                }
            } else {
                throw new Exception("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i2)));
            }
        }
        throw new Exception("No APK Signature Scheme block in APK Signing Block with ID: ".concat(String.valueOf(i)));
    }

    public static void j(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    private static ByteBuffer j(ByteBuffer byteBuffer, int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("start: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            int iCapacity = byteBuffer.capacity();
            if (i2 <= byteBuffer.capacity()) {
                int iLimit = byteBuffer.limit();
                int iPosition = byteBuffer.position();
                try {
                    byteBuffer.position(0);
                    byteBuffer.limit(i2);
                    byteBuffer.position(i);
                    ByteBuffer byteBufferSlice = byteBuffer.slice();
                    byteBufferSlice.order(byteBuffer.order());
                    return byteBufferSlice;
                } finally {
                    byteBuffer.position(0);
                    byteBuffer.limit(iLimit);
                    byteBuffer.position(iPosition);
                }
            }
            throw new IllegalArgumentException("end > capacity: " + i2 + " > " + iCapacity);
        }
        throw new IllegalArgumentException("end < start: " + i2 + " < " + i);
    }
}
