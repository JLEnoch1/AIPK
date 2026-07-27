package k1;

import c1.a0;
import c1.i;
import c1.j;
import c1.k;
import c1.w;
import c1.x;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.y;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f11471a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a0 f11473c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f11476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11478h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f11472b = new y(9);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11474d = 0;

    public a(s0 s0Var) {
        this.f11471a = s0Var;
    }

    private boolean b(j jVar) throws IOException {
        this.f11472b.I(8);
        if (!jVar.d(this.f11472b.c(), 0, 8, true)) {
            return false;
        }
        if (this.f11472b.k() != 1380139777) {
            throw new IOException("Input not RawCC");
        }
        this.f11475e = this.f11472b.A();
        return true;
    }

    private void e(j jVar) {
        while (this.f11477g > 0) {
            this.f11472b.I(3);
            jVar.readFully(this.f11472b.c(), 0, 3);
            this.f11473c.a(this.f11472b, 3);
            this.f11478h += 3;
            this.f11477g--;
        }
        int i6 = this.f11478h;
        if (i6 > 0) {
            this.f11473c.d(this.f11476f, 1, i6, 0, null);
        }
    }

    private boolean f(j jVar) throws f1 {
        long jT;
        int i6 = this.f11475e;
        if (i6 == 0) {
            this.f11472b.I(5);
            if (!jVar.d(this.f11472b.c(), 0, 5, true)) {
                return false;
            }
            jT = (this.f11472b.C() * 1000) / 45;
        } else {
            if (i6 != 1) {
                int i7 = this.f11475e;
                StringBuilder sb = new StringBuilder(39);
                sb.append("Unsupported version number: ");
                sb.append(i7);
                throw new f1(sb.toString());
            }
            this.f11472b.I(9);
            if (!jVar.d(this.f11472b.c(), 0, 9, true)) {
                return false;
            }
            jT = this.f11472b.t();
        }
        this.f11476f = jT;
        this.f11477g = this.f11472b.A();
        this.f11478h = 0;
        return true;
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(k kVar) {
        kVar.r(new x.b(-9223372036854775807L));
        a0 a0VarE = kVar.e(0, 3);
        this.f11473c = a0VarE;
        a0VarE.e(this.f11471a);
        kVar.g();
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        this.f11474d = 0;
    }

    @Override // c1.i
    public int g(j jVar, w wVar) {
        com.google.android.exoplayer2.util.a.i(this.f11473c);
        while (true) {
            int i6 = this.f11474d;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        throw new IllegalStateException();
                    }
                    e(jVar);
                    this.f11474d = 1;
                    return 0;
                }
                if (!f(jVar)) {
                    this.f11474d = 0;
                    return -1;
                }
                this.f11474d = 2;
            } else {
                if (!b(jVar)) {
                    return -1;
                }
                this.f11474d = 1;
            }
        }
    }

    @Override // c1.i
    public boolean h(j jVar) {
        this.f11472b.I(8);
        jVar.n(this.f11472b.c(), 0, 8);
        return this.f11472b.k() == 1380139777;
    }
}
