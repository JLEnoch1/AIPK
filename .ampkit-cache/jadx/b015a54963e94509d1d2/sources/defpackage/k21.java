package defpackage;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.player.C;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.v0;
import defpackage.pg;
import defpackage.sd3;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class k21 implements ns0 {
    public static final ts0 I = new ts0() { // from class: j21
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return k21.m();
        }
    };
    private static final byte[] J = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final v0 K = new v0.b().g0("application/x-emsg").G();
    private int A;
    private int B;
    private int C;
    private boolean D;
    private ps0 E;
    private cz3[] F;
    private cz3[] G;
    private boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final ty3 f23219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<v0> f23220c;
    private final SparseArray<b> d;
    private final cq2 e;
    private final cq2 f;
    private final cq2 g;
    private final byte[] h;
    private final cq2 i;

    @Nullable
    private final wx3 j;
    private final wp0 k;
    private final cq2 l;
    private final ArrayDeque<pg.a> m;
    private final ArrayDeque<a> n;

    @Nullable
    private final cz3 o;
    private int p;
    private int q;
    private long r;
    private int s;

    @Nullable
    private cq2 t;
    private long u;
    private int v;
    private long w;
    private long x;
    private long y;

    @Nullable
    private b z;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f23221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f23222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23223c;

        public a(long j, boolean z, int i) {
            this.f23221a = j;
            this.f23222b = z;
            this.f23223c = i;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final cz3 f23224a;
        public dz3 d;
        public fg0 e;
        public int f;
        public int g;
        public int h;
        public int i;
        private boolean l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final vy3 f23225b = new vy3();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final cq2 f23226c = new cq2();
        private final cq2 j = new cq2(1);
        private final cq2 k = new cq2();

        public b(cz3 cz3Var, dz3 dz3Var, fg0 fg0Var) {
            this.f23224a = cz3Var;
            this.d = dz3Var;
            this.e = fg0Var;
            j(dz3Var, fg0Var);
        }

        public int c() {
            int i = !this.l ? this.d.g[this.f] : this.f23225b.k[this.f] ? 1 : 0;
            return g() != null ? i | 1073741824 : i;
        }

        public long d() {
            return !this.l ? this.d.f20317c[this.f] : this.f23225b.g[this.h];
        }

        public long e() {
            return !this.l ? this.d.f[this.f] : this.f23225b.c(this.f);
        }

        public int f() {
            return !this.l ? this.d.d[this.f] : this.f23225b.i[this.f];
        }

        @Nullable
        public uy3 g() {
            if (!this.l) {
                return null;
            }
            int i = ((fg0) p54.j(this.f23225b.f27246a)).f20793a;
            uy3 uy3VarA = this.f23225b.n;
            if (uy3VarA == null) {
                uy3VarA = this.d.f20315a.a(i);
            }
            if (uy3VarA == null || !uy3VarA.f26933a) {
                return null;
            }
            return uy3VarA;
        }

        public boolean h() {
            this.f++;
            if (!this.l) {
                return false;
            }
            int i = this.g + 1;
            this.g = i;
            int[] iArr = this.f23225b.h;
            int i2 = this.h;
            if (i != iArr[i2]) {
                return true;
            }
            this.h = i2 + 1;
            this.g = 0;
            return false;
        }

        public int i(int i, int i2) {
            cq2 cq2Var;
            uy3 uy3VarG = g();
            if (uy3VarG == null) {
                return 0;
            }
            int length = uy3VarG.d;
            if (length != 0) {
                cq2Var = this.f23225b.o;
            } else {
                byte[] bArr = (byte[]) p54.j(uy3VarG.e);
                this.k.Q(bArr, bArr.length);
                cq2 cq2Var2 = this.k;
                length = bArr.length;
                cq2Var = cq2Var2;
            }
            boolean zG = this.f23225b.g(this.f);
            boolean z = zG || i2 != 0;
            this.j.e()[0] = (byte) ((z ? 128 : 0) | length);
            this.j.S(0);
            this.f23224a.c(this.j, 1, 1);
            this.f23224a.c(cq2Var, length, 1);
            if (!z) {
                return length + 1;
            }
            if (!zG) {
                this.f23226c.O(8);
                byte[] bArrE = this.f23226c.e();
                bArrE[0] = 0;
                bArrE[1] = 1;
                bArrE[2] = (byte) ((i2 >> 8) & 255);
                bArrE[3] = (byte) (i2 & 255);
                bArrE[4] = (byte) ((i >> 24) & 255);
                bArrE[5] = (byte) ((i >> 16) & 255);
                bArrE[6] = (byte) ((i >> 8) & 255);
                bArrE[7] = (byte) (i & 255);
                this.f23224a.c(this.f23226c, 8, 1);
                return length + 1 + 8;
            }
            cq2 cq2Var3 = this.f23225b.o;
            int iL = cq2Var3.L();
            cq2Var3.T(-2);
            int i3 = (iL * 6) + 2;
            if (i2 != 0) {
                this.f23226c.O(i3);
                byte[] bArrE2 = this.f23226c.e();
                cq2Var3.j(bArrE2, 0, i3);
                int i4 = (((bArrE2[2] & 255) << 8) | (bArrE2[3] & 255)) + i2;
                bArrE2[2] = (byte) ((i4 >> 8) & 255);
                bArrE2[3] = (byte) (i4 & 255);
                cq2Var3 = this.f23226c;
            }
            this.f23224a.c(cq2Var3, i3, 1);
            return length + 1 + i3;
        }

        public void j(dz3 dz3Var, fg0 fg0Var) {
            this.d = dz3Var;
            this.e = fg0Var;
            this.f23224a.d(dz3Var.f20315a.f);
            k();
        }

        public void k() {
            this.f23225b.f();
            this.f = 0;
            this.h = 0;
            this.g = 0;
            this.i = 0;
            this.l = false;
        }

        public void l(long j) {
            int i = this.f;
            while (true) {
                vy3 vy3Var = this.f23225b;
                if (i >= vy3Var.f || vy3Var.c(i) > j) {
                    return;
                }
                if (this.f23225b.k[i]) {
                    this.i = i;
                }
                i++;
            }
        }

        public void m() {
            uy3 uy3VarG = g();
            if (uy3VarG == null) {
                return;
            }
            cq2 cq2Var = this.f23225b.o;
            int i = uy3VarG.d;
            if (i != 0) {
                cq2Var.T(i);
            }
            if (this.f23225b.g(this.f)) {
                cq2Var.T(cq2Var.L() * 6);
            }
        }

        public void n(DrmInitData drmInitData) {
            uy3 uy3VarA = this.d.f20315a.a(((fg0) p54.j(this.f23225b.f27246a)).f20793a);
            this.f23224a.d(this.d.f20315a.f.b().O(drmInitData.c(uy3VarA != null ? uy3VarA.f26934b : null)).G());
        }
    }

    public k21() {
        this(0);
    }

    private static void A(cq2 cq2Var, vy3 vy3Var) throws ParserException {
        z(cq2Var, 0, vy3Var);
    }

    private static Pair<Long, tw> B(cq2 cq2Var, long j) throws ParserException {
        long jK;
        long jK2;
        cq2Var.S(8);
        int iC = pg.c(cq2Var.o());
        cq2Var.T(4);
        long jH = cq2Var.H();
        if (iC == 0) {
            jK = cq2Var.H();
            jK2 = cq2Var.H();
        } else {
            jK = cq2Var.K();
            jK2 = cq2Var.K();
        }
        long j2 = jK;
        long j3 = j + jK2;
        long jR0 = p54.R0(j2, C.MICROS_PER_SECOND, jH);
        cq2Var.T(2);
        int iL = cq2Var.L();
        int[] iArr = new int[iL];
        long[] jArr = new long[iL];
        long[] jArr2 = new long[iL];
        long[] jArr3 = new long[iL];
        long j4 = j2;
        long j5 = jR0;
        int i = 0;
        while (i < iL) {
            int iO = cq2Var.o();
            if ((iO & Integer.MIN_VALUE) != 0) {
                throw ParserException.createForMalformedContainer("Unhandled indirect reference", null);
            }
            long jH2 = cq2Var.H();
            iArr[i] = iO & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = j5;
            long j6 = j4 + jH2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i2 = iL;
            int[] iArr2 = iArr;
            long jR02 = p54.R0(j6, C.MICROS_PER_SECOND, jH);
            jArr4[i] = jR02 - jArr5[i];
            cq2Var.T(4);
            j3 += (long) iArr2[i];
            i++;
            iArr = iArr2;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            iL = i2;
            j4 = j6;
            j5 = jR02;
        }
        return Pair.create(Long.valueOf(jR0), new tw(iArr, jArr, jArr2, jArr3));
    }

    private static long C(cq2 cq2Var) {
        cq2Var.S(8);
        return pg.c(cq2Var.o()) == 1 ? cq2Var.K() : cq2Var.H();
    }

    @Nullable
    private static b D(cq2 cq2Var, SparseArray<b> sparseArray, boolean z) {
        cq2Var.S(8);
        int iB = pg.b(cq2Var.o());
        b bVarValueAt = z ? sparseArray.valueAt(0) : sparseArray.get(cq2Var.o());
        if (bVarValueAt == null) {
            return null;
        }
        if ((iB & 1) != 0) {
            long jK = cq2Var.K();
            vy3 vy3Var = bVarValueAt.f23225b;
            vy3Var.f27248c = jK;
            vy3Var.d = jK;
        }
        fg0 fg0Var = bVarValueAt.e;
        bVarValueAt.f23225b.f27246a = new fg0((iB & 2) != 0 ? cq2Var.o() - 1 : fg0Var.f20793a, (iB & 8) != 0 ? cq2Var.o() : fg0Var.f20794b, (iB & 16) != 0 ? cq2Var.o() : fg0Var.f20795c, (iB & 32) != 0 ? cq2Var.o() : fg0Var.d);
        return bVarValueAt;
    }

    private static void E(pg.a aVar, SparseArray<b> sparseArray, boolean z, int i, byte[] bArr) throws ParserException {
        b bVarD = D(((pg.b) mf.e(aVar.g(1952868452))).f25239b, sparseArray, z);
        if (bVarD == null) {
            return;
        }
        vy3 vy3Var = bVarD.f23225b;
        long j = vy3Var.q;
        boolean z2 = vy3Var.r;
        bVarD.k();
        bVarD.l = true;
        pg.b bVarG = aVar.g(1952867444);
        if (bVarG == null || (i & 2) != 0) {
            vy3Var.q = j;
            vy3Var.r = z2;
        } else {
            vy3Var.q = C(bVarG.f25239b);
            vy3Var.r = true;
        }
        H(aVar, bVarD, i);
        uy3 uy3VarA = bVarD.d.f20315a.a(((fg0) mf.e(vy3Var.f27246a)).f20793a);
        pg.b bVarG2 = aVar.g(1935763834);
        if (bVarG2 != null) {
            x((uy3) mf.e(uy3VarA), bVarG2.f25239b, vy3Var);
        }
        pg.b bVarG3 = aVar.g(1935763823);
        if (bVarG3 != null) {
            w(bVarG3.f25239b, vy3Var);
        }
        pg.b bVarG4 = aVar.g(1936027235);
        if (bVarG4 != null) {
            A(bVarG4.f25239b, vy3Var);
        }
        y(aVar, uy3VarA != null ? uy3VarA.f26934b : null, vy3Var);
        int size = aVar.f25238c.size();
        for (int i2 = 0; i2 < size; i2++) {
            pg.b bVar = aVar.f25238c.get(i2);
            if (bVar.f25236a == 1970628964) {
                I(bVar.f25239b, vy3Var, bArr);
            }
        }
    }

    private static Pair<Integer, fg0> F(cq2 cq2Var) {
        cq2Var.S(12);
        return Pair.create(Integer.valueOf(cq2Var.o()), new fg0(cq2Var.o() - 1, cq2Var.o(), cq2Var.o(), cq2Var.o()));
    }

    private static int G(b bVar, int i, int i2, cq2 cq2Var, int i3) throws ParserException {
        boolean z;
        int iO;
        boolean z2;
        int iO2;
        boolean z3;
        boolean z4;
        boolean z5;
        int iO3;
        b bVar2 = bVar;
        cq2Var.S(8);
        int iB = pg.b(cq2Var.o());
        ty3 ty3Var = bVar2.d.f20315a;
        vy3 vy3Var = bVar2.f23225b;
        fg0 fg0Var = (fg0) p54.j(vy3Var.f27246a);
        vy3Var.h[i] = cq2Var.J();
        long[] jArr = vy3Var.g;
        long j = vy3Var.f27248c;
        jArr[i] = j;
        if ((iB & 1) != 0) {
            jArr[i] = j + ((long) cq2Var.o());
        }
        boolean z6 = (iB & 4) != 0;
        int iO4 = fg0Var.d;
        if (z6) {
            iO4 = cq2Var.o();
        }
        boolean z7 = (iB & 256) != 0;
        boolean z8 = (iB & 512) != 0;
        boolean z9 = (iB & 1024) != 0;
        boolean z10 = (iB & 2048) != 0;
        long j2 = l(ty3Var) ? ((long[]) p54.j(ty3Var.i))[0] : 0L;
        int[] iArr = vy3Var.i;
        long[] jArr2 = vy3Var.j;
        boolean[] zArr = vy3Var.k;
        int i4 = iO4;
        boolean z11 = ty3Var.f26622b == 2 && (i2 & 1) != 0;
        int i5 = i3 + vy3Var.h[i];
        boolean z12 = z11;
        long j3 = ty3Var.f26623c;
        long j4 = vy3Var.q;
        int i6 = i3;
        while (i6 < i5) {
            int iF = f(z7 ? cq2Var.o() : fg0Var.f20794b);
            if (z8) {
                iO = cq2Var.o();
                z = z7;
            } else {
                z = z7;
                iO = fg0Var.f20795c;
            }
            int iF2 = f(iO);
            if (z9) {
                z2 = z6;
                iO2 = cq2Var.o();
            } else if (i6 == 0 && z6) {
                z2 = z6;
                iO2 = i4;
            } else {
                z2 = z6;
                iO2 = fg0Var.d;
            }
            if (z10) {
                z3 = z10;
                z4 = z8;
                z5 = z9;
                iO3 = cq2Var.o();
            } else {
                z3 = z10;
                z4 = z8;
                z5 = z9;
                iO3 = 0;
            }
            long jR0 = p54.R0((((long) iO3) + j4) - j2, C.MICROS_PER_SECOND, j3);
            jArr2[i6] = jR0;
            if (!vy3Var.r) {
                jArr2[i6] = jR0 + bVar2.d.h;
            }
            iArr[i6] = iF2;
            zArr[i6] = ((iO2 >> 16) & 1) == 0 && (!z12 || i6 == 0);
            j4 += (long) iF;
            i6++;
            bVar2 = bVar;
            z7 = z;
            z6 = z2;
            z10 = z3;
            z8 = z4;
            z9 = z5;
        }
        vy3Var.q = j4;
        return i5;
    }

    private static void H(pg.a aVar, b bVar, int i) throws ParserException {
        List<pg.b> list = aVar.f25238c;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            pg.b bVar2 = list.get(i4);
            if (bVar2.f25236a == 1953658222) {
                cq2 cq2Var = bVar2.f25239b;
                cq2Var.S(12);
                int iJ = cq2Var.J();
                if (iJ > 0) {
                    i3 += iJ;
                    i2++;
                }
            }
        }
        bVar.h = 0;
        bVar.g = 0;
        bVar.f = 0;
        bVar.f23225b.e(i2, i3);
        int i5 = 0;
        int iG = 0;
        for (int i6 = 0; i6 < size; i6++) {
            pg.b bVar3 = list.get(i6);
            if (bVar3.f25236a == 1953658222) {
                iG = G(bVar, i5, i, bVar3.f25239b, iG);
                i5++;
            }
        }
    }

    private static void I(cq2 cq2Var, vy3 vy3Var, byte[] bArr) throws ParserException {
        cq2Var.S(8);
        cq2Var.j(bArr, 0, 16);
        if (Arrays.equals(bArr, J)) {
            z(cq2Var, 16, vy3Var);
        }
    }

    private void J(long j) throws ParserException {
        while (!this.m.isEmpty() && this.m.peek().f25237b == j) {
            o(this.m.pop());
        }
        g();
    }

    private boolean K(os0 os0Var) throws IOException {
        if (this.s == 0) {
            if (!os0Var.f(this.l.e(), 0, 8, true)) {
                return false;
            }
            this.s = 8;
            this.l.S(0);
            this.r = this.l.H();
            this.q = this.l.o();
        }
        long j = this.r;
        if (j == 1) {
            os0Var.readFully(this.l.e(), 8, 8);
            this.s += 8;
            this.r = this.l.K();
        } else if (j == 0) {
            long length = os0Var.getLength();
            if (length == -1 && !this.m.isEmpty()) {
                length = this.m.peek().f25237b;
            }
            if (length != -1) {
                this.r = (length - os0Var.getPosition()) + ((long) this.s);
            }
        }
        if (this.r < this.s) {
            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        long position = os0Var.getPosition() - ((long) this.s);
        int i = this.q;
        if ((i == 1836019558 || i == 1835295092) && !this.H) {
            this.E.p(new sd3.b(this.x, position));
            this.H = true;
        }
        if (this.q == 1836019558) {
            int size = this.d.size();
            for (int i2 = 0; i2 < size; i2++) {
                vy3 vy3Var = this.d.valueAt(i2).f23225b;
                vy3Var.f27247b = position;
                vy3Var.d = position;
                vy3Var.f27248c = position;
            }
        }
        int i3 = this.q;
        if (i3 == 1835295092) {
            this.z = null;
            this.u = position + this.r;
            this.p = 2;
            return true;
        }
        if (O(i3)) {
            long position2 = (os0Var.getPosition() + this.r) - 8;
            this.m.push(new pg.a(this.q, position2));
            if (this.r == this.s) {
                J(position2);
            } else {
                g();
            }
        } else if (P(this.q)) {
            if (this.s != 8) {
                throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.r > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
            }
            cq2 cq2Var = new cq2((int) this.r);
            System.arraycopy(this.l.e(), 0, cq2Var.e(), 0, 8);
            this.t = cq2Var;
            this.p = 1;
        } else {
            if (this.r > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.t = null;
            this.p = 1;
        }
        return true;
    }

    private void L(os0 os0Var) throws IOException {
        int i = ((int) this.r) - this.s;
        cq2 cq2Var = this.t;
        if (cq2Var != null) {
            os0Var.readFully(cq2Var.e(), 8, i);
            q(new pg.b(this.q, cq2Var), os0Var.getPosition());
        } else {
            os0Var.m(i);
        }
        J(os0Var.getPosition());
    }

    private void M(os0 os0Var) throws IOException {
        int size = this.d.size();
        long j = LocationRequestCompat.PASSIVE_INTERVAL;
        b bVarValueAt = null;
        for (int i = 0; i < size; i++) {
            vy3 vy3Var = this.d.valueAt(i).f23225b;
            if (vy3Var.p) {
                long j2 = vy3Var.d;
                if (j2 < j) {
                    bVarValueAt = this.d.valueAt(i);
                    j = j2;
                }
            }
        }
        if (bVarValueAt == null) {
            this.p = 3;
            return;
        }
        int position = (int) (j - os0Var.getPosition());
        if (position < 0) {
            throw ParserException.createForMalformedContainer("Offset to encryption data was negative.", null);
        }
        os0Var.m(position);
        bVarValueAt.f23225b.a(os0Var);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean N(os0 os0Var) throws IOException {
        int iE;
        b bVarJ = this.z;
        Throwable th = null;
        if (bVarJ == null) {
            bVarJ = j(this.d);
            if (bVarJ == null) {
                int position = (int) (this.u - os0Var.getPosition());
                if (position < 0) {
                    throw ParserException.createForMalformedContainer("Offset to end of mdat was negative.", null);
                }
                os0Var.m(position);
                g();
                return false;
            }
            int iD = (int) (bVarJ.d() - os0Var.getPosition());
            if (iD < 0) {
                yy1.i("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD = 0;
            }
            os0Var.m(iD);
            this.z = bVarJ;
        }
        int i = 4;
        int i2 = 1;
        if (this.p == 3) {
            int iF = bVarJ.f();
            this.A = iF;
            if (bVarJ.f < bVarJ.i) {
                os0Var.m(iF);
                bVarJ.m();
                if (!bVarJ.h()) {
                    this.z = null;
                }
                this.p = 3;
                return true;
            }
            if (bVarJ.d.f20315a.g == 1) {
                this.A = iF - 8;
                os0Var.m(8);
            }
            if ("audio/ac4".equals(bVarJ.d.f20315a.f.l)) {
                this.B = bVarJ.i(this.A, 7);
                y0.a(this.A, this.i);
                bVarJ.f23224a.a(this.i, 7);
                this.B += 7;
            } else {
                this.B = bVarJ.i(this.A, 0);
            }
            this.A += this.B;
            this.p = 4;
            this.C = 0;
        }
        ty3 ty3Var = bVarJ.d.f20315a;
        cz3 cz3Var = bVarJ.f23224a;
        long jE = bVarJ.e();
        wx3 wx3Var = this.j;
        if (wx3Var != null) {
            jE = wx3Var.a(jE);
        }
        long j = jE;
        if (ty3Var.j == 0) {
            while (true) {
                int i3 = this.B;
                int i4 = this.A;
                if (i3 >= i4) {
                    break;
                }
                this.B += cz3Var.e(os0Var, i4 - i3, false);
            }
        } else {
            byte[] bArrE = this.f.e();
            bArrE[0] = 0;
            bArrE[1] = 0;
            bArrE[2] = 0;
            int i5 = ty3Var.j;
            int i6 = i5 + 1;
            int i7 = 4 - i5;
            while (this.B < this.A) {
                int i8 = this.C;
                if (i8 == 0) {
                    os0Var.readFully(bArrE, i7, i6);
                    this.f.S(0);
                    int iO = this.f.o();
                    if (iO < i2) {
                        throw ParserException.createForMalformedContainer("Invalid NAL length", th);
                    }
                    this.C = iO - 1;
                    this.e.S(0);
                    cz3Var.a(this.e, i);
                    cz3Var.a(this.f, i2);
                    this.D = this.G.length > 0 && jd2.g(ty3Var.f.l, bArrE[i]);
                    this.B += 5;
                    this.A += i7;
                } else {
                    if (this.D) {
                        this.g.O(i8);
                        os0Var.readFully(this.g.e(), 0, this.C);
                        cz3Var.a(this.g, this.C);
                        iE = this.C;
                        int iQ = jd2.q(this.g.e(), this.g.g());
                        this.g.S("video/hevc".equals(ty3Var.f.l) ? 1 : 0);
                        this.g.R(iQ);
                        rv.a(j, this.g, this.G);
                    } else {
                        iE = cz3Var.e(os0Var, i8, false);
                    }
                    this.B += iE;
                    this.C -= iE;
                    th = null;
                    i = 4;
                    i2 = 1;
                }
            }
        }
        int iC = bVarJ.c();
        uy3 uy3VarG = bVarJ.g();
        cz3Var.b(j, iC, this.A, 0, uy3VarG != null ? uy3VarG.f26935c : null);
        t(j);
        if (!bVarJ.h()) {
            this.z = null;
        }
        this.p = 3;
        return true;
    }

    private static boolean O(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227;
    }

    private static boolean P(int i) {
        return i == 1751411826 || i == 1835296868 || i == 1836476516 || i == 1936286840 || i == 1937011556 || i == 1937011827 || i == 1668576371 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1937011571 || i == 1952867444 || i == 1952868452 || i == 1953196132 || i == 1953654136 || i == 1953658222 || i == 1886614376 || i == 1935763834 || i == 1935763823 || i == 1936027235 || i == 1970628964 || i == 1935828848 || i == 1936158820 || i == 1701606260 || i == 1835362404 || i == 1701671783;
    }

    private static int f(int i) throws ParserException {
        if (i >= 0) {
            return i;
        }
        throw ParserException.createForMalformedContainer("Unexpected negative value: " + i, null);
    }

    private void g() {
        this.p = 0;
        this.s = 0;
    }

    private fg0 h(SparseArray<fg0> sparseArray, int i) {
        return sparseArray.size() == 1 ? sparseArray.valueAt(0) : (fg0) mf.e(sparseArray.get(i));
    }

    @Nullable
    private static DrmInitData i(List<pg.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            pg.b bVar = list.get(i);
            if (bVar.f25236a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrE = bVar.f25239b.e();
                UUID uuidF = m23.f(bArrE);
                if (uuidF == null) {
                    yy1.i("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidF, "video/mp4", bArrE));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    @Nullable
    private static b j(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j = LocationRequestCompat.PASSIVE_INTERVAL;
        for (int i = 0; i < size; i++) {
            b bVarValueAt = sparseArray.valueAt(i);
            if ((bVarValueAt.l || bVarValueAt.f != bVarValueAt.d.f20316b) && (!bVarValueAt.l || bVarValueAt.h != bVarValueAt.f23225b.e)) {
                long jD = bVarValueAt.d();
                if (jD < j) {
                    bVar = bVarValueAt;
                    j = jD;
                }
            }
        }
        return bVar;
    }

    private void k() {
        int i;
        cz3[] cz3VarArr = new cz3[2];
        this.F = cz3VarArr;
        cz3 cz3Var = this.o;
        int i2 = 0;
        if (cz3Var != null) {
            cz3VarArr[0] = cz3Var;
            i = 1;
        } else {
            i = 0;
        }
        int i3 = 100;
        if ((this.f23218a & 4) != 0) {
            cz3VarArr[i] = this.E.f(100, 5);
            i3 = 101;
            i++;
        }
        cz3[] cz3VarArr2 = (cz3[]) p54.J0(this.F, i);
        this.F = cz3VarArr2;
        for (cz3 cz3Var2 : cz3VarArr2) {
            cz3Var2.d(K);
        }
        this.G = new cz3[this.f23220c.size()];
        while (i2 < this.G.length) {
            cz3 cz3VarF = this.E.f(i3, 3);
            cz3VarF.d(this.f23220c.get(i2));
            this.G[i2] = cz3VarF;
            i2++;
            i3++;
        }
    }

    private static boolean l(ty3 ty3Var) {
        long[] jArr;
        long[] jArr2 = ty3Var.h;
        if (jArr2 == null || jArr2.length != 1 || (jArr = ty3Var.i) == null) {
            return false;
        }
        long j = jArr2[0];
        return j == 0 || p54.R0(j + jArr[0], C.MICROS_PER_SECOND, ty3Var.d) >= ty3Var.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] m() {
        return new ns0[]{new k21()};
    }

    private void o(pg.a aVar) throws ParserException {
        int i = aVar.f25236a;
        if (i == 1836019574) {
            s(aVar);
        } else if (i == 1836019558) {
            r(aVar);
        } else {
            if (this.m.isEmpty()) {
                return;
            }
            this.m.peek().d(aVar);
        }
    }

    private void p(cq2 cq2Var) {
        long jR0;
        String str;
        long jR02;
        String str2;
        long jH;
        long jA;
        if (this.F.length == 0) {
            return;
        }
        cq2Var.S(8);
        int iC = pg.c(cq2Var.o());
        if (iC == 0) {
            String str3 = (String) mf.e(cq2Var.z());
            String str4 = (String) mf.e(cq2Var.z());
            long jH2 = cq2Var.H();
            jR0 = p54.R0(cq2Var.H(), C.MICROS_PER_SECOND, jH2);
            long j = this.y;
            long j2 = j != -9223372036854775807L ? j + jR0 : -9223372036854775807L;
            str = str3;
            jR02 = p54.R0(cq2Var.H(), 1000L, jH2);
            str2 = str4;
            jH = cq2Var.H();
            jA = j2;
        } else {
            if (iC != 1) {
                yy1.i("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iC);
                return;
            }
            long jH3 = cq2Var.H();
            jA = p54.R0(cq2Var.K(), C.MICROS_PER_SECOND, jH3);
            long jR03 = p54.R0(cq2Var.H(), 1000L, jH3);
            long jH4 = cq2Var.H();
            str = (String) mf.e(cq2Var.z());
            jR02 = jR03;
            jH = jH4;
            str2 = (String) mf.e(cq2Var.z());
            jR0 = -9223372036854775807L;
        }
        byte[] bArr = new byte[cq2Var.a()];
        cq2Var.j(bArr, 0, cq2Var.a());
        cq2 cq2Var2 = new cq2(this.k.a(new EventMessage(str, str2, jR02, jH, bArr)));
        int iA = cq2Var2.a();
        for (cz3 cz3Var : this.F) {
            cq2Var2.S(0);
            cz3Var.a(cq2Var2, iA);
        }
        if (jA == -9223372036854775807L) {
            this.n.addLast(new a(jR0, true, iA));
            this.v += iA;
            return;
        }
        if (!this.n.isEmpty()) {
            this.n.addLast(new a(jA, false, iA));
            this.v += iA;
            return;
        }
        wx3 wx3Var = this.j;
        if (wx3Var != null) {
            jA = wx3Var.a(jA);
        }
        for (cz3 cz3Var2 : this.F) {
            cz3Var2.b(jA, 1, iA, 0, null);
        }
    }

    private void q(pg.b bVar, long j) throws ParserException {
        if (!this.m.isEmpty()) {
            this.m.peek().e(bVar);
            return;
        }
        int i = bVar.f25236a;
        if (i != 1936286840) {
            if (i == 1701671783) {
                p(bVar.f25239b);
            }
        } else {
            Pair<Long, tw> pairB = B(bVar.f25239b, j);
            this.y = ((Long) pairB.first).longValue();
            this.E.p((sd3) pairB.second);
            this.H = true;
        }
    }

    private void r(pg.a aVar) throws ParserException {
        v(aVar, this.d, this.f23219b != null, this.f23218a, this.h);
        DrmInitData drmInitDataI = i(aVar.f25238c);
        if (drmInitDataI != null) {
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                this.d.valueAt(i).n(drmInitDataI);
            }
        }
        if (this.w != -9223372036854775807L) {
            int size2 = this.d.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.d.valueAt(i2).l(this.w);
            }
            this.w = -9223372036854775807L;
        }
    }

    private void s(pg.a aVar) throws ParserException {
        int i = 0;
        mf.h(this.f23219b == null, "Unexpected moov box.");
        DrmInitData drmInitDataI = i(aVar.f25238c);
        pg.a aVar2 = (pg.a) mf.e(aVar.f(1836475768));
        SparseArray<fg0> sparseArray = new SparseArray<>();
        int size = aVar2.f25238c.size();
        long jU = -9223372036854775807L;
        for (int i2 = 0; i2 < size; i2++) {
            pg.b bVar = aVar2.f25238c.get(i2);
            int i3 = bVar.f25236a;
            if (i3 == 1953654136) {
                Pair<Integer, fg0> pairF = F(bVar.f25239b);
                sparseArray.put(((Integer) pairF.first).intValue(), (fg0) pairF.second);
            } else if (i3 == 1835362404) {
                jU = u(bVar.f25239b);
            }
        }
        List<dz3> listA = qg.A(aVar, new o41(), jU, drmInitDataI, (this.f23218a & 16) != 0, false, new o31() { // from class: i21
            @Override // defpackage.o31
            public final Object apply(Object obj) {
                return this.f22073a.n((ty3) obj);
            }
        });
        int size2 = listA.size();
        if (this.d.size() != 0) {
            mf.g(this.d.size() == size2);
            while (i < size2) {
                dz3 dz3Var = listA.get(i);
                ty3 ty3Var = dz3Var.f20315a;
                this.d.get(ty3Var.f26621a).j(dz3Var, h(sparseArray, ty3Var.f26621a));
                i++;
            }
            return;
        }
        while (i < size2) {
            dz3 dz3Var2 = listA.get(i);
            ty3 ty3Var2 = dz3Var2.f20315a;
            this.d.put(ty3Var2.f26621a, new b(this.E.f(i, ty3Var2.f26622b), dz3Var2, h(sparseArray, ty3Var2.f26621a)));
            this.x = Math.max(this.x, ty3Var2.e);
            i++;
        }
        this.E.s();
    }

    private void t(long j) {
        while (!this.n.isEmpty()) {
            a aVarRemoveFirst = this.n.removeFirst();
            this.v -= aVarRemoveFirst.f23223c;
            long jA = aVarRemoveFirst.f23221a;
            if (aVarRemoveFirst.f23222b) {
                jA += j;
            }
            wx3 wx3Var = this.j;
            if (wx3Var != null) {
                jA = wx3Var.a(jA);
            }
            for (cz3 cz3Var : this.F) {
                cz3Var.b(jA, 1, aVarRemoveFirst.f23223c, this.v, null);
            }
        }
    }

    private static long u(cq2 cq2Var) {
        cq2Var.S(8);
        return pg.c(cq2Var.o()) == 0 ? cq2Var.H() : cq2Var.K();
    }

    private static void v(pg.a aVar, SparseArray<b> sparseArray, boolean z, int i, byte[] bArr) throws ParserException {
        int size = aVar.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            pg.a aVar2 = aVar.d.get(i2);
            if (aVar2.f25236a == 1953653094) {
                E(aVar2, sparseArray, z, i, bArr);
            }
        }
    }

    private static void w(cq2 cq2Var, vy3 vy3Var) throws ParserException {
        cq2Var.S(8);
        int iO = cq2Var.o();
        if ((pg.b(iO) & 1) == 1) {
            cq2Var.T(8);
        }
        int iJ = cq2Var.J();
        if (iJ == 1) {
            vy3Var.d += pg.c(iO) == 0 ? cq2Var.H() : cq2Var.K();
        } else {
            throw ParserException.createForMalformedContainer("Unexpected saio entry count: " + iJ, null);
        }
    }

    private static void x(uy3 uy3Var, cq2 cq2Var, vy3 vy3Var) throws ParserException {
        int i;
        int i2 = uy3Var.d;
        cq2Var.S(8);
        if ((pg.b(cq2Var.o()) & 1) == 1) {
            cq2Var.T(8);
        }
        int iF = cq2Var.F();
        int iJ = cq2Var.J();
        if (iJ > vy3Var.f) {
            throw ParserException.createForMalformedContainer("Saiz sample count " + iJ + " is greater than fragment sample count" + vy3Var.f, null);
        }
        if (iF == 0) {
            boolean[] zArr = vy3Var.m;
            i = 0;
            for (int i3 = 0; i3 < iJ; i3++) {
                int iF2 = cq2Var.F();
                i += iF2;
                zArr[i3] = iF2 > i2;
            }
        } else {
            i = (iF * iJ) + 0;
            Arrays.fill(vy3Var.m, 0, iJ, iF > i2);
        }
        Arrays.fill(vy3Var.m, iJ, vy3Var.f, false);
        if (i > 0) {
            vy3Var.d(i);
        }
    }

    private static void y(pg.a aVar, @Nullable String str, vy3 vy3Var) throws ParserException {
        byte[] bArr = null;
        cq2 cq2Var = null;
        cq2 cq2Var2 = null;
        for (int i = 0; i < aVar.f25238c.size(); i++) {
            pg.b bVar = aVar.f25238c.get(i);
            cq2 cq2Var3 = bVar.f25239b;
            int i2 = bVar.f25236a;
            if (i2 == 1935828848) {
                cq2Var3.S(12);
                if (cq2Var3.o() == 1936025959) {
                    cq2Var = cq2Var3;
                }
            } else if (i2 == 1936158820) {
                cq2Var3.S(12);
                if (cq2Var3.o() == 1936025959) {
                    cq2Var2 = cq2Var3;
                }
            }
        }
        if (cq2Var == null || cq2Var2 == null) {
            return;
        }
        cq2Var.S(8);
        int iC = pg.c(cq2Var.o());
        cq2Var.T(4);
        if (iC == 1) {
            cq2Var.T(4);
        }
        if (cq2Var.o() != 1) {
            throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
        }
        cq2Var2.S(8);
        int iC2 = pg.c(cq2Var2.o());
        cq2Var2.T(4);
        if (iC2 == 1) {
            if (cq2Var2.H() == 0) {
                throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
            }
        } else if (iC2 >= 2) {
            cq2Var2.T(4);
        }
        if (cq2Var2.H() != 1) {
            throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
        }
        cq2Var2.T(1);
        int iF = cq2Var2.F();
        int i3 = (iF & MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA) >> 4;
        int i4 = iF & 15;
        boolean z = cq2Var2.F() == 1;
        if (z) {
            int iF2 = cq2Var2.F();
            byte[] bArr2 = new byte[16];
            cq2Var2.j(bArr2, 0, 16);
            if (iF2 == 0) {
                int iF3 = cq2Var2.F();
                bArr = new byte[iF3];
                cq2Var2.j(bArr, 0, iF3);
            }
            vy3Var.l = true;
            vy3Var.n = new uy3(z, str, iF2, bArr2, i3, i4, bArr);
        }
    }

    private static void z(cq2 cq2Var, int i, vy3 vy3Var) throws ParserException {
        cq2Var.S(i + 8);
        int iB = pg.b(cq2Var.o());
        if ((iB & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iB & 2) != 0;
        int iJ = cq2Var.J();
        if (iJ == 0) {
            Arrays.fill(vy3Var.m, 0, vy3Var.f, false);
            return;
        }
        if (iJ == vy3Var.f) {
            Arrays.fill(vy3Var.m, 0, iJ, z);
            vy3Var.d(cq2Var.a());
            vy3Var.b(cq2Var);
        } else {
            throw ParserException.createForMalformedContainer("Senc sample count " + iJ + " is different from fragment sample count" + vy3Var.f, null);
        }
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            this.d.valueAt(i).k();
        }
        this.n.clear();
        this.v = 0;
        this.w = j2;
        this.m.clear();
        g();
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.E = ps0Var;
        g();
        k();
        ty3 ty3Var = this.f23219b;
        if (ty3Var != null) {
            this.d.put(0, new b(ps0Var.f(0, ty3Var.f26622b), new dz3(this.f23219b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new fg0(0, 0, 0, 0)));
            this.E.s();
        }
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        while (true) {
            int i = this.p;
            if (i != 0) {
                if (i == 1) {
                    L(os0Var);
                } else if (i == 2) {
                    M(os0Var);
                } else if (N(os0Var)) {
                    return 0;
                }
            } else if (!K(os0Var)) {
                return -1;
            }
        }
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        return vm3.b(os0Var);
    }

    @Nullable
    protected ty3 n(@Nullable ty3 ty3Var) {
        return ty3Var;
    }

    @Override // defpackage.ns0
    public void release() {
    }

    public k21(int i) {
        this(i, null);
    }

    public k21(int i, @Nullable wx3 wx3Var) {
        this(i, wx3Var, null, Collections.emptyList());
    }

    public k21(int i, @Nullable wx3 wx3Var, @Nullable ty3 ty3Var) {
        this(i, wx3Var, ty3Var, Collections.emptyList());
    }

    public k21(int i, @Nullable wx3 wx3Var, @Nullable ty3 ty3Var, List<v0> list) {
        this(i, wx3Var, ty3Var, list, null);
    }

    public k21(int i, @Nullable wx3 wx3Var, @Nullable ty3 ty3Var, List<v0> list, @Nullable cz3 cz3Var) {
        this.f23218a = i;
        this.j = wx3Var;
        this.f23219b = ty3Var;
        this.f23220c = Collections.unmodifiableList(list);
        this.o = cz3Var;
        this.k = new wp0();
        this.l = new cq2(16);
        this.e = new cq2(jd2.f23021a);
        this.f = new cq2(5);
        this.g = new cq2();
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new cq2(bArr);
        this.m = new ArrayDeque<>();
        this.n = new ArrayDeque<>();
        this.d = new SparseArray<>();
        this.x = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.E = ps0.d0;
        this.F = new cz3[0];
        this.G = new cz3[0];
    }
}
