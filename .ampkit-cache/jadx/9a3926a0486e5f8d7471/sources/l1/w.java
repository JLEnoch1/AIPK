package l1;

import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class w implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f11964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.x f11965b = new com.google.android.exoplayer2.util.x(new byte[10]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11966c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.exoplayer2.util.k0 f11968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11973j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11974k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f11975l;

    public w(m mVar) {
        this.f11964a = mVar;
    }

    private boolean d(com.google.android.exoplayer2.util.y yVar, byte[] bArr, int i6) {
        int iMin = Math.min(yVar.a(), i6 - this.f11967d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            yVar.N(iMin);
        } else {
            yVar.i(bArr, this.f11967d, iMin);
        }
        int i7 = this.f11967d + iMin;
        this.f11967d = i7;
        return i7 == i6;
    }

    private boolean e() {
        this.f11965b.p(0);
        int iH = this.f11965b.h(24);
        if (iH != 1) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Unexpected start code prefix: ");
            sb.append(iH);
            com.google.android.exoplayer2.util.n.h("PesReader", sb.toString());
            this.f11973j = -1;
            return false;
        }
        this.f11965b.r(8);
        int iH2 = this.f11965b.h(16);
        this.f11965b.r(5);
        this.f11974k = this.f11965b.g();
        this.f11965b.r(2);
        this.f11969f = this.f11965b.g();
        this.f11970g = this.f11965b.g();
        this.f11965b.r(6);
        int iH3 = this.f11965b.h(8);
        this.f11972i = iH3;
        if (iH2 == 0) {
            this.f11973j = -1;
        } else {
            int i6 = ((iH2 + 6) - 9) - iH3;
            this.f11973j = i6;
            if (i6 < 0) {
                StringBuilder sb2 = new StringBuilder(47);
                sb2.append("Found negative packet payload size: ");
                sb2.append(i6);
                com.google.android.exoplayer2.util.n.h("PesReader", sb2.toString());
                this.f11973j = -1;
            }
        }
        return true;
    }

    private void f() {
        this.f11965b.p(0);
        this.f11975l = -9223372036854775807L;
        if (this.f11969f) {
            this.f11965b.r(4);
            long jH = ((long) this.f11965b.h(3)) << 30;
            this.f11965b.r(1);
            long jH2 = jH | ((long) (this.f11965b.h(15) << 15));
            this.f11965b.r(1);
            long jH3 = jH2 | ((long) this.f11965b.h(15));
            this.f11965b.r(1);
            if (!this.f11971h && this.f11970g) {
                this.f11965b.r(4);
                long jH4 = ((long) this.f11965b.h(3)) << 30;
                this.f11965b.r(1);
                long jH5 = jH4 | ((long) (this.f11965b.h(15) << 15));
                this.f11965b.r(1);
                long jH6 = jH5 | ((long) this.f11965b.h(15));
                this.f11965b.r(1);
                this.f11968e.b(jH6);
                this.f11971h = true;
            }
            this.f11975l = this.f11968e.b(jH3);
        }
    }

    private void g(int i6) {
        this.f11966c = i6;
        this.f11967d = 0;
    }

    @Override // l1.i0
    public final void a() {
        this.f11966c = 0;
        this.f11967d = 0;
        this.f11971h = false;
        this.f11964a.a();
    }

    @Override // l1.i0
    public void b(com.google.android.exoplayer2.util.k0 k0Var, c1.k kVar, i0.d dVar) {
        this.f11968e = k0Var;
        this.f11964a.f(kVar, dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x007a -> B:35:0x007c). Please report as a decompilation issue!!! */
    @Override // l1.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(com.google.android.exoplayer2.util.y yVar, int i6) {
        com.google.android.exoplayer2.util.a.i(this.f11968e);
        if ((i6 & 1) != 0) {
            int i7 = this.f11966c;
            if (i7 != 0 && i7 != 1) {
                if (i7 == 2) {
                    com.google.android.exoplayer2.util.n.h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i7 != 3) {
                        throw new IllegalStateException();
                    }
                    int i8 = this.f11973j;
                    if (i8 != -1) {
                        StringBuilder sb = new StringBuilder(59);
                        sb.append("Unexpected start indicator: expected ");
                        sb.append(i8);
                        sb.append(" more bytes");
                        com.google.android.exoplayer2.util.n.h("PesReader", sb.toString());
                    }
                }
            }
            g(1);
            while (yVar.a() > 0) {
            }
        }
        while (yVar.a() > 0) {
            int i9 = this.f11966c;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 == 2) {
                        if (d(yVar, this.f11965b.f4816a, Math.min(10, this.f11972i)) && d(yVar, null, this.f11972i)) {
                            f();
                            i6 |= this.f11974k ? 4 : 0;
                            this.f11964a.e(this.f11975l, i6);
                            g(3);
                        }
                    } else {
                        if (i9 != 3) {
                            throw new IllegalStateException();
                        }
                        int iA = yVar.a();
                        int i10 = this.f11973j;
                        int i11 = i10 != -1 ? iA - i10 : 0;
                        if (i11 > 0) {
                            iA -= i11;
                            yVar.L(yVar.d() + iA);
                        }
                        this.f11964a.c(yVar);
                        int i12 = this.f11973j;
                        if (i12 != -1) {
                            int i13 = i12 - iA;
                            this.f11973j = i13;
                            if (i13 == 0) {
                            }
                        } else {
                            continue;
                        }
                    }
                } else if (d(yVar, this.f11965b.f4816a, 9)) {
                    g(e() ? 2 : 0);
                }
            } else {
                yVar.N(yVar.a());
            }
        }
        this.f11964a.d();
        g(1);
        while (yVar.a() > 0) {
        }
    }
}
