package com.bytedance.pangle.util.j;

import android.util.Pair;
import com.bytedance.pangle.util.m;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static String j = "";

    public static String[] j(File file) {
        String str;
        String strJ = "";
        try {
            ByteBuffer byteBufferXt = xt(file);
            if (j(byteBufferXt)) {
                strJ = m.j(byteBufferXt.array());
                str = "";
            } else {
                str = "without v2 & v3 signature.";
            }
        } catch (Exception unused) {
            str = strJ;
        }
        return new String[]{strJ, j, str};
    }

    private static ByteBuffer xt(File file) throws Exception {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                Pair<ByteBuffer, Long> pairJ = j(randomAccessFile2);
                ByteBuffer byteBuffer = (ByteBuffer) pairJ.first;
                long jLongValue = ((Long) pairJ.second).longValue();
                if (cw.j(randomAccessFile2, jLongValue)) {
                    throw new Exception("ZIP64 APK not supported");
                }
                ByteBuffer byteBuffer2 = (ByteBuffer) j(randomAccessFile2, j(byteBuffer, jLongValue)).first;
                randomAccessFile2.close();
                return byteBuffer2;
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static Pair<ByteBuffer, Long> j(RandomAccessFile randomAccessFile) throws Exception {
        Pair<ByteBuffer, Long> pairJ = cw.j(randomAccessFile);
        if (pairJ != null) {
            return pairJ;
        }
        throw new Exception("Not an APK file: ZIP End of Central Directory record not found");
    }

    private static long j(ByteBuffer byteBuffer, long j2) throws Exception {
        long j3 = cw.j(byteBuffer);
        if (j3 <= j2) {
            if (cw.xt(byteBuffer) + j3 == j2) {
                return j3;
            }
            throw new Exception("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new Exception("ZIP Central Directory offset out of range: " + j3 + ". ZIP End of Central Directory offset: " + j2);
    }

    static Pair<ByteBuffer, Long> j(RandomAccessFile randomAccessFile, long j2) throws Exception {
        if (j2 >= 32) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocate.order(byteOrder);
            randomAccessFile.seek(j2 - ((long) byteBufferAllocate.capacity()));
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            if (byteBufferAllocate.getLong(8) == 2334950737559900225L && byteBufferAllocate.getLong(16) == 3617552046287187010L) {
                long j3 = byteBufferAllocate.getLong(0);
                if (j3 < byteBufferAllocate.capacity() || j3 > 2147483639) {
                    throw new Exception("APK Signing Block size out of range: ".concat(String.valueOf(j3)));
                }
                int i = (int) (8 + j3);
                long j4 = j2 - ((long) i);
                if (j4 >= 0) {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i);
                    byteBufferAllocate2.order(byteOrder);
                    randomAccessFile.seek(j4);
                    randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
                    long j5 = byteBufferAllocate2.getLong(0);
                    if (j5 == j3) {
                        return Pair.create(byteBufferAllocate2, Long.valueOf(j4));
                    }
                    throw new Exception("APK Signing Block sizes in header and footer do not match: " + j5 + " vs " + j3);
                }
                throw new Exception("APK Signing Block offset out of range: ".concat(String.valueOf(j4)));
            }
            throw new Exception("No APK Signing Block before ZIP Central Directory");
        }
        throw new Exception("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(j2)));
    }

    private static void xt(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    private static boolean j(ByteBuffer byteBuffer) throws Exception {
        xt(byteBuffer);
        ByteBuffer byteBufferJ = j(byteBuffer, 8, byteBuffer.capacity() - 24);
        int i = 0;
        while (byteBufferJ.hasRemaining()) {
            i++;
            if (byteBufferJ.remaining() >= 8) {
                long j2 = byteBufferJ.getLong();
                if (j2 >= 4 && j2 <= 2147483647L) {
                    int i2 = (int) j2;
                    int iPosition = byteBufferJ.position() + i2;
                    if (i2 <= byteBufferJ.remaining()) {
                        int i3 = byteBufferJ.getInt();
                        if (i3 == -262969152) {
                            j = "V3";
                            return true;
                        }
                        if (i3 == 1896449818) {
                            j = "V2";
                            return true;
                        }
                        byteBufferJ.position(iPosition);
                    } else {
                        throw new Exception("APK Signing Block entry #" + i + " size out of range: " + i2 + ", available: " + byteBufferJ.remaining());
                    }
                } else {
                    throw new Exception("APK Signing Block entry #" + i + " size out of range: " + j2);
                }
            } else {
                throw new Exception("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i)));
            }
        }
        return false;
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
