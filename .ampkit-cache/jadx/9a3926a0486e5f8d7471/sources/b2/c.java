package b2;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import b2.e;
import b2.f;
import b2.j;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import q2.c0;
import q2.d0;
import q2.f0;
import w1.e0;
import w1.p;
import w1.s;

/* JADX INFO: loaded from: classes.dex */
public final class c implements j, d0.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final j.a f3037s = new j.a() { // from class: b2.b
        @Override // b2.j.a
        public final j a(com.google.android.exoplayer2.source.hls.g gVar, c0 c0Var, i iVar) {
            return new c(gVar, c0Var, iVar);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.hls.g f3038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f3039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c0 f3040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap f3041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f3042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f3043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f0.a f3044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e0.a f3045h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private d0 f3046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Handler f3047l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private j.e f3048m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e f3049n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Uri f3050o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private f f3051p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3052q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f3053r;

    private final class a implements d0.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f3054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d0 f3055b = new d0("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f0 f3056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f3057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f3058e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f3059f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f3060g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f3061h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f3062k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private IOException f3063l;

        public a(Uri uri) {
            this.f3054a = uri;
            this.f3056c = new f0(c.this.f3038a.a(4), uri, 4, c.this.f3044g);
        }

        private boolean d(long j6) {
            this.f3061h = SystemClock.elapsedRealtime() + j6;
            return this.f3054a.equals(c.this.f3050o) && !c.this.F();
        }

        private void h() {
            long jN = this.f3055b.n(this.f3056c, this, c.this.f3040c.d(this.f3056c.f12984c));
            e0.a aVar = c.this.f3045h;
            f0 f0Var = this.f3056c;
            aVar.z(new p(f0Var.f12982a, f0Var.f12983b, jN), this.f3056c.f12984c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(f fVar, p pVar) {
            f fVar2 = this.f3057d;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f3058e = jElapsedRealtime;
            f fVarB = c.this.B(fVar2, fVar);
            this.f3057d = fVarB;
            if (fVarB != fVar2) {
                this.f3063l = null;
                this.f3059f = jElapsedRealtime;
                c.this.L(this.f3054a, fVarB);
            } else if (!fVarB.f3096l) {
                if (fVar.f3093i + ((long) fVar.f3099o.size()) < this.f3057d.f3093i) {
                    this.f3063l = new j.c(this.f3054a);
                    c.this.H(this.f3054a, -9223372036854775807L);
                } else if (jElapsedRealtime - this.f3059f > com.google.android.exoplayer2.p.b(r12.f3095k) * c.this.f3043f) {
                    this.f3063l = new j.d(this.f3054a);
                    long jC = c.this.f3040c.c(new c0.a(pVar, new s(4), this.f3063l, 1));
                    c.this.H(this.f3054a, jC);
                    if (jC != -9223372036854775807L) {
                        d(jC);
                    }
                }
            }
            f fVar3 = this.f3057d;
            this.f3060g = jElapsedRealtime + com.google.android.exoplayer2.p.b(fVar3 != fVar2 ? fVar3.f3095k : fVar3.f3095k / 2);
            if (!this.f3054a.equals(c.this.f3050o) || this.f3057d.f3096l) {
                return;
            }
            g();
        }

        public f e() {
            return this.f3057d;
        }

        public boolean f() {
            int i6;
            if (this.f3057d == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, com.google.android.exoplayer2.p.b(this.f3057d.f3100p));
            f fVar = this.f3057d;
            return fVar.f3096l || (i6 = fVar.f3088d) == 2 || i6 == 1 || this.f3058e + jMax > jElapsedRealtime;
        }

        public void g() {
            this.f3061h = 0L;
            if (this.f3062k || this.f3055b.j() || this.f3055b.i()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.f3060g) {
                h();
            } else {
                this.f3062k = true;
                c.this.f3047l.postDelayed(this, this.f3060g - jElapsedRealtime);
            }
        }

        public void i() throws IOException {
            this.f3055b.b();
            IOException iOException = this.f3063l;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // q2.d0.b
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void p(f0 f0Var, long j6, long j7, boolean z5) {
            p pVar = new p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
            c.this.f3040c.a(f0Var.f12982a);
            c.this.f3045h.q(pVar, 4);
        }

        @Override // q2.d0.b
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void m(f0 f0Var, long j6, long j7) {
            g gVar = (g) f0Var.e();
            p pVar = new p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
            if (gVar instanceof f) {
                o((f) gVar, pVar);
                c.this.f3045h.t(pVar, 4);
            } else {
                this.f3063l = new f1("Loaded playlist has unexpected type.");
                c.this.f3045h.x(pVar, 4, this.f3063l, true);
            }
            c.this.f3040c.a(f0Var.f12982a);
        }

        @Override // q2.d0.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public d0.c k(f0 f0Var, long j6, long j7, IOException iOException, int i6) {
            d0.c cVarH;
            p pVar = new p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
            c0.a aVar = new c0.a(pVar, new s(f0Var.f12984c), iOException, i6);
            long jC = c.this.f3040c.c(aVar);
            boolean z5 = jC != -9223372036854775807L;
            boolean zD = c.this.H(this.f3054a, jC) || !z5;
            if (z5) {
                zD |= d(jC);
            }
            if (zD) {
                long jB = c.this.f3040c.b(aVar);
                cVarH = jB != -9223372036854775807L ? d0.h(false, jB) : d0.f12957g;
            } else {
                cVarH = d0.f12956f;
            }
            boolean zC = true ^ cVarH.c();
            c.this.f3045h.x(pVar, f0Var.f12984c, iOException, zC);
            if (zC) {
                c.this.f3040c.a(f0Var.f12982a);
            }
            return cVarH;
        }

        public void q() {
            this.f3055b.l();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3062k = false;
            h();
        }
    }

    public c(com.google.android.exoplayer2.source.hls.g gVar, c0 c0Var, i iVar) {
        this(gVar, c0Var, iVar, 3.5d);
    }

    private static f.a A(f fVar, f fVar2) {
        int i6 = (int) (fVar2.f3093i - fVar.f3093i);
        List list = fVar.f3099o;
        if (i6 < list.size()) {
            return (f.a) list.get(i6);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f B(f fVar, f fVar2) {
        return !fVar2.f(fVar) ? fVar2.f3096l ? fVar.d() : fVar : fVar2.c(D(fVar, fVar2), C(fVar, fVar2));
    }

    private int C(f fVar, f fVar2) {
        f.a aVarA;
        if (fVar2.f3091g) {
            return fVar2.f3092h;
        }
        f fVar3 = this.f3051p;
        int i6 = fVar3 != null ? fVar3.f3092h : 0;
        return (fVar == null || (aVarA = A(fVar, fVar2)) == null) ? i6 : (fVar.f3092h + aVarA.f3105e) - ((f.a) fVar2.f3099o.get(0)).f3105e;
    }

    private long D(f fVar, f fVar2) {
        if (fVar2.f3097m) {
            return fVar2.f3090f;
        }
        f fVar3 = this.f3051p;
        long j6 = fVar3 != null ? fVar3.f3090f : 0L;
        if (fVar == null) {
            return j6;
        }
        int size = fVar.f3099o.size();
        f.a aVarA = A(fVar, fVar2);
        return aVarA != null ? fVar.f3090f + aVarA.f3106f : ((long) size) == fVar2.f3093i - fVar.f3093i ? fVar.e() : j6;
    }

    private boolean E(Uri uri) {
        List list = this.f3049n.f3069e;
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (uri.equals(((e.b) list.get(i6)).f3082a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean F() {
        List list = this.f3049n.f3069e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i6 = 0; i6 < size; i6++) {
            a aVar = (a) this.f3041d.get(((e.b) list.get(i6)).f3082a);
            if (jElapsedRealtime > aVar.f3061h) {
                this.f3050o = aVar.f3054a;
                aVar.g();
                return true;
            }
        }
        return false;
    }

    private void G(Uri uri) {
        if (uri.equals(this.f3050o) || !E(uri)) {
            return;
        }
        f fVar = this.f3051p;
        if (fVar == null || !fVar.f3096l) {
            this.f3050o = uri;
            ((a) this.f3041d.get(uri)).g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H(Uri uri, long j6) {
        int size = this.f3042e.size();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            z5 |= !((j.b) this.f3042e.get(i6)).k(uri, j6);
        }
        return z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(Uri uri, f fVar) {
        if (uri.equals(this.f3050o)) {
            if (this.f3051p == null) {
                this.f3052q = !fVar.f3096l;
                this.f3053r = fVar.f3090f;
            }
            this.f3051p = fVar;
            this.f3048m.h(fVar);
        }
        int size = this.f3042e.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((j.b) this.f3042e.get(i6)).e();
        }
    }

    private void z(List list) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            Uri uri = (Uri) list.get(i6);
            this.f3041d.put(uri, new a(uri));
        }
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void p(f0 f0Var, long j6, long j7, boolean z5) {
        p pVar = new p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
        this.f3040c.a(f0Var.f12982a);
        this.f3045h.q(pVar, 4);
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void m(f0 f0Var, long j6, long j7) {
        g gVar = (g) f0Var.e();
        boolean z5 = gVar instanceof f;
        e eVarE = z5 ? e.e(gVar.f3113a) : (e) gVar;
        this.f3049n = eVarE;
        this.f3044g = this.f3039b.a(eVarE);
        this.f3050o = ((e.b) eVarE.f3069e.get(0)).f3082a;
        z(eVarE.f3068d);
        a aVar = (a) this.f3041d.get(this.f3050o);
        p pVar = new p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
        if (z5) {
            aVar.o((f) gVar, pVar);
        } else {
            aVar.g();
        }
        this.f3040c.a(f0Var.f12982a);
        this.f3045h.t(pVar, 4);
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public d0.c k(f0 f0Var, long j6, long j7, IOException iOException, int i6) {
        p pVar = new p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
        long jB = this.f3040c.b(new c0.a(pVar, new s(f0Var.f12984c), iOException, i6));
        boolean z5 = jB == -9223372036854775807L;
        this.f3045h.x(pVar, f0Var.f12984c, iOException, z5);
        if (z5) {
            this.f3040c.a(f0Var.f12982a);
        }
        return z5 ? d0.f12957g : d0.h(false, jB);
    }

    @Override // b2.j
    public boolean a() {
        return this.f3052q;
    }

    @Override // b2.j
    public void b(j.b bVar) {
        this.f3042e.remove(bVar);
    }

    @Override // b2.j
    public e c() {
        return this.f3049n;
    }

    @Override // b2.j
    public boolean d(Uri uri) {
        return ((a) this.f3041d.get(uri)).f();
    }

    @Override // b2.j
    public void e() throws IOException {
        d0 d0Var = this.f3046k;
        if (d0Var != null) {
            d0Var.b();
        }
        Uri uri = this.f3050o;
        if (uri != null) {
            f(uri);
        }
    }

    @Override // b2.j
    public void f(Uri uri) throws IOException {
        ((a) this.f3041d.get(uri)).i();
    }

    @Override // b2.j
    public void g(Uri uri) {
        ((a) this.f3041d.get(uri)).g();
    }

    @Override // b2.j
    public void h(j.b bVar) {
        com.google.android.exoplayer2.util.a.e(bVar);
        this.f3042e.add(bVar);
    }

    @Override // b2.j
    public f i(Uri uri, boolean z5) {
        f fVarE = ((a) this.f3041d.get(uri)).e();
        if (fVarE != null && z5) {
            G(uri);
        }
        return fVarE;
    }

    @Override // b2.j
    public long j() {
        return this.f3053r;
    }

    @Override // b2.j
    public void l(Uri uri, e0.a aVar, j.e eVar) {
        this.f3047l = s0.x();
        this.f3045h = aVar;
        this.f3048m = eVar;
        f0 f0Var = new f0(this.f3038a.a(4), uri, 4, this.f3039b.b());
        com.google.android.exoplayer2.util.a.g(this.f3046k == null);
        d0 d0Var = new d0("DefaultHlsPlaylistTracker:MasterPlaylist");
        this.f3046k = d0Var;
        aVar.z(new p(f0Var.f12982a, f0Var.f12983b, d0Var.n(f0Var, this, this.f3040c.d(f0Var.f12984c))), f0Var.f12984c);
    }

    @Override // b2.j
    public void stop() {
        this.f3050o = null;
        this.f3051p = null;
        this.f3049n = null;
        this.f3053r = -9223372036854775807L;
        this.f3046k.l();
        this.f3046k = null;
        Iterator it = this.f3041d.values().iterator();
        while (it.hasNext()) {
            ((a) it.next()).q();
        }
        this.f3047l.removeCallbacksAndMessages(null);
        this.f3047l = null;
        this.f3041d.clear();
    }

    public c(com.google.android.exoplayer2.source.hls.g gVar, c0 c0Var, i iVar, double d6) {
        this.f3038a = gVar;
        this.f3039b = iVar;
        this.f3040c = c0Var;
        this.f3043f = d6;
        this.f3042e = new ArrayList();
        this.f3041d = new HashMap();
        this.f3053r = -9223372036854775807L;
    }
}
