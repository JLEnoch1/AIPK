package m1;

import android.net.Uri;
import android.util.Pair;
import c1.a0;
import c1.i;
import c1.j;
import c1.k;
import c1.n;
import c1.o;
import c1.w;
import com.google.android.exoplayer2.audio.j1;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.y;
import java.util.Map;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes.dex */
public final class b implements i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f12167f = new o() { // from class: m1.a
        @Override // c1.o
        public final i[] a() {
            return b.f();
        }

        @Override // c1.o
        public /* synthetic */ i[] b(Uri uri, Map map) {
            return n.a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f12168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a0 f12169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0194b f12170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12171d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f12172e = -1;

    private static final class a implements InterfaceC0194b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int[] f12173m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int[] f12174n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, StatusLine.HTTP_TEMP_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f12175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f12176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m1.c f12177c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f12178d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f12179e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final y f12180f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f12181g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final s0 f12182h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f12183i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f12184j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f12185k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f12186l;

        public a(k kVar, a0 a0Var, m1.c cVar) throws f1 {
            this.f12175a = kVar;
            this.f12176b = a0Var;
            this.f12177c = cVar;
            int iMax = Math.max(1, cVar.f12197c / 10);
            this.f12181g = iMax;
            y yVar = new y(cVar.f12201g);
            yVar.s();
            int iS = yVar.s();
            this.f12178d = iS;
            int i6 = cVar.f12196b;
            int i7 = (((cVar.f12199e - (i6 * 4)) * 8) / (cVar.f12200f * i6)) + 1;
            if (iS == i7) {
                int iL = com.google.android.exoplayer2.util.s0.l(iMax, iS);
                this.f12179e = new byte[cVar.f12199e * iL];
                this.f12180f = new y(iL * h(iS, i6));
                int i8 = ((cVar.f12197c * cVar.f12199e) * 8) / iS;
                this.f12182h = new s0.b().e0("audio/raw").G(i8).Z(i8).W(h(iMax, i6)).H(cVar.f12196b).f0(cVar.f12197c).Y(2).E();
                return;
            }
            StringBuilder sb = new StringBuilder(56);
            sb.append("Expected frames per block: ");
            sb.append(i7);
            sb.append("; got: ");
            sb.append(iS);
            throw new f1(sb.toString());
        }

        private void d(byte[] bArr, int i6, y yVar) {
            for (int i7 = 0; i7 < i6; i7++) {
                for (int i8 = 0; i8 < this.f12177c.f12196b; i8++) {
                    e(bArr, i7, i8, yVar.c());
                }
            }
            yVar.I(g(this.f12178d * i6));
        }

        private void e(byte[] bArr, int i6, int i7, byte[] bArr2) {
            m1.c cVar = this.f12177c;
            int i8 = cVar.f12199e;
            int i9 = cVar.f12196b;
            int i10 = (i6 * i8) + (i7 * 4);
            int i11 = (i9 * 4) + i10;
            int i12 = (i8 / i9) - 4;
            int iR = (short) (((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255));
            int iMin = Math.min(bArr[i10 + 2] & 255, 88);
            int i13 = f12174n[iMin];
            int i14 = ((i6 * this.f12178d * i9) + i7) * 2;
            bArr2[i14] = (byte) (iR & 255);
            bArr2[i14 + 1] = (byte) (iR >> 8);
            for (int i15 = 0; i15 < i12 * 2; i15++) {
                int i16 = bArr[((i15 / 8) * i9 * 4) + i11 + ((i15 / 2) % 4)] & 255;
                int i17 = i15 % 2 == 0 ? i16 & 15 : i16 >> 4;
                int i18 = ((((i17 & 7) * 2) + 1) * i13) >> 3;
                if ((i17 & 8) != 0) {
                    i18 = -i18;
                }
                iR = com.google.android.exoplayer2.util.s0.r(iR + i18, -32768, 32767);
                i14 += i9 * 2;
                bArr2[i14] = (byte) (iR & 255);
                bArr2[i14 + 1] = (byte) (iR >> 8);
                int i19 = iMin + f12173m[i17];
                int[] iArr = f12174n;
                iMin = com.google.android.exoplayer2.util.s0.r(i19, 0, iArr.length - 1);
                i13 = iArr[iMin];
            }
        }

        private int f(int i6) {
            return i6 / (this.f12177c.f12196b * 2);
        }

        private int g(int i6) {
            return h(i6, this.f12177c.f12196b);
        }

        private static int h(int i6, int i7) {
            return i6 * 2 * i7;
        }

        private void i(int i6) {
            long jF0 = this.f12184j + com.google.android.exoplayer2.util.s0.F0(this.f12186l, 1000000L, this.f12177c.f12197c);
            int iG = g(i6);
            this.f12176b.d(jF0, 1, iG, this.f12185k - iG, null);
            this.f12186l += (long) i6;
            this.f12185k -= iG;
        }

        @Override // m1.b.InterfaceC0194b
        public void a(int i6, long j6) {
            this.f12175a.r(new e(this.f12177c, this.f12178d, i6, j6));
            this.f12176b.e(this.f12182h);
        }

        @Override // m1.b.InterfaceC0194b
        public void b(long j6) {
            this.f12183i = 0;
            this.f12184j = j6;
            this.f12185k = 0;
            this.f12186l = 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0036 -> B:4:0x001c). Please report as a decompilation issue!!! */
        @Override // m1.b.InterfaceC0194b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean c(j jVar, long j6) {
            int iF;
            int iL = com.google.android.exoplayer2.util.s0.l(this.f12181g - f(this.f12185k), this.f12178d) * this.f12177c.f12199e;
            boolean z5 = j6 == 0;
            while (!z5) {
                if (this.f12183i >= iL) {
                    break;
                }
                int i6 = jVar.read(this.f12179e, this.f12183i, (int) Math.min(iL - r2, j6));
                if (i6 == -1) {
                    while (!z5) {
                    }
                } else {
                    this.f12183i += i6;
                }
            }
            int i7 = this.f12183i / this.f12177c.f12199e;
            if (i7 > 0) {
                d(this.f12179e, i7, this.f12180f);
                this.f12183i -= i7 * this.f12177c.f12199e;
                int iE = this.f12180f.e();
                this.f12176b.a(this.f12180f, iE);
                int i8 = this.f12185k + iE;
                this.f12185k = i8;
                int iF2 = f(i8);
                int i9 = this.f12181g;
                if (iF2 >= i9) {
                    i(i9);
                }
            }
            if (z5 && (iF = f(this.f12185k)) > 0) {
                i(iF);
            }
            return z5;
        }
    }

