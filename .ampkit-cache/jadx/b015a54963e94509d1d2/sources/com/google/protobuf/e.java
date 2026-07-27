package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.x;
import com.umeng.analytics.pro.ei;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class e {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11702a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f11702a = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11702a[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11702a[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11702a[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11702a[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11702a[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11702a[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11702a[WireFormat.FieldType.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11702a[WireFormat.FieldType.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11702a[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11702a[WireFormat.FieldType.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11702a[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11702a[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11702a[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11702a[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11702a[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11702a[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f11702a[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f11704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f11705c;
        public final o d;

        b(o oVar) {
            oVar.getClass();
            this.d = oVar;
        }
    }

    static int A(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) {
        w wVar = (w) jVar;
        int I = I(bArr, i2, bVar);
        wVar.H(i.b(bVar.f11703a));
        while (I < i3) {
            int I2 = I(bArr, I, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            I = I(bArr, I2, bVar);
            wVar.H(i.b(bVar.f11703a));
        }
        return I;
    }

    static int B(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) {
        c0 c0Var = (c0) jVar;
        int iL = L(bArr, i2, bVar);
        c0Var.i(i.c(bVar.f11704b));
        while (iL < i3) {
            int I = I(bArr, iL, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            iL = L(bArr, I, bVar);
            c0Var.i(i.c(bVar.f11704b));
        }
        return iL;
    }

    static int C(byte[] bArr, int i, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i2 == 0) {
            bVar.f11705c = "";
            return I;
        }
        bVar.f11705c = new String(bArr, I, i2, x.f11776a);
        return I + i2;
    }

    static int D(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i2, bVar);
        int i4 = bVar.f11703a;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i4 == 0) {
            jVar.add("");
        } else {
            jVar.add(new String(bArr, I, i4, x.f11776a));
            I += i4;
        }
        while (I < i3) {
            int I2 = I(bArr, I, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i5 = bVar.f11703a;
            if (i5 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i5 == 0) {
                jVar.add("");
            } else {
                jVar.add(new String(bArr, I, i5, x.f11776a));
                I += i5;
            }
        }
        return I;
    }

    static int E(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i2, bVar);
        int i4 = bVar.f11703a;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i4 == 0) {
            jVar.add("");
        } else {
            int i5 = I + i4;
            if (!Utf8.t(bArr, I, i5)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            jVar.add(new String(bArr, I, i4, x.f11776a));
            I = i5;
        }
        while (I < i3) {
            int I2 = I(bArr, I, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i6 = bVar.f11703a;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i6 == 0) {
                jVar.add("");
            } else {
                int i7 = I + i6;
                if (!Utf8.t(bArr, I, i7)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                jVar.add(new String(bArr, I, i6, x.f11776a));
                I = i7;
            }
        }
        return I;
    }

    static int F(byte[] bArr, int i, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i2 == 0) {
            bVar.f11705c = "";
            return I;
        }
        bVar.f11705c = Utf8.h(bArr, I, i2);
        return I + i2;
    }

    static int G(int i, byte[] bArr, int i2, int i3, d1 d1Var, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.a(i) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int iB = WireFormat.b(i);
        if (iB == 0) {
            int iL = L(bArr, i2, bVar);
            d1Var.n(i, Long.valueOf(bVar.f11704b));
            return iL;
        }
        if (iB == 1) {
            d1Var.n(i, Long.valueOf(j(bArr, i2)));
            return i2 + 8;
        }
        if (iB == 2) {
            int I = I(bArr, i2, bVar);
            int i4 = bVar.f11703a;
            if (i4 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i4 > bArr.length - I) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i4 == 0) {
                d1Var.n(i, ByteString.EMPTY);
            } else {
                d1Var.n(i, ByteString.copyFrom(bArr, I, i4));
            }
            return I + i4;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            d1Var.n(i, Integer.valueOf(h(bArr, i2)));
            return i2 + 4;
        }
        d1 d1VarL = d1.l();
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int I2 = I(bArr, i2, bVar);
            int i7 = bVar.f11703a;
            if (i7 == i5) {
                i6 = i7;
                i2 = I2;
                break;
            }
            i6 = i7;
            i2 = G(i7, bArr, I2, i3, d1VarL, bVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        d1Var.n(i, d1VarL);
        return i2;
    }

    static int H(int i, byte[] bArr, int i2, b bVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            bVar.f11703a = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & 127) << 7);
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            bVar.f11703a = i5 | (b3 << ei.l);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i6 + 1;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            bVar.f11703a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i8 + 1;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            bVar.f11703a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                bVar.f11703a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int I(byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return H(b2, bArr, i2, bVar);
        }
        bVar.f11703a = b2;
        return i2;
    }

    static int J(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) {
        w wVar = (w) jVar;
        int I = I(bArr, i2, bVar);
        wVar.H(bVar.f11703a);
        while (I < i3) {
            int I2 = I(bArr, I, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            I = I(bArr, I2, bVar);
            wVar.H(bVar.f11703a);
        }
        return I;
    }

    static int K(long j, byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i3 = 7;
        while (b2 < 0) {
            int i4 = i2 + 1;
            byte b3 = bArr[i2];
            i3 += 7;
            j2 |= ((long) (b3 & 127)) << i3;
            i2 = i4;
            b2 = b3;
        }
        bVar.f11704b = j2;
        return i2;
    }

    static int L(byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j < 0) {
            return K(j, bArr, i2, bVar);
        }
        bVar.f11704b = j;
        return i2;
    }

    static int M(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) {
        c0 c0Var = (c0) jVar;
        int iL = L(bArr, i2, bVar);
        c0Var.i(bVar.f11704b);
        while (iL < i3) {
            int I = I(bArr, iL, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            iL = L(bArr, I, bVar);
            c0Var.i(bVar.f11704b);
        }
        return iL;
    }

    static int N(int i, byte[] bArr, int i2, int i3, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.a(i) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int iB = WireFormat.b(i);
        if (iB == 0) {
            return L(bArr, i2, bVar);
        }
        if (iB == 1) {
            return i2 + 8;
        }
        if (iB == 2) {
            return I(bArr, i2, bVar) + bVar.f11703a;
        }
        if (iB != 3) {
            if (iB == 5) {
                return i2 + 4;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i4 = (i & (-8)) | 4;
        int i5 = 0;
        while (i2 < i3) {
            i2 = I(bArr, i2, bVar);
            i5 = bVar.f11703a;
            if (i5 == i4) {
                break;
            }
            i2 = N(i5, bArr, i2, i3, bVar);
        }
        if (i2 > i3 || i5 != i4) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i2;
    }

    static int a(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) {
        g gVar = (g) jVar;
        int iL = L(bArr, i2, bVar);
        gVar.i(bVar.f11704b != 0);
        while (iL < i3) {
            int I = I(bArr, iL, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            iL = L(bArr, I, bVar);
            gVar.i(bVar.f11704b != 0);
        }
        return iL;
    }

    static int b(byte[] bArr, int i, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i2 > bArr.length - I) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i2 == 0) {
            bVar.f11705c = ByteString.EMPTY;
            return I;
        }
        bVar.f11705c = ByteString.copyFrom(bArr, I, i2);
        return I + i2;
    }

    static int c(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i2, bVar);
        int i4 = bVar.f11703a;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i4 > bArr.length - I) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i4 == 0) {
            jVar.add(ByteString.EMPTY);
        } else {
            jVar.add(ByteString.copyFrom(bArr, I, i4));
            I += i4;
        }
        while (I < i3) {
            int I2 = I(bArr, I, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i5 = bVar.f11703a;
            if (i5 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i5 > bArr.length - I) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i5 == 0) {
                jVar.add(ByteString.EMPTY);
            } else {
                jVar.add(ByteString.copyFrom(bArr, I, i5));
                I += i5;
            }
        }
        return I;
    }

    static double d(byte[] bArr, int i) {
        return Double.longBitsToDouble(j(bArr, i));
    }

    static int e(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) {
        l lVar = (l) jVar;
        lVar.f(d(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int I = I(bArr, i4, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            lVar.f(d(bArr, I));
            i4 = I + 8;
        }
        return i4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static int f(int i, byte[] bArr, int i2, int i3, GeneratedMessageLite.c<?, ?> cVar, GeneratedMessageLite.e<?, ?> eVar, c1<d1, d1> c1Var, b bVar) throws IOException {
        Object objI;
        t<GeneratedMessageLite.d> tVar = cVar.extensions;
        int i4 = i >>> 3;
        if (eVar.f11663b.I() && eVar.f11663b.isPacked()) {
            switch (a.f11702a[eVar.a().ordinal()]) {
                case 1:
                    l lVar = new l();
                    int iS = s(bArr, i2, lVar, bVar);
                    tVar.x(eVar.f11663b, lVar);
                    return iS;
                case 2:
                    u uVar = new u();
                    int iV = v(bArr, i2, uVar, bVar);
                    tVar.x(eVar.f11663b, uVar);
                    return iV;
                case 3:
                case 4:
                    c0 c0Var = new c0();
                    int iZ = z(bArr, i2, c0Var, bVar);
                    tVar.x(eVar.f11663b, c0Var);
                    return iZ;
                case 5:
                case 6:
                    w wVar = new w();
                    int iY = y(bArr, i2, wVar, bVar);
                    tVar.x(eVar.f11663b, wVar);
                    return iY;
                case 7:
                case 8:
                    c0 c0Var2 = new c0();
                    int iU = u(bArr, i2, c0Var2, bVar);
                    tVar.x(eVar.f11663b, c0Var2);
                    return iU;
                case 9:
                case 10:
                    w wVar2 = new w();
                    int iT = t(bArr, i2, wVar2, bVar);
                    tVar.x(eVar.f11663b, wVar2);
                    return iT;
                case 11:
                    g gVar = new g();
                    int iR = r(bArr, i2, gVar, bVar);
                    tVar.x(eVar.f11663b, gVar);
                    return iR;
                case 12:
                    w wVar3 = new w();
                    int iW = w(bArr, i2, wVar3, bVar);
                    tVar.x(eVar.f11663b, wVar3);
                    return iW;
                case 13:
                    c0 c0Var3 = new c0();
                    int iX = x(bArr, i2, c0Var3, bVar);
                    tVar.x(eVar.f11663b, c0Var3);
                    return iX;
                case 14:
                    w wVar4 = new w();
                    int iY2 = y(bArr, i2, wVar4, bVar);
                    d1 d1Var = cVar.unknownFields;
                    d1 d1Var2 = (d1) y0.z(i4, wVar4, eVar.f11663b.c(), d1Var != d1.e() ? d1Var : null, c1Var);
                    if (d1Var2 != null) {
                        cVar.unknownFields = d1Var2;
                    }
                    tVar.x(eVar.f11663b, wVar4);
                    return iY2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f11663b.J());
            }
        }
        if (eVar.a() != WireFormat.FieldType.ENUM) {
            switch (a.f11702a[eVar.a().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(d(bArr, i2));
                    i2 += 8;
                    break;
                case 2:
                    objValueOf = Float.valueOf(l(bArr, i2));
                    i2 += 4;
                    break;
                case 3:
                case 4:
                    i2 = L(bArr, i2, bVar);
                    objValueOf = Long.valueOf(bVar.f11704b);
                    break;
                case 5:
                case 6:
                    i2 = I(bArr, i2, bVar);
                    objValueOf = Integer.valueOf(bVar.f11703a);
                    break;
                case 7:
                case 8:
                    objValueOf = Long.valueOf(j(bArr, i2));
                    i2 += 8;
                    break;
                case 9:
                case 10:
                    objValueOf = Integer.valueOf(h(bArr, i2));
                    i2 += 4;
                    break;
                case 11:
                    i2 = L(bArr, i2, bVar);
                    objValueOf = Boolean.valueOf(bVar.f11704b != 0);
                    break;
                case 12:
                    i2 = I(bArr, i2, bVar);
                    objValueOf = Integer.valueOf(i.b(bVar.f11703a));
                    break;
                case 13:
                    i2 = L(bArr, i2, bVar);
                    objValueOf = Long.valueOf(i.c(bVar.f11704b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i2 = b(bArr, i2, bVar);
                    objValueOf = bVar.f11705c;
                    break;
                case 16:
                    i2 = C(bArr, i2, bVar);
                    objValueOf = bVar.f11705c;
                    break;
                case 17:
                    i2 = n(t0.a().d(eVar.b().getClass()), bArr, i2, i3, (i4 << 3) | 4, bVar);
                    objValueOf = bVar.f11705c;
                    break;
                case 18:
                    i2 = p(t0.a().d(eVar.b().getClass()), bArr, i2, i3, bVar);
                    objValueOf = bVar.f11705c;
                    break;
            }
        } else {
            i2 = I(bArr, i2, bVar);
            if (eVar.f11663b.c().a(bVar.f11703a) == null) {
                d1 d1VarL = cVar.unknownFields;
                if (d1VarL == d1.e()) {
                    d1VarL = d1.l();
                    cVar.unknownFields = d1VarL;
                }
                y0.L(i4, bVar.f11703a, d1VarL, c1Var);
                return i2;
            }
            objValueOf = Integer.valueOf(bVar.f11703a);
        }
        if (eVar.d()) {
            tVar.a(eVar.f11663b, objValueOf);
        } else {
            int i5 = a.f11702a[eVar.a().ordinal()];
            if ((i5 == 17 || i5 == 18) && (objI = tVar.i(eVar.f11663b)) != null) {
                objValueOf = x.h(objI, objValueOf);
            }
            tVar.x(eVar.f11663b, objValueOf);
        }
        return i2;
    }

    static int g(int i, byte[] bArr, int i2, int i3, Object obj, k0 k0Var, c1<d1, d1> c1Var, b bVar) throws IOException {
        GeneratedMessageLite.e eVarA = bVar.d.a(k0Var, i >>> 3);
        if (eVarA == null) {
            return G(i, bArr, i2, i3, m0.v(obj), bVar);
        }
        GeneratedMessageLite.c cVar = (GeneratedMessageLite.c) obj;
        cVar.I();
        return f(i, bArr, i2, i3, cVar, eVarA, c1Var, bVar);
    }

    static int h(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int i(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) {
        w wVar = (w) jVar;
        wVar.H(h(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int I = I(bArr, i4, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            wVar.H(h(bArr, I));
            i4 = I + 4;
        }
        return i4;
    }

    static long j(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    static int k(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) {
        c0 c0Var = (c0) jVar;
        c0Var.i(j(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int I = I(bArr, i4, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            c0Var.i(j(bArr, I));
            i4 = I + 8;
        }
        return i4;
    }

    static float l(byte[] bArr, int i) {
        return Float.intBitsToFloat(h(bArr, i));
    }

    static int m(int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) {
        u uVar = (u) jVar;
        uVar.f(l(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int I = I(bArr, i4, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            uVar.f(l(bArr, I));
            i4 = I + 4;
        }
        return i4;
    }

    static int n(w0 w0Var, byte[] bArr, int i, int i2, int i3, b bVar) throws IOException {
        m0 m0Var = (m0) w0Var;
        Object objNewInstance = m0Var.newInstance();
        int iC0 = m0Var.c0(objNewInstance, bArr, i, i2, i3, bVar);
        m0Var.c(objNewInstance);
        bVar.f11705c = objNewInstance;
        return iC0;
    }

    static int o(w0 w0Var, int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) throws IOException {
        int i4 = (i & (-8)) | 4;
        int iN = n(w0Var, bArr, i2, i3, i4, bVar);
        jVar.add(bVar.f11705c);
        while (iN < i3) {
            int I = I(bArr, iN, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            iN = n(w0Var, bArr, I, i3, i4, bVar);
            jVar.add(bVar.f11705c);
        }
        return iN;
    }

    static int p(w0 w0Var, byte[] bArr, int i, int i2, b bVar) throws IOException {
        int iH = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iH = H(i3, bArr, iH, bVar);
            i3 = bVar.f11703a;
        }
        int i4 = iH;
        if (i3 < 0 || i3 > i2 - i4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        Object objNewInstance = w0Var.newInstance();
        int i5 = i3 + i4;
        w0Var.h(objNewInstance, bArr, i4, i5, bVar);
        w0Var.c(objNewInstance);
        bVar.f11705c = objNewInstance;
        return i5;
    }

    static int q(w0<?> w0Var, int i, byte[] bArr, int i2, int i3, x.j<?> jVar, b bVar) throws IOException {
        int iP = p(w0Var, bArr, i2, i3, bVar);
        jVar.add(bVar.f11705c);
        while (iP < i3) {
            int I = I(bArr, iP, bVar);
            if (i != bVar.f11703a) {
                break;
            }
            iP = p(w0Var, bArr, I, i3, bVar);
            jVar.add(bVar.f11705c);
        }
        return iP;
    }

    static int r(byte[] bArr, int i, x.j<?> jVar, b bVar) throws IOException {
        g gVar = (g) jVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a + I;
        while (I < i2) {
            I = L(bArr, I, bVar);
            gVar.i(bVar.f11704b != 0);
        }
        if (I == i2) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int s(byte[] bArr, int i, x.j<?> jVar, b bVar) throws IOException {
        l lVar = (l) jVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a + I;
        while (I < i2) {
            lVar.f(d(bArr, I));
            I += 8;
        }
        if (I == i2) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int t(byte[] bArr, int i, x.j<?> jVar, b bVar) throws IOException {
        w wVar = (w) jVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a + I;
        while (I < i2) {
            wVar.H(h(bArr, I));
            I += 4;
        }
        if (I == i2) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int u(byte[] bArr, int i, x.j<?> jVar, b bVar) throws IOException {
        c0 c0Var = (c0) jVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a + I;
        while (I < i2) {
            c0Var.i(j(bArr, I));
            I += 8;
        }
        if (I == i2) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int v(byte[] bArr, int i, x.j<?> jVar, b bVar) throws IOException {
        u uVar = (u) jVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a + I;
        while (I < i2) {
            uVar.f(l(bArr, I));
            I += 4;
        }
        if (I == i2) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int w(byte[] bArr, int i, x.j<?> jVar, b bVar) throws IOException {
        w wVar = (w) jVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a + I;
        while (I < i2) {
            I = I(bArr, I, bVar);
            wVar.H(i.b(bVar.f11703a));
        }
        if (I == i2) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int x(byte[] bArr, int i, x.j<?> jVar, b bVar) throws IOException {
        c0 c0Var = (c0) jVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a + I;
        while (I < i2) {
            I = L(bArr, I, bVar);
            c0Var.i(i.c(bVar.f11704b));
        }
        if (I == i2) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int y(byte[] bArr, int i, x.j<?> jVar, b bVar) throws IOException {
        w wVar = (w) jVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a + I;
        while (I < i2) {
            I = I(bArr, I, bVar);
            wVar.H(bVar.f11703a);
        }
        if (I == i2) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    static int z(byte[] bArr, int i, x.j<?> jVar, b bVar) throws IOException {
        c0 c0Var = (c0) jVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.f11703a + I;
        while (I < i2) {
            I = L(bArr, I, bVar);
            c0Var.i(bVar.f11704b);
        }
        if (I == i2) {
            return I;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }
}
