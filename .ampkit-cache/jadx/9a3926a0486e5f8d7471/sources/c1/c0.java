package c1;

import com.google.android.exoplayer2.f1;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long[] f3294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3295d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f3296e;

        public a(int i6, int i7, long[] jArr, int i8, boolean z5) {
            this.f3292a = i6;
            this.f3293b = i7;
            this.f3294c = jArr;
            this.f3295d = i8;
            this.f3296e = z5;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f3298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3299c;

        public b(String str, String[] strArr, int i6) {
            this.f3297a = str;
            this.f3298b = strArr;
            this.f3299c = i6;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f3300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3303d;

        public c(boolean z5, int i6, int i7, int i8) {
            this.f3300a = z5;
            this.f3301b = i6;
            this.f3302c = i7;
            this.f3303d = i8;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3306c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3307d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3308e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3309f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f3310g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f3311h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f3312i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final byte[] f3313j;

        public d(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, boolean z5, byte[] bArr) {
            this.f3304a = i6;
            this.f3305b = i7;
            this.f3306c = i8;
            this.f3307d = i9;
            this.f3308e = i10;
            this.f3309f = i11;
            this.f3310g = i12;
            this.f3311h = i13;
            this.f3312i = z5;
            this.f3313j = bArr;
        }
    }

    public static int a(int i6) {
        int i7 = 0;
        while (i6 > 0) {
            i7++;
            i6 >>>= 1;
        }
        return i7;
    }

    private static long b(long j6, long j7) {
        return (long) Math.floor(Math.pow(j6, 1.0d / j7));
    }

    private static a c(b0 b0Var) throws f1 {
        if (b0Var.d(24) != 5653314) {
            int iB = b0Var.b();
            StringBuilder sb = new StringBuilder(66);
            sb.append("expected code book to start with [0x56, 0x43, 0x42] at ");
            sb.append(iB);
            throw new f1(sb.toString());
        }
        int iD = b0Var.d(16);
        int iD2 = b0Var.d(24);
        long[] jArr = new long[iD2];
        boolean zC = b0Var.c();
        long jB = 0;
        if (zC) {
            int iD3 = b0Var.d(5) + 1;
            int i6 = 0;
            while (i6 < iD2) {
                int iD4 = b0Var.d(a(iD2 - i6));
                for (int i7 = 0; i7 < iD4 && i6 < iD2; i7++) {
                    jArr[i6] = iD3;
                    i6++;
                }
                iD3++;
            }
        } else {
            boolean zC2 = b0Var.c();
            for (int i8 = 0; i8 < iD2; i8++) {
                if (!zC2) {
                    jArr[i8] = b0Var.d(5) + 1;
                } else if (b0Var.c()) {
                    jArr[i8] = b0Var.d(5) + 1;
                } else {
                    jArr[i8] = 0;
                }
            }
        }
        int iD5 = b0Var.d(4);
        if (iD5 > 2) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("lookup type greater than 2 not decodable: ");
            sb2.append(iD5);
            throw new f1(sb2.toString());
        }
        if (iD5 == 1 || iD5 == 2) {
            b0Var.e(32);
            b0Var.e(32);
            int iD6 = b0Var.d(4) + 1;
            b0Var.e(1);
            if (iD5 != 1) {
                jB = ((long) iD2) * ((long) iD);
            } else if (iD != 0) {
                jB = b(iD2, iD);
            }
            b0Var.e((int) (jB * ((long) iD6)));
        }
        return new a(iD, iD2, jArr, iD5, zC);
    }

    private static void d(b0 b0Var) throws f1 {
        int iD = b0Var.d(6) + 1;
        for (int i6 = 0; i6 < iD; i6++) {
            int iD2 = b0Var.d(16);
            if (iD2 == 0) {
                b0Var.e(8);
                b0Var.e(16);
                b0Var.e(16);
                b0Var.e(6);
                b0Var.e(8);
                int iD3 = b0Var.d(4) + 1;
                for (int i7 = 0; i7 < iD3; i7++) {
                    b0Var.e(8);
                }
            } else {
                if (iD2 != 1) {
                    StringBuilder sb = new StringBuilder(52);
                    sb.append("floor type greater than 1 not decodable: ");
                    sb.append(iD2);
                    throw new f1(sb.toString());
                }
                int iD4 = b0Var.d(5);
                int[] iArr = new int[iD4];
                int i8 = -1;
                for (int i9 = 0; i9 < iD4; i9++) {
                    int iD5 = b0Var.d(4);
                    iArr[i9] = iD5;
                    if (iD5 > i8) {
                        i8 = iD5;
                    }
                }
                int i10 = i8 + 1;
                int[] iArr2 = new int[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    iArr2[i11] = b0Var.d(3) + 1;
                    int iD6 = b0Var.d(2);
                    if (iD6 > 0) {
                        b0Var.e(8);
                    }
                    for (int i12 = 0; i12 < (1 << iD6); i12++) {
                        b0Var.e(8);
                    }
                }
                b0Var.e(2);
                int iD7 = b0Var.d(4);
                int i13 = 0;
                int i14 = 0;
                for (int i15 = 0; i15 < iD4; i15++) {
                    i13 += iArr2[iArr[i15]];
                    while (i14 < i13) {
                        b0Var.e(iD7);
                        i14++;
                    }
                }
            }
        }
    }

    private static void e(int i6, b0 b0Var) throws f1 {
        int iD = b0Var.d(6) + 1;
        for (int i7 = 0; i7 < iD; i7++) {
            int iD2 = b0Var.d(16);
            if (iD2 != 0) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("mapping type other than 0 not supported: ");
                sb.append(iD2);
                com.google.android.exoplayer2.util.n.c("VorbisUtil", sb.toString());
            } else {
                int iD3 = b0Var.c() ? b0Var.d(4) + 1 : 1;
                if (b0Var.c()) {
                    int iD4 = b0Var.d(8) + 1;
                    for (int i8 = 0; i8 < iD4; i8++) {
                        int i9 = i6 - 1;
                        b0Var.e(a(i9));
                        b0Var.e(a(i9));
                    }
                }
                if (b0Var.d(2) != 0) {
                    throw new f1("to reserved bits must be zero after mapping coupling steps");
                }
                if (iD3 > 1) {
                    for (int i10 = 0; i10 < i6; i10++) {
                        b0Var.e(4);
                    }
                }
                for (int i11 = 0; i11 < iD3; i11++) {
                    b0Var.e(8);
                    b0Var.e(8);
                    b0Var.e(8);
                }
            }
        }
    }

    private static c[] f(b0 b0Var) {
        int iD = b0Var.d(6) + 1;
        c[] cVarArr = new c[iD];
        for (int i6 = 0; i6 < iD; i6++) {
            cVarArr[i6] = new c(b0Var.c(), b0Var.d(16), b0Var.d(16), b0Var.d(8));
        }
        return cVarArr;
    }

    private static void g(b0 b0Var) throws f1 {
        int iD = b0Var.d(6) + 1;
        for (int i6 = 0; i6 < iD; i6++) {
            if (b0Var.d(16) > 2) {
                throw new f1("residueType greater than 2 is not decodable");
            }
            b0Var.e(24);
            b0Var.e(24);
            b0Var.e(24);
            int iD2 = b0Var.d(6) + 1;
            b0Var.e(8);
            int[] iArr = new int[iD2];
            for (int i7 = 0; i7 < iD2; i7++) {
                iArr[i7] = ((b0Var.c() ? b0Var.d(5) : 0) * 8) + b0Var.d(3);
            }
            for (int i8 = 0; i8 < iD2; i8++) {
                for (int i9 = 0; i9 < 8; i9++) {
                    if ((iArr[i8] & (1 << i9)) != 0) {
                        b0Var.e(8);
                    }
                }
            }
        }
    }

    public static b h(com.google.android.exoplayer2.util.y yVar) {
        return i(yVar, true, true);
    }

    public static b i(com.google.android.exoplayer2.util.y yVar, boolean z5, boolean z6) throws f1 {
        if (z5) {
            l(3, yVar, false);
        }
        String strX = yVar.x((int) yVar.q());
        int length = 11 + strX.length();
        long jQ = yVar.q();
        String[] strArr = new String[(int) jQ];
        int length2 = length + 4;
        for (int i6 = 0; i6 < jQ; i6++) {
            String strX2 = yVar.x((int) yVar.q());
            strArr[i6] = strX2;
            length2 = length2 + 4 + strX2.length();
        }
        if (z6 && (yVar.A() & 1) == 0) {
            throw new f1("framing bit expected to be set");
        }
        return new b(strX, strArr, length2 + 1);
    }

    public static d j(com.google.android.exoplayer2.util.y yVar) throws f1 {
        l(1, yVar, false);
        int iR = yVar.r();
        int iA = yVar.A();
        int iR2 = yVar.r();
        int iN = yVar.n();
        if (iN <= 0) {
            iN = -1;
        }
        int iN2 = yVar.n();
        if (iN2 <= 0) {
            iN2 = -1;
        }
        int iN3 = yVar.n();
        if (iN3 <= 0) {
            iN3 = -1;
        }
        int iA2 = yVar.A();
        return new d(iR, iA, iR2, iN, iN2, iN3, (int) Math.pow(2.0d, iA2 & 15), (int) Math.pow(2.0d, (iA2 & 240) >> 4), (yVar.A() & 1) > 0, Arrays.copyOf(yVar.c(), yVar.e()));
    }

    public static c[] k(com.google.android.exoplayer2.util.y yVar, int i6) throws f1 {
        l(5, yVar, false);
        int iA = yVar.A() + 1;
        b0 b0Var = new b0(yVar.c());
        b0Var.e(yVar.d() * 8);
        for (int i7 = 0; i7 < iA; i7++) {
            c(b0Var);
        }
        int iD = b0Var.d(6) + 1;
        for (int i8 = 0; i8 < iD; i8++) {
            if (b0Var.d(16) != 0) {
                throw new f1("placeholder of time domain transforms not zeroed out");
            }
        }
        d(b0Var);
        g(b0Var);
        e(i6, b0Var);
        c[] cVarArrF = f(b0Var);
        if (b0Var.c()) {
            return cVarArrF;
        }
        throw new f1("framing bit after modes not set as expected");
    }

    public static boolean l(int i6, com.google.android.exoplayer2.util.y yVar, boolean z5) throws f1 {
        if (yVar.a() < 7) {
            if (z5) {
                return false;
            }
            int iA = yVar.a();
            StringBuilder sb = new StringBuilder(29);
            sb.append("too short header: ");
            sb.append(iA);
            throw new f1(sb.toString());
        }
        if (yVar.A() != i6) {
            if (z5) {
                return false;
            }
            String strValueOf = String.valueOf(Integer.toHexString(i6));
            throw new f1(strValueOf.length() != 0 ? "expected header type ".concat(strValueOf) : new String("expected header type "));
        }
        if (yVar.A() == 118 && yVar.A() == 111 && yVar.A() == 114 && yVar.A() == 98 && yVar.A() == 105 && yVar.A() == 115) {
            return true;
        }
        if (z5) {
            return false;
        }
        throw new f1("expected characters 'vorbis'");
    }
}
