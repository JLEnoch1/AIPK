package l1;

import com.google.android.exoplayer2.audio.z0;
import com.google.android.exoplayer2.s0;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class k implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c1.a0 f11777d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private s0 f11782i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11783j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11784k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11774a = new com.google.android.exoplayer2.util.y(new byte[18]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11778e = 0;

    public k(String str) {
        this.f11775b = str;
    }

    private boolean b(com.google.android.exoplayer2.util.y yVar, byte[] bArr, int i6) {
        int iMin = Math.min(yVar.a(), i6 - this.f11779f);
        yVar.i(bArr, this.f11779f, iMin);
        int i7 = this.f11779f + iMin;
        this.f11779f = i7;
        return i7 == i6;
    }

    private void g() {
        byte[] bArrC = this.f11774a.c();
        if (this.f11782i == null) {
            s0 s0VarG = z0.g(bArrC, this.f11776c, this.f11775b, null);
            this.f11782i = s0VarG;
            this.f11777d.e(s0VarG);
        }
        this.f11783j = z0.a(bArrC);
        this.f11781h = (int) ((((long) z0.f(bArrC)) * 1000000) / ((long) this.f11782i.B));
    }

    private boolean h(com.google.android.exoplayer2.util.y yVar) {
        while (yVar.a() > 0) {
            int i6 = this.f11780g << 8;
            this.f11780g = i6;
            int iA = i6 | yVar.A();
            this.f11780g = iA;
            if (z0.d(iA)) {
                byte[] bArrC = this.f11774a.c();
                int i7 = this.f11780g;
                bArrC[0] = (byte) ((i7 >> 24) & 255);
                bArrC[1] = (byte) ((i7 >> 16) & 255);
                bArrC[2] = (byte) ((i7 >> 8) & 255);
                bArrC[3] = (byte) (i7 & 255);
                this.f11779f = 4;
                this.f11780g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // l1.m
    public void a() {
        this.f11778e = 0;
        this.f11779f = 0;
        this.f11780g = 0;
    }

    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) {
        com.google.android.exoplayer2.util.a.i(this.f11777d);
        while (yVar.a() > 0) {
            int i6 = this.f11778e;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(yVar.a(), this.f11783j - this.f11779f);
                    this.f11777d.a(yVar, iMin);
                    int i7 = this.f11779f + iMin;
                    this.f11779f = i7;
                    int i8 = this.f11783j;
                    if (i7 == i8) {
                        this.f11777d.d(this.f11784k, 1, i8, 0, null);
                        this.f11784k += this.f11781h;
                        this.f11778e = 0;
                    }
                } else if (b(yVar, this.f11774a.c(), 18)) {
                    g();
                    this.f11774a.M(0);
                    this.f11777d.a(this.f11774a, 18);
                    this.f11778e = 2;
                }
            } else if (h(yVar)) {
                this.f11778e = 1;
            }
        }
    }

    @Override // l1.m
    public void d() {
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        this.f11784k = j6;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        dVar.a();
        this.f11776c = dVar.b();
        this.f11777d = kVar.e(dVar.c(), 1);
    }
}
