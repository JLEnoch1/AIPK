package l1;

import com.google.android.exoplayer2.audio.c1;
import com.google.android.exoplayer2.s0;
import l1.i0;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public final class t implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c1.a f11945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c1.a0 f11947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f11953j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11954k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f11955l;

    public t() {
        this(null);
    }

    private void b(com.google.android.exoplayer2.util.y yVar) {
        byte[] bArrC = yVar.c();
        int iE = yVar.e();
        for (int iD = yVar.d(); iD < iE; iD++) {
            byte b6 = bArrC[iD];
            boolean z5 = (b6 & 255) == 255;
            boolean z6 = this.f11952i && (b6 & 224) == 224;
            this.f11952i = z5;
            if (z6) {
                yVar.M(iD + 1);
                this.f11952i = false;
                this.f11944a.c()[1] = bArrC[iD];
                this.f11950g = 2;
                this.f11949f = 1;
                return;
            }
        }
        yVar.M(iE);
    }

    private void g(com.google.android.exoplayer2.util.y yVar) {
        int iMin = Math.min(yVar.a(), this.f11954k - this.f11950g);
        this.f11947d.a(yVar, iMin);
        int i6 = this.f11950g + iMin;
        this.f11950g = i6;
        int i7 = this.f11954k;
        if (i6 < i7) {
            return;
        }
        this.f11947d.d(this.f11955l, 1, i7, 0, null);
        this.f11955l += this.f11953j;
        this.f11950g = 0;
        this.f11949f = 0;
    }

    private void h(com.google.android.exoplayer2.util.y yVar) {
        int iMin = Math.min(yVar.a(), 4 - this.f11950g);
        yVar.i(this.f11944a.c(), this.f11950g, iMin);
        int i6 = this.f11950g + iMin;
        this.f11950g = i6;
        if (i6 < 4) {
            return;
        }
        this.f11944a.M(0);
        if (!this.f11945b.a(this.f11944a.k())) {
            this.f11950g = 0;
            this.f11949f = 1;
            return;
        }
        c1.a aVar = this.f11945b;
        this.f11954k = aVar.f3474c;
        if (!this.f11951h) {
            this.f11953j = (((long) aVar.f3478g) * 1000000) / ((long) aVar.f3475d);
            this.f11947d.e(new s0.b().S(this.f11948e).e0(this.f11945b.f3473b).W(_BufferKt.SEGMENTING_THRESHOLD).H(this.f11945b.f3476e).f0(this.f11945b.f3475d).V(this.f11946c).E());
            this.f11951h = true;
        }
        this.f11944a.M(0);
        this.f11947d.a(this.f11944a, 4);
        this.f11949f = 2;
    }

    @Override // l1.m
    public void a() {
        this.f11949f = 0;
        this.f11950g = 0;
        this.f11952i = false;
    }

    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) {
        com.google.android.exoplayer2.util.a.i(this.f11947d);
        while (yVar.a() > 0) {
            int i6 = this.f11949f;
            if (i6 == 0) {
                b(yVar);
            } else if (i6 == 1) {
                h(yVar);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException();
                }
                g(yVar);
            }
        }
    }

    @Override // l1.m
    public void d() {
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        this.f11955l = j6;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        dVar.a();
        this.f11948e = dVar.b();
        this.f11947d = kVar.e(dVar.c(), 1);
    }

    public t(String str) {
        this.f11949f = 0;
        com.google.android.exoplayer2.util.y yVar = new com.google.android.exoplayer2.util.y(4);
        this.f11944a = yVar;
        yVar.c()[0] = -1;
        this.f11945b = new c1.a();
        this.f11946c = str;
    }
}
