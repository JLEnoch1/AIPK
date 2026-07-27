package com.bytedance.pangle.tl;

import android.util.ArrayMap;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.RequiresApi;
import com.baidu.mapauto.auth.util.RSAUtil;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class m {
    static final HashMap<String, SparseArray<jy>> j = new HashMap<>();

    private static class j implements oq {
        private final MessageDigest[] j;

        j(MessageDigest[] messageDigestArr) {
            this.j = messageDigestArr;
        }

        @Override // com.bytedance.pangle.tl.oq
        public void j(ByteBuffer byteBuffer) {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            for (MessageDigest messageDigest : this.j) {
                byteBufferSlice.position(0);
                messageDigest.update(byteBufferSlice);
            }
        }
    }

    static String cw(int i) {
        if (i == 513 || i == 514) {
            return "EC";
        }
        if (i == 769) {
            return "DSA";
        }
        if (i == 1057) {
            return "RSA";
        }
        if (i == 1059) {
            return "EC";
        }
        if (i == 1061) {
            return "DSA";
        }
        switch (i) {
            case 257:
            case 258:
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
            case 260:
                return "RSA";
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i & (-1)));
        }
    }

    @RequiresApi(api = 21)
    static void j(Map<Integer, byte[]> map, RandomAccessFile randomAccessFile, jy jyVar) throws SecurityException {
        if (map.isEmpty()) {
            throw new SecurityException("No digests provided");
        }
        ArrayMap arrayMap = new ArrayMap();
        boolean z = true;
        if (map.containsKey(1)) {
            arrayMap.put(1, map.get(1));
        }
        if (map.containsKey(2)) {
            arrayMap.put(2, map.get(2));
        }
        boolean z2 = false;
        if (!arrayMap.isEmpty()) {
            try {
                j(arrayMap, randomAccessFile.getFD(), jyVar);
                z = false;
            } catch (IOException e) {
                throw new SecurityException("Cannot get FD", e);
            }
        }
        if (map.containsKey(3)) {
            j(map.get(3), randomAccessFile, jyVar);
        } else {
            z2 = z;
        }
        if (z2) {
            throw new SecurityException("No known digest exists for integrity check");
        }
    }

    static Pair<String, ? extends AlgorithmParameterSpec> r(int i) {
        if (i != 513) {
            if (i == 514) {
                return Pair.create("SHA512withECDSA", null);
            }
            if (i != 769) {
                if (i != 1057) {
                    if (i != 1059) {
                        if (i != 1061) {
                            switch (i) {
                                case 257:
                                    return Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                                case 258:
                                    return Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
                                    break;
                                case 260:
                                    return Pair.create("SHA512withRSA", null);
                                default:
                                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i & (-1)));
                            }
                        }
                    }
                }
                return Pair.create(RSAUtil.SIGNATURE_ALGORITHM, null);
            }
            return Pair.create("SHA256withDSA", null);
        }
        return Pair.create("SHA256withECDSA", null);
    }

    private static int up(int i) {
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 64;
        }
        if (i == 3) {
            return 32;
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: ".concat(String.valueOf(i)));
    }

    private static int xt(int i, int i2) {
        if (i == 1) {
            if (i2 == 1) {
                return 0;
            }
            if (i2 == 2 || i2 == 3) {
                return -1;
            }
            throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(i2)));
        }
        if (i == 2) {
            if (i2 != 1) {
                if (i2 == 2) {
                    return 0;
                }
                if (i2 != 3) {
                    throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(i2)));
                }
            }
            return 1;
        }
        if (i != 3) {
            throw new IllegalArgumentException("Unknown digestAlgorithm1: ".concat(String.valueOf(i)));
        }
        if (i2 == 1) {
            return 1;
        }
        if (i2 == 2) {
            return -1;
        }
        if (i2 == 3) {
            return 0;
        }
        throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(i2)));
    }

    private static void cw(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    static String xt(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return "SHA-512";
        }
        if (i == 3) {
            return "SHA-256";
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: ".concat(String.valueOf(i)));
    }

    static byte[] xt(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i >= 0) {
            if (i <= byteBuffer.remaining()) {
                byte[] bArr = new byte[i];
                byteBuffer.get(bArr);
                return bArr;
            }
            throw new IOException("Underflow while reading length-prefixed value. Length: " + i + ", available: " + byteBuffer.remaining());
        }
        throw new IOException("Negative length");
    }

    private static void j(Map<Integer, byte[]> map, FileDescriptor fileDescriptor, jy jyVar) throws SecurityException {
        vl vlVar = new vl(fileDescriptor, 0L, jyVar.xt);
        long j2 = jyVar.cw;
        vl vlVar2 = new vl(fileDescriptor, j2, jyVar.r - j2);
        ByteBuffer byteBufferDuplicate = jyVar.up.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        mi.j(byteBufferDuplicate, jyVar.xt);
        tl tlVar = new tl(byteBufferDuplicate);
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        try {
            byte[][] bArrJ = j(iArr, new qv[]{vlVar, vlVar2, tlVar});
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = iArr[i2];
                if (!MessageDigest.isEqual(map.get(Integer.valueOf(i3)), bArrJ[i2])) {
                    throw new SecurityException(xt(i3) + " digest of contents did not verify");
                }
            }
        } catch (DigestException e) {
            throw new SecurityException("Failed to compute digest(s) of contents", e);
        }
    }

    private static byte[][] j(int[] iArr, qv[] qvVarArr) throws DigestException {
        String str;
        qv[] qvVarArr2 = qvVarArr;
        long j2 = 0;
        long j3 = 0;
        for (qv qvVar : qvVarArr2) {
            j3 += j(qvVar.j());
        }
        if (j3 < 2097151) {
            int i = (int) j3;
            byte[][] bArr = new byte[iArr.length][];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                byte[] bArr2 = new byte[(up(iArr[i2]) * i) + 5];
                bArr2[0] = 90;
                j(i, bArr2, 1);
                bArr[i2] = bArr2;
            }
            byte[] bArr3 = new byte[5];
            bArr3[0] = -91;
            int length = iArr.length;
            MessageDigest[] messageDigestArr = new MessageDigest[length];
            int i3 = 0;
            while (true) {
                str = " digest not supported";
                if (i3 >= iArr.length) {
                    break;
                }
                String strXt = xt(iArr[i3]);
                try {
                    messageDigestArr[i3] = MessageDigest.getInstance(strXt);
                    i3++;
                } catch (NoSuchAlgorithmException e) {
                    throw new RuntimeException(strXt + " digest not supported", e);
                }
            }
            j jVar = new j(messageDigestArr);
            int length2 = qvVarArr2.length;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (i4 < length2) {
                qv qvVar2 = qvVarArr2[i4];
                int i7 = length2;
                int i8 = i6;
                j jVar2 = jVar;
                String str2 = str;
                long j4 = qvVar2.j();
                long j5 = j2;
                while (j4 > j2) {
                    int iMin = (int) Math.min(j4, 1048576L);
                    j(iMin, bArr3, 1);
                    for (int i9 = 0; i9 < length; i9++) {
                        messageDigestArr[i9].update(bArr3);
                    }
                    j jVar3 = jVar2;
                    try {
                        qvVar2.j(jVar3, j5, iMin);
                        jVar2 = jVar3;
                        int i10 = 0;
                        while (i10 < iArr.length) {
                            int i11 = iArr[i10];
                            byte[] bArr4 = bArr3;
                            byte[] bArr5 = bArr[i10];
                            int iUp = up(i11);
                            qv qvVar3 = qvVar2;
                            MessageDigest messageDigest = messageDigestArr[i10];
                            int i12 = length;
                            int iDigest = messageDigest.digest(bArr5, (i8 * iUp) + 5, iUp);
                            if (iDigest != iUp) {
                                throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                            }
                            i10++;
                            bArr3 = bArr4;
                            qvVar2 = qvVar3;
                            length = i12;
                        }
                        long j6 = iMin;
                        j5 += j6;
                        j4 -= j6;
                        i8++;
                        bArr3 = bArr3;
                        j2 = 0;
                    } catch (IOException e2) {
                        throw new DigestException("Failed to digest chunk #" + i8 + " of section #" + i5, e2);
                    }
                }
                i5++;
                i4++;
                qvVarArr2 = qvVarArr;
                i6 = i8;
                jVar = jVar2;
                str = str2;
                length2 = i7;
                j2 = 0;
            }
            String str3 = str;
            byte[][] bArr6 = new byte[iArr.length][];
            for (int i13 = 0; i13 < iArr.length; i13++) {
                int i14 = iArr[i13];
                byte[] bArr7 = bArr[i13];
                String strXt2 = xt(i14);
                try {
                    bArr6[i13] = MessageDigest.getInstance(strXt2).digest(bArr7);
                } catch (NoSuchAlgorithmException e3) {
                    throw new RuntimeException(strXt2 + str3, e3);
                }
            }
            return bArr6;
        }
        throw new DigestException("Too many chunks: ".concat(String.valueOf(j3)));
    }

    static byte[] j(byte[] bArr, long j2, jy jyVar) throws SecurityException {
        if (bArr.length == 40) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.position(32);
            if (byteBufferOrder.getLong() == j2 - (jyVar.cw - jyVar.xt)) {
                return Arrays.copyOfRange(bArr, 0, 32);
            }
            throw new SecurityException("APK content size did not verify");
        }
        throw new SecurityException("Verity digest size is wrong: " + bArr.length);
    }

    private static void j(byte[] bArr, RandomAccessFile randomAccessFile, jy jyVar) throws SecurityException {
        try {
            if (Arrays.equals(j(bArr, randomAccessFile.length(), jyVar), ae.j(randomAccessFile, jyVar, new g() { // from class: com.bytedance.pangle.tl.m.1
                @Override // com.bytedance.pangle.tl.g
                public ByteBuffer j(int i) {
                    return ByteBuffer.allocate(i);
                }
            }).xt)) {
            } else {
                throw new SecurityException("APK verity digest of contents did not verify");
            }
        } catch (IOException | DigestException | NoSuchAlgorithmException e) {
            throw new SecurityException("Error during verification", e);
        }
    }

    static Pair<ByteBuffer, Long> j(RandomAccessFile randomAccessFile) throws ws, IOException {
        Pair<ByteBuffer, Long> pairJ = mi.j(randomAccessFile);
        if (pairJ != null) {
            return pairJ;
        }
        throw new ws("Not an APK file: ZIP End of Central Directory record not found");
    }

    static long j(ByteBuffer byteBuffer, long j2) throws ws {
        long j3 = mi.j(byteBuffer);
        if (j3 <= j2) {
            if (mi.xt(byteBuffer) + j3 == j2) {
                return j3;
            }
            throw new ws("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new ws("ZIP Central Directory offset out of range: " + j3 + ". ZIP End of Central Directory offset: " + j2);
    }

    private static long j(long j2) {
        return ((j2 + 1048576) - 1) / 1048576;
    }

    static int j(int i, int i2) {
        return xt(j(i), j(i2));
    }

    static int j(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        if (i == 1057 || i == 1059 || i == 1061) {
            return 3;
        }
        switch (i) {
            case 257:
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i & (-1)));
        }
    }

    static ByteBuffer j(ByteBuffer byteBuffer, int i, int i2) {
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

    static ByteBuffer j(ByteBuffer byteBuffer, int i) throws BufferUnderflowException {
        if (i >= 0) {
            int iLimit = byteBuffer.limit();
            int iPosition = byteBuffer.position();
            int i2 = i + iPosition;
            if (i2 >= iPosition && i2 <= iLimit) {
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
            throw new BufferUnderflowException();
        }
        throw new IllegalArgumentException("size: ".concat(String.valueOf(i)));
    }

    static ByteBuffer j(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() >= 4) {
            int i = byteBuffer.getInt();
            if (i >= 0) {
                if (i <= byteBuffer.remaining()) {
                    return j(byteBuffer, i);
                }
                throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + i + ", remaining: " + byteBuffer.remaining());
            }
            throw new IllegalArgumentException("Negative length");
        }
        throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
    }

    static void j(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 3] = (byte) ((i >>> 24) & 255);
    }

    static Pair<ByteBuffer, Long> j(RandomAccessFile randomAccessFile, long j2) throws ws, IOException {
        if (j2 >= 32) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocate.order(byteOrder);
            randomAccessFile.seek(j2 - ((long) byteBufferAllocate.capacity()));
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
                return null;
            }
            long j3 = byteBufferAllocate.getLong(0);
            if (j3 < byteBufferAllocate.capacity() || j3 > 2147483639) {
                throw new ws("APK Signing Block size out of range: ".concat(String.valueOf(j3)));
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
                throw new ws("APK Signing Block sizes in header and footer do not match: " + j5 + " vs " + j3);
            }
            throw new ws("APK Signing Block offset out of range: ".concat(String.valueOf(j4)));
        }
        throw new ws("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(j2)));
    }

    static void j(String str, RandomAccessFile randomAccessFile, int... iArr) throws ws, IOException {
        HashSet hashSet;
        int i;
        long j2;
        ByteBuffer byteBuffer;
        String str2 = str;
        j.put(str2, new SparseArray<>());
        Pair<ByteBuffer, Long> pairJ = j(randomAccessFile);
        ByteBuffer byteBuffer2 = (ByteBuffer) pairJ.first;
        long jLongValue = ((Long) pairJ.second).longValue();
        if (!mi.j(randomAccessFile, jLongValue)) {
            long j3 = j(byteBuffer2, jLongValue);
            Pair<ByteBuffer, Long> pairJ2 = j(randomAccessFile, j3);
            if (pairJ2 == null) {
                return;
            }
            ByteBuffer byteBuffer3 = (ByteBuffer) pairJ2.first;
            long jLongValue2 = ((Long) pairJ2.second).longValue();
            cw(byteBuffer3);
            int i2 = 8;
            ByteBuffer byteBufferJ = j(byteBuffer3, 8, byteBuffer3.capacity() - 24);
            HashSet hashSet2 = new HashSet();
            for (int i3 : iArr) {
                hashSet2.add(Integer.valueOf(i3));
            }
            while (byteBufferJ.hasRemaining() && byteBufferJ.remaining() >= i2) {
                long j4 = byteBufferJ.getLong();
                if (j4 < 4 || j4 > 2147483647L) {
                    return;
                }
                int i4 = (int) j4;
                int iPosition = byteBufferJ.position() + i4;
                if (i4 > byteBufferJ.remaining()) {
                    return;
                }
                int i5 = byteBufferJ.getInt();
                if (hashSet2.contains(Integer.valueOf(i5))) {
                    hashSet = hashSet2;
                    i = iPosition;
                    j2 = j3;
                    j.get(str2).put(i5, new jy(j(byteBufferJ, i4 - 4), jLongValue2, j3, jLongValue, byteBuffer2));
                    byteBuffer = byteBufferJ;
                } else {
                    hashSet = hashSet2;
                    i = iPosition;
                    j2 = j3;
                    byteBuffer = byteBufferJ;
                }
                byteBuffer.position(i);
                hashSet2 = hashSet;
                byteBufferJ = byteBuffer;
                j3 = j2;
                i2 = 8;
                str2 = str;
            }
            return;
        }
        throw new ws("ZIP64 APK not supported");
    }
}
