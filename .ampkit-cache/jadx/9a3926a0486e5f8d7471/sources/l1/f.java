package l1;

import com.google.android.exoplayer2.audio.c;
import com.google.android.exoplayer2.s0;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.x f11676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f11679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c1.a0 f11680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11684i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f11685j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private s0 f11686k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11687l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f11688m;

    public f() {
        this(null);
    }

    private boolean b(com.google.android.exoplayer2.util.y yVar, byte[] bArr, int i6) {
        int iMin = Math.min(yVar.a(), i6 - this.f11682g);
        yVar.i(bArr, this.f11682g, iMin);
        int i7 = this.f11682g + iMin;
        this.f11682g = i7;
        return i7 == i6;
    }

    private void g() {
        this.f11676a.p(0);
        c.b bVarD = com.google.android.exoplayer2.audio.c.d(this.f11676a);
        s0 s0Var = this.f11686k;
        if (s0Var == null || bVarD.f3462c != s0Var.A || bVarD.f3461b != s0Var.B || !"audio/ac4".equals(s0Var.f4184n)) {
            s0 s0VarE = new s0.b().S(this.f11679d).e0("audio/ac4").H(bVarD.f3462c).f0(bVarD.f3461b).V(this.f11678c).E();
            this.f11686k = s0VarE;
            this.f11680e.e(s0VarE);
        }
        this.f11687l = bVarD.f3463d;
        this.f11685j = (((long) bVarD.f3464e) * 1000000) / ((long) this.f11686k.B);
    }

    private boolean h(com.google.android.exoplayer2.util.y yVar) {
        int iA;
        while (true) {
            if (yVar.a() <= 0) {
                return false;
            }
            if (this.f11683h) {
                iA = yVar.A();
                this.f11683h = iA == 172;
                if (iA == 64 || iA == 65) {
                    break;
                }
            } else {
                this.f11683h = yVar.A() == 172;
            }
        }
        this.f11684i = iA == 65;
        return true;
    }

    @Override // l1.m
    public void a() {
        this.f11681f = 0;
        this.f11682g = 0;
        this.f11683h = false;
        this.f11684i = false;
    }

    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) {
        com.google.android.exoplayer2.util.a.i(this.f11680e);
        while (yVar.a() > 0) {
            int i6 = this.f11681f;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2) {
                        int iMin = Math.min(yVar.a(), this.f11687l - this.f11682g);
                        this.f11680e.a(yVar, iMin);
                        int i7 = this.f11682g + iMin;
                        this.f11682g = i7;
                        int i8 = this.f11687l;
                        if (i7 == i8) {
                            this.f11680e.d(this.f11688m, 1, i8, 0, null);
                            this.f11688m += this.f11685j;
                            this.f11681f = 0;
                        }
                    }
                } else if (b(yVar, this.f11677b.c(), 16)) {
                    g();
                    this.f11677b.M(0);
                    this.f11680e.a(this.f11677b, 16);
                    this.f11681f = 2;
                }
            } else if (h(yVar)) {
                this.f11681f = 1;
                this.f11677b.c()[0] = -84;
                this.f11677b.c()[1] = (byte) (this.f11684i ? 65 : 64);
                this.f11682g = 2;
            }
        }
    }

    @Override // l1.m
    public void d() {
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        this.f11688m = j6;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        dVar.a();
        this.f11679d = dVar.b();
        this.f11680e = kVar.e(dVar.c(), 1);
    }

    public f(String str) {
        com.google.android.exoplayer2.util.x xVar = new com.google.android.exoplayer2.util.x(new byte[16]);
        this.f11676a = xVar;
        this.f11677b = new com.google.android.exoplayer2.util.y(xVar.f4816a);
        this.f11681f = 0;
        this.f11682g = 0;
        this.f11683h = false;
        this.f11684i = false;
        this.f11678c = str;
    }
}
