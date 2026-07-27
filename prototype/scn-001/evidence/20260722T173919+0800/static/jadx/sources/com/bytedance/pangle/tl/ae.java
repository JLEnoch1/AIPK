package com.bytedance.pangle.tl;

import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
abstract class ae {
    private static final byte[] j = new byte[8];

    static class j {
        public final ByteBuffer j;
        public final byte[] xt;

        j(ByteBuffer byteBuffer, byte[] bArr) {
            this.j = byteBuffer;
            this.xt = bArr;
        }
    }

    private static class xt implements oq {
        private final MessageDigest cw;
        private int j;
        private final byte[] r;
        private final byte[] up;
        private final ByteBuffer xt;

        /* JADX INFO: Access modifiers changed from: private */
        public void xt() {
            int iPosition = this.xt.position() % 4096;
            if (iPosition == 0) {
                return;
            }
            this.xt.put(ByteBuffer.allocate(4096 - iPosition));
        }

        private xt(byte[] bArr, ByteBuffer byteBuffer) throws NoSuchAlgorithmException {
            this.r = new byte[32];
            this.up = bArr;
            this.xt = byteBuffer.slice();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            this.cw = messageDigest;
            messageDigest.update(bArr);
            this.j = 0;
        }

        @Override // com.bytedance.pangle.tl.oq
        public void j(ByteBuffer byteBuffer) throws DigestException {
            byteBuffer.position();
            int iRemaining = byteBuffer.remaining();
            while (iRemaining > 0) {
                int iMin = Math.min(iRemaining, 4096 - this.j);
                byteBuffer.limit(byteBuffer.position() + iMin);
                this.cw.update(byteBuffer);
                iRemaining -= iMin;
                int i = this.j + iMin;
                this.j = i;
                if (i == 4096) {
                    MessageDigest messageDigest = this.cw;
                    byte[] bArr = this.r;
                    messageDigest.digest(bArr, 0, bArr.length);
                    this.xt.put(this.r);
                    this.cw.update(this.up);
                    this.j = 0;
                }
            }
        }

        public void j() throws DigestException {
            if (this.j == 0) {
                return;
            }
            throw new IllegalStateException("Buffer is not empty: " + this.j);
        }
    }

    static j j(RandomAccessFile randomAccessFile, jy jyVar, g gVar) throws NoSuchAlgorithmException, DigestException, IOException, SecurityException {
        int i = xt(randomAccessFile.length() - (jyVar.cw - jyVar.xt))[r0.length - 1];
        int i2 = i + 4096;
        ByteBuffer byteBufferJ = gVar.j(i2);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferJ.order(byteOrder);
        ByteBuffer byteBufferJ2 = j(byteBufferJ, 0, i);
        int i3 = i + 64;
        ByteBuffer byteBufferJ3 = j(byteBufferJ, i, i3);
        ByteBuffer byteBufferJ4 = j(byteBufferJ, i3, i2);
        byte[] bArr = new byte[32];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(byteOrder);
        j(randomAccessFile, jyVar, byteBufferJ2, byteBufferWrap, byteBufferJ3, byteBufferJ4);
        byteBufferJ.position(i3 + byteBufferJ4.limit());
        byteBufferJ.putInt(byteBufferJ4.limit() + 64 + 4);
        byteBufferJ.flip();
        return new j(byteBufferJ, bArr);
    }

    private static int[] xt(long j2) {
        ArrayList arrayList = new ArrayList();
        do {
            j2 = j(j2, 4096L) * 32;
            arrayList.add(Long.valueOf(j(j2, 4096L) * 4096));
        } while (j2 > 4096);
        int[] iArr = new int[arrayList.size() + 1];
        int i = 0;
        iArr[0] = 0;
        while (i < arrayList.size()) {
            int i2 = i + 1;
            iArr[i2] = iArr[i] + j(((Long) arrayList.get((arrayList.size() - i) - 1)).longValue());
            i = i2;
        }
        return iArr;
    }

    private static void j(RandomAccessFile randomAccessFile, jy jyVar, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4) throws NoSuchAlgorithmException, DigestException, IOException {
        j(jyVar);
        long j2 = jyVar.cw - jyVar.xt;
        int[] iArrXt = xt(randomAccessFile.length() - j2);
        if (byteBuffer != null) {
            byte[] bArrJ = j(randomAccessFile, jyVar, j, iArrXt, byteBuffer);
            if (byteBuffer2 != null) {
                byteBuffer2.put(bArrJ);
                byteBuffer2.flip();
            }
        }
        if (byteBuffer3 != null) {
            byteBuffer3.order(ByteOrder.LITTLE_ENDIAN);
            j(byteBuffer3, randomAccessFile.length(), iArrXt.length - 1, j);
        }
        if (byteBuffer4 != null) {
            byteBuffer4.order(ByteOrder.LITTLE_ENDIAN);
            j(byteBuffer4, jyVar.xt, j2, jyVar.r);
        }
    }

