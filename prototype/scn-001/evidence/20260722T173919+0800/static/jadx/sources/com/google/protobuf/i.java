package com.google.protobuf;

import com.umeng.analytics.pro.ei;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f11727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f11728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f11729c;
    j d;
    private boolean e;

    private static final class b extends i {
        private final byte[] f;
        private final boolean g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int l;
        private boolean m;
        private int n;

        private void N() {
            int i = this.h + this.i;
            this.h = i;
            int i2 = i - this.k;
            int i3 = this.n;
            if (i2 <= i3) {
                this.i = 0;
                return;
            }
            int i4 = i2 - i3;
            this.i = i4;
            this.h = i - i4;
        }

        private void Q() throws IOException {
            if (this.h - this.j >= 10) {
                R();
            } else {
                S();
            }
        }

        private void R() throws IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.f;
                int i2 = this.j;
                this.j = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void S() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (G() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.protobuf.i
        public String A() throws IOException {
            int iK = K();
            if (iK > 0) {
                int i = this.h;
                int i2 = this.j;
                if (iK <= i - i2) {
                    String str = new String(this.f, i2, iK, x.f11776a);
                    this.j += iK;
                    return str;
                }
            }
            if (iK == 0) {
                return "";
            }
            if (iK < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public String B() throws IOException {
            int iK = K();
            if (iK > 0) {
                int i = this.h;
                int i2 = this.j;
                if (iK <= i - i2) {
                    String strH = Utf8.h(this.f, i2, iK);
                    this.j += iK;
                    return strH;
                }
            }
            if (iK == 0) {
                return "";
            }
            if (iK <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public int C() throws IOException {
            if (e()) {
                this.l = 0;
                return 0;
            }
            int iK = K();
            this.l = iK;
            if (WireFormat.a(iK) != 0) {
                return this.l;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.i
        public int D() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.i
        public long E() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.i
        public boolean F(int i) throws IOException {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                Q();
                return true;
            }
            if (iB == 1) {
                P(8);
                return true;
            }
            if (iB == 2) {
                P(K());
                return true;
            }
            if (iB == 3) {
                O();
                a(WireFormat.c(WireFormat.a(i), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            P(4);
            return true;
        }

        public byte G() throws IOException {
            int i = this.j;
            if (i == this.h) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f;
            this.j = i + 1;
            return bArr[i];
        }

        public byte[] H(int i) throws IOException {
            if (i > 0) {
                int i2 = this.h;
                int i3 = this.j;
                if (i <= i2 - i3) {
                    int i4 = i + i3;
                    this.j = i4;
                    return Arrays.copyOfRange(this.f, i3, i4);
                }
            }
            if (i > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i == 0) {
                return x.f11778c;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        public int I() throws IOException {
            int i = this.j;
            if (this.h - i < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f;
            this.j = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        public long J() throws IOException {
            int i = this.j;
            if (this.h - i < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f;
            this.j = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r2[r3] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int K() throws java.io.IOException {
            /*
                r5 = this;
                int r0 = r5.j
                int r1 = r5.h
                if (r1 != r0) goto L7
                goto L6a
            L7:
                byte[] r2 = r5.f
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L12
                r5.j = r3
                return r0
            L12:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L18
                goto L6a
            L18:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L24
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L70
            L24:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L31
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L2f:
                r1 = r3
                goto L70
            L31:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L3f
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L70
            L3f:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r4 = r1 << 28
                r0 = r0 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r4
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r2 = r2[r3]
                if (r2 >= 0) goto L70
            L6a:
                long r0 = r5.M()
                int r1 = (int) r0
                return r1
            L70:
                r5.j = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.i.b.K():int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
        
            if (r2[r0] < 0) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long L() throws java.io.IOException {
            /*
                r11 = this;
                int r0 = r11.j
                int r1 = r11.h
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                byte[] r2 = r11.f
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L14
                r11.j = r3
                long r0 = (long) r0
                return r0
            L14:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L1b
                goto Lb6
            L1b:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L29
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            L26:
                long r2 = (long) r0
                goto Lbd
            L29:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L3a
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
                long r0 = (long) r0
                r9 = r0
                r1 = r3
                r2 = r9
                goto Lbd
            L3a:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L48
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L26
            L48:
                long r3 = (long) r0
                int r0 = r1 + 1
                r1 = r2[r1]
                long r5 = (long) r1
                r1 = 28
                long r5 = r5 << r1
                long r3 = r3 ^ r5
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L5f
                r1 = 266354560(0xfe03f80, double:1.315966377E-315)
            L5b:
                long r2 = r3 ^ r1
                r1 = r0
                goto Lbd
            L5f:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 35
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L74
                r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L71:
                long r2 = r3 ^ r5
                goto Lbd
            L74:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 42
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L87
                r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L5b
            L87:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 49
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L9a
                r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L71
            L9a:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 56
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 >= 0) goto Lbb
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r0 >= 0) goto Lbc
            Lb6:
                long r0 = r11.M()
                return r0
            Lbb:
                r1 = r0
            Lbc:
                r2 = r3
            Lbd:
                r11.j = r1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.i.b.L():long");
        }

        long M() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bG = G();
                j |= ((long) (bG & 127)) << i;
                if ((bG & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        public void O() throws IOException {
            int iC;
            do {
                iC = C();
                if (iC == 0) {
                    return;
                }
            } while (F(iC));
        }

        public void P(int i) throws IOException {
            if (i >= 0) {
                int i2 = this.h;
                int i3 = this.j;
                if (i <= i2 - i3) {
                    this.j = i3 + i;
                    return;
                }
            }
            if (i >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.i
        public void a(int i) throws InvalidProtocolBufferException {
            if (this.l != i) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.i
        public int d() {
            return this.j - this.k;
        }

        @Override // com.google.protobuf.i
        public boolean e() throws IOException {
            return this.j == this.h;
        }

        @Override // com.google.protobuf.i
        public void l(int i) {
            this.n = i;
            N();
        }

        @Override // com.google.protobuf.i
        public int m(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int iD = i + d();
            int i2 = this.n;
            if (iD > i2) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.n = iD;
            N();
            return i2;
        }

        @Override // com.google.protobuf.i
        public boolean n() throws IOException {
            return L() != 0;
        }

        @Override // com.google.protobuf.i
        public ByteString o() throws IOException {
            int iK = K();
            if (iK > 0) {
                int i = this.h;
                int i2 = this.j;
                if (iK <= i - i2) {
                    ByteString byteStringWrap = (this.g && this.m) ? ByteString.wrap(this.f, i2, iK) : ByteString.copyFrom(this.f, i2, iK);
                    this.j += iK;
                    return byteStringWrap;
                }
            }
            return iK == 0 ? ByteString.EMPTY : ByteString.wrap(H(iK));
        }

        @Override // com.google.protobuf.i
        public double p() throws IOException {
            return Double.longBitsToDouble(J());
        }

        @Override // com.google.protobuf.i
        public int q() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.i
        public int r() throws IOException {
            return I();
        }

        @Override // com.google.protobuf.i
        public long s() throws IOException {
            return J();
        }

        @Override // com.google.protobuf.i
        public float t() throws IOException {
            return Float.intBitsToFloat(I());
        }

        @Override // com.google.protobuf.i
        public int u() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.i
        public long v() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.i
        public int w() throws IOException {
            return I();
        }

        @Override // com.google.protobuf.i
        public long x() throws IOException {
            return J();
        }

        @Override // com.google.protobuf.i
        public int y() throws IOException {
            return i.b(K());
        }

        @Override // com.google.protobuf.i
        public long z() throws IOException {
            return i.c(L());
        }

        private b(byte[] bArr, int i, int i2, boolean z) {
            super();
            this.n = Integer.MAX_VALUE;
            this.f = bArr;
            this.h = i2 + i;
            this.j = i;
            this.k = i;
            this.g = z;
        }
    }

    private static final class c extends i {
        private final InputStream f;
        private final byte[] g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;

        private ByteString G(int i) throws IOException {
            byte[] bArrJ = J(i);
            if (bArrJ != null) {
                return ByteString.copyFrom(bArrJ);
            }
            int i2 = this.j;
            int i3 = this.h;
            int length = i3 - i2;
            this.l += i3;
            this.j = 0;
            this.h = 0;
            List<byte[]> listK = K(i - length);
            byte[] bArr = new byte[i];
            System.arraycopy(this.g, i2, bArr, 0, length);
            for (byte[] bArr2 : listK) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.wrap(bArr);
        }

        private byte[] I(int i, boolean z) throws IOException {
            byte[] bArrJ = J(i);
            if (bArrJ != null) {
                return z ? (byte[]) bArrJ.clone() : bArrJ;
            }
            int i2 = this.j;
            int i3 = this.h;
            int length = i3 - i2;
            this.l += i3;
            this.j = 0;
            this.h = 0;
            List<byte[]> listK = K(i - length);
            byte[] bArr = new byte[i];
            System.arraycopy(this.g, i2, bArr, 0, length);
            for (byte[] bArr2 : listK) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] J(int i) throws IOException {
            if (i == 0) {
                return x.f11778c;
            }
            if (i < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i2 = this.l;
            int i3 = this.j;
            int i4 = i2 + i3 + i;
            if (i4 - this.f11729c > 0) {
                throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
            int i5 = this.m;
            if (i4 > i5) {
                T((i5 - i2) - i3);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            int i6 = this.h - i3;
            int i7 = i - i6;
            if (i7 >= 4096 && i7 > this.f.available()) {
                return null;
            }
            byte[] bArr = new byte[i];
            System.arraycopy(this.g, this.j, bArr, 0, i6);
            this.l += this.h;
            this.j = 0;
            this.h = 0;
            while (i6 < i) {
                int i8 = this.f.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.l += i8;
                i6 += i8;
            }
            return bArr;
        }

        private List<byte[]> K(int i) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i > 0) {
                int iMin = Math.min(i, 4096);
                byte[] bArr = new byte[iMin];
                int i2 = 0;
                while (i2 < iMin) {
                    int i3 = this.f.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.l += i3;
                    i2 += i3;
                }
                i -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void Q() {
            int i = this.h + this.i;
            this.h = i;
            int i2 = this.l + i;
            int i3 = this.m;
            if (i2 <= i3) {
                this.i = 0;
                return;
            }
            int i4 = i2 - i3;
            this.i = i4;
            this.h = i - i4;
        }

        private void R(int i) throws IOException {
            if (Y(i)) {
                return;
            }
            if (i <= (this.f11729c - this.l) - this.j) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }

        private void U(int i) throws IOException {
            if (i < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i2 = this.l;
            int i3 = this.j;
            int i4 = i2 + i3 + i;
            int i5 = this.m;
            if (i4 > i5) {
                T((i5 - i2) - i3);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.l = i2 + i3;
            int i6 = this.h - i3;
            this.h = 0;
            this.j = 0;
            while (i6 < i) {
                try {
                    long j = i - i6;
                    long jSkip = this.f.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(this.f.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i6 += (int) jSkip;
                    }
                } finally {
                    this.l += i6;
                    Q();
                }
            }
            if (i6 >= i) {
                return;
            }
            int i7 = this.h;
            int i8 = i7 - this.j;
            this.j = i7;
            R(1);
            while (true) {
                int i9 = i - i8;
                int i10 = this.h;
                if (i9 <= i10) {
                    this.j = i9;
                    return;
                } else {
                    i8 += i10;
                    this.j = i10;
                    R(1);
                }
            }
        }

        private void V() throws IOException {
            if (this.h - this.j >= 10) {
                W();
            } else {
                X();
            }
        }

        private void W() throws IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.g;
                int i2 = this.j;
                this.j = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void X() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (H() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private boolean Y(int i) throws IOException {
            int i2 = this.j;
            int i3 = i2 + i;
            int i4 = this.h;
            if (i3 <= i4) {
                throw new IllegalStateException("refillBuffer() called when " + i + " bytes were already available in buffer");
            }
            int i5 = this.f11729c;
            int i6 = this.l;
            if (i > (i5 - i6) - i2 || i6 + i2 + i > this.m) {
                return false;
            }
            if (i2 > 0) {
                if (i4 > i2) {
                    byte[] bArr = this.g;
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.l += i2;
                this.h -= i2;
                this.j = 0;
            }
            InputStream inputStream = this.f;
            byte[] bArr2 = this.g;
            int i7 = this.h;
            int i8 = inputStream.read(bArr2, i7, Math.min(bArr2.length - i7, (this.f11729c - this.l) - i7));
            if (i8 == 0 || i8 < -1 || i8 > this.g.length) {
                throw new IllegalStateException(this.f.getClass() + "#read(byte[]) returned invalid result: " + i8 + "\nThe InputStream implementation is buggy.");
            }
            if (i8 <= 0) {
                return false;
            }
            this.h += i8;
            Q();
            if (this.h >= i) {
                return true;
            }
            return Y(i);
        }

        @Override // com.google.protobuf.i
        public String A() throws IOException {
            int iN = N();
            if (iN > 0) {
                int i = this.h;
                int i2 = this.j;
                if (iN <= i - i2) {
                    String str = new String(this.g, i2, iN, x.f11776a);
                    this.j += iN;
                    return str;
                }
            }
            if (iN == 0) {
                return "";
            }
            if (iN > this.h) {
                return new String(I(iN, false), x.f11776a);
            }
            R(iN);
            String str2 = new String(this.g, this.j, iN, x.f11776a);
            this.j += iN;
            return str2;
        }

        @Override // com.google.protobuf.i
        public String B() throws IOException {
            byte[] bArrI;
            int iN = N();
            int i = this.j;
            int i2 = this.h;
            if (iN <= i2 - i && iN > 0) {
                bArrI = this.g;
                this.j = i + iN;
            } else {
                if (iN == 0) {
                    return "";
                }
                i = 0;
                if (iN <= i2) {
                    R(iN);
                    bArrI = this.g;
                    this.j = iN + 0;
                } else {
                    bArrI = I(iN, false);
                }
            }
            return Utf8.h(bArrI, i, iN);
        }

        @Override // com.google.protobuf.i
        public int C() throws IOException {
            if (e()) {
                this.k = 0;
                return 0;
            }
            int iN = N();
            this.k = iN;
            if (WireFormat.a(iN) != 0) {
                return this.k;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.i
        public int D() throws IOException {
            return N();
        }

        @Override // com.google.protobuf.i
        public long E() throws IOException {
            return O();
        }

        @Override // com.google.protobuf.i
        public boolean F(int i) throws IOException {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                V();
                return true;
            }
            if (iB == 1) {
                T(8);
                return true;
            }
            if (iB == 2) {
                T(N());
                return true;
            }
            if (iB == 3) {
                S();
                a(WireFormat.c(WireFormat.a(i), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            T(4);
            return true;
        }

        public byte H() throws IOException {
            if (this.j == this.h) {
                R(1);
            }
            byte[] bArr = this.g;
            int i = this.j;
            this.j = i + 1;
            return bArr[i];
        }

        public int L() throws IOException {
            int i = this.j;
            if (this.h - i < 4) {
                R(4);
                i = this.j;
            }
            byte[] bArr = this.g;
            this.j = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        public long M() throws IOException {
            int i = this.j;
            if (this.h - i < 8) {
                R(8);
                i = this.j;
            }
            byte[] bArr = this.g;
            this.j = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r2[r3] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int N() throws java.io.IOException {
            /*
                r5 = this;
                int r0 = r5.j
                int r1 = r5.h
                if (r1 != r0) goto L7
                goto L6a
            L7:
                byte[] r2 = r5.g
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L12
                r5.j = r3
                return r0
            L12:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L18
                goto L6a
            L18:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L24
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L70
            L24:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L31
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L2f:
                r1 = r3
                goto L70
            L31:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L3f
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L70
            L3f:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r4 = r1 << 28
                r0 = r0 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r4
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r2 = r2[r3]
                if (r2 >= 0) goto L70
            L6a:
                long r0 = r5.P()
                int r1 = (int) r0
                return r1
            L70:
                r5.j = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.i.c.N():int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
        
            if (r2[r0] < 0) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long O() throws java.io.IOException {
            /*
                r11 = this;
                int r0 = r11.j
                int r1 = r11.h
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                byte[] r2 = r11.g
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L14
                r11.j = r3
                long r0 = (long) r0
                return r0
            L14:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L1b
                goto Lb6
            L1b:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L29
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            L26:
                long r2 = (long) r0
                goto Lbd
            L29:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L3a
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
                long r0 = (long) r0
                r9 = r0
                r1 = r3
                r2 = r9
                goto Lbd
            L3a:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L48
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L26
            L48:
                long r3 = (long) r0
                int r0 = r1 + 1
                r1 = r2[r1]
                long r5 = (long) r1
                r1 = 28
                long r5 = r5 << r1
                long r3 = r3 ^ r5
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L5f
                r1 = 266354560(0xfe03f80, double:1.315966377E-315)
            L5b:
                long r2 = r3 ^ r1
                r1 = r0
                goto Lbd
            L5f:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 35
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L74
                r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L71:
                long r2 = r3 ^ r5
                goto Lbd
            L74:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 42
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L87
                r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L5b
            L87:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 49
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L9a
                r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L71
            L9a:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 56
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 >= 0) goto Lbb
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r0 >= 0) goto Lbc
            Lb6:
                long r0 = r11.P()
                return r0
            Lbb:
                r1 = r0
            Lbc:
                r2 = r3
            Lbd:
                r11.j = r1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.i.c.O():long");
        }

        long P() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bH = H();
                j |= ((long) (bH & 127)) << i;
                if ((bH & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        public void S() throws IOException {
            int iC;
            do {
                iC = C();
                if (iC == 0) {
                    return;
                }
            } while (F(iC));
        }

        public void T(int i) throws IOException {
            int i2 = this.h;
            int i3 = this.j;
            if (i > i2 - i3 || i < 0) {
                U(i);
            } else {
                this.j = i3 + i;
            }
        }

        @Override // com.google.protobuf.i
        public void a(int i) throws InvalidProtocolBufferException {
            if (this.k != i) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.i
        public int d() {
            return this.l + this.j;
        }

        @Override // com.google.protobuf.i
        public boolean e() throws IOException {
            return this.j == this.h && !Y(1);
        }

        @Override // com.google.protobuf.i
        public void l(int i) {
            this.m = i;
            Q();
        }

        @Override // com.google.protobuf.i
        public int m(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i2 = i + this.l + this.j;
            int i3 = this.m;
            if (i2 > i3) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.m = i2;
            Q();
            return i3;
        }

        @Override // com.google.protobuf.i
        public boolean n() throws IOException {
            return O() != 0;
        }

        @Override // com.google.protobuf.i
        public ByteString o() throws IOException {
            int iN = N();
            int i = this.h;
            int i2 = this.j;
            if (iN > i - i2 || iN <= 0) {
                return iN == 0 ? ByteString.EMPTY : G(iN);
            }
            ByteString byteStringCopyFrom = ByteString.copyFrom(this.g, i2, iN);
            this.j += iN;
            return byteStringCopyFrom;
        }

        @Override // com.google.protobuf.i
        public double p() throws IOException {
            return Double.longBitsToDouble(M());
        }

        @Override // com.google.protobuf.i
        public int q() throws IOException {
            return N();
        }

        @Override // com.google.protobuf.i
        public int r() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.i
        public long s() throws IOException {
            return M();
        }

        @Override // com.google.protobuf.i
        public float t() throws IOException {
            return Float.intBitsToFloat(L());
        }

        @Override // com.google.protobuf.i
        public int u() throws IOException {
            return N();
        }

        @Override // com.google.protobuf.i
        public long v() throws IOException {
            return O();
        }

        @Override // com.google.protobuf.i
        public int w() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.i
        public long x() throws IOException {
            return M();
        }

        @Override // com.google.protobuf.i
        public int y() throws IOException {
            return i.b(N());
        }

        @Override // com.google.protobuf.i
        public long z() throws IOException {
            return i.c(O());
        }

        private c(InputStream inputStream, int i) {
            super();
            this.m = Integer.MAX_VALUE;
            x.b(inputStream, "input");
            this.f = inputStream;
            this.g = new byte[i];
            this.h = 0;
            this.j = 0;
            this.l = 0;
        }
    }

    private static final class d extends i {
        private final ByteBuffer f;
        private final boolean g;
        private final long h;
        private long i;
        private long j;
        private long k;
        private int l;
        private int m;
        private boolean n;
        private int o;

        private int G(long j) {
            return (int) (j - this.h);
        }

        static boolean H() {
            return f1.H();
        }

        private void O() {
            long j = this.i + ((long) this.l);
            this.i = j;
            int i = (int) (j - this.k);
            int i2 = this.o;
            if (i <= i2) {
                this.l = 0;
                return;
            }
            int i3 = i - i2;
            this.l = i3;
            this.i = j - ((long) i3);
        }

        private int P() {
            return (int) (this.i - this.j);
        }

        private void S() throws IOException {
            if (P() >= 10) {
                T();
            } else {
                U();
            }
        }

        private void T() throws IOException {
            for (int i = 0; i < 10; i++) {
                long j = this.j;
                this.j = 1 + j;
                if (f1.u(j) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void U() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (I() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private ByteBuffer V(long j, long j2) throws IOException {
            int iPosition = this.f.position();
            int iLimit = this.f.limit();
            try {
                try {
                    this.f.position(G(j));
                    this.f.limit(G(j2));
                    return this.f.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } finally {
                this.f.position(iPosition);
                this.f.limit(iLimit);
            }
        }

        @Override // com.google.protobuf.i
        public String A() throws IOException {
            int iL = L();
            if (iL <= 0 || iL > P()) {
                if (iL == 0) {
                    return "";
                }
                if (iL < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = new byte[iL];
            long j = iL;
            f1.n(this.j, bArr, 0L, j);
            String str = new String(bArr, x.f11776a);
            this.j += j;
            return str;
        }

        @Override // com.google.protobuf.i
        public String B() throws IOException {
            int iL = L();
            if (iL > 0 && iL <= P()) {
                String strG = Utf8.g(this.f, G(this.j), iL);
                this.j += (long) iL;
                return strG;
            }
            if (iL == 0) {
                return "";
            }
            if (iL <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.i
        public int C() throws IOException {
            if (e()) {
                this.m = 0;
                return 0;
            }
            int iL = L();
            this.m = iL;
            if (WireFormat.a(iL) != 0) {
                return this.m;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.protobuf.i
        public int D() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.i
        public long E() throws IOException {
            return M();
        }

        @Override // com.google.protobuf.i
        public boolean F(int i) throws IOException {
            int iB = WireFormat.b(i);
            if (iB == 0) {
                S();
                return true;
            }
            if (iB == 1) {
                R(8);
                return true;
            }
            if (iB == 2) {
                R(L());
                return true;
            }
            if (iB == 3) {
                Q();
                a(WireFormat.c(WireFormat.a(i), 4));
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            R(4);
            return true;
        }

        public byte I() throws IOException {
            long j = this.j;
            if (j == this.i) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.j = 1 + j;
            return f1.u(j);
        }

        public int J() throws IOException {
            long j = this.j;
            if (this.i - j < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.j = 4 + j;
            return ((f1.u(j + 3) & 255) << 24) | (f1.u(j) & 255) | ((f1.u(1 + j) & 255) << 8) | ((f1.u(2 + j) & 255) << 16);
        }

        public long K() throws IOException {
            long j = this.j;
            if (this.i - j < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.j = 8 + j;
            return ((((long) f1.u(j + 7)) & 255) << 56) | (((long) f1.u(j)) & 255) | ((((long) f1.u(1 + j)) & 255) << 8) | ((((long) f1.u(2 + j)) & 255) << 16) | ((((long) f1.u(3 + j)) & 255) << 24) | ((((long) f1.u(4 + j)) & 255) << 32) | ((((long) f1.u(5 + j)) & 255) << 40) | ((((long) f1.u(6 + j)) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
        
            if (com.google.protobuf.f1.u(r4) < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int L() throws java.io.IOException {
            /*
                r10 = this;
                long r0 = r10.j
                long r2 = r10.i
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 != 0) goto La
                goto L85
            La:
                r2 = 1
                long r4 = r0 + r2
                byte r0 = com.google.protobuf.f1.u(r0)
                if (r0 < 0) goto L17
                r10.j = r4
                return r0
            L17:
                long r6 = r10.i
                long r6 = r6 - r4
                r8 = 9
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 >= 0) goto L21
                goto L85
            L21:
                long r6 = r4 + r2
                byte r1 = com.google.protobuf.f1.u(r4)
                int r1 = r1 << 7
                r0 = r0 ^ r1
                if (r0 >= 0) goto L2f
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L8b
            L2f:
                long r4 = r6 + r2
                byte r1 = com.google.protobuf.f1.u(r6)
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L3e
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L3c:
                r6 = r4
                goto L8b
            L3e:
                long r6 = r4 + r2
                byte r1 = com.google.protobuf.f1.u(r4)
                int r1 = r1 << 21
                r0 = r0 ^ r1
                if (r0 >= 0) goto L4e
                r1 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r1
                goto L8b
            L4e:
                long r4 = r6 + r2
                byte r1 = com.google.protobuf.f1.u(r6)
                int r6 = r1 << 28
                r0 = r0 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r6
                if (r1 >= 0) goto L3c
                long r6 = r4 + r2
                byte r1 = com.google.protobuf.f1.u(r4)
                if (r1 >= 0) goto L8b
                long r4 = r6 + r2
                byte r1 = com.google.protobuf.f1.u(r6)
                if (r1 >= 0) goto L3c
                long r6 = r4 + r2
                byte r1 = com.google.protobuf.f1.u(r4)
                if (r1 >= 0) goto L8b
                long r4 = r6 + r2
                byte r1 = com.google.protobuf.f1.u(r6)
                if (r1 >= 0) goto L3c
                long r6 = r4 + r2
                byte r1 = com.google.protobuf.f1.u(r4)
                if (r1 >= 0) goto L8b
            L85:
                long r0 = r10.N()
                int r1 = (int) r0
                return r1
            L8b:
                r10.j = r6
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.i.d.L():int");
        }

        public long M() throws IOException {
            long jU;
            long j;
            long j2;
            int i;
            long j3 = this.j;
            if (this.i != j3) {
                long j4 = j3 + 1;
                byte bU = f1.u(j3);
                if (bU >= 0) {
                    this.j = j4;
                    return bU;
                }
                if (this.i - j4 >= 9) {
                    long j5 = j4 + 1;
                    int iU = bU ^ (f1.u(j4) << 7);
                    if (iU >= 0) {
                        long j6 = j5 + 1;
                        int iU2 = iU ^ (f1.u(j5) << ei.l);
                        if (iU2 >= 0) {
                            jU = iU2 ^ 16256;
                        } else {
                            j5 = j6 + 1;
                            int iU3 = iU2 ^ (f1.u(j6) << 21);
                            if (iU3 < 0) {
                                i = iU3 ^ (-2080896);
                            } else {
                                j6 = j5 + 1;
                                long jU2 = ((long) iU3) ^ (((long) f1.u(j5)) << 28);
                                if (jU2 < 0) {
                                    long j7 = j6 + 1;
                                    long jU3 = jU2 ^ (((long) f1.u(j6)) << 35);
                                    if (jU3 < 0) {
                                        j = -34093383808L;
                                    } else {
                                        j6 = j7 + 1;
                                        jU2 = jU3 ^ (((long) f1.u(j7)) << 42);
                                        if (jU2 >= 0) {
                                            j2 = 4363953127296L;
                                        } else {
                                            j7 = j6 + 1;
                                            jU3 = jU2 ^ (((long) f1.u(j6)) << 49);
                                            if (jU3 >= 0) {
                                                j6 = j7 + 1;
                                                jU = (jU3 ^ (((long) f1.u(j7)) << 56)) ^ 71499008037633920L;
                                                if (jU < 0) {
                                                    long j8 = 1 + j6;
                                                    if (f1.u(j6) >= 0) {
                                                        j5 = j8;
                                                    }
                                                }
                                                this.j = j5;
                                                return jU;
                                            }
                                            j = -558586000294016L;
                                        }
                                    }
                                    jU = jU3 ^ j;
                                    j5 = j7;
                                    this.j = j5;
                                    return jU;
                                }
                                j2 = 266354560;
                                jU = jU2 ^ j2;
                            }
                        }
                        j5 = j6;
                        this.j = j5;
                        return jU;
                    }
                    i = iU ^ (-128);
                    jU = i;
                    this.j = j5;
                    return jU;
                }
            }
            return N();
        }

        long N() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bI = I();
                j |= ((long) (bI & 127)) << i;
                if ((bI & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        public void Q() throws IOException {
            int iC;
            do {
                iC = C();
                if (iC == 0) {
                    return;
                }
            } while (F(iC));
        }

        public void R(int i) throws IOException {
            if (i >= 0 && i <= P()) {
                this.j += (long) i;
            } else {
                if (i >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
        }

        @Override // com.google.protobuf.i
        public void a(int i) throws InvalidProtocolBufferException {
            if (this.m != i) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.protobuf.i
        public int d() {
            return (int) (this.j - this.k);
        }

        @Override // com.google.protobuf.i
        public boolean e() throws IOException {
            return this.j == this.i;
        }

        @Override // com.google.protobuf.i
        public void l(int i) {
            this.o = i;
            O();
        }

        @Override // com.google.protobuf.i
        public int m(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int iD = i + d();
            int i2 = this.o;
            if (iD > i2) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.o = iD;
            O();
            return i2;
        }

        @Override // com.google.protobuf.i
        public boolean n() throws IOException {
            return M() != 0;
        }

        @Override // com.google.protobuf.i
        public ByteString o() throws IOException {
            int iL = L();
            if (iL <= 0 || iL > P()) {
                if (iL == 0) {
                    return ByteString.EMPTY;
                }
                if (iL < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.g && this.n) {
                long j = this.j;
                long j2 = iL;
                ByteBuffer byteBufferV = V(j, j + j2);
                this.j += j2;
                return ByteString.wrap(byteBufferV);
            }
            byte[] bArr = new byte[iL];
            long j3 = iL;
            f1.n(this.j, bArr, 0L, j3);
            this.j += j3;
            return ByteString.wrap(bArr);
        }

        @Override // com.google.protobuf.i
        public double p() throws IOException {
            return Double.longBitsToDouble(K());
        }

        @Override // com.google.protobuf.i
        public int q() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.i
        public int r() throws IOException {
            return J();
        }

        @Override // com.google.protobuf.i
        public long s() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.i
        public float t() throws IOException {
            return Float.intBitsToFloat(J());
        }

        @Override // com.google.protobuf.i
        public int u() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.i
        public long v() throws IOException {
            return M();
        }

        @Override // com.google.protobuf.i
        public int w() throws IOException {
            return J();
        }

        @Override // com.google.protobuf.i
        public long x() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.i
        public int y() throws IOException {
            return i.b(L());
        }

        @Override // com.google.protobuf.i
        public long z() throws IOException {
            return i.c(M());
        }

        private d(ByteBuffer byteBuffer, boolean z) {
            super();
            this.o = Integer.MAX_VALUE;
            this.f = byteBuffer;
            long jI = f1.i(byteBuffer);
            this.h = jI;
            this.i = ((long) byteBuffer.limit()) + jI;
            long jPosition = jI + ((long) byteBuffer.position());
            this.j = jPosition;
            this.k = jPosition;
            this.g = z;
        }
    }

    public static int b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static i f(InputStream inputStream) {
        return g(inputStream, 4096);
    }

    public static i g(InputStream inputStream, int i) {
        if (i > 0) {
            return inputStream == null ? i(x.f11778c) : new c(inputStream, i);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    static i h(ByteBuffer byteBuffer, boolean z) {
        if (byteBuffer.hasArray()) {
            return k(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z);
        }
        if (byteBuffer.isDirect() && d.H()) {
            return new d(byteBuffer, z);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return k(bArr, 0, iRemaining, true);
    }

    public static i i(byte[] bArr) {
        return j(bArr, 0, bArr.length);
    }

    public static i j(byte[] bArr, int i, int i2) {
        return k(bArr, i, i2, false);
    }

    static i k(byte[] bArr, int i, int i2, boolean z) {
        b bVar = new b(bArr, i, i2, z);
        try {
            bVar.m(i2);
            return bVar;
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract String A() throws IOException;

    public abstract String B() throws IOException;

    public abstract int C() throws IOException;

    public abstract int D() throws IOException;

    public abstract long E() throws IOException;

    public abstract boolean F(int i) throws IOException;

    public abstract void a(int i) throws InvalidProtocolBufferException;

    public abstract int d();

    public abstract boolean e() throws IOException;

    public abstract void l(int i);

    public abstract int m(int i) throws InvalidProtocolBufferException;

    public abstract boolean n() throws IOException;

    public abstract ByteString o() throws IOException;

    public abstract double p() throws IOException;

    public abstract int q() throws IOException;

    public abstract int r() throws IOException;

    public abstract long s() throws IOException;

    public abstract float t() throws IOException;

    public abstract int u() throws IOException;

    public abstract long v() throws IOException;

    public abstract int w() throws IOException;

    public abstract long x() throws IOException;

    public abstract int y() throws IOException;

    public abstract long z() throws IOException;

    private i() {
        this.f11728b = 100;
        this.f11729c = Integer.MAX_VALUE;
        this.e = false;
    }
}
