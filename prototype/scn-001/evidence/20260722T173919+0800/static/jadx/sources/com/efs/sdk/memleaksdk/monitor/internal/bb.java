package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.ap;
import com.efs.sdk.memleaksdk.monitor.internal.ba;
import com.efs.sdk.memleaksdk.monitor.internal.cb;
import com.netease.nimlib.sdk.ResponseCode;
import defpackage.hw;
import defpackage.iy0;
import defpackage.k14;
import defpackage.ok0;
import defpackage.pn1;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class bb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8593c = new a(0);
    private static final int f;
    private static final int g;
    private static final int h;
    private static final int i;
    private static final int j;
    private static final int k;
    private static final int l;
    private static final int m;
    private static final int n;
    private static final int o;
    private static final int p;
    private static final int q;
    private static final int r;
    private static final int s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f8594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int[] f8595b;
    private final int d;
    private final n e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }
    }

    static {
        br brVar = br.BOOLEAN;
        f = brVar.j;
        br brVar2 = br.CHAR;
        g = brVar2.j;
        br brVar3 = br.BYTE;
        h = brVar3.j;
        br brVar4 = br.SHORT;
        i = brVar4.j;
        br brVar5 = br.INT;
        j = brVar5.j;
        br brVar6 = br.LONG;
        k = brVar6.j;
        l = brVar.i;
        m = brVar2.i;
        n = br.FLOAT.i;
        o = br.DOUBLE.i;
        p = brVar3.i;
        q = brVar4.i;
        r = brVar5.i;
        s = brVar6.i;
    }

    public bb(ax axVar, n nVar) {
        pn1.f(axVar, "header");
        pn1.f(nVar, "source");
        this.e = nVar;
        int i2 = axVar.f8537c;
        this.d = i2;
        Map mapO = b0.o(br.m, k14.a(2, Integer.valueOf(i2)));
        Object objG = kotlin.collections.v.G(mapO.keySet());
        pn1.c(objG);
        int iIntValue = ((Number) objG).intValue() + 1;
        int[] iArr = new int[iIntValue];
        for (int i3 = 0; i3 < iIntValue; i3++) {
            Integer num = (Integer) mapO.get(Integer.valueOf(i3));
            iArr[i3] = num != null ? num.intValue() : 0;
        }
        this.f8595b = iArr;
    }

    public final void A() throws IOException {
        a(this.d + j);
        int iG = G();
        int i2 = this.d;
        a(i2 + (iG * i2));
    }

    public final void B() throws IOException {
        a(this.d + j);
        a(G() * this.f8595b[E()]);
    }

    public final void C() throws IOException {
        int i2 = this.d;
        a(i2 + i2);
    }

    public final long D() {
        return ((long) G()) & KeyboardMap.kValueMask;
    }

    public final int E() {
        return I() & 255;
    }

    public final short F() {
        this.f8594a += (long) i;
        return this.e.d();
    }

    public final int G() {
        this.f8594a += (long) j;
        return this.e.e();
    }

    public final long H() {
        this.f8594a += (long) k;
        return this.e.f();
    }

    public final byte I() {
        this.f8594a += (long) h;
        return this.e.c();
    }

    public final boolean J() {
        this.f8594a += (long) f;
        return this.e.c() != 0;
    }

    public final char K() {
        return a(g, hw.d).charAt(0);
    }

    public final float L() {
        iy0 iy0Var = iy0.f22900a;
        return Float.intBitsToFloat(G());
    }

    public final double M() {
        ok0 ok0Var = ok0.f24857a;
        return Double.longBitsToDouble(H());
    }

    public final long N() {
        int I;
        int i2 = this.d;
        if (i2 == 1) {
            I = I();
        } else if (i2 == 2) {
            I = F();
        } else {
            if (i2 != 4) {
                if (i2 == 8) {
                    return H();
                }
                throw new IllegalArgumentException("ID Length must be 1, 2, 4, or 8");
            }
            I = G();
        }
        return I;
    }

    public final int O() {
        return F() & ResponseCode.RES_UNKNOWN;
    }

    public final ap.n a() {
        return new ap.n(N());
    }

    public final ap.e b() {
        return new ap.e(N(), N());
    }

    public final ap.f c() {
        return new ap.f(N(), G(), G());
    }

    public final ap.d d() {
        return new ap.d(N(), G(), G());
    }

    public final ap.i e() {
        return new ap.i(N(), G());
    }

    public final ap.k f() {
        return new ap.k(N());
    }

    public final ap.l g() {
        return new ap.l(N(), G());
    }

    public final ap.h h() {
        return new ap.h(N());
    }

    public final ap.m i() {
        return new ap.m(N(), G(), G());
    }

    public final ap.c j() {
        return new ap.c(N());
    }

    public final ap.b k() {
        return new ap.b(N());
    }

    public final ap.a l() {
        return new ap.a(N());
    }

    public final ap.j m() {
        return new ap.j(N());
    }

    public final ap.p n() {
        return new ap.p(N());
    }

    public final ap.g o() {
        return new ap.g(N(), G(), G());
    }

    public final ap.o p() {
        return new ap.o(N());
    }

    public final ba.a.AbstractC0394a.b q() {
        return new ba.a.AbstractC0394a.b(N(), G(), N(), k(G()));
    }

    public final ba.a.AbstractC0394a.C0395a r() throws IOException {
        bb bbVar = this;
        long jN = N();
        int iG = G();
        long jN2 = N();
        long jN3 = N();
        long jN4 = N();
        long jN5 = N();
        N();
        N();
        int iG2 = G();
        int iO = O();
        for (int i2 = 0; i2 < iO; i2++) {
            bbVar.a(i);
            bbVar.a(bbVar.f8595b[E()]);
        }
        int iO2 = O();
        ArrayList arrayList = new ArrayList(iO2);
        int i3 = 0;
        while (i3 < iO2) {
            long j2 = jN5;
            long jN6 = N();
            int i4 = iO2;
            int iE = E();
            arrayList.add(new ba.a.AbstractC0394a.C0395a.b(jN6, iE, bbVar.b(iE)));
            i3++;
            bbVar = this;
            jN5 = j2;
            iO2 = i4;
            iG2 = iG2;
        }
        long j3 = jN5;
        int i5 = iG2;
        int iO3 = O();
        ArrayList arrayList2 = new ArrayList(iO3);
        int i6 = 0;
        while (i6 < iO3) {
            arrayList2.add(new ba.a.AbstractC0394a.C0395a.C0396a(N(), E()));
            i6++;
            iO3 = iO3;
        }
        return new ba.a.AbstractC0394a.C0395a(jN, iG, jN2, jN3, jN4, j3, i5, arrayList, arrayList2);
    }

    public final ba.a.AbstractC0394a.d s() {
        long jN = N();
        int iG = G();
        int iG2 = G();
        int iE = E();
        if (iE == l) {
            return new ba.a.AbstractC0394a.d.C0397a(jN, iG, d(iG2));
        }
        if (iE == m) {
            return new ba.a.AbstractC0394a.d.c(jN, iG, e(iG2));
        }
        if (iE == n) {
            return new ba.a.AbstractC0394a.d.e(jN, iG, f(iG2));
        }
        if (iE == o) {
            return new ba.a.AbstractC0394a.d.C0398d(jN, iG, g(iG2));
        }
        if (iE == p) {
            return new ba.a.AbstractC0394a.d.b(jN, iG, k(iG2));
        }
        if (iE == q) {
            return new ba.a.AbstractC0394a.d.h(jN, iG, h(iG2));
        }
        if (iE == r) {
            return new ba.a.AbstractC0394a.d.f(jN, iG, i(iG2));
        }
        if (iE == s) {
            return new ba.a.AbstractC0394a.d.g(jN, iG, j(iG2));
        }
        throw new IllegalStateException("Unexpected type " + iE);
    }

    public final ba.a.AbstractC0394a.c t() {
        return new ba.a.AbstractC0394a.c(N(), G(), N(), c(G()));
    }

    public final void u() throws IOException {
        a((j * 2) + (this.d * 7));
        v();
    }

    public final void v() throws IOException {
        int iO = O();
        for (int i2 = 0; i2 < iO; i2++) {
            a(br.SHORT.j);
            a(this.f8595b[E()]);
        }
    }

    public final void w() throws IOException {
        int iO = O();
        for (int i2 = 0; i2 < iO; i2++) {
            a(this.d);
            int iE = E();
            a(iE == 2 ? this.d : ((Number) b0.i(br.m, Integer.valueOf(iE))).intValue());
        }
    }

    public final void x() throws IOException {
        a((this.d + 1) * O());
    }

    public final void y() throws IOException {
        int i2 = this.d;
        a(j + i2 + i2);
        a(G());
    }

    public final void z() throws IOException {
        int i2 = this.d;
        int i3 = j;
        a(i2 + i3 + i2 + i2 + i2 + i2 + i2 + i2 + i3);
        int iO = O();
        for (int i4 = 0; i4 < iO; i4++) {
            a(i);
            a(this.f8595b[E()]);
        }
        int iO2 = O();
        for (int i5 = 0; i5 < iO2; i5++) {
            a(this.d);
            a(this.f8595b[E()]);
        }
        a(O() * (this.d + h));
    }

    public final void a(int i2) throws IOException {
        long j2 = i2;
        this.f8594a += j2;
        this.e.c(j2);
    }

    public final float[] f(int i2) {
        float[] fArr = new float[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            fArr[i3] = L();
        }
        return fArr;
    }

    public final double[] g(int i2) {
        double[] dArr = new double[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            dArr[i3] = M();
        }
        return dArr;
    }

    public final short[] h(int i2) {
        short[] sArr = new short[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            sArr[i3] = F();
        }
        return sArr;
    }

    public final long[] j(int i2) {
        long[] jArr = new long[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            jArr[i3] = H();
        }
        return jArr;
    }

    public final byte[] k(int i2) throws IOException {
        long j2 = i2;
        this.f8594a += j2;
        byte[] bArrB = this.e.b(j2);
        pn1.e(bArrB, "source.readByteArray(byteCount.toLong())");
        return bArrB;
    }

    public final void a(long j2) throws IOException {
        this.f8594a += j2;
        this.e.c(j2);
    }

    public final cb b(int i2) {
        if (i2 == 2) {
            return new cb.i(N());
        }
        if (i2 == l) {
            return new cb.a(J());
        }
        if (i2 == m) {
            return new cb.c(K());
        }
        if (i2 == n) {
            return new cb.f(L());
        }
        if (i2 == o) {
            return new cb.e(M());
        }
        if (i2 == p) {
            return new cb.b(I());
        }
        if (i2 == q) {
            return new cb.j(F());
        }
        if (i2 == r) {
            return new cb.g(G());
        }
        if (i2 == s) {
            return new cb.h(H());
        }
        throw new IllegalStateException("Unknown type " + i2);
    }

    public final char[] e(int i2) {
        char[] cArr = new char[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            cArr[i3] = K();
        }
        return cArr;
    }

    public final String a(int i2, Charset charset) throws IOException {
        pn1.f(charset, "charset");
        long j2 = i2;
        this.f8594a += j2;
        String strA = this.e.a(j2, charset);
        pn1.e(strA, "source.readString(byteCount.toLong(), charset)");
        return strA;
    }

    public final long[] c(int i2) {
        long[] jArr = new long[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            jArr[i3] = N();
        }
        return jArr;
    }

    public final boolean[] d(int i2) {
        boolean[] zArr = new boolean[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            zArr[i3] = I() != 0;
        }
        return zArr;
    }

    public final int[] i(int i2) {
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = G();
        }
        return iArr;
    }

    public final String b(long j2) throws IOException {
        this.f8594a += j2;
        String strA = this.e.a(j2);
        pn1.e(strA, "source.readUtf8(byteCount)");
        return strA;
    }
}
