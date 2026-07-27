package com.google.protobuf;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.WireFormat;
import com.google.protobuf.e0;
import com.umeng.analytics.pro.ei;
import defpackage.du1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
abstract class f implements v0 {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11712a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f11712a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11712a[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11712a[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11712a[WireFormat.FieldType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11712a[WireFormat.FieldType.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11712a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11712a[WireFormat.FieldType.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11712a[WireFormat.FieldType.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11712a[WireFormat.FieldType.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11712a[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11712a[WireFormat.FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11712a[WireFormat.FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11712a[WireFormat.FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11712a[WireFormat.FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11712a[WireFormat.FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11712a[WireFormat.FieldType.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11712a[WireFormat.FieldType.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private static final class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f11713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f11714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f11715c;
        private final int d;
        private int e;
        private int f;
        private int g;

        public b(ByteBuffer byteBuffer, boolean z) {
            super(null);
            this.f11713a = z;
            this.f11714b = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            this.f11715c = iArrayOffset;
            this.d = iArrayOffset;
            this.e = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        private boolean Q() {
            return this.f11715c == this.e;
        }

        private byte R() throws IOException {
            int i = this.f11715c;
            if (i == this.e) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f11714b;
            this.f11715c = i + 1;
            return bArr[i];
        }

        private Object S(WireFormat.FieldType fieldType, Class<?> cls, o oVar) throws IOException {
            switch (a.f11712a[fieldType.ordinal()]) {
                case 1:
                    return Boolean.valueOf(e());
                case 2:
                    return r();
                case 3:
                    return Double.valueOf(readDouble());
                case 4:
                    return Integer.valueOf(l());
                case 5:
                    return Integer.valueOf(y());
                case 6:
                    return Long.valueOf(a());
                case 7:
                    return Float.valueOf(readFloat());
                case 8:
                    return Integer.valueOf(s());
                case 9:
                    return Long.valueOf(N());
                case 10:
                    return x(cls, oVar);
                case 11:
                    return Integer.valueOf(K());
                case 12:
                    return Long.valueOf(g());
                case 13:
                    return Integer.valueOf(m());
                case 14:
                    return Long.valueOf(D());
                case 15:
                    return O();
                case 16:
                    return Integer.valueOf(i());
                case 17:
                    return Long.valueOf(v());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        private <T> T T(w0<T> w0Var, o oVar) throws IOException {
            int i = this.g;
            this.g = WireFormat.c(WireFormat.a(this.f), 4);
            try {
                T tNewInstance = w0Var.newInstance();
                w0Var.g(tNewInstance, this, oVar);
                w0Var.c(tNewInstance);
                if (this.f == this.g) {
                    return tNewInstance;
                }
                throw InvalidProtocolBufferException.parseFailure();
            } finally {
                this.g = i;
            }
        }

        private int U() throws IOException {
            e0(4);
            return V();
        }

        private int V() {
            int i = this.f11715c;
            byte[] bArr = this.f11714b;
            this.f11715c = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        private long W() throws IOException {
            e0(8);
            return X();
        }

        private long X() {
            int i = this.f11715c;
            byte[] bArr = this.f11714b;
            this.f11715c = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        private <T> T Y(w0<T> w0Var, o oVar) throws IOException {
            int iB0 = b0();
            e0(iB0);
            int i = this.e;
            int i2 = this.f11715c + iB0;
            this.e = i2;
            try {
                T tNewInstance = w0Var.newInstance();
                w0Var.g(tNewInstance, this, oVar);
                w0Var.c(tNewInstance);
                if (this.f11715c == i2) {
                    return tNewInstance;
                }
                throw InvalidProtocolBufferException.parseFailure();
            } finally {
                this.e = i;
            }
        }

        private int b0() throws IOException {
            int i;
            int i2 = this.f11715c;
            int i3 = this.e;
            if (i3 == i2) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f11714b;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.f11715c = i4;
                return b2;
            }
            if (i3 - i4 < 9) {
                return (int) d0();
            }
            int i5 = i4 + 1;
            int i6 = b2 ^ (bArr[i4] << 7);
            if (i6 < 0) {
                i = i6 ^ (-128);
            } else {
                int i7 = i5 + 1;
                int i8 = i6 ^ (bArr[i5] << ei.l);
                if (i8 >= 0) {
                    i = i8 ^ 16256;
                } else {
                    i5 = i7 + 1;
                    int i9 = i8 ^ (bArr[i7] << 21);
                    if (i9 < 0) {
                        i = i9 ^ (-2080896);
                    } else {
                        i7 = i5 + 1;
                        byte b3 = bArr[i5];
                        i = (i9 ^ (b3 << 28)) ^ 266354560;
                        if (b3 < 0) {
                            i5 = i7 + 1;
                            if (bArr[i7] < 0) {
                                i7 = i5 + 1;
                                if (bArr[i5] < 0) {
                                    i5 = i7 + 1;
                                    if (bArr[i7] < 0) {
                                        i7 = i5 + 1;
                                        if (bArr[i5] < 0) {
                                            i5 = i7 + 1;
                                            if (bArr[i7] < 0) {
                                                throw InvalidProtocolBufferException.malformedVarint();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i5 = i7;
            }
            this.f11715c = i5;
            return i;
        }

        private long d0() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bR = R();
                j |= ((long) (bR & 127)) << i;
                if ((bR & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void e0(int i) throws IOException {
            if (i < 0 || i > this.e - this.f11715c) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        private void f0(int i) throws IOException {
            if (this.f11715c != i) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        private void g0(int i) throws IOException {
            if (WireFormat.b(this.f) != i) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }

        private void h0(int i) throws IOException {
            e0(i);
            this.f11715c += i;
        }

        private void i0() throws IOException {
            int i = this.g;
            this.g = WireFormat.c(WireFormat.a(this.f), 4);
            while (F() != Integer.MAX_VALUE && J()) {
            }
            if (this.f != this.g) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            this.g = i;
        }

        private void j0() throws IOException {
            int i = this.e;
            int i2 = this.f11715c;
            if (i - i2 >= 10) {
                byte[] bArr = this.f11714b;
                int i3 = 0;
                while (i3 < 10) {
                    int i4 = i2 + 1;
                    if (bArr[i2] >= 0) {
                        this.f11715c = i4;
                        return;
                    } else {
                        i3++;
                        i2 = i4;
                    }
                }
            }
            k0();
        }

        private void k0() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (R() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void l0(int i) throws IOException {
            e0(i);
            if ((i & 3) != 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        }

        private void m0(int i) throws IOException {
            e0(i);
            if ((i & 7) != 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        }

        @Override // com.google.protobuf.v0
        public void A(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof c0)) {
                int iB = WireFormat.b(this.f);
                if (iB == 1) {
                    do {
                        list.add(Long.valueOf(g()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.f11715c;
                        }
                    } while (b0() == this.f);
                    this.f11715c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = b0();
                m0(iB0);
                int i3 = this.f11715c + iB0;
                while (this.f11715c < i3) {
                    list.add(Long.valueOf(X()));
                }
                return;
            }
            c0 c0Var = (c0) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 == 1) {
                do {
                    c0Var.i(g());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = b0();
            m0(iB02);
            int i4 = this.f11715c + iB02;
            while (this.f11715c < i4) {
                c0Var.i(X());
            }
        }

        @Override // com.google.protobuf.v0
        public void B(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f);
                if (iB == 0) {
                    do {
                        list.add(Integer.valueOf(s()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.f11715c;
                        }
                    } while (b0() == this.f);
                    this.f11715c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = this.f11715c + b0();
                while (this.f11715c < iB0) {
                    list.add(Integer.valueOf(b0()));
                }
                f0(iB0);
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 == 0) {
                do {
                    wVar.H(s());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = this.f11715c + b0();
            while (this.f11715c < iB02) {
                wVar.H(b0());
            }
            f0(iB02);
        }

        @Override // com.google.protobuf.v0
        public void C(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f);
                if (iB == 2) {
                    int iB0 = b0();
                    l0(iB0);
                    int i3 = this.f11715c + iB0;
                    while (this.f11715c < i3) {
                        list.add(Integer.valueOf(V()));
                    }
                    return;
                }
                if (iB != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Integer.valueOf(y()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i;
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 == 2) {
                int iB02 = b0();
                l0(iB02);
                int i4 = this.f11715c + iB02;
                while (this.f11715c < i4) {
                    wVar.H(V());
                }
                return;
            }
            if (iB2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                wVar.H(y());
                if (Q()) {
                    return;
                } else {
                    i2 = this.f11715c;
                }
            } while (b0() == this.f);
            this.f11715c = i2;
        }

        @Override // com.google.protobuf.v0
        public long D() throws IOException {
            g0(0);
            return i.c(c0());
        }

        @Override // com.google.protobuf.v0
        public String E() throws IOException {
            return Z(false);
        }

        @Override // com.google.protobuf.v0
        public int F() throws IOException {
            if (Q()) {
                return Integer.MAX_VALUE;
            }
            int iB0 = b0();
            this.f = iB0;
            if (iB0 == this.g) {
                return Integer.MAX_VALUE;
            }
            return WireFormat.a(iB0);
        }

        @Override // com.google.protobuf.v0
        public void G(List<String> list) throws IOException {
            a0(list, false);
        }

        @Override // com.google.protobuf.v0
        public <T> T H(w0<T> w0Var, o oVar) throws IOException {
            g0(2);
            return (T) Y(w0Var, oVar);
        }

        @Override // com.google.protobuf.v0
        public void I(List<Float> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof u)) {
                int iB = WireFormat.b(this.f);
                if (iB == 2) {
                    int iB0 = b0();
                    l0(iB0);
                    int i3 = this.f11715c + iB0;
                    while (this.f11715c < i3) {
                        list.add(Float.valueOf(Float.intBitsToFloat(V())));
                    }
                    return;
                }
                if (iB != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i;
                return;
            }
            u uVar = (u) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 == 2) {
                int iB02 = b0();
                l0(iB02);
                int i4 = this.f11715c + iB02;
                while (this.f11715c < i4) {
                    uVar.f(Float.intBitsToFloat(V()));
                }
                return;
            }
            if (iB2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                uVar.f(readFloat());
                if (Q()) {
                    return;
                } else {
                    i2 = this.f11715c;
                }
            } while (b0() == this.f);
            this.f11715c = i2;
        }

        @Override // com.google.protobuf.v0
        public boolean J() throws IOException {
            int i;
            if (Q() || (i = this.f) == this.g) {
                return false;
            }
            int iB = WireFormat.b(i);
            if (iB == 0) {
                j0();
                return true;
            }
            if (iB == 1) {
                h0(8);
                return true;
            }
            if (iB == 2) {
                h0(b0());
                return true;
            }
            if (iB == 3) {
                i0();
                return true;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            h0(4);
            return true;
        }

        @Override // com.google.protobuf.v0
        public int K() throws IOException {
            g0(5);
            return U();
        }

        @Override // com.google.protobuf.v0
        public void L(List<ByteString> list) throws IOException {
            int i;
            if (WireFormat.b(this.f) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(r());
                if (Q()) {
                    return;
                } else {
                    i = this.f11715c;
                }
            } while (b0() == this.f);
            this.f11715c = i;
        }

        @Override // com.google.protobuf.v0
        public void M(List<Double> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof l)) {
                int iB = WireFormat.b(this.f);
                if (iB == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.f11715c;
                        }
                    } while (b0() == this.f);
                    this.f11715c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = b0();
                m0(iB0);
                int i3 = this.f11715c + iB0;
                while (this.f11715c < i3) {
                    list.add(Double.valueOf(Double.longBitsToDouble(X())));
                }
                return;
            }
            l lVar = (l) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 == 1) {
                do {
                    lVar.f(readDouble());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = b0();
            m0(iB02);
            int i4 = this.f11715c + iB02;
            while (this.f11715c < i4) {
                lVar.f(Double.longBitsToDouble(X()));
            }
        }

        @Override // com.google.protobuf.v0
        public long N() throws IOException {
            g0(0);
            return c0();
        }

        @Override // com.google.protobuf.v0
        public String O() throws IOException {
            return Z(true);
        }

        public String Z(boolean z) throws IOException {
            g0(2);
            int iB0 = b0();
            if (iB0 == 0) {
                return "";
            }
            e0(iB0);
            if (z) {
                byte[] bArr = this.f11714b;
                int i = this.f11715c;
                if (!Utf8.t(bArr, i, i + iB0)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
            }
            String str = new String(this.f11714b, this.f11715c, iB0, x.f11776a);
            this.f11715c += iB0;
            return str;
        }

        @Override // com.google.protobuf.v0
        public long a() throws IOException {
            g0(1);
            return W();
        }

        public void a0(List<String> list, boolean z) throws IOException {
            int i;
            int i2;
            if (WireFormat.b(this.f) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            if (!(list instanceof du1) || z) {
                do {
                    list.add(Z(z));
                    if (Q()) {
                        return;
                    } else {
                        i = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i;
                return;
            }
            du1 du1Var = (du1) list;
            do {
                du1Var.g(r());
                if (Q()) {
                    return;
                } else {
                    i2 = this.f11715c;
                }
            } while (b0() == this.f);
            this.f11715c = i2;
        }

        @Override // com.google.protobuf.v0
        public void b(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f);
                if (iB == 2) {
                    int iB0 = b0();
                    l0(iB0);
                    int i3 = this.f11715c + iB0;
                    while (this.f11715c < i3) {
                        list.add(Integer.valueOf(V()));
                    }
                    return;
                }
                if (iB != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    list.add(Integer.valueOf(K()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i;
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 == 2) {
                int iB02 = b0();
                l0(iB02);
                int i4 = this.f11715c + iB02;
                while (this.f11715c < i4) {
                    wVar.H(V());
                }
                return;
            }
            if (iB2 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                wVar.H(K());
                if (Q()) {
                    return;
                } else {
                    i2 = this.f11715c;
                }
            } while (b0() == this.f);
            this.f11715c = i2;
        }

        @Override // com.google.protobuf.v0
        public void c(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof c0)) {
                int iB = WireFormat.b(this.f);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iB0 = this.f11715c + b0();
                    while (this.f11715c < iB0) {
                        list.add(Long.valueOf(i.c(c0())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(D()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i;
                return;
            }
            c0 c0Var = (c0) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB02 = this.f11715c + b0();
                while (this.f11715c < iB02) {
                    c0Var.i(i.c(c0()));
                }
                return;
            }
            do {
                c0Var.i(D());
                if (Q()) {
                    return;
                } else {
                    i2 = this.f11715c;
                }
            } while (b0() == this.f);
            this.f11715c = i2;
        }

        public long c0() throws IOException {
            long j;
            long j2;
            long j3;
            int i;
            int i2 = this.f11715c;
            int i3 = this.e;
            if (i3 == i2) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f11714b;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.f11715c = i4;
                return b2;
            }
            if (i3 - i4 < 9) {
                return d0();
            }
            int i5 = i4 + 1;
            int i6 = b2 ^ (bArr[i4] << 7);
            if (i6 >= 0) {
                int i7 = i5 + 1;
                int i8 = i6 ^ (bArr[i5] << ei.l);
                if (i8 >= 0) {
                    i5 = i7;
                    j = i8 ^ 16256;
                } else {
                    i5 = i7 + 1;
                    int i9 = i8 ^ (bArr[i7] << 21);
                    if (i9 < 0) {
                        i = i9 ^ (-2080896);
                    } else {
                        long j4 = i9;
                        int i10 = i5 + 1;
                        long j5 = j4 ^ (((long) bArr[i5]) << 28);
                        if (j5 >= 0) {
                            j3 = 266354560;
                        } else {
                            i5 = i10 + 1;
                            long j6 = j5 ^ (((long) bArr[i10]) << 35);
                            if (j6 < 0) {
                                j2 = -34093383808L;
                            } else {
                                i10 = i5 + 1;
                                j5 = j6 ^ (((long) bArr[i5]) << 42);
                                if (j5 >= 0) {
                                    j3 = 4363953127296L;
                                } else {
                                    i5 = i10 + 1;
                                    j6 = j5 ^ (((long) bArr[i10]) << 49);
                                    if (j6 < 0) {
                                        j2 = -558586000294016L;
                                    } else {
                                        int i11 = i5 + 1;
                                        long j7 = (j6 ^ (((long) bArr[i5]) << 56)) ^ 71499008037633920L;
                                        if (j7 < 0) {
                                            i5 = i11 + 1;
                                            if (bArr[i11] < 0) {
                                                throw InvalidProtocolBufferException.malformedVarint();
                                            }
                                        } else {
                                            i5 = i11;
                                        }
                                        j = j7;
                                    }
                                }
                            }
                            j = j6 ^ j2;
                        }
                        j = j5 ^ j3;
                        i5 = i10;
                    }
                }
                this.f11715c = i5;
                return j;
            }
            i = i6 ^ (-128);
            j = i;
            this.f11715c = i5;
            return j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.v0
        public <T> void d(List<T> list, w0<T> w0Var, o oVar) throws IOException {
            int i;
            if (WireFormat.b(this.f) != 3) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int i2 = this.f;
            do {
                list.add(T(w0Var, oVar));
                if (Q()) {
                    return;
                } else {
                    i = this.f11715c;
                }
            } while (b0() == i2);
            this.f11715c = i;
        }

        @Override // com.google.protobuf.v0
        public boolean e() throws IOException {
            g0(0);
            return b0() != 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.v0
        public <T> void f(List<T> list, w0<T> w0Var, o oVar) throws IOException {
            int i;
            if (WireFormat.b(this.f) != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int i2 = this.f;
            do {
                list.add(Y(w0Var, oVar));
                if (Q()) {
                    return;
                } else {
                    i = this.f11715c;
                }
            } while (b0() == i2);
            this.f11715c = i;
        }

        @Override // com.google.protobuf.v0
        public long g() throws IOException {
            g0(1);
            return W();
        }

        @Override // com.google.protobuf.v0
        public int getTag() {
            return this.f;
        }

        @Override // com.google.protobuf.v0
        public void h(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof c0)) {
                int iB = WireFormat.b(this.f);
                if (iB == 0) {
                    do {
                        list.add(Long.valueOf(v()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.f11715c;
                        }
                    } while (b0() == this.f);
                    this.f11715c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = this.f11715c + b0();
                while (this.f11715c < iB0) {
                    list.add(Long.valueOf(c0()));
                }
                f0(iB0);
                return;
            }
            c0 c0Var = (c0) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 == 0) {
                do {
                    c0Var.i(v());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = this.f11715c + b0();
            while (this.f11715c < iB02) {
                c0Var.i(c0());
            }
            f0(iB02);
        }

        @Override // com.google.protobuf.v0
        public int i() throws IOException {
            g0(0);
            return b0();
        }

        @Override // com.google.protobuf.v0
        public void j(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof c0)) {
                int iB = WireFormat.b(this.f);
                if (iB == 0) {
                    do {
                        list.add(Long.valueOf(N()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.f11715c;
                        }
                    } while (b0() == this.f);
                    this.f11715c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = this.f11715c + b0();
                while (this.f11715c < iB0) {
                    list.add(Long.valueOf(c0()));
                }
                f0(iB0);
                return;
            }
            c0 c0Var = (c0) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 == 0) {
                do {
                    c0Var.i(N());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = this.f11715c + b0();
            while (this.f11715c < iB02) {
                c0Var.i(c0());
            }
            f0(iB02);
        }

        @Override // com.google.protobuf.v0
        public void k(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iB0 = this.f11715c + b0();
                    while (this.f11715c < iB0) {
                        list.add(Integer.valueOf(b0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(l()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i;
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB02 = this.f11715c + b0();
                while (this.f11715c < iB02) {
                    wVar.H(b0());
                }
                return;
            }
            do {
                wVar.H(l());
                if (Q()) {
                    return;
                } else {
                    i2 = this.f11715c;
                }
            } while (b0() == this.f);
            this.f11715c = i2;
        }

        @Override // com.google.protobuf.v0
        public int l() throws IOException {
            g0(0);
            return b0();
        }

        @Override // com.google.protobuf.v0
        public int m() throws IOException {
            g0(0);
            return i.b(b0());
        }

        @Override // com.google.protobuf.v0
        public void n(List<Boolean> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof g)) {
                int iB = WireFormat.b(this.f);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iB0 = this.f11715c + b0();
                    while (this.f11715c < iB0) {
                        list.add(Boolean.valueOf(b0() != 0));
                    }
                    f0(iB0);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(e()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i;
                return;
            }
            g gVar = (g) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB02 = this.f11715c + b0();
                while (this.f11715c < iB02) {
                    gVar.i(b0() != 0);
                }
                f0(iB02);
                return;
            }
            do {
                gVar.i(e());
                if (Q()) {
                    return;
                } else {
                    i2 = this.f11715c;
                }
            } while (b0() == this.f);
            this.f11715c = i2;
        }

        @Override // com.google.protobuf.v0
        public <T> T o(Class<T> cls, o oVar) throws IOException {
            g0(3);
            return (T) T(t0.a().d(cls), oVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.v0
        public <K, V> void p(Map<K, V> map, e0.a<K, V> aVar, o oVar) throws IOException {
            g0(2);
            int iB0 = b0();
            e0(iB0);
            int i = this.e;
            this.e = this.f11715c + iB0;
            try {
                Object objS = aVar.f11710b;
                Object objS2 = aVar.d;
                while (true) {
                    int iF = F();
                    if (iF == Integer.MAX_VALUE) {
                        map.put(objS, objS2);
                        return;
                    }
                    if (iF == 1) {
                        objS = S(aVar.f11709a, null, null);
                    } else if (iF != 2) {
                        try {
                            if (!J()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!J()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        objS2 = S(aVar.f11711c, aVar.d.getClass(), oVar);
                    }
                }
            } finally {
                this.e = i;
            }
        }

        @Override // com.google.protobuf.v0
        public void q(List<String> list) throws IOException {
            a0(list, true);
        }

        @Override // com.google.protobuf.v0
        public ByteString r() throws IOException {
            g0(2);
            int iB0 = b0();
            if (iB0 == 0) {
                return ByteString.EMPTY;
            }
            e0(iB0);
            ByteString byteStringWrap = this.f11713a ? ByteString.wrap(this.f11714b, this.f11715c, iB0) : ByteString.copyFrom(this.f11714b, this.f11715c, iB0);
            this.f11715c += iB0;
            return byteStringWrap;
        }

        @Override // com.google.protobuf.v0
        public double readDouble() throws IOException {
            g0(1);
            return Double.longBitsToDouble(W());
        }

        @Override // com.google.protobuf.v0
        public float readFloat() throws IOException {
            g0(5);
            return Float.intBitsToFloat(U());
        }

        @Override // com.google.protobuf.v0
        public int s() throws IOException {
            g0(0);
            return b0();
        }

        @Override // com.google.protobuf.v0
        public void t(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof c0)) {
                int iB = WireFormat.b(this.f);
                if (iB == 1) {
                    do {
                        list.add(Long.valueOf(a()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.f11715c;
                        }
                    } while (b0() == this.f);
                    this.f11715c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB0 = b0();
                m0(iB0);
                int i3 = this.f11715c + iB0;
                while (this.f11715c < i3) {
                    list.add(Long.valueOf(X()));
                }
                return;
            }
            c0 c0Var = (c0) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 == 1) {
                do {
                    c0Var.i(a());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iB02 = b0();
            m0(iB02);
            int i4 = this.f11715c + iB02;
            while (this.f11715c < i4) {
                c0Var.i(X());
            }
        }

        @Override // com.google.protobuf.v0
        public void u(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iB0 = this.f11715c + b0();
                    while (this.f11715c < iB0) {
                        list.add(Integer.valueOf(i.b(b0())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(m()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i;
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB02 = this.f11715c + b0();
                while (this.f11715c < iB02) {
                    wVar.H(i.b(b0()));
                }
                return;
            }
            do {
                wVar.H(m());
                if (Q()) {
                    return;
                } else {
                    i2 = this.f11715c;
                }
            } while (b0() == this.f);
            this.f11715c = i2;
        }

        @Override // com.google.protobuf.v0
        public long v() throws IOException {
            g0(0);
            return c0();
        }

        @Override // com.google.protobuf.v0
        public void w(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                    int iB0 = this.f11715c + b0();
                    while (this.f11715c < iB0) {
                        list.add(Integer.valueOf(b0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(i()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.f11715c;
                    }
                } while (b0() == this.f);
                this.f11715c = i;
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                int iB02 = this.f11715c + b0();
                while (this.f11715c < iB02) {
                    wVar.H(b0());
                }
                return;
            }
            do {
                wVar.H(i());
                if (Q()) {
                    return;
                } else {
                    i2 = this.f11715c;
                }
            } while (b0() == this.f);
            this.f11715c = i2;
        }

        @Override // com.google.protobuf.v0
        public <T> T x(Class<T> cls, o oVar) throws IOException {
            g0(2);
            return (T) Y(t0.a().d(cls), oVar);
        }

        @Override // com.google.protobuf.v0
        public int y() throws IOException {
            g0(5);
            return U();
        }

        @Override // com.google.protobuf.v0
        public <T> T z(w0<T> w0Var, o oVar) throws IOException {
            g0(3);
            return (T) T(w0Var, oVar);
        }
    }

    private f() {
    }

    /* synthetic */ f(a aVar) {
        this();
    }

    public static f P(ByteBuffer byteBuffer, boolean z) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer, z);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }
}
