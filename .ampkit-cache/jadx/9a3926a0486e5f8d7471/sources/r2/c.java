package r2;

import android.net.Uri;
import com.google.android.exoplayer2.util.a0;
import com.google.android.exoplayer2.util.s0;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;
import q2.h0;
import q2.i0;
import q2.j;
import q2.l;
import q2.y;
import q2.z;
import r2.a;
import r2.b;

/* JADX INFO: loaded from: classes.dex */
public final class c implements q2.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r2.a f13171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q2.l f13172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q2.l f13173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q2.l f13174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f13175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f13176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f13177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f13178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Uri f13179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private q2.o f13180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private q2.l f13181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f13182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f13183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f13184n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private j f13185o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13186p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13187q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f13188r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f13189s;

    public interface b {
    }

    /* JADX INFO: renamed from: r2.c$c, reason: collision with other inner class name */
    public static final class C0211c implements l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private r2.a f13190a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private j.a f13192c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f13194e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private l.a f13195f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f13196g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f13197h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l.a f13191b = new z.a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private i f13193d = i.f13203a;

        private c c(q2.l lVar, int i6, int i7) {
            q2.j jVarA;
            r2.a aVar = (r2.a) com.google.android.exoplayer2.util.a.e(this.f13190a);
            if (this.f13194e || lVar == null) {
                jVarA = null;
            } else {
                j.a aVar2 = this.f13192c;
                jVarA = aVar2 != null ? aVar2.a() : new b.C0210b().c(aVar).a();
            }
            return new c(aVar, lVar, this.f13191b.a(), jVarA, this.f13193d, i6, null, i7, null);
        }

        @Override // q2.l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a() {
            l.a aVar = this.f13195f;
            return c(aVar != null ? aVar.a() : null, this.f13197h, this.f13196g);
        }

        public C0211c d(r2.a aVar) {
            this.f13190a = aVar;
            return this;
        }

        public C0211c e(i iVar) {
            this.f13193d = iVar;
            return this;
        }

        public C0211c f(j.a aVar) {
            this.f13192c = aVar;
            this.f13194e = aVar == null;
            return this;
        }

        public C0211c g(l.a aVar) {
            this.f13195f = aVar;
            return this;
        }
    }

    private c(r2.a aVar, q2.l lVar, q2.l lVar2, q2.j jVar, i iVar, int i6, a0 a0Var, int i7, b bVar) {
        this.f13171a = aVar;
        this.f13172b = lVar2;
        this.f13175e = iVar == null ? i.f13203a : iVar;
        this.f13176f = (i6 & 1) != 0;
        this.f13177g = (i6 & 2) != 0;
        this.f13178h = (i6 & 4) != 0;
        h0 h0Var = null;
        if (lVar != null) {
            this.f13174d = lVar;
            if (jVar != null) {
                h0Var = new h0(lVar, jVar);
            }
        } else {
            this.f13174d = y.f13121a;
        }
        this.f13173c = h0Var;
    }

    private void A(String str) {
        this.f13184n = 0L;
        if (w()) {
            o oVar = new o();
            o.g(oVar, this.f13183m);
            this.f13171a.g(str, oVar);
        }
    }

    private int B(q2.o oVar) {
        if (this.f13177g && this.f13186p) {
            return 0;
        }
        return (this.f13178h && oVar.f13029h == -1) ? 1 : -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void q() {
        q2.l lVar = this.f13181k;
        if (lVar == null) {
            return;
        }
        try {
            lVar.close();
        } finally {
            this.f13181k = null;
            this.f13182l = false;
            j jVar = this.f13185o;
            if (jVar != null) {
                this.f13171a.c(jVar);
                this.f13185o = null;
            }
        }
    }

    private static Uri r(r2.a aVar, String str, Uri uri) {
        Uri uriB = m.b(aVar.d(str));
        return uriB != null ? uriB : uri;
    }

    private void s(Throwable th) {
        if (u() || (th instanceof a.C0209a)) {
            this.f13186p = true;
        }
    }

    private boolean t() {
        return this.f13181k == this.f13174d;
    }

    private boolean u() {
        return this.f13181k == this.f13172b;
    }

    private boolean v() {
        return !u();
    }

    private boolean w() {
        return this.f13181k == this.f13173c;
    }

    private void x() {
    }

    private void y(int i6) {
    }

    private void z(q2.o oVar, boolean z5) throws InterruptedIOException {
        j jVarH;
        long jMin;
        q2.o oVarA;
        q2.l lVar;
        String str = (String) s0.j(oVar.f13030i);
        if (this.f13187q) {
            jVarH = null;
        } else if (this.f13176f) {
            try {
                jVarH = this.f13171a.h(str, this.f13183m, this.f13184n);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            jVarH = this.f13171a.e(str, this.f13183m, this.f13184n);
        }
        if (jVarH == null) {
            lVar = this.f13174d;
            oVarA = oVar.a().h(this.f13183m).g(this.f13184n).a();
        } else if (jVarH.f13207d) {
            Uri uriFromFile = Uri.fromFile((File) s0.j(jVarH.f13208e));
            long j6 = jVarH.f13205b;
            long j7 = this.f13183m - j6;
            long jMin2 = jVarH.f13206c - j7;
            long j8 = this.f13184n;
            if (j8 != -1) {
                jMin2 = Math.min(jMin2, j8);
            }
            oVarA = oVar.a().i(uriFromFile).k(j6).h(j7).g(jMin2).a();
            lVar = this.f13172b;
        } else {
            if (jVarH.c()) {
                jMin = this.f13184n;
            } else {
                jMin = jVarH.f13206c;
                long j9 = this.f13184n;
                if (j9 != -1) {
                    jMin = Math.min(jMin, j9);
                }
            }
            oVarA = oVar.a().h(this.f13183m).g(jMin).a();
            lVar = this.f13173c;
            if (lVar == null) {
                lVar = this.f13174d;
                this.f13171a.c(jVarH);
                jVarH = null;
            }
        }
        this.f13189s = (this.f13187q || lVar != this.f13174d) ? Long.MAX_VALUE : this.f13183m + 102400;
        if (z5) {
            com.google.android.exoplayer2.util.a.g(t());
            if (lVar == this.f13174d) {
                return;
            }
            try {
                q();
            } finally {
            }
        }
        if (jVarH != null && jVarH.b()) {
            this.f13185o = jVarH;
        }
        this.f13181k = lVar;
        this.f13182l = oVarA.f13029h == -1;
        long jB = lVar.b(oVarA);
        o oVar2 = new o();
        if (this.f13182l && jB != -1) {
            this.f13184n = jB;
            o.g(oVar2, this.f13183m + jB);
        }
        if (v()) {
            Uri uriK = lVar.k();
            this.f13179i = uriK;
            o.h(oVar2, oVar.f13022a.equals(uriK) ^ true ? this.f13179i : null);
        }
        if (w()) {
            this.f13171a.g(str, oVar2);
        }
    }

    @Override // q2.l
    public long b(q2.o oVar) {
        try {
            String strA = this.f13175e.a(oVar);
            q2.o oVarA = oVar.a().f(strA).a();
            this.f13180j = oVarA;
            this.f13179i = r(this.f13171a, strA, oVarA.f13022a);
            this.f13183m = oVar.f13028g;
            int iB = B(oVar);
            boolean z5 = iB != -1;
            this.f13187q = z5;
            if (z5) {
                y(iB);
            }
            long j6 = oVar.f13029h;
            if (j6 != -1 || this.f13187q) {
                this.f13184n = j6;
            } else {
                long jA = m.a(this.f13171a.d(strA));
                this.f13184n = jA;
                if (jA != -1) {
                    long j7 = jA - oVar.f13028g;
                    this.f13184n = j7;
                    if (j7 <= 0) {
                        throw new q2.m(0);
                    }
                }
            }
            z(oVarA, false);
            return this.f13184n;
        } catch (Throwable th) {
            s(th);
            throw th;
        }
    }

    @Override // q2.l
    public void close() {
        this.f13180j = null;
        this.f13179i = null;
        this.f13183m = 0L;
        x();
        try {
            q();
        } catch (Throwable th) {
            s(th);
            throw th;
        }
    }

    @Override // q2.l
    public Map f() {
        return v() ? this.f13174d.f() : Collections.emptyMap();
    }

    @Override // q2.l
    public void i(i0 i0Var) {
        com.google.android.exoplayer2.util.a.e(i0Var);
        this.f13172b.i(i0Var);
        this.f13174d.i(i0Var);
    }

    @Override // q2.l
    public Uri k() {
        return this.f13179i;
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) throws IOException {
        q2.o oVar = (q2.o) com.google.android.exoplayer2.util.a.e(this.f13180j);
        if (i7 == 0) {
            return 0;
        }
        if (this.f13184n == 0) {
            return -1;
        }
        try {
            if (this.f13183m >= this.f13189s) {
                z(oVar, true);
            }
            int i8 = ((q2.l) com.google.android.exoplayer2.util.a.e(this.f13181k)).read(bArr, i6, i7);
            if (i8 != -1) {
                if (u()) {
                    this.f13188r += (long) i8;
                }
                long j6 = i8;
                this.f13183m += j6;
                long j7 = this.f13184n;
                if (j7 != -1) {
                    this.f13184n = j7 - j6;
                }
            } else {
                if (!this.f13182l) {
                    long j8 = this.f13184n;
                    if (j8 <= 0) {
                        if (j8 == -1) {
                        }
                    }
                    q();
                    z(oVar, false);
                    return read(bArr, i6, i7);
                }
                A((String) s0.j(oVar.f13030i));
            }
            return i8;
        } catch (IOException e6) {
            if (this.f13182l && q2.m.isCausedByPositionOutOfRange(e6)) {
                A((String) s0.j(oVar.f13030i));
                return -1;
            }
            s(e6);
            throw e6;
        } catch (Throwable th) {
            s(th);
            throw th;
        }
    }
}
