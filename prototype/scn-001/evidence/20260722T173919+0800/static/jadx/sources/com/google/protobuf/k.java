package com.google.protobuf;

import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import com.google.protobuf.e0;
import defpackage.du1;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class k implements Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f11734a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11735a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f11735a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11735a[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11735a[WireFormat.FieldType.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11735a[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11735a[WireFormat.FieldType.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11735a[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11735a[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11735a[WireFormat.FieldType.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11735a[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11735a[WireFormat.FieldType.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11735a[WireFormat.FieldType.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11735a[WireFormat.FieldType.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private k(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) x.b(codedOutputStream, "output");
        this.f11734a = codedOutputStream2;
        codedOutputStream2.f11649a = this;
    }

    public static k P(CodedOutputStream codedOutputStream) {
        k kVar = codedOutputStream.f11649a;
        return kVar != null ? kVar : new k(codedOutputStream);
    }

    private <V> void Q(int i, boolean z, V v, e0.a<Boolean, V> aVar) throws IOException {
        this.f11734a.U0(i, 2);
        this.f11734a.W0(e0.b(aVar, Boolean.valueOf(z), v));
        e0.e(this.f11734a, aVar, Boolean.valueOf(z), v);
    }

    private <V> void R(int i, e0.a<Integer, V> aVar, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = it.next().intValue();
            i2++;
        }
        Arrays.sort(iArr);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            V v = map.get(Integer.valueOf(i4));
            this.f11734a.U0(i, 2);
            this.f11734a.W0(e0.b(aVar, Integer.valueOf(i4), v));
            e0.e(this.f11734a, aVar, Integer.valueOf(i4), v);
        }
    }

    private <V> void S(int i, e0.a<Long, V> aVar, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            jArr[i2] = it.next().longValue();
            i2++;
        }
        Arrays.sort(jArr);
        for (int i3 = 0; i3 < size; i3++) {
            long j = jArr[i3];
            V v = map.get(Long.valueOf(j));
            this.f11734a.U0(i, 2);
            this.f11734a.W0(e0.b(aVar, Long.valueOf(j), v));
            e0.e(this.f11734a, aVar, Long.valueOf(j), v);
        }
    }

    private <K, V> void T(int i, e0.a<K, V> aVar, Map<K, V> map) throws IOException {
        switch (a.f11735a[aVar.f11709a.ordinal()]) {
            case 1:
                V v = map.get(Boolean.FALSE);
                if (v != null) {
                    Q(i, false, v, aVar);
                }
                V v2 = map.get(Boolean.TRUE);
                if (v2 != null) {
                    Q(i, true, v2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                R(i, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                S(i, aVar, map);
                return;
            case 12:
                U(i, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f11709a);
        }
    }

    private <V> void U(int i, e0.a<String, V> aVar, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = it.next();
            i2++;
        }
        Arrays.sort(strArr);
        for (int i3 = 0; i3 < size; i3++) {
            String str = strArr[i3];
            V v = map.get(str);
            this.f11734a.U0(i, 2);
            this.f11734a.W0(e0.b(aVar, str, v));
            e0.e(this.f11734a, aVar, str, v);
        }
    }

    private void V(int i, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f11734a.S0(i, (String) obj);
        } else {
            this.f11734a.m0(i, (ByteString) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    public void A(int i, boolean z) throws IOException {
        this.f11734a.i0(i, z);
    }

    @Override // com.google.protobuf.Writer
    public void B(int i, int i2) throws IOException {
        this.f11734a.K0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public void C(int i) throws IOException {
        this.f11734a.U0(i, 3);
    }

    @Override // com.google.protobuf.Writer
    public void D(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.u0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iQ += CodedOutputStream.q(list.get(i3).longValue());
        }
        this.f11734a.W0(iQ);
        while (i2 < list.size()) {
            this.f11734a.v0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void E(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.K0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iM = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM += CodedOutputStream.M(list.get(i3).intValue());
        }
        this.f11734a.W0(iM);
        while (i2 < list.size()) {
            this.f11734a.L0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void F(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.i0(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += CodedOutputStream.f(list.get(i3).booleanValue());
        }
        this.f11734a.W0(iF);
        while (i2 < list.size()) {
            this.f11734a.j0(list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public <K, V> void G(int i, e0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.f11734a.d0()) {
            T(i, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f11734a.U0(i, 2);
            this.f11734a.W0(e0.b(aVar, entry.getKey(), entry.getValue()));
            e0.e(this.f11734a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.Writer
    public void H(int i, float f) throws IOException {
        this.f11734a.w0(i, f);
    }

    @Override // com.google.protobuf.Writer
    public void I(int i) throws IOException {
        this.f11734a.U0(i, 4);
    }

    @Override // com.google.protobuf.Writer
    public void J(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.O0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iQ += CodedOutputStream.Q(list.get(i3).intValue());
        }
        this.f11734a.W0(iQ);
        while (i2 < list.size()) {
            this.f11734a.P0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void K(int i, int i2) throws IOException {
        this.f11734a.q0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public void L(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.E0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += CodedOutputStream.z(list.get(i3).longValue());
        }
        this.f11734a.W0(iZ);
        while (i2 < list.size()) {
            this.f11734a.F0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void M(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.o0(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iK += CodedOutputStream.k(list.get(i3).doubleValue());
        }
        this.f11734a.W0(iK);
        while (i2 < list.size()) {
            this.f11734a.p0(list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void N(int i, int i2) throws IOException {
        this.f11734a.O0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public void O(int i, List<ByteString> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f11734a.m0(i, list.get(i2));
        }
    }

    @Override // com.google.protobuf.Writer
    public void a(int i, List<?> list, w0 w0Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            w(i, list.get(i2), w0Var);
        }
    }

    @Override // com.google.protobuf.Writer
    public void b(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.w0(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iS = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iS += CodedOutputStream.s(list.get(i3).floatValue());
        }
        this.f11734a.W0(iS);
        while (i2 < list.size()) {
            this.f11734a.x0(list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public final void c(int i, Object obj) throws IOException {
        if (obj instanceof ByteString) {
            this.f11734a.J0(i, (ByteString) obj);
        } else {
            this.f11734a.I0(i, (k0) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    public void d(int i, int i2) throws IOException {
        this.f11734a.s0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public void e(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof du1)) {
            while (i2 < list.size()) {
                this.f11734a.S0(i, list.get(i2));
                i2++;
            }
        } else {
            du1 du1Var = (du1) list;
            while (i2 < list.size()) {
                V(i, du1Var.k0(i2));
                i2++;
            }
        }
    }

    @Override // com.google.protobuf.Writer
    public void f(int i, String str) throws IOException {
        this.f11734a.S0(i, str);
    }

    @Override // com.google.protobuf.Writer
    public void g(int i, long j) throws IOException {
        this.f11734a.X0(i, j);
    }

    @Override // com.google.protobuf.Writer
    public void h(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.C0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iX = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iX += CodedOutputStream.x(list.get(i3).intValue());
        }
        this.f11734a.W0(iX);
        while (i2 < list.size()) {
            this.f11734a.D0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void i(int i, Object obj, w0 w0Var) throws IOException {
        this.f11734a.z0(i, (k0) obj, w0Var);
    }

    @Override // com.google.protobuf.Writer
    public void j(int i, ByteString byteString) throws IOException {
        this.f11734a.m0(i, byteString);
    }

    @Override // com.google.protobuf.Writer
    public void k(int i, int i2) throws IOException {
        this.f11734a.C0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public void l(int i, long j) throws IOException {
        this.f11734a.M0(i, j);
    }

    @Override // com.google.protobuf.Writer
    public void m(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.s0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iO += CodedOutputStream.o(list.get(i3).intValue());
        }
        this.f11734a.W0(iO);
        while (i2 < list.size()) {
            this.f11734a.t0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void n(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.V0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iX = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iX += CodedOutputStream.X(list.get(i3).intValue());
        }
        this.f11734a.W0(iX);
        while (i2 < list.size()) {
            this.f11734a.W0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void o(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.Q0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iS = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iS += CodedOutputStream.S(list.get(i3).longValue());
        }
        this.f11734a.W0(iS);
        while (i2 < list.size()) {
            this.f11734a.R0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void p(int i, long j) throws IOException {
        this.f11734a.Q0(i, j);
    }

    @Override // com.google.protobuf.Writer
    public void q(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.q0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iM = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM += CodedOutputStream.m(list.get(i3).intValue());
        }
        this.f11734a.W0(iM);
        while (i2 < list.size()) {
            this.f11734a.r0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void r(int i, List<?> list, w0 w0Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            i(i, list.get(i2), w0Var);
        }
    }

    @Override // com.google.protobuf.Writer
    public void s(int i, int i2) throws IOException {
        this.f11734a.V0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public void t(int i, double d) throws IOException {
        this.f11734a.o0(i, d);
    }

    @Override // com.google.protobuf.Writer
    public void u(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.M0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iO += CodedOutputStream.O(list.get(i3).longValue());
        }
        this.f11734a.W0(iO);
        while (i2 < list.size()) {
            this.f11734a.N0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void v(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f11734a.X0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f11734a.U0(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += CodedOutputStream.Z(list.get(i3).longValue());
        }
        this.f11734a.W0(iZ);
        while (i2 < list.size()) {
            this.f11734a.Y0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void w(int i, Object obj, w0 w0Var) throws IOException {
        this.f11734a.G0(i, (k0) obj, w0Var);
    }

    @Override // com.google.protobuf.Writer
    public void x(int i, long j) throws IOException {
        this.f11734a.u0(i, j);
    }

    @Override // com.google.protobuf.Writer
    public Writer.FieldOrder y() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // com.google.protobuf.Writer
    public void z(int i, long j) throws IOException {
        this.f11734a.E0(i, j);
    }
}
