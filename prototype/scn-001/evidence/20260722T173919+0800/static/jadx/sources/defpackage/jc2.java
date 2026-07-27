package defpackage;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.v0;
import defpackage.pg;
import defpackage.sd3;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class jc2 implements ns0, sd3 {
    public static final ts0 y = new ts0() { // from class: hc2
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return jc2.s();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f23003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f23004c;
    private final cq2 d;
    private final cq2 e;
    private final ArrayDeque<pg.a> f;
    private final wd3 g;
    private final List<Metadata.Entry> h;
    private int i;
    private int j;
    private long k;
    private int l;

    @Nullable
    private cq2 m;
    private int n;
    private int o;
    private int p;
    private int q;
    private ps0 r;
    private a[] s;
    private long[][] t;
    private int u;
    private long v;
    private int w;

    @Nullable
    private MotionPhotoMetadata x;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ty3 f23005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final dz3 f23006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final cz3 f23007c;

        @Nullable
        public final w04 d;
        public int e;

        public a(ty3 ty3Var, dz3 dz3Var, cz3 cz3Var) {
            this.f23005a = ty3Var;
            this.f23006b = dz3Var;
            this.f23007c = cz3Var;
            this.d = "audio/true-hd".equals(ty3Var.f.l) ? new w04() : null;
        }
    }

    public jc2() {
        this(0);
    }

    private boolean A(os0 os0Var) throws IOException {
        pg.a aVarPeek;
        if (this.l == 0) {
            if (!os0Var.f(this.e.e(), 0, 8, true)) {
                w();
                return false;
            }
            this.l = 8;
            this.e.S(0);
            this.k = this.e.H();
            this.j = this.e.o();
        }
        long j = this.k;
        if (j == 1) {
            os0Var.readFully(this.e.e(), 8, 8);
            this.l += 8;
            this.k = this.e.K();
        } else if (j == 0) {
            long length = os0Var.getLength();
            if (length == -1 && (aVarPeek = this.f.peek()) != null) {
                length = aVarPeek.f25237b;
            }
            if (length != -1) {
                this.k = (length - os0Var.getPosition()) + ((long) this.l);
            }
        }
        if (this.k < this.l) {
            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        if (E(this.j)) {
            long position = os0Var.getPosition();
            long j2 = this.k;
            int i = this.l;
            long j3 = (position + j2) - ((long) i);
            if (j2 != i && this.j == 1835365473) {
                u(os0Var);
            }
            this.f.push(new pg.a(this.j, j3));
            if (this.k == this.l) {
                v(j3);
            } else {
                n();
            }
        } else if (F(this.j)) {
            mf.g(this.l == 8);
            mf.g(this.k <= 2147483647L);
            cq2 cq2Var = new cq2((int) this.k);
            System.arraycopy(this.e.e(), 0, cq2Var.e(), 0, 8);
            this.m = cq2Var;
            this.i = 1;
        } else {
            z(os0Var.getPosition() - ((long) this.l));
            this.m = null;
            this.i = 1;
        }
        return true;
    }

    private boolean B(os0 os0Var, my2 my2Var) throws IOException {
        boolean z;
        long j = this.k - ((long) this.l);
        long position = os0Var.getPosition() + j;
        cq2 cq2Var = this.m;
        if (cq2Var != null) {
            os0Var.readFully(cq2Var.e(), this.l, (int) j);
            if (this.j == 1718909296) {
                this.w = x(cq2Var);
            } else if (!this.f.isEmpty()) {
                this.f.peek().e(new pg.b(this.j, cq2Var));
            }
        } else {
            if (j >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                my2Var.f24436a = os0Var.getPosition() + j;
                z = true;
                v(position);
                return (z || this.i == 2) ? false : true;
            }
            os0Var.m((int) j);
        }
        z = false;
        v(position);
        if (z) {
        }
    }

    private int C(os0 os0Var, my2 my2Var) throws IOException {
        int i;
        my2 my2Var2;
        long position = os0Var.getPosition();
        if (this.n == -1) {
            int iQ = q(position);
            this.n = iQ;
            if (iQ == -1) {
                return -1;
            }
        }
        a aVar = this.s[this.n];
        cz3 cz3Var = aVar.f23007c;
        int i2 = aVar.e;
        dz3 dz3Var = aVar.f23006b;
        long j = dz3Var.f20317c[i2];
        int i3 = dz3Var.d[i2];
        w04 w04Var = aVar.d;
        long j2 = (j - position) + ((long) this.o);
        if (j2 < 0) {
            i = 1;
            my2Var2 = my2Var;
        } else {
            if (j2 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                if (aVar.f23005a.g == 1) {
                    j2 += 8;
                    i3 -= 8;
                }
                os0Var.m((int) j2);
                ty3 ty3Var = aVar.f23005a;
                if (ty3Var.j == 0) {
                    if ("audio/ac4".equals(ty3Var.f.l)) {
                        if (this.p == 0) {
                            y0.a(i3, this.d);
                            cz3Var.a(this.d, 7);
                            this.p += 7;
                        }
                        i3 += 7;
                    } else if (w04Var != null) {
                        w04Var.d(os0Var);
                    }
                    while (true) {
                        int i4 = this.p;
                        if (i4 >= i3) {
                            break;
                        }
                        int iE = cz3Var.e(os0Var, i3 - i4, false);
                        this.o += iE;
                        this.p += iE;
                        this.q -= iE;
                    }
                } else {
                    byte[] bArrE = this.f23004c.e();
                    bArrE[0] = 0;
                    bArrE[1] = 0;
                    bArrE[2] = 0;
                    int i5 = aVar.f23005a.j;
                    int i6 = 4 - i5;
                    while (this.p < i3) {
                        int i7 = this.q;
                        if (i7 == 0) {
                            os0Var.readFully(bArrE, i6, i5);
                            this.o += i5;
                            this.f23004c.S(0);
                            int iO = this.f23004c.o();
                            if (iO < 0) {
                                throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                            }
                            this.q = iO;
                            this.f23003b.S(0);
                            cz3Var.a(this.f23003b, 4);
                            this.p += 4;
                            i3 += i6;
                        } else {
                            int iE2 = cz3Var.e(os0Var, i7, false);
                            this.o += iE2;
                            this.p += iE2;
                            this.q -= iE2;
                        }
                    }
                }
                int i8 = i3;
                dz3 dz3Var2 = aVar.f23006b;
                long j3 = dz3Var2.f[i2];
                int i9 = dz3Var2.g[i2];
                if (w04Var != null) {
                    w04Var.c(cz3Var, j3, i9, i8, 0, null);
                    if (i2 + 1 == aVar.f23006b.f20316b) {
                        w04Var.a(cz3Var, null);
                    }
                } else {
                    cz3Var.b(j3, i9, i8, 0, null);
                }
                aVar.e++;
                this.n = -1;
                this.o = 0;
                this.p = 0;
                this.q = 0;
                return 0;
            }
            my2Var2 = my2Var;
            i = 1;
        }
        my2Var2.f24436a = j;
        return i;
    }

    private int D(os0 os0Var, my2 my2Var) throws IOException {
        int iC = this.g.c(os0Var, my2Var, this.h);
        if (iC == 1 && my2Var.f24436a == 0) {
            n();
        }
        return iC;
    }

    private static boolean E(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473;
    }

    private static boolean F(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    private void G(a aVar, long j) {
        dz3 dz3Var = aVar.f23006b;
        int iA = dz3Var.a(j);
        if (iA == -1) {
            iA = dz3Var.b(j);
        }
        aVar.e = iA;
    }

    private static int l(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] m(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            jArr[i] = new long[aVarArr[i].f23006b.f20316b];
            jArr2[i] = aVarArr[i].f23006b.f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < aVarArr.length) {
            long j2 = LocationRequestCompat.PASSIVE_INTERVAL;
            int i3 = -1;
            for (int i4 = 0; i4 < aVarArr.length; i4++) {
                if (!zArr[i4]) {
                    long j3 = jArr2[i4];
                    if (j3 <= j2) {
                        i3 = i4;
                        j2 = j3;
                    }
                }
            }
            int i5 = iArr[i3];
            long[] jArr3 = jArr[i3];
            jArr3[i5] = j;
            dz3 dz3Var = aVarArr[i3].f23006b;
            j += (long) dz3Var.d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr3.length) {
                jArr2[i3] = dz3Var.f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    private void n() {
        this.i = 0;
        this.l = 0;
    }

    private static int p(dz3 dz3Var, long j) {
        int iA = dz3Var.a(j);
        return iA == -1 ? dz3Var.b(j) : iA;
    }

    private int q(long j) {
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        long j2 = LocationRequestCompat.PASSIVE_INTERVAL;
        boolean z = true;
        long j3 = LocationRequestCompat.PASSIVE_INTERVAL;
        boolean z2 = true;
        long j4 = LocationRequestCompat.PASSIVE_INTERVAL;
        while (true) {
            a[] aVarArr = this.s;
            if (i3 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i3];
            int i4 = aVar.e;
            dz3 dz3Var = aVar.f23006b;
            if (i4 != dz3Var.f20316b) {
                long j5 = dz3Var.f20317c[i4];
                long j6 = ((long[][]) p54.j(this.t))[i3][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    z2 = z3;
                    j4 = j7;
                    i2 = i3;
                    j3 = j6;
                }
                if (j6 < j2) {
                    z = z3;
                    i = i3;
                    j2 = j6;
                }
            }
            i3++;
        }
        return (j2 == LocationRequestCompat.PASSIVE_INTERVAL || !z || j3 < j2 + 10485760) ? i2 : i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ty3 r(ty3 ty3Var) {
        return ty3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] s() {
        return new ns0[]{new jc2()};
    }

    private static long t(dz3 dz3Var, long j, long j2) {
        int iP = p(dz3Var, j);
        return iP == -1 ? j2 : Math.min(dz3Var.f20317c[iP], j2);
    }

    private void u(os0 os0Var) throws IOException {
        this.d.O(8);
        os0Var.o(this.d.e(), 0, 8);
        qg.e(this.d);
        os0Var.m(this.d.f());
        os0Var.e();
    }

    private void v(long j) throws ParserException {
        while (!this.f.isEmpty() && this.f.peek().f25237b == j) {
            pg.a aVarPop = this.f.pop();
            if (aVarPop.f25236a == 1836019574) {
                y(aVarPop);
                this.f.clear();
                this.i = 2;
            } else if (!this.f.isEmpty()) {
                this.f.peek().d(aVarPop);
            }
        }
        if (this.i != 2) {
            n();
        }
    }

    private void w() {
        if (this.w != 2 || (this.f23002a & 2) == 0) {
            return;
        }
        this.r.f(0, 4).d(new v0.b().Z(this.x == null ? null : new Metadata(this.x)).G());
        this.r.s();
        this.r.p(new sd3.b(-9223372036854775807L));
    }

    private static int x(cq2 cq2Var) {
        cq2Var.S(8);
        int iL = l(cq2Var.o());
        if (iL != 0) {
            return iL;
        }
        cq2Var.T(4);
        while (cq2Var.a() > 0) {
            int iL2 = l(cq2Var.o());
            if (iL2 != 0) {
                return iL2;
            }
        }
        return 0;
    }

    private void y(pg.a aVar) throws ParserException {
        Metadata metadata;
        Metadata metadata2;
        List<dz3> list;
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        boolean z = this.w == 1;
        o41 o41Var = new o41();
        pg.b bVarG = aVar.g(1969517665);
        if (bVarG != null) {
            Pair<Metadata, Metadata> pairB = qg.B(bVarG);
            Metadata metadata3 = (Metadata) pairB.first;
            Metadata metadata4 = (Metadata) pairB.second;
            if (metadata3 != null) {
                o41Var.c(metadata3);
            }
            metadata = metadata4;
            metadata2 = metadata3;
        } else {
            metadata = null;
            metadata2 = null;
        }
        pg.a aVarF = aVar.f(1835365473);
        Metadata metadataN = aVarF != null ? qg.n(aVarF) : null;
        List<dz3> listA = qg.A(aVar, o41Var, -9223372036854775807L, null, (this.f23002a & 1) != 0, z, new o31() { // from class: ic2
            @Override // defpackage.o31
            public final Object apply(Object obj) {
                return jc2.r((ty3) obj);
            }
        });
        int size = listA.size();
        long j = -9223372036854775807L;
        long j2 = -9223372036854775807L;
        int i3 = 0;
        int size2 = -1;
        while (i3 < size) {
            dz3 dz3Var = listA.get(i3);
            if (dz3Var.f20316b == 0) {
                list = listA;
                i = size;
            } else {
                ty3 ty3Var = dz3Var.f20315a;
                list = listA;
                i = size;
                long j3 = ty3Var.e;
                if (j3 == j) {
                    j3 = dz3Var.h;
                }
                long jMax = Math.max(j2, j3);
                a aVar2 = new a(ty3Var, dz3Var, this.r.f(i3, ty3Var.f26622b));
                int i4 = "audio/true-hd".equals(ty3Var.f.l) ? dz3Var.e * 16 : dz3Var.e + 30;
                v0.b bVarB = ty3Var.f.b();
                bVarB.Y(i4);
                if (ty3Var.f26622b == 2 && j3 > 0 && (i2 = dz3Var.f20316b) > 1) {
                    bVarB.R(i2 / (j3 / 1000000.0f));
                }
                ha2.k(ty3Var.f26622b, o41Var, bVarB);
                int i5 = ty3Var.f26622b;
                Metadata[] metadataArr = new Metadata[2];
                metadataArr[0] = metadata;
                metadataArr[1] = this.h.isEmpty() ? null : new Metadata(this.h);
                ha2.l(i5, metadata2, metadataN, bVarB, metadataArr);
                aVar2.f23007c.d(bVarB.G());
                if (ty3Var.f26622b == 2 && size2 == -1) {
                    size2 = arrayList.size();
                }
                arrayList.add(aVar2);
                j2 = jMax;
            }
            i3++;
            listA = list;
            size = i;
            j = -9223372036854775807L;
        }
        this.u = size2;
        this.v = j2;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        this.s = aVarArr;
        this.t = m(aVarArr);
        this.r.s();
        this.r.p(this);
    }

    private void z(long j) {
        if (this.j == 1836086884) {
            int i = this.l;
            this.x = new MotionPhotoMetadata(0L, j, -9223372036854775807L, j + ((long) i), this.k - ((long) i));
        }
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        this.f.clear();
        this.l = 0;
        this.n = -1;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        if (j == 0) {
            if (this.i != 3) {
                n();
                return;
            } else {
                this.g.g();
                this.h.clear();
                return;
            }
        }
        for (a aVar : this.s) {
            G(aVar, j2);
            w04 w04Var = aVar.d;
            if (w04Var != null) {
                w04Var.b();
            }
        }
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.r = ps0Var;
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        while (true) {
            int i = this.i;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return C(os0Var, my2Var);
                    }
                    if (i == 3) {
                        return D(os0Var, my2Var);
                    }
                    throw new IllegalStateException();
                }
                if (B(os0Var, my2Var)) {
                    return 1;
                }
            } else if (!A(os0Var)) {
                return -1;
            }
        }
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        return vm3.d(os0Var, (this.f23002a & 2) != 0);
    }

    @Override // defpackage.sd3
    public sd3.a f(long j) {
        return o(j, -1);
    }

    @Override // defpackage.sd3
    public boolean h() {
        return true;
    }

    @Override // defpackage.sd3
    public long i() {
        return this.v;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public sd3.a o(long r17, int r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r19
            jc2$a[] r4 = r0.s
            int r5 = r4.length
            if (r5 != 0) goto L13
            sd3$a r1 = new sd3$a
            ud3 r2 = defpackage.ud3.f26768c
            r1.<init>(r2)
            return r1
        L13:
            r5 = -1
            if (r3 == r5) goto L18
            r6 = r3
            goto L1a
        L18:
            int r6 = r0.u
        L1a:
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = -1
            if (r6 == r5) goto L58
            r4 = r4[r6]
            dz3 r4 = r4.f23006b
            int r6 = p(r4, r1)
            if (r6 != r5) goto L35
            sd3$a r1 = new sd3$a
            ud3 r2 = defpackage.ud3.f26768c
            r1.<init>(r2)
            return r1
        L35:
            long[] r11 = r4.f
            r12 = r11[r6]
            long[] r11 = r4.f20317c
            r14 = r11[r6]
            int r11 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r11 >= 0) goto L5e
            int r11 = r4.f20316b
            int r11 = r11 + (-1)
            if (r6 >= r11) goto L5e
            int r1 = r4.b(r1)
            if (r1 == r5) goto L5e
            if (r1 == r6) goto L5e
            long[] r2 = r4.f
            r9 = r2[r1]
            long[] r2 = r4.f20317c
            r1 = r2[r1]
            goto L60
        L58:
            r14 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r12 = r1
        L5e:
            r1 = r9
            r9 = r7
        L60:
            if (r3 != r5) goto L7f
            r3 = 0
        L63:
            jc2$a[] r4 = r0.s
            int r5 = r4.length
            if (r3 >= r5) goto L7f
            int r5 = r0.u
            if (r3 == r5) goto L7c
            r4 = r4[r3]
            dz3 r4 = r4.f23006b
            long r14 = t(r4, r12, r14)
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 == 0) goto L7c
            long r1 = t(r4, r9, r1)
        L7c:
            int r3 = r3 + 1
            goto L63
        L7f:
            ud3 r3 = new ud3
            r3.<init>(r12, r14)
            int r4 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r4 != 0) goto L8e
            sd3$a r1 = new sd3$a
            r1.<init>(r3)
            return r1
        L8e:
            ud3 r4 = new ud3
            r4.<init>(r9, r1)
            sd3$a r1 = new sd3$a
            r1.<init>(r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc2.o(long, int):sd3$a");
    }

    @Override // defpackage.ns0
    public void release() {
    }

    public jc2(int i) {
        this.f23002a = i;
        this.i = (i & 4) != 0 ? 3 : 0;
        this.g = new wd3();
        this.h = new ArrayList();
        this.e = new cq2(16);
        this.f = new ArrayDeque<>();
        this.f23003b = new cq2(jd2.f23021a);
        this.f23004c = new cq2(4);
        this.d = new cq2();
        this.n = -1;
        this.r = ps0.d0;
        this.s = new a[0];
    }
}
