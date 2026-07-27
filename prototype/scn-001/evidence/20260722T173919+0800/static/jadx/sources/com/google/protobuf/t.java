package com.google.protobuf;

import com.google.protobuf.WireFormat;
import com.google.protobuf.k0;
import com.google.protobuf.t.b;
import com.google.protobuf.x;
import com.google.protobuf.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class t<T extends b<T>> {
    private static final t d = new t(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z0<T, Object> f11760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11762c;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f11764b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f11764b = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11764b[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11764b[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11764b[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11764b[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11764b[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11764b[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11764b[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11764b[WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11764b[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11764b[WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11764b[WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11764b[WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11764b[WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11764b[WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11764b[WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11764b[WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f11764b[WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f11763a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f11763a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f11763a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f11763a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f11763a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f11763a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f11763a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f11763a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f11763a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public interface b<T extends b<T>> extends Comparable<T> {
        boolean I();

        WireFormat.FieldType J();

        WireFormat.JavaType L();

        k0.a b(k0.a aVar, k0 k0Var);

        int getNumber();

        boolean isPacked();
    }

    private t() {
        this.f11760a = z0.q(16);
    }

    static void A(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (a.f11764b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.p0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.x0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.F0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.Y0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.D0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.v0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.t0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.j0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.A0((k0) obj);
                break;
            case 10:
                codedOutputStream.H0((k0) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.T0((String) obj);
                } else {
                    codedOutputStream.n0((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.k0((byte[]) obj);
                } else {
                    codedOutputStream.n0((ByteString) obj);
                }
                break;
            case 13:
                codedOutputStream.W0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.L0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.N0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.P0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.R0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof x.c)) {
                    codedOutputStream.r0(((Integer) obj).intValue());
                } else {
                    codedOutputStream.r0(((x.c) obj).getNumber());
                }
                break;
        }
    }

    private static Object c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int d(WireFormat.FieldType fieldType, int i, Object obj) {
        int iV = CodedOutputStream.V(i);
        if (fieldType == WireFormat.FieldType.GROUP) {
            iV *= 2;
        }
        return iV + e(fieldType, obj);
    }

    static int e(WireFormat.FieldType fieldType, Object obj) {
        switch (a.f11764b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.k(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.s(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.z(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.Z(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.x(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.q(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.o(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.f(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.u((k0) obj);
            case 10:
                return obj instanceof y ? CodedOutputStream.C((y) obj) : CodedOutputStream.H((k0) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.i((ByteString) obj) : CodedOutputStream.U((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.i((ByteString) obj) : CodedOutputStream.g((byte[]) obj);
            case 13:
                return CodedOutputStream.X(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.M(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.O(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.Q(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.S(((Long) obj).longValue());
            case 18:
                return obj instanceof x.c ? CodedOutputStream.m(((x.c) obj).getNumber()) : CodedOutputStream.m(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(b<?> bVar, Object obj) {
        WireFormat.FieldType fieldTypeJ = bVar.J();
        int number = bVar.getNumber();
        if (!bVar.I()) {
            return d(fieldTypeJ, number, obj);
        }
        int iD = 0;
        if (bVar.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iD += e(fieldTypeJ, it.next());
            }
            return CodedOutputStream.V(number) + iD + CodedOutputStream.K(iD);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iD += d(fieldTypeJ, number, it2.next());
        }
        return iD;
    }

    public static <T extends b<T>> t<T> h() {
        return d;
    }

    private int k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.L() != WireFormat.JavaType.MESSAGE || key.I() || key.isPacked()) ? f(key, value) : value instanceof y ? CodedOutputStream.A(entry.getKey().getNumber(), (y) value) : CodedOutputStream.E(entry.getKey().getNumber(), (k0) value);
    }

    static int m(WireFormat.FieldType fieldType, boolean z) {
        if (z) {
            return 2;
        }
        return fieldType.getWireType();
    }

    private static <T extends b<T>> boolean q(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.L() == WireFormat.JavaType.MESSAGE) {
            if (key.I()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((k0) it.next()).h()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof k0)) {
                    if (value instanceof y) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((k0) value).h()) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean r(WireFormat.FieldType fieldType, Object obj) {
        x.a(obj);
        switch (a.f11763a[fieldType.getJavaType().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof ByteString) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof x.c);
            case 9:
                return (obj instanceof k0) || (obj instanceof y);
            default:
                return false;
        }
    }

    private void v(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof y) {
            value = ((y) value).f();
        }
        if (key.I()) {
            Object objI = i(key);
            if (objI == null) {
                objI = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objI).add(c(it.next()));
            }
            this.f11760a.put(key, objI);
            return;
        }
        if (key.L() != WireFormat.JavaType.MESSAGE) {
            this.f11760a.put(key, c(value));
            return;
        }
        Object objI2 = i(key);
        if (objI2 == null) {
            this.f11760a.put(key, c(value));
        } else {
            this.f11760a.put(key, key.b(((k0) objI2).toBuilder(), (k0) value).build());
        }
    }

    public static <T extends b<T>> t<T> w() {
        return new t<>();
    }

    private void y(WireFormat.FieldType fieldType, Object obj) {
        if (!r(fieldType, obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    static void z(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i, Object obj) throws IOException {
        if (fieldType == WireFormat.FieldType.GROUP) {
            codedOutputStream.y0(i, (k0) obj);
        } else {
            codedOutputStream.U0(i, m(fieldType, false));
            A(codedOutputStream, fieldType, obj);
        }
    }

    public void a(T t, Object obj) {
        List arrayList;
        if (!t.I()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        y(t.J(), obj);
        Object objI = i(t);
        if (objI == null) {
            arrayList = new ArrayList();
            this.f11760a.put(t, arrayList);
        } else {
            arrayList = (List) objI;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t<T> clone() {
        t<T> tVarW = w();
        for (int i = 0; i < this.f11760a.k(); i++) {
            Map.Entry<K, Object> entryJ = this.f11760a.j(i);
            tVarW.x((b) entryJ.getKey(), entryJ.getValue());
        }
        Iterator it = this.f11760a.m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            tVarW.x((b) entry.getKey(), entry.getValue());
        }
        tVarW.f11762c = this.f11762c;
        return tVarW;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return this.f11760a.equals(((t) obj).f11760a);
        }
        return false;
    }

    Iterator<Map.Entry<T, Object>> g() {
        return this.f11762c ? new y.c(this.f11760a.h().iterator()) : this.f11760a.h().iterator();
    }

    public int hashCode() {
        return this.f11760a.hashCode();
    }

    public Object i(T t) {
        Object obj = this.f11760a.get(t);
        return obj instanceof y ? ((y) obj).f() : obj;
    }

    public int j() {
        int iK = 0;
        for (int i = 0; i < this.f11760a.k(); i++) {
            iK += k(this.f11760a.j(i));
        }
        Iterator it = this.f11760a.m().iterator();
        while (it.hasNext()) {
            iK += k((Map.Entry) it.next());
        }
        return iK;
    }

    public int l() {
        int iF = 0;
        for (int i = 0; i < this.f11760a.k(); i++) {
            Map.Entry<K, Object> entryJ = this.f11760a.j(i);
            iF += f((b) entryJ.getKey(), entryJ.getValue());
        }
        Iterator it = this.f11760a.m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    boolean n() {
        return this.f11760a.isEmpty();
    }

    public boolean o() {
        return this.f11761b;
    }

    public boolean p() {
        for (int i = 0; i < this.f11760a.k(); i++) {
            if (!q(this.f11760a.j(i))) {
                return false;
            }
        }
        Iterator it = this.f11760a.m().iterator();
        while (it.hasNext()) {
            if (!q((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> s() {
        return this.f11762c ? new y.c(this.f11760a.entrySet().iterator()) : this.f11760a.entrySet().iterator();
    }

    public void t() {
        if (this.f11761b) {
            return;
        }
        this.f11760a.p();
        this.f11761b = true;
    }

    public void u(t<T> tVar) {
        for (int i = 0; i < tVar.f11760a.k(); i++) {
            v(tVar.f11760a.j(i));
        }
        Iterator it = tVar.f11760a.m().iterator();
        while (it.hasNext()) {
            v((Map.Entry) it.next());
        }
    }

    public void x(T t, Object obj) {
        if (!t.I()) {
            y(t.J(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                y(t.J(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof y) {
            this.f11762c = true;
        }
        this.f11760a.put(t, obj);
    }

    private t(boolean z) {
        this(z0.q(0));
        t();
    }

    private t(z0<T, Object> z0Var) {
        this.f11760a = z0Var;
        t();
    }
}