    /* JADX INFO: renamed from: m1.b$b, reason: collision with other inner class name */
    private interface InterfaceC0194b {
        void a(int i6, long j6);

        void b(long j6);

        boolean c(j jVar, long j6);
    }

    private static final class c implements InterfaceC0194b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f12187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f12188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m1.c f12189c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final s0 f12190d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f12191e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f12192f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f12193g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f12194h;

        public c(k kVar, a0 a0Var, m1.c cVar, String str, int i6) throws f1 {
            this.f12187a = kVar;
            this.f12188b = a0Var;
            this.f12189c = cVar;
            int i7 = (cVar.f12196b * cVar.f12200f) / 8;
            if (cVar.f12199e == i7) {
                int i8 = cVar.f12197c;
                int i9 = i8 * i7 * 8;
                int iMax = Math.max(i7, (i8 * i7) / 10);
                this.f12191e = iMax;
                this.f12190d = new s0.b().e0(str).G(i9).Z(i9).W(iMax).H(cVar.f12196b).f0(cVar.f12197c).Y(i6).E();
                return;
            }
            int i10 = cVar.f12199e;
            StringBuilder sb = new StringBuilder(50);
            sb.append("Expected block size: ");
            sb.append(i7);
            sb.append("; got: ");
            sb.append(i10);
            throw new f1(sb.toString());
        }