    private static void j(oq oqVar, qv qvVar, int i) throws DigestException, IOException {
        long j2 = qvVar.j();
        long j3 = 0;
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, i);
            qvVar.j(oqVar, j3, iMin);
            long j4 = iMin;
            j3 += j4;
            j2 -= j4;
        }
    }

    private static void j(RandomAccessFile randomAccessFile, jy jyVar, byte[] bArr, ByteBuffer byteBuffer) throws NoSuchAlgorithmException, DigestException, IOException {
        xt xtVar = new xt(bArr, byteBuffer);
        j(xtVar, new vl(randomAccessFile.getFD(), 0L, jyVar.xt), 1048576);
        long j2 = jyVar.r + 16;
        FileDescriptor fd = randomAccessFile.getFD();
        long j3 = jyVar.cw;
        j(xtVar, new vl(fd, j3, j2 - j3), 1048576);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(j(jyVar.xt));
        byteBufferOrder.flip();
        xtVar.j(byteBufferOrder);
        long j4 = j2 + 4;
        j(xtVar, new vl(randomAccessFile.getFD(), j4, randomAccessFile.length() - j4), 1048576);
        int length = (int) (randomAccessFile.length() % 4096);
        if (length != 0) {
            xtVar.j(ByteBuffer.allocate(4096 - length));
        }
        xtVar.j();
        xtVar.xt();
    }

    private static byte[] j(RandomAccessFile randomAccessFile, jy jyVar, byte[] bArr, int[] iArr, ByteBuffer byteBuffer) throws NoSuchAlgorithmException, DigestException, IOException {
        j(randomAccessFile, jyVar, bArr, j(byteBuffer, iArr[iArr.length - 2], iArr[iArr.length - 1]));
        int length = iArr.length - 3;
        while (true) {
            if (length >= 0) {
                int i = length + 1;
                ByteBuffer byteBufferJ = j(byteBuffer, iArr[i], iArr[length + 2]);
                ByteBuffer byteBufferJ2 = j(byteBuffer, iArr[length], iArr[i]);
                tl tlVar = new tl(byteBufferJ);
                xt xtVar = new xt(bArr, byteBufferJ2);
                j(xtVar, tlVar, 4096);
                xtVar.j();
                xtVar.xt();
                length--;
            } else {
                byte[] bArr2 = new byte[32];
                xt xtVar2 = new xt(bArr, ByteBuffer.wrap(bArr2));
                xtVar2.j(j(byteBuffer, 0, 4096));
                xtVar2.j();
                return bArr2;
            }
        }
    }

    private static ByteBuffer j(ByteBuffer byteBuffer, long j2, int i, byte[] bArr) {
        if (bArr.length == 8) {
            byteBuffer.put("TrueBrew".getBytes());
            byteBuffer.put((byte) 1);
            byteBuffer.put((byte) 0);
            byteBuffer.put((byte) 12);
            byteBuffer.put((byte) 7);
            byteBuffer.putShort((short) 1);
            byteBuffer.putShort((short) 1);
            byteBuffer.putInt(0);
            byteBuffer.putInt(0);
            byteBuffer.putLong(j2);
            byteBuffer.put((byte) 2);
            byteBuffer.put((byte) 0);
            byteBuffer.put(bArr);
            j(byteBuffer, 22);
            byteBuffer.flip();
            return byteBuffer;
        }
        throw new IllegalArgumentException("salt is not 8 bytes long");
    }

    private static ByteBuffer j(ByteBuffer byteBuffer, long j2, long j3, long j4) {
        byteBuffer.putInt(24);
        byteBuffer.putShort((short) 1);
        j(byteBuffer, 2);
        byteBuffer.putLong(j2);
        byteBuffer.putLong(j3);
        byteBuffer.putInt(20);
        byteBuffer.putShort((short) 2);
        j(byteBuffer, 2);
        byteBuffer.putLong(j4 + 16);
        byteBuffer.putInt(j(j2));
        j(byteBuffer, 4);
        byteBuffer.flip();
        return byteBuffer;
    }

    private static void j(jy jyVar) {
        long j2 = jyVar.xt;
        if (j2 % 4096 != 0) {
            throw new IllegalArgumentException("APK Signing Block does not start at the page  boundary: " + jyVar.xt);
        }
        if ((jyVar.cw - j2) % 4096 == 0) {
            return;
        }
        throw new IllegalArgumentException("Size of APK Signing Block is not a multiple of 4096: " + (jyVar.cw - jyVar.xt));
    }

    private static ByteBuffer j(ByteBuffer byteBuffer, int i, int i2) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(0);
        byteBufferDuplicate.limit(i2);
        byteBufferDuplicate.position(i);
        return byteBufferDuplicate.slice();
    }

    private static void j(ByteBuffer byteBuffer, int i) {
        byteBuffer.position(byteBuffer.position() + i);
    }

    private static long j(long j2, long j3) {
        return ((j2 + j3) - 1) / j3;
    }

    public static int j(long j2) {
        int i = (int) j2;
        if (i == j2) {
            return i;
        }
        throw new ArithmeticException("integer overflow");
    }
}
