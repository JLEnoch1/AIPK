package com.google.protobuf;

import com.google.protobuf.Writer;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d1 {
    private static final d1 f = new d1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f11700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f11701c;
    private int d;
    private boolean e;

    private d1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b() {
        int i = this.f11699a;
        int[] iArr = this.f11700b;
        if (i == iArr.length) {
            int i2 = i + (i < 4 ? 8 : i >> 1);
            this.f11700b = Arrays.copyOf(iArr, i2);
            this.f11701c = Arrays.copyOf(this.f11701c, i2);
        }
    }

    private static boolean c(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static boolean d(Object[] objArr, Object[] objArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    public static d1 e() {
        return f;
    }

    private static int h(int[] iArr, int i) {
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + iArr[i3];
        }
        return i2;
    }

    private static int i(Object[] objArr, int i) {
        int iHashCode = 17;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + objArr[i2].hashCode();
        }
        return iHashCode;
    }

    static d1 k(d1 d1Var, d1 d1Var2) {
        int i = d1Var.f11699a + d1Var2.f11699a;
        int[] iArrCopyOf = Arrays.copyOf(d1Var.f11700b, i);
        System.arraycopy(d1Var2.f11700b, 0, iArrCopyOf, d1Var.f11699a, d1Var2.f11699a);
        Object[] objArrCopyOf = Arrays.copyOf(d1Var.f11701c, i);
        System.arraycopy(d1Var2.f11701c, 0, objArrCopyOf, d1Var.f11699a, d1Var2.f11699a);
        return new d1(i, iArrCopyOf, objArrCopyOf, true);
    }

    static d1 l() {
        return new d1();
    }

    private static void p(int i, Object obj, Writer writer) throws IOException {
        int iA = WireFormat.a(i);
        int iB = WireFormat.b(i);
        if (iB == 0) {
            writer.z(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            writer.x(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            writer.j(iA, (ByteString) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
            }
            writer.d(iA, ((Integer) obj).intValue());
        } else if (writer.y() == Writer.FieldOrder.ASCENDING) {
            writer.C(iA);
            ((d1) obj).q(writer);
            writer.I(iA);
        } else {
            writer.I(iA);
            ((d1) obj).q(writer);
            writer.C(iA);
        }
    }

    void a() {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        int i = this.f11699a;
        return i == d1Var.f11699a && c(this.f11700b, d1Var.f11700b, i) && d(this.f11701c, d1Var.f11701c, this.f11699a);
    }

    public int f() {
        int iY;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f11699a; i3++) {
            int i4 = this.f11700b[i3];
            int iA = WireFormat.a(i4);
            int iB = WireFormat.b(i4);
            if (iB == 0) {
                iY = CodedOutputStream.Y(iA, ((Long) this.f11701c[i3]).longValue());
            } else if (iB == 1) {
                iY = CodedOutputStream.p(iA, ((Long) this.f11701c[i3]).longValue());
            } else if (iB == 2) {
                iY = CodedOutputStream.h(iA, (ByteString) this.f11701c[i3]);
            } else if (iB == 3) {
                iY = (CodedOutputStream.V(iA) * 2) + ((d1) this.f11701c[i3]).f();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
                }
                iY = CodedOutputStream.n(iA, ((Integer) this.f11701c[i3]).intValue());
            }
            i2 += iY;
        }
        this.d = i2;
        return i2;
    }

    public int g() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iJ = 0;
        for (int i2 = 0; i2 < this.f11699a; i2++) {
            iJ += CodedOutputStream.J(WireFormat.a(this.f11700b[i2]), (ByteString) this.f11701c[i2]);
        }
        this.d = iJ;
        return iJ;
    }

    public int hashCode() {
        int i = this.f11699a;
        return ((((527 + i) * 31) + h(this.f11700b, i)) * 31) + i(this.f11701c, this.f11699a);
    }

    public void j() {
        this.e = false;
    }

    final void m(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f11699a; i2++) {
            l0.c(sb, i, String.valueOf(WireFormat.a(this.f11700b[i2])), this.f11701c[i2]);
        }
    }

    void n(int i, Object obj) {
        a();
        b();
        int[] iArr = this.f11700b;
        int i2 = this.f11699a;
        iArr[i2] = i;
        this.f11701c[i2] = obj;
        this.f11699a = i2 + 1;
    }

    void o(Writer writer) throws IOException {
        if (writer.y() == Writer.FieldOrder.DESCENDING) {
            for (int i = this.f11699a - 1; i >= 0; i--) {
                writer.c(WireFormat.a(this.f11700b[i]), this.f11701c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.f11699a; i2++) {
            writer.c(WireFormat.a(this.f11700b[i2]), this.f11701c[i2]);
        }
    }

    public void q(Writer writer) throws IOException {
        if (this.f11699a == 0) {
            return;
        }
        if (writer.y() == Writer.FieldOrder.ASCENDING) {
            for (int i = 0; i < this.f11699a; i++) {
                p(this.f11700b[i], this.f11701c[i], writer);
            }
            return;
        }
        for (int i2 = this.f11699a - 1; i2 >= 0; i2--) {
            p(this.f11700b[i2], this.f11701c[i2], writer);
        }
    }

    private d1(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.f11699a = i;
        this.f11700b = iArr;
        this.f11701c = objArr;
        this.e = z;
    }
}
