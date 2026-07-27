package com.google.protobuf;

import com.google.protobuf.WireFormat;
import defpackage.du1;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class j implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f11730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11732c;
    private int d = 0;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11733a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f11733a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11733a[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11733a[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11733a[WireFormat.FieldType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11733a[WireFormat.FieldType.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11733a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11733a[WireFormat.FieldType.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11733a[WireFormat.FieldType.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11733a[WireFormat.FieldType.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11733a[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11733a[WireFormat.FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11733a[WireFormat.FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11733a[WireFormat.FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11733a[WireFormat.FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11733a[WireFormat.FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11733a[WireFormat.FieldType.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11733a[WireFormat.FieldType.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private j(i iVar) {
        i iVar2 = (i) x.b(iVar, "input");
        this.f11730a = iVar2;
        iVar2.d = this;
    }

    public static j P(i iVar) {
        j jVar = iVar.d;
        return jVar != null ? jVar : new j(iVar);
    }

    private Object Q(WireFormat.FieldType fieldType, Class<?> cls, o oVar) throws IOException {
        switch (a.f11733a[fieldType.ordinal()]) {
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

    private <T> T R(w0<T> w0Var, o oVar) throws IOException {
        int i = this.f11732c;
        this.f11732c = WireFormat.c(WireFormat.a(this.f11731b), 4);
        try {
            T tNewInstance = w0Var.newInstance();
            w0Var.g(tNewInstance, this, oVar);
            w0Var.c(tNewInstance);
            if (this.f11731b == this.f11732c) {
                return tNewInstance;
            }
            throw InvalidProtocolBufferException.parseFailure();
        } finally {
            this.f11732c = i;
        }
    }

    private <T> T S(w0<T> w0Var, o oVar) throws IOException {
        int iD = this.f11730a.D();
        i iVar = this.f11730a;
        if (iVar.f11727a >= iVar.f11728b) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iM = iVar.m(iD);
        T tNewInstance = w0Var.newInstance();
        this.f11730a.f11727a++;
        w0Var.g(tNewInstance, this, oVar);
        w0Var.c(tNewInstance);
        this.f11730a.a(0);
        r5.f11727a--;
        this.f11730a.l(iM);
        return tNewInstance;
    }

    private void U(int i) throws IOException {
        if (this.f11730a.d() != i) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private void V(int i) throws IOException {
        if (WireFormat.b(this.f11731b) != i) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    private void W(int i) throws IOException {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    private void X(int i) throws IOException {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.google.protobuf.v0
    public void A(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof c0)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f11730a.x()));
                    if (this.f11730a.e()) {
                        return;
                    } else {
                        iC = this.f11730a.C();
                    }
                } while (iC == this.f11731b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = this.f11730a.D();
            X(iD);
            int iD2 = this.f11730a.d() + iD;
            do {
                list.add(Long.valueOf(this.f11730a.x()));
            } while (this.f11730a.d() < iD2);
            return;
        }
        c0 c0Var = (c0) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 1) {
            do {
                c0Var.i(this.f11730a.x());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC2 = this.f11730a.C();
                }
            } while (iC2 == this.f11731b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD3 = this.f11730a.D();
        X(iD3);
        int iD4 = this.f11730a.d() + iD3;
        do {
            c0Var.i(this.f11730a.x());
        } while (this.f11730a.d() < iD4);
    }

    @Override // com.google.protobuf.v0
    public void B(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f11730a.u()));
                    if (this.f11730a.e()) {
                        return;
                    } else {
                        iC = this.f11730a.C();
                    }
                } while (iC == this.f11731b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = this.f11730a.d() + this.f11730a.D();
            do {
                list.add(Integer.valueOf(this.f11730a.u()));
            } while (this.f11730a.d() < iD);
            U(iD);
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 0) {
            do {
                wVar.H(this.f11730a.u());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC2 = this.f11730a.C();
                }
            } while (iC2 == this.f11731b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = this.f11730a.d() + this.f11730a.D();
        do {
            wVar.H(this.f11730a.u());
        } while (this.f11730a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.v0
    public void C(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 2) {
                int iD = this.f11730a.D();
                W(iD);
                int iD2 = this.f11730a.d() + iD;
                do {
                    list.add(Integer.valueOf(this.f11730a.r()));
                } while (this.f11730a.d() < iD2);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.f11730a.r()));
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC = this.f11730a.C();
                }
            } while (iC == this.f11731b);
            this.d = iC;
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 2) {
            int iD3 = this.f11730a.D();
            W(iD3);
            int iD4 = this.f11730a.d() + iD3;
            do {
                wVar.H(this.f11730a.r());
            } while (this.f11730a.d() < iD4);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            wVar.H(this.f11730a.r());
            if (this.f11730a.e()) {
                return;
            } else {
                iC2 = this.f11730a.C();
            }
        } while (iC2 == this.f11731b);
        this.d = iC2;
    }

    @Override // com.google.protobuf.v0
    public long D() throws IOException {
        V(0);
        return this.f11730a.z();
    }

    @Override // com.google.protobuf.v0
    public String E() throws IOException {
        V(2);
        return this.f11730a.A();
    }

    @Override // com.google.protobuf.v0
    public int F() throws IOException {
        int i = this.d;
        if (i != 0) {
            this.f11731b = i;
            this.d = 0;
        } else {
            this.f11731b = this.f11730a.C();
        }
        int i2 = this.f11731b;
        if (i2 == 0 || i2 == this.f11732c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.a(i2);
    }

    @Override // com.google.protobuf.v0
    public void G(List<String> list) throws IOException {
        T(list, false);
    }

    @Override // com.google.protobuf.v0
    public <T> T H(w0<T> w0Var, o oVar) throws IOException {
        V(2);
        return (T) S(w0Var, oVar);
    }

    @Override // com.google.protobuf.v0
    public void I(List<Float> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof u)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 2) {
                int iD = this.f11730a.D();
                W(iD);
                int iD2 = this.f11730a.d() + iD;
                do {
                    list.add(Float.valueOf(this.f11730a.t()));
                } while (this.f11730a.d() < iD2);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Float.valueOf(this.f11730a.t()));
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC = this.f11730a.C();
                }
            } while (iC == this.f11731b);
            this.d = iC;
            return;
        }
        u uVar = (u) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 2) {
            int iD3 = this.f11730a.D();
            W(iD3);
            int iD4 = this.f11730a.d() + iD3;
            do {
                uVar.f(this.f11730a.t());
            } while (this.f11730a.d() < iD4);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            uVar.f(this.f11730a.t());
            if (this.f11730a.e()) {
                return;
            } else {
                iC2 = this.f11730a.C();
            }
        } while (iC2 == this.f11731b);
        this.d = iC2;
    }

    @Override // com.google.protobuf.v0
    public boolean J() throws IOException {
        int i;
        if (this.f11730a.e() || (i = this.f11731b) == this.f11732c) {
            return false;
        }
        return this.f11730a.F(i);
    }

    @Override // com.google.protobuf.v0
    public int K() throws IOException {
        V(5);
        return this.f11730a.w();
    }

    @Override // com.google.protobuf.v0
    public void L(List<ByteString> list) throws IOException {
        int iC;
        if (WireFormat.b(this.f11731b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(r());
            if (this.f11730a.e()) {
                return;
            } else {
                iC = this.f11730a.C();
            }
        } while (iC == this.f11731b);
        this.d = iC;
    }

    @Override // com.google.protobuf.v0
    public void M(List<Double> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof l)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.f11730a.p()));
                    if (this.f11730a.e()) {
                        return;
                    } else {
                        iC = this.f11730a.C();
                    }
                } while (iC == this.f11731b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = this.f11730a.D();
            X(iD);
            int iD2 = this.f11730a.d() + iD;
            do {
                list.add(Double.valueOf(this.f11730a.p()));
            } while (this.f11730a.d() < iD2);
            return;
        }
        l lVar = (l) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 1) {
            do {
                lVar.f(this.f11730a.p());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC2 = this.f11730a.C();
                }
            } while (iC2 == this.f11731b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD3 = this.f11730a.D();
        X(iD3);
        int iD4 = this.f11730a.d() + iD3;
        do {
            lVar.f(this.f11730a.p());
        } while (this.f11730a.d() < iD4);
    }

    @Override // com.google.protobuf.v0
    public long N() throws IOException {
        V(0);
        return this.f11730a.v();
    }

    @Override // com.google.protobuf.v0
    public String O() throws IOException {
        V(2);
        return this.f11730a.B();
    }

    public void T(List<String> list, boolean z) throws IOException {
        int iC;
        int iC2;
        if (WireFormat.b(this.f11731b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        if (!(list instanceof du1) || z) {
            do {
                list.add(z ? O() : E());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC = this.f11730a.C();
                }
            } while (iC == this.f11731b);
            this.d = iC;
            return;
        }
        du1 du1Var = (du1) list;
        do {
            du1Var.g(r());
            if (this.f11730a.e()) {
                return;
            } else {
                iC2 = this.f11730a.C();
            }
        } while (iC2 == this.f11731b);
        this.d = iC2;
    }

    @Override // com.google.protobuf.v0
    public long a() throws IOException {
        V(1);
        return this.f11730a.s();
    }

    @Override // com.google.protobuf.v0
    public void b(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 2) {
                int iD = this.f11730a.D();
                W(iD);
                int iD2 = this.f11730a.d() + iD;
                do {
                    list.add(Integer.valueOf(this.f11730a.w()));
                } while (this.f11730a.d() < iD2);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(this.f11730a.w()));
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC = this.f11730a.C();
                }
            } while (iC == this.f11731b);
            this.d = iC;
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 2) {
            int iD3 = this.f11730a.D();
            W(iD3);
            int iD4 = this.f11730a.d() + iD3;
            do {
                wVar.H(this.f11730a.w());
            } while (this.f11730a.d() < iD4);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            wVar.H(this.f11730a.w());
            if (this.f11730a.e()) {
                return;
            } else {
                iC2 = this.f11730a.C();
            }
        } while (iC2 == this.f11731b);
        this.d = iC2;
    }

    @Override // com.google.protobuf.v0
    public void c(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof c0)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f11730a.z()));
                    if (this.f11730a.e()) {
                        return;
                    } else {
                        iC = this.f11730a.C();
                    }
                } while (iC == this.f11731b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = this.f11730a.d() + this.f11730a.D();
            do {
                list.add(Long.valueOf(this.f11730a.z()));
            } while (this.f11730a.d() < iD);
            U(iD);
            return;
        }
        c0 c0Var = (c0) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 0) {
            do {
                c0Var.i(this.f11730a.z());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC2 = this.f11730a.C();
                }
            } while (iC2 == this.f11731b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = this.f11730a.d() + this.f11730a.D();
        do {
            c0Var.i(this.f11730a.z());
        } while (this.f11730a.d() < iD2);
        U(iD2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.v0
    public <T> void d(List<T> list, w0<T> w0Var, o oVar) throws IOException {
        int iC;
        if (WireFormat.b(this.f11731b) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i = this.f11731b;
        do {
            list.add(R(w0Var, oVar));
            if (this.f11730a.e() || this.d != 0) {
                return;
            } else {
                iC = this.f11730a.C();
            }
        } while (iC == i);
        this.d = iC;
    }

    @Override // com.google.protobuf.v0
    public boolean e() throws IOException {
        V(0);
        return this.f11730a.n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.v0
    public <T> void f(List<T> list, w0<T> w0Var, o oVar) throws IOException {
        int iC;
        if (WireFormat.b(this.f11731b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i = this.f11731b;
        do {
            list.add(S(w0Var, oVar));
            if (this.f11730a.e() || this.d != 0) {
                return;
            } else {
                iC = this.f11730a.C();
            }
        } while (iC == i);
        this.d = iC;
    }

    @Override // com.google.protobuf.v0
    public long g() throws IOException {
        V(1);
        return this.f11730a.x();
    }

    @Override // com.google.protobuf.v0
    public int getTag() {
        return this.f11731b;
    }

    @Override // com.google.protobuf.v0
    public void h(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof c0)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f11730a.E()));
                    if (this.f11730a.e()) {
                        return;
                    } else {
                        iC = this.f11730a.C();
                    }
                } while (iC == this.f11731b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = this.f11730a.d() + this.f11730a.D();
            do {
                list.add(Long.valueOf(this.f11730a.E()));
            } while (this.f11730a.d() < iD);
            U(iD);
            return;
        }
        c0 c0Var = (c0) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 0) {
            do {
                c0Var.i(this.f11730a.E());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC2 = this.f11730a.C();
                }
            } while (iC2 == this.f11731b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = this.f11730a.d() + this.f11730a.D();
        do {
            c0Var.i(this.f11730a.E());
        } while (this.f11730a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.v0
    public int i() throws IOException {
        V(0);
        return this.f11730a.D();
    }

    @Override // com.google.protobuf.v0
    public void j(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof c0)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f11730a.v()));
                    if (this.f11730a.e()) {
                        return;
                    } else {
                        iC = this.f11730a.C();
                    }
                } while (iC == this.f11731b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = this.f11730a.d() + this.f11730a.D();
            do {
                list.add(Long.valueOf(this.f11730a.v()));
            } while (this.f11730a.d() < iD);
            U(iD);
            return;
        }
        c0 c0Var = (c0) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 0) {
            do {
                c0Var.i(this.f11730a.v());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC2 = this.f11730a.C();
                }
            } while (iC2 == this.f11731b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = this.f11730a.d() + this.f11730a.D();
        do {
            c0Var.i(this.f11730a.v());
        } while (this.f11730a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.v0
    public void k(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f11730a.q()));
                    if (this.f11730a.e()) {
                        return;
                    } else {
                        iC = this.f11730a.C();
                    }
                } while (iC == this.f11731b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = this.f11730a.d() + this.f11730a.D();
            do {
                list.add(Integer.valueOf(this.f11730a.q()));
            } while (this.f11730a.d() < iD);
            U(iD);
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 0) {
            do {
                wVar.H(this.f11730a.q());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC2 = this.f11730a.C();
                }
            } while (iC2 == this.f11731b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = this.f11730a.d() + this.f11730a.D();
        do {
            wVar.H(this.f11730a.q());
        } while (this.f11730a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.v0
    public int l() throws IOException {
        V(0);
        return this.f11730a.q();
    }

    @Override // com.google.protobuf.v0
    public int m() throws IOException {
        V(0);
        return this.f11730a.y();
    }

    @Override // com.google.protobuf.v0
    public void n(List<Boolean> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof g)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.f11730a.n()));
                    if (this.f11730a.e()) {
                        return;
                    } else {
                        iC = this.f11730a.C();
                    }
                } while (iC == this.f11731b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = this.f11730a.d() + this.f11730a.D();
            do {
                list.add(Boolean.valueOf(this.f11730a.n()));
            } while (this.f11730a.d() < iD);
            U(iD);
            return;
        }
        g gVar = (g) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 0) {
            do {
                gVar.i(this.f11730a.n());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC2 = this.f11730a.C();
                }
            } while (iC2 == this.f11731b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = this.f11730a.d() + this.f11730a.D();
        do {
            gVar.i(this.f11730a.n());
        } while (this.f11730a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.v0
    public <T> T o(Class<T> cls, o oVar) throws IOException {
        V(3);
        return (T) R(t0.a().d(cls), oVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <K, V> void p(java.util.Map<K, V> r8, com.google.protobuf.e0.a<K, V> r9, com.google.protobuf.o r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.V(r0)
            com.google.protobuf.i r1 = r7.f11730a
            int r1 = r1.D()
            com.google.protobuf.i r2 = r7.f11730a
            int r1 = r2.m(r1)
            K r2 = r9.f11710b
            V r3 = r9.d
        L14:
            int r4 = r7.F()     // Catch: java.lang.Throwable -> L65
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5c
            com.google.protobuf.i r5 = r7.f11730a     // Catch: java.lang.Throwable -> L65
            boolean r5 = r5.e()     // Catch: java.lang.Throwable -> L65
            if (r5 == 0) goto L26
            goto L5c
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L47
            if (r4 == r0) goto L3a
            boolean r4 = r7.J()     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            if (r4 == 0) goto L34
            goto L14
        L34:
            com.google.protobuf.InvalidProtocolBufferException r4 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            r4.<init>(r6)     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            throw r4     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
        L3a:
            com.google.protobuf.WireFormat$FieldType r4 = r9.f11711c     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            V r5 = r9.d     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            java.lang.Class r5 = r5.getClass()     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            java.lang.Object r3 = r7.Q(r4, r5, r10)     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            goto L14
        L47:
            com.google.protobuf.WireFormat$FieldType r4 = r9.f11709a     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            r5 = 0
            java.lang.Object r2 = r7.Q(r4, r5, r5)     // Catch: com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L4f java.lang.Throwable -> L65
            goto L14
        L4f:
            boolean r4 = r7.J()     // Catch: java.lang.Throwable -> L65
            if (r4 == 0) goto L56
            goto L14
        L56:
            com.google.protobuf.InvalidProtocolBufferException r8 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L65
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L65
            throw r8     // Catch: java.lang.Throwable -> L65
        L5c:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L65
            com.google.protobuf.i r8 = r7.f11730a
            r8.l(r1)
            return
        L65:
            r8 = move-exception
            com.google.protobuf.i r9 = r7.f11730a
            r9.l(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.j.p(java.util.Map, com.google.protobuf.e0$a, com.google.protobuf.o):void");
    }

    @Override // com.google.protobuf.v0
    public void q(List<String> list) throws IOException {
        T(list, true);
    }

    @Override // com.google.protobuf.v0
    public ByteString r() throws IOException {
        V(2);
        return this.f11730a.o();
    }

    @Override // com.google.protobuf.v0
    public double readDouble() throws IOException {
        V(1);
        return this.f11730a.p();
    }

    @Override // com.google.protobuf.v0
    public float readFloat() throws IOException {
        V(5);
        return this.f11730a.t();
    }

    @Override // com.google.protobuf.v0
    public int s() throws IOException {
        V(0);
        return this.f11730a.u();
    }

    @Override // com.google.protobuf.v0
    public void t(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof c0)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f11730a.s()));
                    if (this.f11730a.e()) {
                        return;
                    } else {
                        iC = this.f11730a.C();
                    }
                } while (iC == this.f11731b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = this.f11730a.D();
            X(iD);
            int iD2 = this.f11730a.d() + iD;
            do {
                list.add(Long.valueOf(this.f11730a.s()));
            } while (this.f11730a.d() < iD2);
            return;
        }
        c0 c0Var = (c0) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 1) {
            do {
                c0Var.i(this.f11730a.s());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC2 = this.f11730a.C();
                }
            } while (iC2 == this.f11731b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD3 = this.f11730a.D();
        X(iD3);
        int iD4 = this.f11730a.d() + iD3;
        do {
            c0Var.i(this.f11730a.s());
        } while (this.f11730a.d() < iD4);
    }

    @Override // com.google.protobuf.v0
    public void u(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f11730a.y()));
                    if (this.f11730a.e()) {
                        return;
                    } else {
                        iC = this.f11730a.C();
                    }
                } while (iC == this.f11731b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = this.f11730a.d() + this.f11730a.D();
            do {
                list.add(Integer.valueOf(this.f11730a.y()));
            } while (this.f11730a.d() < iD);
            U(iD);
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 0) {
            do {
                wVar.H(this.f11730a.y());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC2 = this.f11730a.C();
                }
            } while (iC2 == this.f11731b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = this.f11730a.d() + this.f11730a.D();
        do {
            wVar.H(this.f11730a.y());
        } while (this.f11730a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.v0
    public long v() throws IOException {
        V(0);
        return this.f11730a.E();
    }

    @Override // com.google.protobuf.v0
    public void w(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f11731b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f11730a.D()));
                    if (this.f11730a.e()) {
                        return;
                    } else {
                        iC = this.f11730a.C();
                    }
                } while (iC == this.f11731b);
                this.d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = this.f11730a.d() + this.f11730a.D();
            do {
                list.add(Integer.valueOf(this.f11730a.D()));
            } while (this.f11730a.d() < iD);
            U(iD);
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f11731b);
        if (iB2 == 0) {
            do {
                wVar.H(this.f11730a.D());
                if (this.f11730a.e()) {
                    return;
                } else {
                    iC2 = this.f11730a.C();
                }
            } while (iC2 == this.f11731b);
            this.d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = this.f11730a.d() + this.f11730a.D();
        do {
            wVar.H(this.f11730a.D());
        } while (this.f11730a.d() < iD2);
        U(iD2);
    }

    @Override // com.google.protobuf.v0
    public <T> T x(Class<T> cls, o oVar) throws IOException {
        V(2);
        return (T) S(t0.a().d(cls), oVar);
    }

    @Override // com.google.protobuf.v0
    public int y() throws IOException {
        V(5);
        return this.f11730a.r();
    }

    @Override // com.google.protobuf.v0
    public <T> T z(w0<T> w0Var, o oVar) throws IOException {
        V(3);
        return (T) R(w0Var, oVar);
    }
}
