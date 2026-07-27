package l1;

import com.google.android.exoplayer2.audio.a;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;
import java.util.Collections;
import l1.i0;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class i implements m {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final byte[] f11738v = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f11739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.x f11740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f11742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c1.a0 f11744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c1.a0 f11745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f11750l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11751m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11752n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11753o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11754p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f11755q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11756r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f11757s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c1.a0 f11758t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f11759u;

    public i(boolean z5) {
        this(z5, null);
    }

    private void b() {
        com.google.android.exoplayer2.util.a.e(this.f11744f);
        s0.j(this.f11758t);
        s0.j(this.f11745g);
    }

    private void g(com.google.android.exoplayer2.util.y yVar) {
        if (yVar.a() == 0) {
            return;
        }
        this.f11740b.f4816a[0] = yVar.c()[yVar.d()];
        this.f11740b.p(2);
        int iH = this.f11740b.h(4);
        int i6 = this.f11752n;
        if (i6 != -1 && iH != i6) {
            q();
            return;
        }
        if (!this.f11750l) {
            this.f11750l = true;
            this.f11751m = this.f11753o;
            this.f11752n = iH;
        }
        t();
    }

    private boolean h(com.google.android.exoplayer2.util.y yVar, int i6) {
        yVar.M(i6 + 1);
        if (!w(yVar, this.f11740b.f4816a, 1)) {
            return false;
        }
        this.f11740b.p(4);
        int iH = this.f11740b.h(1);
        int i7 = this.f11751m;
        if (i7 != -1 && iH != i7) {
            return false;
        }
        if (this.f11752n != -1) {
            if (!w(yVar, this.f11740b.f4816a, 1)) {
                return true;
            }
            this.f11740b.p(2);
            if (this.f11740b.h(4) != this.f11752n) {
                return false;
            }
            yVar.M(i6 + 2);
        }
        if (!w(yVar, this.f11740b.f4816a, 4)) {
            return true;
        }
        this.f11740b.p(14);
        int iH2 = this.f11740b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrC = yVar.c();
        int iE = yVar.e();
        int i8 = i6 + iH2;
        if (i8 >= iE) {
            return true;
        }
        byte b6 = bArrC[i8];
        if (b6 == -1) {
            int i9 = i8 + 1;
            if (i9 == iE) {
                return true;
            }
            return l((byte) -1, bArrC[i9]) && ((bArrC[i9] & 8) >> 3) == iH;
        }
        if (b6 != 73) {
            return false;
        }
        int i10 = i8 + 1;
        if (i10 == iE) {
            return true;
        }
        if (bArrC[i10] != 68) {
            return false;
        }
        int i11 = i8 + 2;
        return i11 == iE || bArrC[i11] == 51;
    }

    private boolean i(com.google.android.exoplayer2.util.y yVar, byte[] bArr, int i6) {
        int iMin = Math.min(yVar.a(), i6 - this.f11747i);
        yVar.i(bArr, this.f11747i, iMin);
        int i7 = this.f11747i + iMin;
        this.f11747i = i7;
        return i7 == i6;
    }

    private void j(com.google.android.exoplayer2.util.y yVar) {
        int i6;
        byte[] bArrC = yVar.c();
        int iD = yVar.d();
        int iE = yVar.e();
        while (iD < iE) {
            int i7 = iD + 1;
            int i8 = bArrC[iD] & 255;
            if (this.f11748j == 512 && l((byte) -1, (byte) i8) && (this.f11750l || h(yVar, i7 - 2))) {
                this.f11753o = (i8 & 8) >> 3;
                this.f11749k = (i8 & 1) == 0;
                if (this.f11750l) {
                    t();
                } else {
                    r();
                }
                yVar.M(i7);
                return;
            }
            int i9 = this.f11748j;
            int i10 = i8 | i9;
            if (i10 != 329) {
                if (i10 == 511) {
                    this.f11748j = 512;
                } else if (i10 == 836) {
                    i6 = Segment.SHARE_MINIMUM;
                } else if (i10 == 1075) {
                    u();
                    yVar.M(i7);
                    return;
                } else if (i9 != 256) {
                    this.f11748j = 256;
                    i7--;
                }
                iD = i7;
            } else {
                i6 = 768;
            }
            this.f11748j = i6;
            iD = i7;
        }
        yVar.M(iD);
    }

    private boolean l(byte b6, byte b7) {
        return m(((b6 & 255) << 8) | (b7 & 255));
    }

    public static boolean m(int i6) {
        return (i6 & 65526) == 65520;
    }

    private void n() {
        this.f11740b.p(0);
        if (this.f11754p) {
            this.f11740b.r(10);
        } else {
            int iH = this.f11740b.h(2) + 1;
            if (iH != 2) {
                StringBuilder sb = new StringBuilder(61);
                sb.append("Detected audio object type: ");
                sb.append(iH);
                sb.append(", but assuming AAC LC.");
                com.google.android.exoplayer2.util.n.h("AdtsReader", sb.toString());
                iH = 2;
            }
            this.f11740b.r(5);
            byte[] bArrB = com.google.android.exoplayer2.audio.a.b(iH, this.f11752n, this.f11740b.h(3));
            a.b bVarG = com.google.android.exoplayer2.audio.a.g(bArrB);
            com.google.android.exoplayer2.s0 s0VarE = new s0.b().S(this.f11743e).e0("audio/mp4a-latm").I(bVarG.f3444c).H(bVarG.f3443b).f0(bVarG.f3442a).T(Collections.singletonList(bArrB)).V(this.f11742d).E();
            this.f11755q = 1024000000 / ((long) s0VarE.B);
            this.f11744f.e(s0VarE);
            this.f11754p = true;
        }
        this.f11740b.r(4);
        int iH2 = (this.f11740b.h(13) - 2) - 5;
        if (this.f11749k) {
            iH2 -= 2;
        }
        v(this.f11744f, this.f11755q, 0, iH2);
    }

    private void o() {
        this.f11745g.a(this.f11741c, 10);
        this.f11741c.M(6);
        v(this.f11745g, 0L, 10, this.f11741c.z() + 10);
    }

    private void p(com.google.android.exoplayer2.util.y yVar) {
        int iMin = Math.min(yVar.a(), this.f11756r - this.f11747i);
        this.f11758t.a(yVar, iMin);
        int i6 = this.f11747i + iMin;
        this.f11747i = i6;
        int i7 = this.f11756r;
        if (i6 == i7) {
            this.f11758t.d(this.f11757s, 1, i7, 0, null);
            this.f11757s += this.f11759u;
            s();
        }
    }

    private void q() {
        this.f11750l = false;
        s();
    }

    private void r() {
        this.f11746h = 1;
        this.f11747i = 0;
    }

    private void s() {
        this.f11746h = 0;
        this.f11747i = 0;
        this.f11748j = 256;
    }

    private void t() {
        this.f11746h = 3;
        this.f11747i = 0;
    }

    private void u() {
        this.f11746h = 2;
        this.f11747i = f11738v.length;
        this.f11756r = 0;
        this.f11741c.M(0);
    }

    private void v(c1.a0 a0Var, long j6, int i6, int i7) {
        this.f11746h = 4;
        this.f11747i = i6;
        this.f11758t = a0Var;
        this.f11759u = j6;
        this.f11756r = i7;
    }

    private boolean w(com.google.android.exoplayer2.util.y yVar, byte[] bArr, int i6) {
        if (yVar.a() < i6) {
            return false;
        }
        yVar.i(bArr, 0, i6);
        return true;
    }

    @Override // l1.m
    public void a() {
        q();
    }

    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) {
        b();
        while (yVar.a() > 0) {
            int i6 = this.f11746h;
            if (i6 == 0) {
                j(yVar);
            } else if (i6 == 1) {
                g(yVar);
            } else if (i6 != 2) {
                if (i6 == 3) {
                    if (i(yVar, this.f11740b.f4816a, this.f11749k ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i6 != 4) {
                        throw new IllegalStateException();
                    }
                    p(yVar);
                }
            } else if (i(yVar, this.f11741c.c(), 10)) {
                o();
            }
        }
    }

    @Override // l1.m
    public void d() {
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        this.f11757s = j6;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        dVar.a();
        this.f11743e = dVar.b();
        c1.a0 a0VarE = kVar.e(dVar.c(), 1);
        this.f11744f = a0VarE;
        this.f11758t = a0VarE;
        if (!this.f11739a) {
            this.f11745g = new c1.h();
            return;
        }
        dVar.a();
        c1.a0 a0VarE2 = kVar.e(dVar.c(), 4);
        this.f11745g = a0VarE2;
        a0VarE2.e(new s0.b().S(dVar.b()).e0("application/id3").E());
    }

    public long k() {
        return this.f11755q;
    }

    public i(boolean z5, String str) {
        this.f11740b = new com.google.android.exoplayer2.util.x(new byte[7]);
        this.f11741c = new com.google.android.exoplayer2.util.y(Arrays.copyOf(f11738v, 10));
        s();
        this.f11751m = -1;
        this.f11752n = -1;
        this.f11755q = -9223372036854775807L;
        this.f11739a = z5;
        this.f11742d = str;
    }
}
