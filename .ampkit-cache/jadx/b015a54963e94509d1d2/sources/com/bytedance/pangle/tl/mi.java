package com.bytedance.pangle.tl;

import android.util.Pair;
import com.netease.nimlib.sdk.ResponseCode;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
abstract class mi {
    private static int cw(ByteBuffer byteBuffer) {
        r(byteBuffer);
        int iCapacity = byteBuffer.capacity();
        if (iCapacity < 22) {
            return -1;
        }
        int i = iCapacity - 22;
        int iMin = Math.min(i, 65535);
        for (int i2 = 0; i2 <= iMin; i2++) {
            int i3 = i - i2;
            if (byteBuffer.getInt(i3) == 101010256 && j(byteBuffer, i3 + 20) == i2) {
                return i3;
            }
        }
        return -1;
    }

    static Pair<ByteBuffer, Long> j(RandomAccessFile randomAccessFile) throws IOException {
        if (randomAccessFile.length() < 22) {
            return null;
        }
        Pair<ByteBuffer, Long> pairJ = j(randomAccessFile, 0);
        return pairJ != null ? pairJ : j(randomAccessFile, 65535);
    }

    private static void r(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    public static long xt(ByteBuffer byteBuffer) {
        r(byteBuffer);
        return xt(byteBuffer, byteBuffer.position() + 12);
    }

    private static Pair<ByteBuffer, Long> j(RandomAccessFile randomAccessFile, int i) throws IOException {
        if (i >= 0 && i <= 65535) {
            long length = randomAccessFile.length();
            if (length < 22) {
                return null;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i, length - 22)) + 22);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocate.order(byteOrder);
            long jCapacity = length - ((long) byteBufferAllocate.capacity());
            randomAccessFile.seek(jCapacity);
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            int iCw = cw(byteBufferAllocate);
            if (iCw == -1) {
                return null;
            }
            byteBufferAllocate.position(iCw);
            ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
            byteBufferSlice.order(byteOrder);
            return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) iCw)));
        }
        throw new IllegalArgumentException("maxCommentSize: ".concat(String.valueOf(i)));
    }

    private static long xt(ByteBuffer byteBuffer, int i) {
        return ((long) byteBuffer.getInt(i)) & KeyboardMap.kValueMask;
    }

    public static final boolean j(RandomAccessFile randomAccessFile, long j) throws IOException {
        long j2 = j - 20;
        if (j2 < 0) {
            return false;
        }
        randomAccessFile.seek(j2);
        return randomAccessFile.readInt() == 1347094023;
    }

    public static long j(ByteBuffer byteBuffer) {
        r(byteBuffer);
        return xt(byteBuffer, byteBuffer.position() + 16);
    }

    public static void j(ByteBuffer byteBuffer, long j) {
        r(byteBuffer);
        j(byteBuffer, byteBuffer.position() + 16, j);
    }

    private static int j(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i) & ResponseCode.RES_UNKNOWN;
    }

    private static void j(ByteBuffer byteBuffer, int i, long j) {
        if (j >= 0 && j <= KeyboardMap.kValueMask) {
            byteBuffer.putInt(byteBuffer.position() + i, (int) j);
            return;
        }
        throw new IllegalArgumentException("uint32 value of out range: ".concat(String.valueOf(j)));
    }
}
