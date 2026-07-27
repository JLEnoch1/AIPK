package com.facebook.soloader;

import com.netease.nimlib.sdk.ResponseCode;
import io.flutter.embedding.android.KeyboardMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes3.dex */
public final class MinElf {

    private static class ElfError extends RuntimeException {
        ElfError(String str) {
            super(str);
        }
    }

    public static String[] a(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return b(fileInputStream.getChannel());
        } finally {
            fileInputStream.close();
        }
    }

    public static String[] b(FileChannel fileChannel) throws IOException {
        long jF;
        boolean z;
        long jC;
        long j;
        long jF2;
        long j2;
        long jC2;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (f(fileChannel, byteBufferAllocate, 0L) != 1179403647) {
            throw new ElfError("file is not ELF");
        }
        boolean z2 = g(fileChannel, byteBufferAllocate, 4L) == 1;
        if (g(fileChannel, byteBufferAllocate, 5L) == 2) {
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        }
        long jF3 = z2 ? f(fileChannel, byteBufferAllocate, 28L) : c(fileChannel, byteBufferAllocate, 32L);
        long jE = z2 ? e(fileChannel, byteBufferAllocate, 44L) : e(fileChannel, byteBufferAllocate, 56L);
        int iE = z2 ? e(fileChannel, byteBufferAllocate, 42L) : e(fileChannel, byteBufferAllocate, 54L);
        if (jE == 65535) {
            long jF4 = z2 ? f(fileChannel, byteBufferAllocate, 32L) : c(fileChannel, byteBufferAllocate, 40L);
            jE = z2 ? f(fileChannel, byteBufferAllocate, jF4 + 28) : f(fileChannel, byteBufferAllocate, jF4 + 44);
        }
        long j3 = jF3;
        long j4 = 0;
        while (true) {
            if (j4 >= jE) {
                jF = 0;
                break;
            }
            if ((z2 ? f(fileChannel, byteBufferAllocate, j3 + 0) : f(fileChannel, byteBufferAllocate, j3 + 0)) == 2) {
                jF = z2 ? f(fileChannel, byteBufferAllocate, j3 + 4) : c(fileChannel, byteBufferAllocate, j3 + 8);
            } else {
                j3 += (long) iE;
                j4++;
            }
        }
        long j5 = 0;
        if (jF == 0) {
            throw new ElfError("ELF file does not contain dynamic linking information");
        }
        long j6 = jF;
        long jF5 = 0;
        int i = 0;
        while (true) {
            if (z2) {
                z = z2;
                jC = f(fileChannel, byteBufferAllocate, j6 + j5);
            } else {
                z = z2;
                jC = c(fileChannel, byteBufferAllocate, j6 + j5);
            }
            if (jC == 1) {
                j = jF;
                if (i == Integer.MAX_VALUE) {
                    throw new ElfError("malformed DT_NEEDED section");
                }
                i++;
            } else {
                j = jF;
                if (jC == 5) {
                    jF5 = z ? f(fileChannel, byteBufferAllocate, j6 + 4) : c(fileChannel, byteBufferAllocate, j6 + 8);
                }
            }
            long j7 = 16;
            j6 += z ? 8L : 16L;
            j5 = 0;
            if (jC != 0) {
                z2 = z;
                jF = j;
            } else {
                if (jF5 == 0) {
                    throw new ElfError("Dynamic section string-table not found");
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= jE) {
                        jF2 = 0;
                        break;
                    }
                    if ((z ? f(fileChannel, byteBufferAllocate, jF3 + j5) : f(fileChannel, byteBufferAllocate, jF3 + j5)) == 1) {
                        long jF6 = z ? f(fileChannel, byteBufferAllocate, jF3 + 8) : c(fileChannel, byteBufferAllocate, jF3 + j7);
                        if (z) {
                            j2 = jE;
                            jC2 = f(fileChannel, byteBufferAllocate, jF3 + 20);
                        } else {
                            j2 = jE;
                            jC2 = c(fileChannel, byteBufferAllocate, jF3 + 40);
                        }
                        if (jF6 <= jF5 && jF5 < jC2 + jF6) {
                            jF2 = (z ? f(fileChannel, byteBufferAllocate, jF3 + 4) : c(fileChannel, byteBufferAllocate, jF3 + 8)) + (jF5 - jF6);
                        }
                    } else {
                        j2 = jE;
                    }
                    jF3 += (long) iE;
                    i2++;
                    jE = j2;
                    j7 = 16;
                    j5 = 0;
                }
                long j8 = 0;
                if (jF2 == 0) {
                    throw new ElfError("did not find file offset of DT_STRTAB table");
                }
                String[] strArr = new String[i];
                int i3 = 0;
                while (true) {
                    long jF7 = z ? f(fileChannel, byteBufferAllocate, j + j8) : c(fileChannel, byteBufferAllocate, j + j8);
                    if (jF7 == 1) {
                        strArr[i3] = d(fileChannel, byteBufferAllocate, (z ? f(fileChannel, byteBufferAllocate, j + 4) : c(fileChannel, byteBufferAllocate, j + 8)) + jF2);
                        if (i3 == Integer.MAX_VALUE) {
                            throw new ElfError("malformed DT_NEEDED section");
                        }
                        i3++;
                    }
                    j += z ? 8L : 16L;
                    if (jF7 == 0) {
                        if (i3 == i) {
                            return strArr;
                        }
                        throw new ElfError("malformed DT_NEEDED section");
                    }
                    j8 = 0;
                }
            }
        }
    }

    private static long c(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        h(fileChannel, byteBuffer, 8, j);
        return byteBuffer.getLong();
    }

    private static String d(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j2 = 1 + j;
            short sG = g(fileChannel, byteBuffer, j);
            if (sG == 0) {
                return sb.toString();
            }
            sb.append((char) sG);
            j = j2;
        }
    }

    private static int e(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        h(fileChannel, byteBuffer, 2, j);
        return byteBuffer.getShort() & ResponseCode.RES_UNKNOWN;
    }

    private static long f(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        h(fileChannel, byteBuffer, 4, j);
        return ((long) byteBuffer.getInt()) & KeyboardMap.kValueMask;
    }

    private static short g(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        h(fileChannel, byteBuffer, 1, j);
        return (short) (byteBuffer.get() & 255);
    }

    private static void h(FileChannel fileChannel, ByteBuffer byteBuffer, int i, long j) throws IOException {
        int i2;
        byteBuffer.position(0);
        byteBuffer.limit(i);
        while (byteBuffer.remaining() > 0 && (i2 = fileChannel.read(byteBuffer, j)) != -1) {
            j += (long) i2;
        }
        if (byteBuffer.remaining() > 0) {
            throw new ElfError("ELF file truncated");
        }
        byteBuffer.position(0);
    }
}
