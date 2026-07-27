package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.e;
import com.google.protobuf.t;
import com.google.protobuf.y;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class n0<T> implements w0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f11743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c1<?, ?> f11744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11745c;
    private final p<?> d;

    private n0(c1<?, ?> c1Var, p<?> pVar, k0 k0Var) {
        this.f11744b = c1Var;
        this.f11745c = pVar.e(k0Var);
        this.d = pVar;
        this.f11743a = k0Var;
    }

    private <UT, UB> int j(c1<UT, UB> c1Var, T t) {
        return c1Var.i(c1Var.g(t));
    }

    private <UT, UB, ET extends t.b<ET>> void k(c1<UT, UB> c1Var, p<ET> pVar, T t, v0 v0Var, o oVar) throws IOException {
        UB ubF = c1Var.f(t);
        t<ET> tVarD = pVar.d(t);
        while (v0Var.F() != Integer.MAX_VALUE) {
            try {
                if (!m(v0Var, oVar, pVar, tVarD, c1Var, ubF)) {
                    return;
                }
            } finally {
                c1Var.o(t, ubF);
            }
        }
    }

    static <T> n0<T> l(c1<?, ?> c1Var, p<?> pVar, k0 k0Var) {
        return new n0<>(c1Var, pVar, k0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends t.b<ET>> boolean m(v0 v0Var, o oVar, p<ET> pVar, t<ET> tVar, c1<UT, UB> c1Var, UB ub) throws IOException {
        int tag = v0Var.getTag();
        if (tag != WireFormat.f11678a) {
            if (WireFormat.b(tag) != 2) {
                return v0Var.J();
            }
            Object objB = pVar.b(oVar, this.f11743a, WireFormat.a(tag));
            if (objB == null) {
                return c1Var.m(ub, v0Var);
            }
            pVar.h(v0Var, objB, oVar, tVar);
            return true;
        }
        Object objB2 = null;
        ByteString byteStringR = null;
        int i = 0;
        while (v0Var.F() != Integer.MAX_VALUE) {
            int tag2 = v0Var.getTag();
            if (tag2 == WireFormat.f11680c) {
                i = v0Var.i();
                objB2 = pVar.b(oVar, this.f11743a, i);
            } else if (tag2 == WireFormat.d) {
                if (objB2 != null) {
                    pVar.h(v0Var, objB2, oVar, tVar);
                } else {
                    byteStringR = v0Var.r();
                }
            } else if (!v0Var.J()) {
                break;
            }
        }
        if (v0Var.getTag() != WireFormat.f11679b) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        if (byteStringR != null) {
            if (objB2 != null) {
                pVar.i(byteStringR, objB2, oVar, tVar);
            } else {
                c1Var.d(ub, i, byteStringR);
            }
        }
        return true;
    }

    private <UT, UB> void n(c1<UT, UB> c1Var, T t, Writer writer) throws IOException {
        c1Var.s(c1Var.g(t), writer);
    }

    @Override // com.google.protobuf.w0
    public void a(T t, T t2) {
        y0.G(this.f11744b, t, t2);
        if (this.f11745c) {
            y0.E(this.d, t, t2);
        }
    }

    @Override // com.google.protobuf.w0
    public void b(T t, Writer writer) throws IOException {
        Iterator itS = this.d.c(t).s();
        while (itS.hasNext()) {
            Map.Entry entry = (Map.Entry) itS.next();
            t.b bVar = (t.b) entry.getKey();
            if (bVar.L() != WireFormat.JavaType.MESSAGE || bVar.I() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof y.b) {
                writer.c(bVar.getNumber(), ((y.b) entry).a().e());
            } else {
                writer.c(bVar.getNumber(), entry.getValue());
            }
        }
        n(this.f11744b, t, writer);
    }

    @Override // com.google.protobuf.w0
    public void c(T t) {
        this.f11744b.j(t);
        this.d.f(t);
    }

    @Override // com.google.protobuf.w0
    public final boolean d(T t) {
        return this.d.c(t).p();
    }

    @Override // com.google.protobuf.w0
    public int e(T t) {
        int iJ = j(this.f11744b, t) + 0;
        return this.f11745c ? iJ + this.d.c(t).j() : iJ;
    }

    @Override // com.google.protobuf.w0
    public int f(T t) {
        int iHashCode = this.f11744b.g(t).hashCode();
        return this.f11745c ? (iHashCode * 53) + this.d.c(t).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.w0
    public void g(T t, v0 v0Var, o oVar) throws IOException {
        k(this.f11744b, this.d, t, v0Var, oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb A[EDGE_INSN: B:58:0x00cb->B:34:0x00cb BREAK  A[LOOP:1: B:18:0x006d->B:61:0x006d], SYNTHETIC] */
    @Override // com.google.protobuf.w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(T t, byte[] bArr, int i, int i2, e.b bVar) throws IOException {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t;
        d1 d1VarL = generatedMessageLite.unknownFields;
        if (d1VarL == d1.e()) {
            d1VarL = d1.l();
            generatedMessageLite.unknownFields = d1VarL;
        }
        t<GeneratedMessageLite.d> tVarI = ((GeneratedMessageLite.c) t).I();
        GeneratedMessageLite.e eVar = null;
        while (i < i2) {
            int I = e.I(bArr, i, bVar);
            int i3 = bVar.f11703a;
            if (i3 == WireFormat.f11678a) {
                int i4 = 0;
                ByteString byteString = null;
                while (I < i2) {
                    I = e.I(bArr, I, bVar);
                    int i5 = bVar.f11703a;
                    int iA = WireFormat.a(i5);
                    int iB = WireFormat.b(i5);
                    if (iA != 2) {
                        if (iA == 3) {
                            if (eVar != null) {
                                I = e.p(t0.a().d(eVar.b().getClass()), bArr, I, i2, bVar);
                                tVarI.x(eVar.f11663b, bVar.f11705c);
                            } else if (iB == 2) {
                                I = e.b(bArr, I, bVar);
                                byteString = (ByteString) bVar.f11705c;
                            }
                        }
                        if (i5 != WireFormat.f11679b) {
                            break;
                        } else {
                            I = e.N(i5, bArr, I, i2, bVar);
                        }
                    } else if (iB == 0) {
                        I = e.I(bArr, I, bVar);
                        i4 = bVar.f11703a;
                        eVar = (GeneratedMessageLite.e) this.d.b(bVar.d, this.f11743a, i4);
                    } else if (i5 != WireFormat.f11679b) {
                    }
                }
                if (byteString != null) {
                    d1VarL.n(WireFormat.c(i4, 2), byteString);
                }
                i = I;
            } else if (WireFormat.b(i3) == 2) {
                GeneratedMessageLite.e eVar2 = (GeneratedMessageLite.e) this.d.b(bVar.d, this.f11743a, WireFormat.a(i3));
                if (eVar2 != null) {
                    i = e.p(t0.a().d(eVar2.b().getClass()), bArr, I, i2, bVar);
                    tVarI.x(eVar2.f11663b, bVar.f11705c);
                } else {
                    i = e.G(i3, bArr, I, i2, d1VarL, bVar);
                }
                eVar = eVar2;
            } else {
                i = e.N(i3, bArr, I, i2, bVar);
            }
        }
        if (i != i2) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.google.protobuf.w0
    public boolean i(T t, T t2) {
        if (!this.f11744b.g(t).equals(this.f11744b.g(t2))) {
            return false;
        }
        if (this.f11745c) {
            return this.d.c(t).equals(this.d.c(t2));
        }
        return true;
    }

    @Override // com.google.protobuf.w0
    public T newInstance() {
        return (T) this.f11743a.d().T();
    }
}
