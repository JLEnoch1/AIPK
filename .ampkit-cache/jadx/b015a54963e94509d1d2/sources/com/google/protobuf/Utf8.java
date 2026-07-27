package com.google.protobuf;

import com.baidu.idl.face.platform.FaceEnvironment;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.taobao.accs.data.Message;
import com.umeng.analytics.pro.ei;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class Utf8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f11677a;

    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int i, int i2) {
            super("Unpaired surrogate at index " + i + " of " + i2);
        }
    }

    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static void h(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (m(b3) || (((b2 << 28) + (b3 + 112)) >> 30) != 0 || m(b4) || m(b5)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            int iR = ((b2 & 7) << 18) | (r(b3) << 12) | (r(b4) << 6) | r(b5);
            cArr[i] = l(iR);
            cArr[i + 1] = q(iR);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void i(byte b2, char[] cArr, int i) {
            cArr[i] = (char) b2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void j(byte b2, byte b3, byte b4, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (m(b3) || ((b2 == -32 && b3 < -96) || ((b2 == -19 && b3 >= -96) || m(b4)))) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i] = (char) (((b2 & ei.m) << 12) | (r(b3) << 6) | r(b4));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void k(byte b2, byte b3, char[] cArr, int i) throws InvalidProtocolBufferException {
            if (b2 < -62 || m(b3)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i] = (char) (((b2 & 31) << 6) | r(b3));
        }

        private static char l(int i) {
            return (char) ((i >>> 10) + 55232);
        }

        private static boolean m(byte b2) {
            return b2 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean n(byte b2) {
            return b2 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean o(byte b2) {
            return b2 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean p(byte b2) {
            return b2 < -32;
        }

        private static char q(int i) {
            return (char) ((i & Message.EXT_HEADER_VALUE_MAX_LEN) + 56320);
        }

        private static int r(byte b2) {
            return b2 & 63;
        }
    }

    static abstract class b {
        b() {
        }

        private static int j(ByteBuffer byteBuffer, int i, int i2) {
            int iL = i + Utf8.l(byteBuffer, i, i2);
            while (iL < i2) {
                int i3 = iL + 1;
                byte b2 = byteBuffer.get(iL);
                if (b2 < 0) {
                    if (b2 < -32) {
                        if (i3 >= i2) {
                            return b2;
                        }
                        if (b2 < -62 || byteBuffer.get(i3) > -65) {
                            return -1;
                        }
                        i3++;
                    } else {
                        if (b2 >= -16) {
                            if (i3 >= i2 - 2) {
                                return Utf8.p(byteBuffer, b2, i3, i2 - i3);
                            }
                            int i4 = i3 + 1;
                            byte b3 = byteBuffer.get(i3);
                            if (b3 <= -65 && (((b2 << 28) + (b3 + 112)) >> 30) == 0) {
                                int i5 = i4 + 1;
                                if (byteBuffer.get(i4) <= -65) {
                                    i3 = i5 + 1;
                                    if (byteBuffer.get(i5) > -65) {
                                    }
                                }
                            }
                            return -1;
                        }
                        if (i3 >= i2 - 1) {
                            return Utf8.p(byteBuffer, b2, i3, i2 - i3);
                        }
                        int i6 = i3 + 1;
                        byte b4 = byteBuffer.get(i3);
                        if (b4 > -65 || ((b2 == -32 && b4 < -96) || ((b2 == -19 && b4 >= -96) || byteBuffer.get(i6) > -65))) {
                            return -1;
                        }
                        iL = i6 + 1;
                    }
                }
                iL = i3;
            }
            return 0;
        }

        final String a(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
            if (byteBuffer.hasArray()) {
                return b(byteBuffer.array(), byteBuffer.arrayOffset() + i, i2);
            }
            return byteBuffer.isDirect() ? d(byteBuffer, i, i2) : c(byteBuffer, i, i2);
        }

        abstract String b(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException;

        final String c(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b2 = byteBuffer.get(i);
                if (!a.n(b2)) {
                    break;
                }
                i++;
                a.i(b2, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b3 = byteBuffer.get(i);
                if (a.n(b3)) {
                    int i7 = i5 + 1;
                    a.i(b3, cArr, i5);
                    while (i6 < i3) {
                        byte b4 = byteBuffer.get(i6);
                        if (!a.n(b4)) {
                            break;
                        }
                        i6++;
                        a.i(b4, cArr, i7);
                        i7++;
                    }
                    i = i6;
                    i5 = i7;
                } else if (a.p(b3)) {
                    if (i6 >= i3) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    a.k(b3, byteBuffer.get(i6), cArr, i5);
                    i = i6 + 1;
                    i5++;
                } else if (a.o(b3)) {
                    if (i6 >= i3 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i8 = i6 + 1;
                    a.j(b3, byteBuffer.get(i6), byteBuffer.get(i8), cArr, i5);
                    i = i8 + 1;
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i9 = i6 + 1;
                    byte b5 = byteBuffer.get(i6);
                    int i10 = i9 + 1;
                    a.h(b3, b5, byteBuffer.get(i9), byteBuffer.get(i10), cArr, i5);
                    i = i10 + 1;
                    i5 = i5 + 1 + 1;
                }
            }
            return new String(cArr, 0, i5);
        }

        abstract String d(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException;

        abstract int e(CharSequence charSequence, byte[] bArr, int i, int i2);

        final boolean f(ByteBuffer byteBuffer, int i, int i2) {
            return h(0, byteBuffer, i, i2) == 0;
        }

        final boolean g(byte[] bArr, int i, int i2) {
            return i(0, bArr, i, i2) == 0;
        }

        final int h(int i, ByteBuffer byteBuffer, int i2, int i3) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? l(i, byteBuffer, i2, i3) : k(i, byteBuffer, i2, i3);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return i(i, byteBuffer.array(), i2 + iArrayOffset, iArrayOffset + i3);
        }

        abstract int i(int i, byte[] bArr, int i2, int i3);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r8.get(r9) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r8.get(r9) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r8.get(r7) > (-65)) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        final int k(int i, ByteBuffer byteBuffer, int i2, int i3) {
            byte b2;
            int i4;
            int i5;
            if (i != 0) {
                if (i2 >= i3) {
                    return i;
                }
                byte b3 = (byte) i;
                if (b3 < -32) {
                    if (b3 >= -62) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                if (b3 < -16) {
                    byte b4 = (byte) (~(i >> 8));
                    if (b4 == 0) {
                        int i6 = i2 + 1;
                        byte b5 = byteBuffer.get(i2);
                        if (i6 >= i3) {
                            return Utf8.n(b3, b5);
                        }
                        i2 = i6;
                        b4 = b5;
                    }
                    if (b4 <= -65 && ((b3 != -32 || b4 >= -96) && (b3 != -19 || b4 < -96))) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                byte b6 = (byte) (~(i >> 8));
                if (b6 == 0) {
                    i4 = i2 + 1;
                    b6 = byteBuffer.get(i2);
                    if (i4 >= i3) {
                        return Utf8.n(b3, b6);
                    }
                    b2 = 0;
                } else {
                    b2 = (byte) (i >> 16);
                    i4 = i2;
                }
                if (b2 == 0) {
                    int i7 = i4 + 1;
                    byte b7 = byteBuffer.get(i4);
                    if (i7 >= i3) {
                        return Utf8.o(b3, b6, b7);
                    }
                    b2 = b7;
                    i4 = i7;
                }
                if (b6 <= -65 && (((b3 << 28) + (b6 + 112)) >> 30) == 0 && b2 <= -65) {
                    i2 = i4 + 1;
                }
                return -1;
                i2 = i5;
            }
            return j(byteBuffer, i2, i3);
        }

        abstract int l(int i, ByteBuffer byteBuffer, int i2, int i3);
    }

    static final class c extends b {
        c() {
        }

        private static int m(byte[] bArr, int i, int i2) {
            while (i < i2 && bArr[i] >= 0) {
                i++;
            }
            if (i >= i2) {
                return 0;
            }
            return n(bArr, i, i2);
        }

        private static int n(byte[] bArr, int i, int i2) {
            while (i < i2) {
                int i3 = i + 1;
                byte b2 = bArr[i];
                if (b2 < 0) {
                    if (b2 < -32) {
                        if (i3 >= i2) {
                            return b2;
                        }
                        if (b2 >= -62) {
                            i = i3 + 1;
                            if (bArr[i3] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b2 >= -16) {
                        if (i3 >= i2 - 2) {
                            return Utf8.q(bArr, i3, i2);
                        }
                        int i4 = i3 + 1;
                        byte b3 = bArr[i3];
                        if (b3 <= -65 && (((b2 << 28) + (b3 + 112)) >> 30) == 0) {
                            int i5 = i4 + 1;
                            if (bArr[i4] <= -65) {
                                i3 = i5 + 1;
                                if (bArr[i5] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i3 >= i2 - 1) {
                        return Utf8.q(bArr, i3, i2);
                    }
                    int i6 = i3 + 1;
                    byte b4 = bArr[i3];
                    if (b4 <= -65 && ((b2 != -32 || b4 >= -96) && (b2 != -19 || b4 < -96))) {
                        i = i6 + 1;
                        if (bArr[i6] > -65) {
                        }
                    }
                    return -1;
                }
                i = i3;
            }
            return 0;
        }

        @Override // com.google.protobuf.Utf8.b
        String b(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b2 = bArr[i];
                if (!a.n(b2)) {
                    break;
                }
                i++;
                a.i(b2, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b3 = bArr[i];
                if (a.n(b3)) {
                    int i7 = i5 + 1;
                    a.i(b3, cArr, i5);
                    while (i6 < i3) {
                        byte b4 = bArr[i6];
                        if (!a.n(b4)) {
                            break;
                        }
                        i6++;
                        a.i(b4, cArr, i7);
                        i7++;
                    }
                    i = i6;
                    i5 = i7;
                } else if (a.p(b3)) {
                    if (i6 >= i3) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    a.k(b3, bArr[i6], cArr, i5);
                    i = i6 + 1;
                    i5++;
                } else if (a.o(b3)) {
                    if (i6 >= i3 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i8 = i6 + 1;
                    a.j(b3, bArr[i6], bArr[i8], cArr, i5);
                    i = i8 + 1;
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i9 = i6 + 1;
                    byte b5 = bArr[i6];
                    int i10 = i9 + 1;
                    a.h(b3, b5, bArr[i9], bArr[i10], cArr, i5);
                    i = i10 + 1;
                    i5 = i5 + 1 + 1;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // com.google.protobuf.Utf8.b
        String d(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
            return c(byteBuffer, i, i2);
        }

        @Override // com.google.protobuf.Utf8.b
        int e(CharSequence charSequence, byte[] bArr, int i, int i2) {
            int i3;
            int i4;
            int i5;
            char cCharAt;
            int length = charSequence.length();
            int i6 = i2 + i;
            int i7 = 0;
            while (i7 < length && (i5 = i7 + i) < i6 && (cCharAt = charSequence.charAt(i7)) < 128) {
                bArr[i5] = (byte) cCharAt;
                i7++;
            }
            if (i7 == length) {
                return i + length;
            }
            int i8 = i + i7;
            while (i7 < length) {
                char cCharAt2 = charSequence.charAt(i7);
                if (cCharAt2 >= 128 || i8 >= i6) {
                    if (cCharAt2 < 2048 && i8 <= i6 - 2) {
                        int i9 = i8 + 1;
                        bArr[i8] = (byte) ((cCharAt2 >>> 6) | 960);
                        i8 = i9 + 1;
                        bArr[i9] = (byte) ((cCharAt2 & '?') | 128);
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i8 > i6 - 3) {
                            if (i8 > i6 - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i4 = i7 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i4)))) {
                                    throw new UnpairedSurrogateException(i7, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i8);
                            }
                            int i10 = i7 + 1;
                            if (i10 != charSequence.length()) {
                                char cCharAt3 = charSequence.charAt(i10);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i11 = i8 + 1;
                                    bArr[i8] = (byte) ((codePoint >>> 18) | MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
                                    int i12 = i11 + 1;
                                    bArr[i11] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i13 = i12 + 1;
                                    bArr[i12] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i8 = i13 + 1;
                                    bArr[i13] = (byte) ((codePoint & 63) | 128);
                                    i7 = i10;
                                } else {
                                    i7 = i10;
                                }
                            }
                            throw new UnpairedSurrogateException(i7 - 1, length);
                        }
                        int i14 = i8 + 1;
                        bArr[i8] = (byte) ((cCharAt2 >>> '\f') | FaceEnvironment.VALUE_CROP_WIDTH);
                        int i15 = i14 + 1;
                        bArr[i14] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                        i3 = i15 + 1;
                        bArr[i15] = (byte) ((cCharAt2 & '?') | 128);
                    }
                    i7++;
                } else {
                    i3 = i8 + 1;
                    bArr[i8] = (byte) cCharAt2;
                }
                i8 = i3;
                i7++;
            }
            return i8;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r8[r9] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r8[r7] > (-65)) goto L53;
         */
        @Override // com.google.protobuf.Utf8.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int i(int i, byte[] bArr, int i2, int i3) {
            byte b2;
            int i4;
            int i5;
            if (i != 0) {
                if (i2 >= i3) {
                    return i;
                }
                byte b3 = (byte) i;
                if (b3 < -32) {
                    if (b3 >= -62) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                if (b3 < -16) {
                    byte b4 = (byte) (~(i >> 8));
                    if (b4 == 0) {
                        int i6 = i2 + 1;
                        byte b5 = bArr[i2];
                        if (i6 >= i3) {
                            return Utf8.n(b3, b5);
                        }
                        i2 = i6;
                        b4 = b5;
                    }
                    if (b4 <= -65 && ((b3 != -32 || b4 >= -96) && (b3 != -19 || b4 < -96))) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                byte b6 = (byte) (~(i >> 8));
                if (b6 == 0) {
                    i4 = i2 + 1;
                    b6 = bArr[i2];
                    if (i4 >= i3) {
                        return Utf8.n(b3, b6);
                    }
                    b2 = 0;
                } else {
                    b2 = (byte) (i >> 16);
                    i4 = i2;
                }
                if (b2 == 0) {
                    int i7 = i4 + 1;
                    byte b7 = bArr[i4];
                    if (i7 >= i3) {
                        return Utf8.o(b3, b6, b7);
                    }
                    b2 = b7;
                    i4 = i7;
                }
                if (b6 <= -65 && (((b3 << 28) + (b6 + 112)) >> 30) == 0 && b2 <= -65) {
                    i2 = i4 + 1;
                }
                return -1;
                i2 = i5;
            }
            return m(bArr, i2, i3);
        }

        @Override // com.google.protobuf.Utf8.b
        int l(int i, ByteBuffer byteBuffer, int i2, int i3) {
            return k(i, byteBuffer, i2, i3);
        }
    }

    static final class d extends b {
        d() {
        }

        static boolean m() {
            return f1.G() && f1.H();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0063, code lost:
        
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static int n(long j, int i) {
            long j2;
            int iP = p(j, i);
            long j3 = j + ((long) iP);
            int i2 = i - iP;
            while (true) {
                byte bU = 0;
                while (true) {
                    if (i2 <= 0) {
                        break;
                    }
                    long j4 = j3 + 1;
                    bU = f1.u(j3);
                    if (bU < 0) {
                        j3 = j4;
                        break;
                    }
                    i2--;
                    j3 = j4;
                }
                if (i2 == 0) {
                    return 0;
                }
                int i3 = i2 - 1;
                if (bU >= -32) {
                    if (bU >= -16) {
                        if (i3 >= 3) {
                            i2 = i3 - 3;
                            long j5 = j3 + 1;
                            byte bU2 = f1.u(j3);
                            if (bU2 <= -65 && (((bU << 28) + (bU2 + 112)) >> 30) == 0) {
                                long j6 = j5 + 1;
                                if (f1.u(j5) > -65) {
                                    break;
                                }
                                j2 = 1 + j6;
                                if (f1.u(j6) > -65) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            return r(j3, bU, i3);
                        }
                    } else {
                        if (i3 < 2) {
                            return r(j3, bU, i3);
                        }
                        i2 = i3 - 2;
                        long j7 = j3 + 1;
                        byte bU3 = f1.u(j3);
                        if (bU3 > -65 || ((bU == -32 && bU3 < -96) || (bU == -19 && bU3 >= -96))) {
                            break;
                        }
                        j2 = 1 + j7;
                        if (f1.u(j7) > -65) {
                            break;
                        }
                    }
                } else if (i3 != 0) {
                    i2 = i3 - 1;
                    if (bU < -62) {
                        break;
                    }
                    j2 = 1 + j3;
                    if (f1.u(j3) > -65) {
                        break;
                    }
                } else {
                    return bU;
                }
                j3 = j2;
            }
            return -1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0063, code lost:
        
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static int o(byte[] bArr, long j, int i) {
            long j2;
            int iQ = q(bArr, j, i);
            int i2 = i - iQ;
            long j3 = j + ((long) iQ);
            while (true) {
                byte bV = 0;
                while (true) {
                    if (i2 <= 0) {
                        break;
                    }
                    long j4 = j3 + 1;
                    bV = f1.v(bArr, j3);
                    if (bV < 0) {
                        j3 = j4;
                        break;
                    }
                    i2--;
                    j3 = j4;
                }
                if (i2 == 0) {
                    return 0;
                }
                int i3 = i2 - 1;
                if (bV >= -32) {
                    if (bV >= -16) {
                        if (i3 >= 3) {
                            i2 = i3 - 3;
                            long j5 = j3 + 1;
                            byte bV2 = f1.v(bArr, j3);
                            if (bV2 <= -65 && (((bV << 28) + (bV2 + 112)) >> 30) == 0) {
                                long j6 = j5 + 1;
                                if (f1.v(bArr, j5) > -65) {
                                    break;
                                }
                                j2 = 1 + j6;
                                if (f1.v(bArr, j6) > -65) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            return s(bArr, bV, j3, i3);
                        }
                    } else {
                        if (i3 < 2) {
                            return s(bArr, bV, j3, i3);
                        }
                        i2 = i3 - 2;
                        long j7 = j3 + 1;
                        byte bV3 = f1.v(bArr, j3);
                        if (bV3 > -65 || ((bV == -32 && bV3 < -96) || (bV == -19 && bV3 >= -96))) {
                            break;
                        }
                        j2 = 1 + j7;
                        if (f1.v(bArr, j7) > -65) {
                            break;
                        }
                    }
                } else if (i3 != 0) {
                    i2 = i3 - 1;
                    if (bV < -62) {
                        break;
                    }
                    j2 = 1 + j3;
                    if (f1.v(bArr, j3) > -65) {
                        break;
                    }
                } else {
                    return bV;
                }
                j3 = j2;
            }
            return -1;
        }

        private static int p(long j, int i) {
            if (i < 16) {
                return 0;
            }
            int i2 = 8 - (((int) j) & 7);
            int i3 = i2;
            while (i3 > 0) {
                long j2 = 1 + j;
                if (f1.u(j) < 0) {
                    return i2 - i3;
                }
                i3--;
                j = j2;
            }
            int i4 = i - i2;
            while (i4 >= 8 && (f1.B(j) & (-9187201950435737472L)) == 0) {
                j += 8;
                i4 -= 8;
            }
            return i - i4;
        }

        private static int q(byte[] bArr, long j, int i) {
            int i2 = 0;
            if (i < 16) {
                return 0;
            }
            while (i2 < i) {
                long j2 = 1 + j;
                if (f1.v(bArr, j) < 0) {
                    return i2;
                }
                i2++;
                j = j2;
            }
            return i;
        }

        private static int r(long j, int i, int i2) {
            if (i2 == 0) {
                return Utf8.m(i);
            }
            if (i2 == 1) {
                return Utf8.n(i, f1.u(j));
            }
            if (i2 == 2) {
                return Utf8.o(i, f1.u(j), f1.u(j + 1));
            }
            throw new AssertionError();
        }

        private static int s(byte[] bArr, int i, long j, int i2) {
            if (i2 == 0) {
                return Utf8.m(i);
            }
            if (i2 == 1) {
                return Utf8.n(i, f1.v(bArr, j));
            }
            if (i2 == 2) {
                return Utf8.o(i, f1.v(bArr, j), f1.v(bArr, j + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.protobuf.Utf8.b
        String b(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte bV = f1.v(bArr, i);
                if (!a.n(bV)) {
                    break;
                }
                i++;
                a.i(bV, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte bV2 = f1.v(bArr, i);
                if (a.n(bV2)) {
                    int i7 = i5 + 1;
                    a.i(bV2, cArr, i5);
                    while (i6 < i3) {
                        byte bV3 = f1.v(bArr, i6);
                        if (!a.n(bV3)) {
                            break;
                        }
                        i6++;
                        a.i(bV3, cArr, i7);
                        i7++;
                    }
                    i = i6;
                    i5 = i7;
                } else if (a.p(bV2)) {
                    if (i6 >= i3) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    a.k(bV2, f1.v(bArr, i6), cArr, i5);
                    i = i6 + 1;
                    i5++;
                } else if (a.o(bV2)) {
                    if (i6 >= i3 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i8 = i6 + 1;
                    a.j(bV2, f1.v(bArr, i6), f1.v(bArr, i8), cArr, i5);
                    i = i8 + 1;
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i9 = i6 + 1;
                    byte bV4 = f1.v(bArr, i6);
                    int i10 = i9 + 1;
                    a.h(bV2, bV4, f1.v(bArr, i9), f1.v(bArr, i10), cArr, i5);
                    i = i10 + 1;
                    i5 = i5 + 1 + 1;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // com.google.protobuf.Utf8.b
        String d(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            long jI = f1.i(byteBuffer) + ((long) i);
            long j = ((long) i2) + jI;
            char[] cArr = new char[i2];
            int i3 = 0;
            while (jI < j) {
                byte bU = f1.u(jI);
                if (!a.n(bU)) {
                    break;
                }
                jI++;
                a.i(bU, cArr, i3);
                i3++;
            }
            while (true) {
                int i4 = i3;
                while (jI < j) {
                    long j2 = jI + 1;
                    byte bU2 = f1.u(jI);
                    if (a.n(bU2)) {
                        int i5 = i4 + 1;
                        a.i(bU2, cArr, i4);
                        while (j2 < j) {
                            byte bU3 = f1.u(j2);
                            if (!a.n(bU3)) {
                                break;
                            }
                            j2++;
                            a.i(bU3, cArr, i5);
                            i5++;
                        }
                        i4 = i5;
                        jI = j2;
                    } else if (a.p(bU2)) {
                        if (j2 >= j) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        jI = j2 + 1;
                        a.k(bU2, f1.u(j2), cArr, i4);
                        i4++;
                    } else if (a.o(bU2)) {
                        if (j2 >= j - 1) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        long j3 = j2 + 1;
                        a.j(bU2, f1.u(j2), f1.u(j3), cArr, i4);
                        i4++;
                        jI = j3 + 1;
                    } else {
                        if (j2 >= j - 2) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        long j4 = j2 + 1;
                        byte bU4 = f1.u(j2);
                        long j5 = j4 + 1;
                        byte bU5 = f1.u(j4);
                        jI = j5 + 1;
                        a.h(bU2, bU4, bU5, f1.u(j5), cArr, i4);
                        i3 = i4 + 1 + 1;
                    }
                }
                return new String(cArr, 0, i4);
            }
        }

        @Override // com.google.protobuf.Utf8.b
        int e(CharSequence charSequence, byte[] bArr, int i, int i2) {
            char c2;
            long j;
            long j2;
            long j3;
            int i3;
            char cCharAt;
            long j4 = i;
            long j5 = ((long) i2) + j4;
            int length = charSequence.length();
            if (length > i2 || bArr.length - i2 < i) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i + i2));
            }
            int i4 = 0;
            while (true) {
                c2 = 128;
                j = 1;
                if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                    break;
                }
                f1.M(bArr, j4, (byte) cCharAt);
                i4++;
                j4 = 1 + j4;
            }
            if (i4 == length) {
                return (int) j4;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 >= c2 || j4 >= j5) {
                    if (cCharAt2 < 2048 && j4 <= j5 - 2) {
                        long j6 = j4 + j;
                        f1.M(bArr, j4, (byte) ((cCharAt2 >>> 6) | 960));
                        f1.M(bArr, j6, (byte) ((cCharAt2 & '?') | 128));
                        j2 = j6 + j;
                        j3 = j;
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j4 > j5 - 3) {
                            if (j4 > j5 - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                                    throw new UnpairedSurrogateException(i4, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j4);
                            }
                            int i5 = i4 + 1;
                            if (i5 != length) {
                                char cCharAt3 = charSequence.charAt(i5);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    long j7 = j4 + 1;
                                    f1.M(bArr, j4, (byte) ((codePoint >>> 18) | MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA));
                                    long j8 = j7 + 1;
                                    f1.M(bArr, j7, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j9 = j8 + 1;
                                    f1.M(bArr, j8, (byte) (((codePoint >>> 6) & 63) | 128));
                                    j3 = 1;
                                    j2 = j9 + 1;
                                    f1.M(bArr, j9, (byte) ((codePoint & 63) | 128));
                                    i4 = i5;
                                } else {
                                    i4 = i5;
                                }
                            }
                            throw new UnpairedSurrogateException(i4 - 1, length);
                        }
                        long j10 = j4 + j;
                        f1.M(bArr, j4, (byte) ((cCharAt2 >>> '\f') | FaceEnvironment.VALUE_CROP_WIDTH));
                        long j11 = j10 + j;
                        f1.M(bArr, j10, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        f1.M(bArr, j11, (byte) ((cCharAt2 & '?') | 128));
                        j2 = j11 + 1;
                        j3 = 1;
                    }
                    i4++;
                    c2 = 128;
                    long j12 = j3;
                    j4 = j2;
                    j = j12;
                } else {
                    long j13 = j4 + j;
                    f1.M(bArr, j4, (byte) cCharAt2);
                    j3 = j;
                    j2 = j13;
                }
                i4++;
                c2 = 128;
                long j122 = j3;
                j4 = j2;
                j = j122;
            }
            return (int) j4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0059, code lost:
        
            if (com.google.protobuf.f1.v(r13, r2) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.protobuf.f1.v(r13, r2) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.Utf8.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int i(int i, byte[] bArr, int i2, int i3) {
            long j;
            byte bV = 0;
            if ((i2 | i3 | (bArr.length - i3)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
            }
            long j2 = i2;
            long j3 = i3;
            if (i != 0) {
                if (j2 >= j3) {
                    return i;
                }
                byte b2 = (byte) i;
                if (b2 < -32) {
                    if (b2 >= -62) {
                        long j4 = 1 + j2;
                        if (f1.v(bArr, j2) <= -65) {
                            j2 = j4;
                        }
                    }
                    return -1;
                }
                if (b2 < -16) {
                    byte bV2 = (byte) (~(i >> 8));
                    if (bV2 == 0) {
                        long j5 = j2 + 1;
                        bV2 = f1.v(bArr, j2);
                        if (j5 >= j3) {
                            return Utf8.n(b2, bV2);
                        }
                        j2 = j5;
                    }
                    if (bV2 <= -65 && ((b2 != -32 || bV2 >= -96) && (b2 != -19 || bV2 < -96))) {
                        j = j2 + 1;
                    }
                    return -1;
                }
                byte bV3 = (byte) (~(i >> 8));
                if (bV3 == 0) {
                    long j6 = j2 + 1;
                    bV3 = f1.v(bArr, j2);
                    if (j6 >= j3) {
                        return Utf8.n(b2, bV3);
                    }
                    j2 = j6;
                } else {
                    bV = (byte) (i >> 16);
                }
                if (bV == 0) {
                    long j7 = j2 + 1;
                    bV = f1.v(bArr, j2);
                    if (j7 >= j3) {
                        return Utf8.o(b2, bV3, bV);
                    }
                    j2 = j7;
                }
                if (bV3 <= -65 && (((b2 << 28) + (bV3 + 112)) >> 30) == 0 && bV <= -65) {
                    j = j2 + 1;
                }
                return -1;
                j2 = j;
            }
            return o(bArr, j2, (int) (j3 - j2));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
        
            if (com.google.protobuf.f1.u(r2) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00a8, code lost:
        
            if (com.google.protobuf.f1.u(r2) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.Utf8.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int l(int i, ByteBuffer byteBuffer, int i2, int i3) {
            long j;
            byte bU = 0;
            if ((i2 | i3 | (byteBuffer.limit() - i3)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i2), Integer.valueOf(i3)));
            }
            long jI = f1.i(byteBuffer) + ((long) i2);
            long j2 = ((long) (i3 - i2)) + jI;
            if (i != 0) {
                if (jI >= j2) {
                    return i;
                }
                byte b2 = (byte) i;
                if (b2 < -32) {
                    if (b2 >= -62) {
                        long j3 = 1 + jI;
                        if (f1.u(jI) <= -65) {
                            jI = j3;
                        }
                    }
                    return -1;
                }
                if (b2 < -16) {
                    byte bU2 = (byte) (~(i >> 8));
                    if (bU2 == 0) {
                        long j4 = jI + 1;
                        bU2 = f1.u(jI);
                        if (j4 >= j2) {
                            return Utf8.n(b2, bU2);
                        }
                        jI = j4;
                    }
                    if (bU2 <= -65 && ((b2 != -32 || bU2 >= -96) && (b2 != -19 || bU2 < -96))) {
                        j = jI + 1;
                    }
                    return -1;
                }
                byte bU3 = (byte) (~(i >> 8));
                if (bU3 == 0) {
                    long j5 = jI + 1;
                    bU3 = f1.u(jI);
                    if (j5 >= j2) {
                        return Utf8.n(b2, bU3);
                    }
                    jI = j5;
                } else {
                    bU = (byte) (i >> 16);
                }
                if (bU == 0) {
                    long j6 = jI + 1;
                    bU = f1.u(jI);
                    if (j6 >= j2) {
                        return Utf8.o(b2, bU3, bU);
                    }
                    jI = j6;
                }
                if (bU3 <= -65 && (((b2 << 28) + (bU3 + 112)) >> 30) == 0 && bU <= -65) {
                    j = jI + 1;
                }
                return -1;
                jI = j;
            }
            return n(jI, (int) (j2 - jI));
        }
    }

    static {
        f11677a = (!d.m() || com.google.protobuf.d.c()) ? new c() : new d();
    }

    static String g(ByteBuffer byteBuffer, int i, int i2) throws InvalidProtocolBufferException {
        return f11677a.a(byteBuffer, i, i2);
    }

    static String h(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return f11677a.b(bArr, i, i2);
    }

    static int i(CharSequence charSequence, byte[] bArr, int i, int i2) {
        return f11677a.e(charSequence, bArr, i, i2);
    }

    static int j(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) < 128) {
            i++;
        }
        int iK = length;
        while (true) {
            if (i < length) {
                char cCharAt = charSequence.charAt(i);
                if (cCharAt >= 2048) {
                    iK += k(charSequence, i);
                    break;
                }
                iK += (127 - cCharAt) >>> 31;
                i++;
            } else {
                break;
            }
        }
        if (iK >= length) {
            return iK;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iK) + 4294967296L));
    }

    private static int k(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt < 2048) {
                i2 += (127 - cCharAt) >>> 31;
            } else {
                i2 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i) < 65536) {
                        throw new UnpairedSurrogateException(i, length);
                    }
                    i++;
                }
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int l(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i2 - 7;
        int i4 = i;
        while (i4 < i3 && (byteBuffer.getLong(i4) & (-9187201950435737472L)) == 0) {
            i4 += 8;
        }
        return i4 - i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(int i) {
        if (i > -12) {
            return -1;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int o(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int p(ByteBuffer byteBuffer, int i, int i2, int i3) {
        if (i3 == 0) {
            return m(i);
        }
        if (i3 == 1) {
            return n(i, byteBuffer.get(i2));
        }
        if (i3 == 2) {
            return o(i, byteBuffer.get(i2), byteBuffer.get(i2 + 1));
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int q(byte[] bArr, int i, int i2) {
        byte b2 = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            return m(b2);
        }
        if (i3 == 1) {
            return n(b2, bArr[i]);
        }
        if (i3 == 2) {
            return o(b2, bArr[i], bArr[i + 1]);
        }
        throw new AssertionError();
    }

    static boolean r(ByteBuffer byteBuffer) {
        return f11677a.f(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    public static boolean s(byte[] bArr) {
        return f11677a.g(bArr, 0, bArr.length);
    }

    public static boolean t(byte[] bArr, int i, int i2) {
        return f11677a.g(bArr, i, i2);
    }

    static int u(int i, ByteBuffer byteBuffer, int i2, int i3) {
        return f11677a.h(i, byteBuffer, i2, i3);
    }

    public static int v(int i, byte[] bArr, int i2, int i3) {
        return f11677a.i(i, bArr, i2, i3);
    }
}
