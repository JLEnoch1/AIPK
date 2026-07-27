package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class q extends p<GeneratedMessageLite.d> {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11751a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f11751a = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11751a[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11751a[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11751a[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11751a[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11751a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11751a[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11751a[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11751a[WireFormat.FieldType.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11751a[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11751a[WireFormat.FieldType.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11751a[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11751a[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11751a[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11751a[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11751a[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11751a[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f11751a[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    q() {
    }

    @Override // com.google.protobuf.p
    int a(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.d) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.p
    Object b(o oVar, k0 k0Var, int i) {
        return oVar.a(k0Var, i);
    }

    @Override // com.google.protobuf.p
    t<GeneratedMessageLite.d> c(Object obj) {
        return ((GeneratedMessageLite.c) obj).extensions;
    }

    @Override // com.google.protobuf.p
    t<GeneratedMessageLite.d> d(Object obj) {
        return ((GeneratedMessageLite.c) obj).I();
    }

    @Override // com.google.protobuf.p
    boolean e(k0 k0Var) {
        return k0Var instanceof GeneratedMessageLite.c;
    }

    @Override // com.google.protobuf.p
    void f(Object obj) {
        c(obj).t();
    }

    @Override // com.google.protobuf.p
    <UT, UB> UB g(v0 v0Var, Object obj, o oVar, t<GeneratedMessageLite.d> tVar, UB ub, c1<UT, UB> c1Var) throws IOException {
        Object objValueOf;
        Object objI;
        ArrayList arrayList;
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        int iC = eVar.c();
        if (eVar.f11663b.I() && eVar.f11663b.isPacked()) {
            switch (a.f11751a[eVar.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    v0Var.M(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    v0Var.I(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    v0Var.j(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    v0Var.h(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    v0Var.B(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    v0Var.t(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    v0Var.C(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    v0Var.n(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    v0Var.w(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    v0Var.b(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    v0Var.A(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    v0Var.u(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    v0Var.c(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    v0Var.k(arrayList);
                    ub = (UB) y0.z(iC, arrayList, eVar.f11663b.c(), ub, c1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f11663b.J());
            }
            tVar.x(eVar.f11663b, arrayList);
        } else {
            if (eVar.a() != WireFormat.FieldType.ENUM) {
                switch (a.f11751a[eVar.a().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(v0Var.readDouble());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(v0Var.readFloat());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(v0Var.N());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(v0Var.v());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(v0Var.s());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(v0Var.a());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(v0Var.y());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(v0Var.e());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(v0Var.i());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(v0Var.K());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(v0Var.g());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(v0Var.m());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(v0Var.D());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = v0Var.r();
                        break;
                    case 16:
                        objValueOf = v0Var.E();
                        break;
                    case 17:
                        objValueOf = v0Var.o(eVar.b().getClass(), oVar);
                        break;
                    case 18:
                        objValueOf = v0Var.x(eVar.b().getClass(), oVar);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int iS = v0Var.s();
                if (eVar.f11663b.c().a(iS) == null) {
                    return (UB) y0.L(iC, iS, ub, c1Var);
                }
                objValueOf = Integer.valueOf(iS);
            }
            if (eVar.d()) {
                tVar.a(eVar.f11663b, objValueOf);
            } else {
                int i = a.f11751a[eVar.a().ordinal()];
                if ((i == 17 || i == 18) && (objI = tVar.i(eVar.f11663b)) != null) {
                    objValueOf = x.h(objI, objValueOf);
                }
                tVar.x(eVar.f11663b, objValueOf);
            }
        }
        return ub;
    }

    @Override // com.google.protobuf.p
    void h(v0 v0Var, Object obj, o oVar, t<GeneratedMessageLite.d> tVar) throws IOException {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        tVar.x(eVar.f11663b, v0Var.x(eVar.b().getClass(), oVar));
    }

    @Override // com.google.protobuf.p
    void i(ByteString byteString, Object obj, o oVar, t<GeneratedMessageLite.d> tVar) throws IOException {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        k0 k0VarT = eVar.b().d().T();
        f fVarP = f.P(ByteBuffer.wrap(byteString.toByteArray()), true);
        t0.a().b(k0VarT, fVarP, oVar);
        tVar.x(eVar.f11663b, k0VarT);
        if (fVarP.F() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.google.protobuf.p
    void j(Writer writer, Map.Entry<?, ?> entry) throws IOException {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) entry.getKey();
        if (!dVar.I()) {
            switch (a.f11751a[dVar.J().ordinal()]) {
                case 1:
                    writer.t(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.H(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.z(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.g(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.k(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.x(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.d(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.A(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.s(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.B(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.l(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.N(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.p(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.k(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    writer.j(dVar.getNumber(), (ByteString) entry.getValue());
                    break;
                case 16:
                    writer.f(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.i(dVar.getNumber(), entry.getValue(), t0.a().d(entry.getValue().getClass()));
                    break;
                case 18:
                    writer.w(dVar.getNumber(), entry.getValue(), t0.a().d(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f11751a[dVar.J().ordinal()]) {
            case 1:
                y0.P(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 2:
                y0.T(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 3:
                y0.W(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 4:
                y0.e0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 5:
                y0.V(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 6:
                y0.S(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 7:
                y0.R(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 8:
                y0.N(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 9:
                y0.d0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 10:
                y0.Y(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 11:
                y0.Z(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 12:
                y0.a0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 13:
                y0.b0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 14:
                y0.V(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 15:
                y0.O(dVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                y0.c0(dVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    y0.U(dVar.getNumber(), (List) entry.getValue(), writer, t0.a().d(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    y0.X(dVar.getNumber(), (List) entry.getValue(), writer, t0.a().d(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