        @Override // m1.b.InterfaceC0194b
        public void a(int i6, long j6) {
            this.f12187a.r(new e(this.f12189c, 1, i6, j6));
            this.f12188b.e(this.f12190d);
        }

        @Override // m1.b.InterfaceC0194b
        public void b(long j6) {
            this.f12192f = j6;
            this.f12193g = 0;
            this.f12194h = 0L;
        }

        @Override // m1.b.InterfaceC0194b
        public boolean c(j jVar, long j6) {
            int i6;
            int i7;
            long j7 = j6;
            while (j7 > 0 && (i6 = this.f12193g) < (i7 = this.f12191e)) {
                int iB = this.f12188b.b(jVar, (int) Math.min(i7 - i6, j7), true);
                if (iB == -1) {
                    j7 = 0;
                } else {
                    this.f12193g += iB;
                    j7 -= (long) iB;
                }
            }
            int i8 = this.f12189c.f12199e;
            int i9 = this.f12193g / i8;
            if (i9 > 0) {
                long jF0 = this.f12192f + com.google.android.exoplayer2.util.s0.F0(this.f12194h, 1000000L, r1.f12197c);
                int i10 = i9 * i8;
                int i11 = this.f12193g - i10;
                this.f12188b.d(jF0, 1, i10, i11, null);
                this.f12194h += (long) i9;
                this.f12193g = i11;
            }
            return j7 <= 0;
        }
    }

    private void e() {
        com.google.android.exoplayer2.util.a.i(this.f12169b);
        com.google.android.exoplayer2.util.s0.j(this.f12168a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i[] f() {
        return new i[]{new b()};
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(k kVar) {
        this.f12168a = kVar;
        this.f12169b = kVar.e(0, 1);
        kVar.g();
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        InterfaceC0194b interfaceC0194b = this.f12170c;
        if (interfaceC0194b != null) {
            interfaceC0194b.b(j7);
        }
    }

    @Override // c1.i
    public int g(j jVar, w wVar) throws f1 {
        InterfaceC0194b cVar;
        e();
        if (this.f12170c == null) {
            m1.c cVarA = d.a(jVar);
            if (cVarA == null) {
                throw new f1("Unsupported or unrecognized wav header.");
            }
            int i6 = cVarA.f12195a;
            if (i6 == 17) {
                cVar = new a(this.f12168a, this.f12169b, cVarA);
            } else if (i6 == 6) {
                cVar = new c(this.f12168a, this.f12169b, cVarA, "audio/g711-alaw", -1);
            } else if (i6 == 7) {
                cVar = new c(this.f12168a, this.f12169b, cVarA, "audio/g711-mlaw", -1);
            } else {
                int iA = j1.a(i6, cVarA.f12200f);
                if (iA == 0) {
                    int i7 = cVarA.f12195a;
                    StringBuilder sb = new StringBuilder(40);
                    sb.append("Unsupported WAV format type: ");
                    sb.append(i7);
                    throw new f1(sb.toString());
                }
                cVar = new c(this.f12168a, this.f12169b, cVarA, "audio/raw", iA);
            }
            this.f12170c = cVar;
        }
        if (this.f12171d == -1) {
            Pair pairB = d.b(jVar);
            this.f12171d = ((Long) pairB.first).intValue();
            long jLongValue = ((Long) pairB.second).longValue();
            this.f12172e = jLongValue;
            this.f12170c.a(this.f12171d, jLongValue);
        } else if (jVar.p() == 0) {
            jVar.h(this.f12171d);
        }
        com.google.android.exoplayer2.util.a.g(this.f12172e != -1);
        return this.f12170c.c(jVar, this.f12172e - jVar.p()) ? -1 : 0;
    }

    @Override // c1.i
    public boolean h(j jVar) {
        return d.a(jVar) != null;
    }
}
