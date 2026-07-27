package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import c1.a0;
import c1.z;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.drm.u;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.t0;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import q2.h;
import w1.q0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q2.b f4338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f4339b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a2.b f4343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f4344g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f4347l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f4348m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TreeMap f4342e = new TreeMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f4341d = s0.y(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p1.b f4340c = new p1.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f4345h = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f4346k = -9223372036854775807L;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4350b;

        public a(long j6, long j7) {
            this.f4349a = j6;
            this.f4350b = j7;
        }
    }

    public interface b {
        void a();

        void b(long j6);
    }

    public final class c implements a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q0 f4351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t0 f4352b = new t0();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n1.e f4353c = new n1.e();

        c(q2.b bVar) {
            this.f4351a = new q0(bVar, e.this.f4341d.getLooper(), u.c(), new t.a());
        }

        private n1.e g() {
            this.f4353c.clear();
            if (this.f4351a.N(this.f4352b, this.f4353c, false, false) != -4) {
                return null;
            }
            this.f4353c.g();
            return this.f4353c;
        }

        private void k(long j6, long j7) {
            e.this.f4341d.sendMessage(e.this.f4341d.obtainMessage(1, new a(j6, j7)));
        }

        private void l() {
            while (this.f4351a.H(false)) {
                n1.e eVarG = g();
                if (eVarG != null) {
                    long j6 = eVarG.f3730d;
                    n1.a aVarA = e.this.f4340c.a(eVarG);
                    if (aVarA != null) {
                        p1.a aVar = (p1.a) aVarA.g(0);
                        if (e.g(aVar.f12823a, aVar.f12824b)) {
                            m(j6, aVar);
                        }
                    }
                }
            }
            this.f4351a.p();
        }

        private void m(long j6, p1.a aVar) {
            long jE = e.e(aVar);
            if (jE == -9223372036854775807L) {
                return;
            }
            k(j6, jE);
        }

        @Override // c1.a0
        public /* synthetic */ void a(y yVar, int i6) {
            z.b(this, yVar, i6);
        }

        @Override // c1.a0
        public /* synthetic */ int b(h hVar, int i6, boolean z5) {
            return z.a(this, hVar, i6, z5);
        }

        @Override // c1.a0
        public int c(h hVar, int i6, boolean z5, int i7) {
            return this.f4351a.b(hVar, i6, z5);
        }

        @Override // c1.a0
        public void d(long j6, int i6, int i7, int i8, a0.a aVar) {
            this.f4351a.d(j6, i6, i7, i8, aVar);
            l();
        }

        @Override // c1.a0
        public void e(com.google.android.exoplayer2.s0 s0Var) {
            this.f4351a.e(s0Var);
        }

        @Override // c1.a0
        public void f(y yVar, int i6, int i7) {
            this.f4351a.a(yVar, i6);
        }

        public boolean h(long j6) {
            return e.this.i(j6);
        }

        public boolean i(y1.e eVar) {
            return e.this.j(eVar);
        }

        public void j(y1.e eVar) {
            e.this.m(eVar);
        }

        public void n() {
            this.f4351a.P();
        }
    }

    public e(a2.b bVar, b bVar2, q2.b bVar3) {
        this.f4343f = bVar;
        this.f4339b = bVar2;
        this.f4338a = bVar3;
    }

    private Map.Entry d(long j6) {
        return this.f4342e.ceilingEntry(Long.valueOf(j6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long e(p1.a aVar) {
        try {
            return s0.A0(s0.E(aVar.f12827e));
        } catch (f1 unused) {
            return -9223372036854775807L;
        }
    }

    private void f(long j6, long j7) {
        Long l6 = (Long) this.f4342e.get(Long.valueOf(j7));
        if (l6 != null && l6.longValue() <= j6) {
            return;
        }
        this.f4342e.put(Long.valueOf(j7), Long.valueOf(j6));
    }

    public static boolean g(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    private void h() {
        long j6 = this.f4346k;
        if (j6 == -9223372036854775807L || j6 != this.f4345h) {
            this.f4347l = true;
            this.f4346k = this.f4345h;
            this.f4339b.a();
        }
    }

    private void l() {
        this.f4339b.b(this.f4344g);
    }

    private void o() {
        Iterator it = this.f4342e.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < this.f4343f.f58h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f4348m) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        f(aVar.f4349a, aVar.f4350b);
        return true;
    }

    boolean i(long j6) {
        a2.b bVar = this.f4343f;
        boolean z5 = false;
        if (!bVar.f54d) {
            return false;
        }
        if (this.f4347l) {
            return true;
        }
        Map.Entry entryD = d(bVar.f58h);
        if (entryD != null && ((Long) entryD.getValue()).longValue() < j6) {
            this.f4344g = ((Long) entryD.getKey()).longValue();
            l();
            z5 = true;
        }
        if (z5) {
            h();
        }
        return z5;
    }

    boolean j(y1.e eVar) {
        if (!this.f4343f.f54d) {
            return false;
        }
        if (this.f4347l) {
            return true;
        }
        long j6 = this.f4345h;
        if (!(j6 != -9223372036854775807L && j6 < eVar.f14699g)) {
            return false;
        }
        h();
        return true;
    }

    public c k() {
        return new c(this.f4338a);
    }

    void m(y1.e eVar) {
        long j6 = this.f4345h;
        if (j6 != -9223372036854775807L || eVar.f14700h > j6) {
            this.f4345h = eVar.f14700h;
        }
    }

    public void n() {
        this.f4348m = true;
        this.f4341d.removeCallbacksAndMessages(null);
    }

    public void p(a2.b bVar) {
        this.f4347l = false;
        this.f4344g = -9223372036854775807L;
        this.f4343f = bVar;
        o();
    }
}
