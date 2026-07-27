package com.google.protobuf;

import com.google.protobuf.Utf8;
import com.icinfo.fastjson.asm.Label;
import defpackage.hr;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CodedOutputStream extends hr {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f11648c = Logger.getLogger(CodedOutputStream.class.getName());
    private static final boolean d = f1.G();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    k f11649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11650b;

    public static class OutOfSpaceException extends IOException {
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException() {
            super(MESSAGE);
        }

        OutOfSpaceException(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        OutOfSpaceException(Throwable th) {
            super(MESSAGE, th);
        }

        OutOfSpaceException(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    private static class b extends CodedOutputStream {
        private final byte[] e;
        private final int f;
        private final int g;
        private int h;

        b(byte[] bArr, int i, int i2) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i3 = i + i2;
            if ((i | i2 | (bArr.length - i3)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            this.e = bArr;
            this.f = i;
            this.h = i;
            this.g = i3;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void C0(int i, int i2) throws IOException {
            U0(i, 0);
            D0(i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void D0(int i) throws IOException {
            if (i >= 0) {
                W0(i);
            } else {
                Y0(i);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        final void G0(int i, k0 k0Var, w0 w0Var) throws IOException {
            U0(i, 2);
            W0(((com.google.protobuf.a) k0Var).j(w0Var));
            w0Var.b(k0Var, this.f11649a);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void H0(k0 k0Var) throws IOException {
            W0(k0Var.b());
            k0Var.f(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void I0(int i, k0 k0Var) throws IOException {
            U0(1, 3);
            V0(2, i);
            b1(3, k0Var);
            U0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void J0(int i, ByteString byteString) throws IOException {
            U0(1, 3);
            V0(2, i);
            m0(3, byteString);
            U0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void S0(int i, String str) throws IOException {
            U0(i, 2);
            T0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void T0(String str) throws IOException {
            int i = this.h;
            try {
                int iX = CodedOutputStream.X(str.length() * 3);
                int iX2 = CodedOutputStream.X(str.length());
                if (iX2 == iX) {
                    int i2 = i + iX2;
                    this.h = i2;
                    int i3 = Utf8.i(str, this.e, i2, g0());
                    this.h = i;
                    W0((i3 - i) - iX2);
                    this.h = i3;
                } else {
                    W0(Utf8.j(str));
                    this.h = Utf8.i(str, this.e, this.h, g0());
                }
            } catch (Utf8.UnpairedSurrogateException e) {
                this.h = i;
                c0(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void U0(int i, int i2) throws IOException {
            W0(WireFormat.c(i, i2));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void V0(int i, int i2) throws IOException {
            U0(i, 0);
            W0(i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void W0(int i) throws IOException {
            if (!CodedOutputStream.d || d.c() || g0() < 5) {
                while ((i & (-128)) != 0) {
                    try {
                        byte[] bArr = this.e;
                        int i2 = this.h;
                        this.h = i2 + 1;
                        bArr[i2] = (byte) ((i & 127) | 128);
                        i >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
                    }
                }
                byte[] bArr2 = this.e;
                int i3 = this.h;
                this.h = i3 + 1;
                bArr2[i3] = (byte) i;
                return;
            }
            if ((i & (-128)) == 0) {
                byte[] bArr3 = this.e;
                int i4 = this.h;
                this.h = i4 + 1;
                f1.M(bArr3, i4, (byte) i);
                return;
            }
            byte[] bArr4 = this.e;
            int i5 = this.h;
            this.h = i5 + 1;
            f1.M(bArr4, i5, (byte) (i | 128));
            int i6 = i >>> 7;
            if ((i6 & (-128)) == 0) {
                byte[] bArr5 = this.e;
                int i7 = this.h;
                this.h = i7 + 1;
                f1.M(bArr5, i7, (byte) i6);
                return;
            }
            byte[] bArr6 = this.e;
            int i8 = this.h;
            this.h = i8 + 1;
            f1.M(bArr6, i8, (byte) (i6 | 128));
            int i9 = i6 >>> 7;
            if ((i9 & (-128)) == 0) {
                byte[] bArr7 = this.e;
                int i10 = this.h;
                this.h = i10 + 1;
                f1.M(bArr7, i10, (byte) i9);
                return;
            }
            byte[] bArr8 = this.e;
            int i11 = this.h;
            this.h = i11 + 1;
            f1.M(bArr8, i11, (byte) (i9 | 128));
            int i12 = i9 >>> 7;
            if ((i12 & (-128)) == 0) {
                byte[] bArr9 = this.e;
                int i13 = this.h;
                this.h = i13 + 1;
                f1.M(bArr9, i13, (byte) i12);
                return;
            }
            byte[] bArr10 = this.e;
            int i14 = this.h;
            this.h = i14 + 1;
            f1.M(bArr10, i14, (byte) (i12 | 128));
            byte[] bArr11 = this.e;
            int i15 = this.h;
            this.h = i15 + 1;
            f1.M(bArr11, i15, (byte) (i12 >>> 7));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void X0(int i, long j) throws IOException {
            U0(i, 0);
            Y0(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void Y0(long j) throws IOException {
            if (CodedOutputStream.d && g0() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.e;
                    int i = this.h;
                    this.h = i + 1;
                    f1.M(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.e;
                int i2 = this.h;
                this.h = i2 + 1;
                f1.M(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.e;
                    int i3 = this.h;
                    this.h = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
                }
            }
            byte[] bArr4 = this.e;
            int i4 = this.h;
            this.h = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        public final void Z0(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.e, this.h, iRemaining);
                this.h += iRemaining;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), Integer.valueOf(iRemaining)), e);
            }
        }

        @Override // defpackage.hr
        public final void a(ByteBuffer byteBuffer) throws IOException {
            Z0(byteBuffer);
        }

        public final void a1(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.e, this.h, i2);
                this.h += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, defpackage.hr
        public final void b(byte[] bArr, int i, int i2) throws IOException {
            a1(bArr, i, i2);
        }

        public final void b1(int i, k0 k0Var) throws IOException {
            U0(i, 2);
            H0(k0Var);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int g0() {
            return this.g - this.h;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void h0(byte b2) throws IOException {
            try {
                byte[] bArr = this.e;
                int i = this.h;
                this.h = i + 1;
                bArr[i] = b2;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void i0(int i, boolean z) throws IOException {
            U0(i, 0);
            h0(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void l0(byte[] bArr, int i, int i2) throws IOException {
            W0(i2);
            a1(bArr, i, i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void m0(int i, ByteString byteString) throws IOException {
            U0(i, 2);
            n0(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void n0(ByteString byteString) throws IOException {
            W0(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void s0(int i, int i2) throws IOException {
            U0(i, 5);
            t0(i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void t0(int i) throws IOException {
            try {
                byte[] bArr = this.e;
                int i2 = this.h;
                int i3 = i2 + 1;
                bArr[i2] = (byte) (i & 255);
                int i4 = i3 + 1;
                bArr[i3] = (byte) ((i >> 8) & 255);
                int i5 = i4 + 1;
                bArr[i4] = (byte) ((i >> 16) & 255);
                this.h = i5 + 1;
                bArr[i5] = (byte) ((i >> 24) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void u0(int i, long j) throws IOException {
            U0(i, 1);
            v0(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void v0(long j) throws IOException {
            try {
                byte[] bArr = this.e;
                int i = this.h;
                int i2 = i + 1;
                bArr[i] = (byte) (((int) j) & 255);
                int i3 = i2 + 1;
                bArr[i2] = (byte) (((int) (j >> 8)) & 255);
                int i4 = i3 + 1;
                bArr[i3] = (byte) (((int) (j >> 16)) & 255);
                int i5 = i4 + 1;
                bArr[i4] = (byte) (((int) (j >> 24)) & 255);
                int i6 = i5 + 1;
                bArr[i5] = (byte) (((int) (j >> 32)) & 255);
                int i7 = i6 + 1;
                bArr[i6] = (byte) (((int) (j >> 40)) & 255);
                int i8 = i7 + 1;
                bArr[i7] = (byte) (((int) (j >> 48)) & 255);
                this.h = i8 + 1;
                bArr[i8] = (byte) (((int) (j >> 56)) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.h), Integer.valueOf(this.g), 1), e);
            }
        }
    }

    public static int A(int i, z zVar) {
        return (V(1) * 2) + W(2, i) + B(3, zVar);
    }

    public static int B(int i, z zVar) {
        return V(i) + C(zVar);
    }

    public static int C(z zVar) {
        return D(zVar.b());
    }

    static int D(int i) {
        return X(i) + i;
    }

    public static int E(int i, k0 k0Var) {
        return (V(1) * 2) + W(2, i) + F(3, k0Var);
    }

    public static int F(int i, k0 k0Var) {
        return V(i) + H(k0Var);
    }

    static int G(int i, k0 k0Var, w0 w0Var) {
        return V(i) + I(k0Var, w0Var);
    }

    public static int H(k0 k0Var) {
        return D(k0Var.b());
    }

    static int I(k0 k0Var, w0 w0Var) {
        return D(((com.google.protobuf.a) k0Var).j(w0Var));
    }

    public static int J(int i, ByteString byteString) {
        return (V(1) * 2) + W(2, i) + h(3, byteString);
    }

    @Deprecated
    public static int K(int i) {
        return X(i);
    }

    public static int L(int i, int i2) {
        return V(i) + M(i2);
    }

    public static int M(int i) {
        return 4;
    }

    public static int N(int i, long j) {
        return V(i) + O(j);
    }

    public static int O(long j) {
        return 8;
    }

    public static int P(int i, int i2) {
        return V(i) + Q(i2);
    }

    public static int Q(int i) {
        return X(a0(i));
    }

    public static int R(int i, long j) {
        return V(i) + S(j);
    }

    public static int S(long j) {
        return Z(b0(j));
    }

    public static int T(int i, String str) {
        return V(i) + U(str);
    }

    public static int U(String str) {
        int length;
        try {
            length = Utf8.j(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(x.f11776a).length;
        }
        return D(length);
    }

    public static int V(int i) {
        return X(WireFormat.c(i, 0));
    }

    public static int W(int i, int i2) {
        return V(i) + X(i2);
    }

    public static int X(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & Label.FORWARD_REFERENCE_TYPE_MASK) == 0 ? 4 : 5;
    }

    public static int Y(int i, long j) {
        return V(i) + Z(j);
    }

    public static int Z(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int a0(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static long b0(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int e(int i, boolean z) {
        return V(i) + f(z);
    }

    public static CodedOutputStream e0(byte[] bArr) {
        return f0(bArr, 0, bArr.length);
    }

    public static int f(boolean z) {
        return 1;
    }

    public static CodedOutputStream f0(byte[] bArr, int i, int i2) {
        return new b(bArr, i, i2);
    }

    public static int g(byte[] bArr) {
        return D(bArr.length);
    }

    public static int h(int i, ByteString byteString) {
        return V(i) + i(byteString);
    }

    public static int i(ByteString byteString) {
        return D(byteString.size());
    }

    public static int j(int i, double d2) {
        return V(i) + k(d2);
    }

    public static int k(double d2) {
        return 8;
    }

    public static int l(int i, int i2) {
        return V(i) + m(i2);
    }

    public static int m(int i) {
        return x(i);
    }

    public static int n(int i, int i2) {
        return V(i) + o(i2);
    }

    public static int o(int i) {
        return 4;
    }

    public static int p(int i, long j) {
        return V(i) + q(j);
    }

    public static int q(long j) {
        return 8;
    }

    public static int r(int i, float f) {
        return V(i) + s(f);
    }

    public static int s(float f) {
        return 4;
    }

    @Deprecated
    static int t(int i, k0 k0Var, w0 w0Var) {
        return (V(i) * 2) + v(k0Var, w0Var);
    }

    @Deprecated
    public static int u(k0 k0Var) {
        return k0Var.b();
    }

    @Deprecated
    static int v(k0 k0Var, w0 w0Var) {
        return ((com.google.protobuf.a) k0Var).j(w0Var);
    }

    public static int w(int i, int i2) {
        return V(i) + x(i2);
    }

    public static int x(int i) {
        if (i >= 0) {
            return X(i);
        }
        return 10;
    }

    public static int y(int i, long j) {
        return V(i) + z(j);
    }

    public static int z(long j) {
        return Z(j);
    }

    @Deprecated
    public final void A0(k0 k0Var) throws IOException {
        k0Var.f(this);
    }

    @Deprecated
    final void B0(k0 k0Var, w0 w0Var) throws IOException {
        w0Var.b(k0Var, this.f11649a);
    }

    public abstract void C0(int i, int i2) throws IOException;

    public abstract void D0(int i) throws IOException;

    public final void E0(int i, long j) throws IOException {
        X0(i, j);
    }

    public final void F0(long j) throws IOException {
        Y0(j);
    }

    abstract void G0(int i, k0 k0Var, w0 w0Var) throws IOException;

    public abstract void H0(k0 k0Var) throws IOException;

    public abstract void I0(int i, k0 k0Var) throws IOException;

    public abstract void J0(int i, ByteString byteString) throws IOException;

    public final void K0(int i, int i2) throws IOException {
        s0(i, i2);
    }

    public final void L0(int i) throws IOException {
        t0(i);
    }

    public final void M0(int i, long j) throws IOException {
        u0(i, j);
    }

    public final void N0(long j) throws IOException {
        v0(j);
    }

    public final void O0(int i, int i2) throws IOException {
        V0(i, a0(i2));
    }

    public final void P0(int i) throws IOException {
        W0(a0(i));
    }

    public final void Q0(int i, long j) throws IOException {
        X0(i, b0(j));
    }

    public final void R0(long j) throws IOException {
        Y0(b0(j));
    }

    public abstract void S0(int i, String str) throws IOException;

    public abstract void T0(String str) throws IOException;

    public abstract void U0(int i, int i2) throws IOException;

    public abstract void V0(int i, int i2) throws IOException;

    public abstract void W0(int i) throws IOException;

    public abstract void X0(int i, long j) throws IOException;

    public abstract void Y0(long j) throws IOException;

    @Override // defpackage.hr
    public abstract void b(byte[] bArr, int i, int i2) throws IOException;

    final void c0(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws IOException {
        f11648c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(x.f11776a);
        try {
            W0(bytes.length);
            b(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new OutOfSpaceException(e2);
        }
    }

    public final void d() {
        if (g0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    boolean d0() {
        return this.f11650b;
    }

    public abstract int g0();

    public abstract void h0(byte b2) throws IOException;

    public abstract void i0(int i, boolean z) throws IOException;

    public final void j0(boolean z) throws IOException {
        h0(z ? (byte) 1 : (byte) 0);
    }

    public final void k0(byte[] bArr) throws IOException {
        l0(bArr, 0, bArr.length);
    }

    abstract void l0(byte[] bArr, int i, int i2) throws IOException;

    public abstract void m0(int i, ByteString byteString) throws IOException;

    public abstract void n0(ByteString byteString) throws IOException;

    public final void o0(int i, double d2) throws IOException {
        u0(i, Double.doubleToRawLongBits(d2));
    }

    public final void p0(double d2) throws IOException {
        v0(Double.doubleToRawLongBits(d2));
    }

    public final void q0(int i, int i2) throws IOException {
        C0(i, i2);
    }

    public final void r0(int i) throws IOException {
        D0(i);
    }

    public abstract void s0(int i, int i2) throws IOException;

    public abstract void t0(int i) throws IOException;

    public abstract void u0(int i, long j) throws IOException;

    public abstract void v0(long j) throws IOException;

    public final void w0(int i, float f) throws IOException {
        s0(i, Float.floatToRawIntBits(f));
    }

    public final void x0(float f) throws IOException {
        t0(Float.floatToRawIntBits(f));
    }

    @Deprecated
    public final void y0(int i, k0 k0Var) throws IOException {
        U0(i, 3);
        A0(k0Var);
        U0(i, 4);
    }

    @Deprecated
    final void z0(int i, k0 k0Var, w0 w0Var) throws IOException {
        U0(i, 3);
        B0(k0Var, w0Var);
        U0(i, 4);
    }

    private CodedOutputStream() {
    }
}
