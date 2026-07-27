package l1;

import com.google.android.exoplayer2.audio.b;
import com.google.android.exoplayer2.s0;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.x f11648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f11651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c1.a0 f11652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private s0 f11657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f11659l;

    public c() {
        this(null);
    }

    private boolean b(com.google.android.exoplayer2.util.y yVar, byte[] bArr, int i6) {
        int iMin = Math.min(yVar.a(), i6 - this.f11654g);
        yVar.i(bArr, this.f11654g, iMin);
        int i7 = this.f11654g + iMin;
        this.f11654g = i7;
        return i7 == i6;
    }

    private void g() {
        this.f11648a.p(0);
        b.C0036b c0036bE = com.google.android.exoplayer2.audio.b.e(this.f11648a);
        s0 s0Var = this.f11657j;
        if (s0Var == null || c0036bE.f3455d != s0Var.A || c0036bE.f3454c != s0Var.B || !com.google.android.exoplayer2.util.s0.c(c0036bE.f3452a, s0Var.f4184n)) {
            s0 s0VarE = new s0.b().S(this.f11651d).e0(c0036bE.f3452a).H(c0036bE.f3455d).f0(c0036bE.f3454c).V(this.f11650c).E();
            this.f11657j = s0VarE;
            this.f11652e.e(s0VarE);
        }
        this.f11658k = c0036bE.f3456e;
        this.f11656i = (((long) c0036bE.f3457f) * 1000000) / ((long) this.f11657j.B);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean h(com.google.android.exoplayer2.util.y yVar) {
        while (true) {
            boolean z5 = false;
            if (yVar.a() <= 0) {
                return false;
            }
            if (this.f11655h) {
                int iA = yVar.A();
                if (iA == 119) {
                    this.f11655h = false;
                    return true;
                }
                if (iA == 11) {
                }
            } else if (yVar.A() == 11) {
                z5 = true;
            }
            this.f11655h = z5;
        }
    }

    @Override // l1.m
    public void a() {
        this.f11653f = 0;
        this.f11654g = 0;
        this.f11655h = false;
    }

    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) {
        com.google.android.exoplayer2.util.a.i(this.f11652e);
        while (yVar.a() > 0) {
            int i6 = this.f11653f;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2) {
                        int iMin = Math.min(yVar.a(), this.f11658k - this.f11654g);
                        this.f11652e.a(yVar, iMin);
                        int i7 = this.f11654g + iMin;
                        this.f11654g = i7;
                        int i8 = this.f11658k;
                        if (i7 == i8) {
                            this.f11652e.d(this.f11659l, 1, i8, 0, null);
                            this.f11659l += this.f11656i;
                            this.f11653f = 0;
                        }
                    }
                } else if (b(yVar, this.f11649b.c(), 128)) {
                    g();
                    this.f11649b.M(0);
                    this.f11652e.a(this.f11649b, 128);
                    this.f11653f = 2;
                }
            } else if (h(yVar)) {
                this.f11653f = 1;
                this.f11649b.c()[0] = 11;
                this.f11649b.c()[1] = 119;
                this.f11654g = 2;
            }
        }
    }

    @Override // l1.m
    public void d() {
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        this.f11659l = j6;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        dVar.a();
        this.f11651d = dVar.b();
        this.f11652e = kVar.e(dVar.c(), 1);
    }

    public c(String str) {
        com.google.android.exoplayer2.util.x xVar = new com.google.android.exoplayer2.util.x(new byte[128]);
        this.f11648a = xVar;
        this.f11649b = new com.google.android.exoplayer2.util.y(xVar.f4816a);
        this.f11653f = 0;
        this.f11650c = str;
    }
}
