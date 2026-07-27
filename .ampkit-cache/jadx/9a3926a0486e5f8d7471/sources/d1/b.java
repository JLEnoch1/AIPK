package d1;

import android.net.Uri;
import c1.a0;
import c1.e;
import c1.i;
import c1.j;
import c1.k;
import c1.n;
import c1.o;
import c1.w;
import c1.x;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b implements i {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f9323r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f9326u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f9330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f9333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f9334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9335i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9336j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f9337k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private k f9338l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private a0 f9339m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private x f9340n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f9341o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final o f9321p = new o() { // from class: d1.a
        @Override // c1.o
        public final i[] a() {
            return b.n();
        }

        @Override // c1.o
        public /* synthetic */ i[] b(Uri uri, Map map) {
            return n.a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f9322q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f9324s = s0.h0("#!AMR\n");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f9325t = s0.h0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f9323r = iArr;
        f9326u = iArr[8];
    }

    public b() {
        this(0);
    }

    private void e() {
        com.google.android.exoplayer2.util.a.i(this.f9339m);
        s0.j(this.f9338l);
    }

    private static int f(int i6, long j6) {
        return (int) ((((long) (i6 * 8)) * 1000000) / j6);
    }

    private x i(long j6) {
        return new e(j6, this.f9334h, f(this.f9335i, 20000L), this.f9335i);
    }

    private int j(int i6) throws f1 {
        if (l(i6)) {
            return this.f9329c ? f9323r[i6] : f9322q[i6];
        }
        String str = this.f9329c ? "WB" : "NB";
        StringBuilder sb = new StringBuilder(str.length() + 35);
        sb.append("Illegal AMR ");
        sb.append(str);
        sb.append(" frame type ");
        sb.append(i6);
        throw new f1(sb.toString());
    }

    private boolean k(int i6) {
        return !this.f9329c && (i6 < 12 || i6 > 14);
    }

    private boolean l(int i6) {
        return i6 >= 0 && i6 <= 15 && (m(i6) || k(i6));
    }

    private boolean m(int i6) {
        return this.f9329c && (i6 < 10 || i6 > 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i[] n() {
        return new i[]{new b()};
    }

    private void o() {
        if (this.f9341o) {
            return;
        }
        this.f9341o = true;
        boolean z5 = this.f9329c;
        this.f9339m.e(new s0.b().e0(z5 ? "audio/amr-wb" : "audio/3gpp").W(f9326u).H(1).f0(z5 ? 16000 : 8000).E());
    }

    private void p(long j6, int i6) {
        x bVar;
        int i7;
        if (this.f9333g) {
            return;
        }
        if ((this.f9328b & 1) == 0 || j6 == -1 || !((i7 = this.f9335i) == -1 || i7 == this.f9331e)) {
            bVar = new x.b(-9223372036854775807L);
        } else if (this.f9336j < 20 && i6 != -1) {
            return;
        } else {
            bVar = i(j6);
        }
        this.f9340n = bVar;
        this.f9338l.r(bVar);
        this.f9333g = true;
    }

    private static boolean q(j jVar, byte[] bArr) {
        jVar.g();
        byte[] bArr2 = new byte[bArr.length];
        jVar.n(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int r(j jVar) throws f1 {
        jVar.g();
        jVar.n(this.f9327a, 0, 1);
        byte b6 = this.f9327a[0];
        if ((b6 & 131) <= 0) {
            return j((b6 >> 3) & 15);
        }
        StringBuilder sb = new StringBuilder(42);
        sb.append("Invalid padding bits for frame header ");
        sb.append((int) b6);
        throw new f1(sb.toString());
    }

    private boolean s(j jVar) {
        int length;
        byte[] bArr = f9324s;
        if (q(jVar, bArr)) {
            this.f9329c = false;
            length = bArr.length;
        } else {
            byte[] bArr2 = f9325t;
            if (!q(jVar, bArr2)) {
                return false;
            }
            this.f9329c = true;
            length = bArr2.length;
        }
        jVar.h(length);
        return true;
    }

    private int t(j jVar) throws f1 {
        if (this.f9332f == 0) {
            try {
                int iR = r(jVar);
                this.f9331e = iR;
                this.f9332f = iR;
                if (this.f9335i == -1) {
                    this.f9334h = jVar.p();
                    this.f9335i = this.f9331e;
                }
                if (this.f9335i == this.f9331e) {
                    this.f9336j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iB = this.f9339m.b(jVar, this.f9332f, true);
        if (iB == -1) {
            return -1;
        }
        int i6 = this.f9332f - iB;
        this.f9332f = i6;
        if (i6 > 0) {
            return 0;
        }
        this.f9339m.d(this.f9337k + this.f9330d, 1, this.f9331e, 0, null);
        this.f9330d += 20000;
        return 0;
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(k kVar) {
        this.f9338l = kVar;
        this.f9339m = kVar.e(0, 1);
        kVar.g();
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        this.f9330d = 0L;
        this.f9331e = 0;
        this.f9332f = 0;
        if (j6 != 0) {
            x xVar = this.f9340n;
            if (xVar instanceof e) {
                this.f9337k = ((e) xVar).c(j6);
                return;
            }
        }
        this.f9337k = 0L;
    }

    @Override // c1.i
    public int g(j jVar, w wVar) throws f1 {
        e();
        if (jVar.p() == 0 && !s(jVar)) {
            throw new f1("Could not find AMR header.");
        }
        o();
        int iT = t(jVar);
        p(jVar.a(), iT);
        return iT;
    }

    @Override // c1.i
    public boolean h(j jVar) {
        return s(jVar);
    }

    public b(int i6) {
        this.f9328b = i6;
        this.f9327a = new byte[1];
        this.f9335i = -1;
    }
}
