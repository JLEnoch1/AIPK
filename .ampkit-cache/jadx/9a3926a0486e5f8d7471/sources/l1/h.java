package l1;

import android.net.Uri;
import c1.x;
import com.google.android.exoplayer2.f1;
import java.io.EOFException;
import java.util.Map;
import l1.i0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c1.i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c1.o f11698m = new c1.o() { // from class: l1.g
        @Override // c1.o
        public final c1.i[] a() {
            return h.j();
        }

        @Override // c1.o
        public /* synthetic */ c1.i[] b(Uri uri, Map map) {
            return c1.n.a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f11700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.x f11703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c1.k f11704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11708j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11709k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f11710l;

    public h() {
        this(0);
    }

    private void e(c1.j jVar) throws f1 {
        int iH;
        if (this.f11708j) {
            return;
        }
        this.f11707i = -1;
        jVar.g();
        long j6 = 0;
        if (jVar.p() == 0) {
            l(jVar);
        }
        int i6 = 0;
        int i7 = 0;
        do {
            try {
                if (!jVar.l(this.f11702d.c(), 0, 2, true)) {
                    break;
                }
                this.f11702d.M(0);
                if (!i.m(this.f11702d.G())) {
                    break;
                }
                if (!jVar.l(this.f11702d.c(), 0, 4, true)) {
                    break;
                }
                this.f11703e.p(14);
                iH = this.f11703e.h(13);
                if (iH <= 6) {
                    this.f11708j = true;
                    throw new f1("Malformed ADTS stream");
                }
                j6 += (long) iH;
                i7++;
                if (i7 == 1000) {
                    break;
                }
            } catch (EOFException unused) {
            }
        } while (jVar.j(iH - 6, true));
        i6 = i7;
        jVar.g();
        if (i6 > 0) {
            this.f11707i = (int) (j6 / ((long) i6));
        } else {
            this.f11707i = -1;
        }
        this.f11708j = true;
    }

    private static int f(int i6, long j6) {
        return (int) ((((long) (i6 * 8)) * 1000000) / j6);
    }

    private c1.x i(long j6) {
        return new c1.e(j6, this.f11706h, f(this.f11707i, this.f11700b.k()), this.f11707i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c1.i[] j() {
        return new c1.i[]{new h()};
    }

    private void k(long j6, boolean z5, boolean z6) {
        if (this.f11710l) {
            return;
        }
        boolean z7 = z5 && this.f11707i > 0;
        if (z7 && this.f11700b.k() == -9223372036854775807L && !z6) {
            return;
        }
        if (!z7 || this.f11700b.k() == -9223372036854775807L) {
            this.f11704f.r(new x.b(-9223372036854775807L));
        } else {
            this.f11704f.r(i(j6));
        }
        this.f11710l = true;
    }

    private int l(c1.j jVar) {
        int i6 = 0;
        while (true) {
            jVar.n(this.f11702d.c(), 0, 10);
            this.f11702d.M(0);
            if (this.f11702d.D() != 4801587) {
                break;
            }
            this.f11702d.N(3);
            int iZ = this.f11702d.z();
            i6 += iZ + 10;
            jVar.o(iZ);
        }
        jVar.g();
        jVar.o(i6);
        if (this.f11706h == -1) {
            this.f11706h = i6;
        }
        return i6;
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(c1.k kVar) {
        this.f11704f = kVar;
        this.f11700b.f(kVar, new i0.d(0, 1));
        kVar.g();
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        this.f11709k = false;
        this.f11700b.a();
        this.f11705g = j7;
    }

    @Override // c1.i
    public int g(c1.j jVar, c1.w wVar) throws f1 {
        com.google.android.exoplayer2.util.a.i(this.f11704f);
        long jA = jVar.a();
        boolean z5 = ((this.f11699a & 1) == 0 || jA == -1) ? false : true;
        if (z5) {
            e(jVar);
        }
        int i6 = jVar.read(this.f11701c.c(), 0, 2048);
        boolean z6 = i6 == -1;
        k(jA, z5, z6);
        if (z6) {
            return -1;
        }
        this.f11701c.M(0);
        this.f11701c.L(i6);
        if (!this.f11709k) {
            this.f11700b.e(this.f11705g, 4);
            this.f11709k = true;
        }
        this.f11700b.c(this.f11701c);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        r9.g();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002c, code lost:
    
        if ((r3 - r0) < 8192) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002e, code lost:
    
        return false;
     */
    @Override // c1.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean h(c1.j jVar) {
        int iL = l(jVar);
        int i6 = iL;
        while (true) {
            int i7 = 0;
            int i8 = 0;
            while (true) {
                jVar.n(this.f11702d.c(), 0, 2);
                this.f11702d.M(0);
                if (!i.m(this.f11702d.G())) {
                    break;
                }
                i7++;
                if (i7 >= 4 && i8 > 188) {
                    return true;
                }
                jVar.n(this.f11702d.c(), 0, 4);
                this.f11703e.p(14);
                int iH = this.f11703e.h(13);
                if (iH <= 6) {
                    return false;
                }
                jVar.o(iH - 6);
                i8 += iH;
            }
            jVar.o(i6);
        }
    }

    public h(int i6) {
        this.f11699a = i6;
        this.f11700b = new i(true);
        this.f11701c = new com.google.android.exoplayer2.util.y(2048);
        this.f11707i = -1;
        this.f11706h = -1L;
        com.google.android.exoplayer2.util.y yVar = new com.google.android.exoplayer2.util.y(10);
        this.f11702d = yVar;
        this.f11703e = new com.google.android.exoplayer2.util.x(yVar.c());
    }
}
