package com.google.android.exoplayer2.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.drm.m;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.drm.z;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import q2.c0;

/* JADX INFO: loaded from: classes.dex */
class h implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f3764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f3766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f3769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f3770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.h f3771i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final q2.c0 f3772j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final g0 f3773k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final UUID f3774l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final e f3775m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f3776n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3777o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private HandlerThread f3778p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f3779q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private y f3780r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private m.a f3781s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte[] f3782t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte[] f3783u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private z.a f3784v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private z.d f3785w;

    public interface a {
        void a(h hVar);

        void b(Exception exc);

        void c();
    }

    public interface b {
        void a(h hVar, int i6);

        void b(h hVar, int i6);
    }

    private class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, h0 h0Var) {
            d dVar = (d) message.obj;
            if (!dVar.f3788b) {
                return false;
            }
            int i6 = dVar.f3791e + 1;
            dVar.f3791e = i6;
            if (i6 > h.this.f3772j.d(3)) {
                return false;
            }
            long jB = h.this.f3772j.b(new c0.a(new w1.p(dVar.f3787a, h0Var.dataSpec, h0Var.uriAfterRedirects, h0Var.responseHeaders, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f3789c, h0Var.bytesLoaded), new w1.s(3), h0Var.getCause() instanceof IOException ? (IOException) h0Var.getCause() : new f(h0Var.getCause()), dVar.f3791e));
            if (jB == -9223372036854775807L) {
                return false;
            }
            sendMessageDelayed(Message.obtain(message), jB);
            return true;
        }

        void b(int i6, Object obj, boolean z5) {
            obtainMessage(i6, new d(w1.p.a(), z5, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objB;
            d dVar = (d) message.obj;
            try {
                int i6 = message.what;
                if (i6 == 0) {
                    h hVar = h.this;
                    objB = hVar.f3773k.b(hVar.f3774l, (z.d) dVar.f3790d);
                } else {
                    if (i6 != 1) {
                        throw new RuntimeException();
                    }
                    h hVar2 = h.this;
                    objB = hVar2.f3773k.a(hVar2.f3774l, (z.a) dVar.f3790d);
                }
            } catch (h0 e6) {
                boolean zA = a(message, e6);
                objB = e6;
                if (zA) {
                    return;
                }
            } catch (Exception e7) {
                com.google.android.exoplayer2.util.n.i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e7);
                objB = e7;
            }
            h.this.f3772j.a(dVar.f3787a);
            h.this.f3775m.obtainMessage(message.what, Pair.create(dVar.f3790d, objB)).sendToTarget();
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f3787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f3789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f3790d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3791e;

        public d(long j6, boolean z5, long j7, Object obj) {
            this.f3787a = j6;
            this.f3788b = z5;
            this.f3789c = j7;
            this.f3790d = obj;
        }
    }

    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i6 = message.what;
            if (i6 == 0) {
                h.this.x(obj, obj2);
            } else {
                if (i6 != 1) {
                    return;
                }
                h.this.r(obj, obj2);
            }
        }
    }

    public static final class f extends IOException {
        public f(Throwable th) {
            super(th);
        }
    }

    public h(UUID uuid, z zVar, a aVar, b bVar, List list, int i6, boolean z5, boolean z6, byte[] bArr, HashMap map, g0 g0Var, Looper looper, q2.c0 c0Var) {
        List listUnmodifiableList;
        if (i6 == 1 || i6 == 3) {
            com.google.android.exoplayer2.util.a.e(bArr);
        }
        this.f3774l = uuid;
        this.f3765c = aVar;
        this.f3766d = bVar;
        this.f3764b = zVar;
        this.f3767e = i6;
        this.f3768f = z5;
        this.f3769g = z6;
        if (bArr != null) {
            this.f3783u = bArr;
            listUnmodifiableList = null;
        } else {
            listUnmodifiableList = Collections.unmodifiableList((List) com.google.android.exoplayer2.util.a.e(list));
        }
        this.f3763a = listUnmodifiableList;
        this.f3770h = map;
        this.f3773k = g0Var;
        this.f3771i = new com.google.android.exoplayer2.util.h();
        this.f3772j = c0Var;
        this.f3776n = 2;
        this.f3775m = new e(looper);
    }

    private boolean B() {
        try {
            this.f3764b.c(this.f3782t, this.f3783u);
            return true;
        } catch (Exception e6) {
            com.google.android.exoplayer2.util.n.d("DefaultDrmSession", "Error trying to restore keys.", e6);
            q(e6);
            return false;
        }
    }

    private void k(com.google.android.exoplayer2.util.g gVar) {
        Iterator it = this.f3771i.elementSet().iterator();
        while (it.hasNext()) {
            gVar.a((t.a) it.next());
        }
    }

    private void l(boolean z5) {
        if (this.f3769g) {
            return;
        }
        byte[] bArr = (byte[]) s0.j(this.f3782t);
        int i6 = this.f3767e;
        if (i6 == 0 || i6 == 1) {
            if (this.f3783u == null) {
                z(bArr, 1, z5);
                return;
            }
            if (this.f3776n != 4 && !B()) {
                return;
            }
            long jM = m();
            if (this.f3767e != 0 || jM > 60) {
                if (jM <= 0) {
                    q(new f0());
                    return;
                } else {
                    this.f3776n = 4;
                    k(new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.drm.f
                        @Override // com.google.android.exoplayer2.util.g
                        public final void a(Object obj) {
                            ((t.a) obj).j();
                        }
                    });
                    return;
                }
            }
            StringBuilder sb = new StringBuilder(88);
            sb.append("Offline license has expired or will expire soon. Remaining seconds: ");
            sb.append(jM);
            com.google.android.exoplayer2.util.n.b("DefaultDrmSession", sb.toString());
        } else {
            if (i6 != 2) {
                if (i6 != 3) {
                    return;
                }
                com.google.android.exoplayer2.util.a.e(this.f3783u);
                com.google.android.exoplayer2.util.a.e(this.f3782t);
                if (B()) {
                    z(this.f3783u, 3, z5);
                    return;
                }
                return;
            }
            if (this.f3783u != null && !B()) {
                return;
            }
        }
        z(bArr, 2, z5);
    }

    private long m() {
        if (!com.google.android.exoplayer2.p.f4079d.equals(this.f3774l)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) com.google.android.exoplayer2.util.a.e(k0.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private boolean o() {
        int i6 = this.f3776n;
        return i6 == 3 || i6 == 4;
    }

    private void q(final Exception exc) {
        this.f3781s = new m.a(exc);
        k(new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.drm.e
            @Override // com.google.android.exoplayer2.util.g
            public final void a(Object obj) {
                ((t.a) obj).l(exc);
            }
        });
        if (this.f3776n != 4) {
            this.f3776n = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(Object obj, Object obj2) {
        com.google.android.exoplayer2.util.g gVar;
        if (obj == this.f3784v && o()) {
            this.f3784v = null;
            if (obj2 instanceof Exception) {
                s((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f3767e == 3) {
                    this.f3764b.g((byte[]) s0.j(this.f3783u), bArr);
                    gVar = new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.drm.c
                        @Override // com.google.android.exoplayer2.util.g
                        public final void a(Object obj3) {
                            ((t.a) obj3).i();
                        }
                    };
                } else {
                    byte[] bArrG = this.f3764b.g(this.f3782t, bArr);
                    int i6 = this.f3767e;
                    if ((i6 == 2 || (i6 == 0 && this.f3783u != null)) && bArrG != null && bArrG.length != 0) {
                        this.f3783u = bArrG;
                    }
                    this.f3776n = 4;
                    gVar = new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.drm.d
                        @Override // com.google.android.exoplayer2.util.g
                        public final void a(Object obj3) {
                            ((t.a) obj3).h();
                        }
                    };
                }
                k(gVar);
            } catch (Exception e6) {
                s(e6);
            }
        }
    }

    private void s(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.f3765c.a(this);
        } else {
            q(exc);
        }
    }

    private void t() {
        if (this.f3767e == 0 && this.f3776n == 4) {
            s0.j(this.f3782t);
            l(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(Object obj, Object obj2) {
        if (obj == this.f3785w) {
            if (this.f3776n == 2 || o()) {
                this.f3785w = null;
                if (obj2 instanceof Exception) {
                    this.f3765c.b((Exception) obj2);
                    return;
                }
                try {
                    this.f3764b.j((byte[]) obj2);
                    this.f3765c.c();
                } catch (Exception e6) {
                    this.f3765c.b(e6);
                }
            }
        }
    }

    private boolean y(boolean z5) {
        if (o()) {
            return true;
        }
        try {
            byte[] bArrL = this.f3764b.l();
            this.f3782t = bArrL;
            this.f3780r = this.f3764b.h(bArrL);
            k(new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.drm.b
                @Override // com.google.android.exoplayer2.util.g
                public final void a(Object obj) {
                    ((t.a) obj).k();
                }
            });
            this.f3776n = 3;
            com.google.android.exoplayer2.util.a.e(this.f3782t);
            return true;
        } catch (NotProvisionedException e6) {
            if (z5) {
                this.f3765c.a(this);
                return false;
            }
            q(e6);
            return false;
        } catch (Exception e7) {
            q(e7);
            return false;
        }
    }

    private void z(byte[] bArr, int i6, boolean z5) {
        try {
            this.f3784v = this.f3764b.k(bArr, this.f3763a, i6, this.f3770h);
            ((c) s0.j(this.f3779q)).b(1, com.google.android.exoplayer2.util.a.e(this.f3784v), z5);
        } catch (Exception e6) {
            s(e6);
        }
    }

    public void A() {
        this.f3785w = this.f3764b.i();
        ((c) s0.j(this.f3779q)).b(0, com.google.android.exoplayer2.util.a.e(this.f3785w), true);
    }

    @Override // com.google.android.exoplayer2.drm.m
    public boolean a() {
        return this.f3768f;
    }

    @Override // com.google.android.exoplayer2.drm.m
    public void b(t.a aVar) {
        com.google.android.exoplayer2.util.a.g(this.f3777o >= 0);
        if (aVar != null) {
            this.f3771i.a(aVar);
        }
        int i6 = this.f3777o + 1;
        this.f3777o = i6;
        if (i6 == 1) {
            com.google.android.exoplayer2.util.a.g(this.f3776n == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f3778p = handlerThread;
            handlerThread.start();
            this.f3779q = new c(this.f3778p.getLooper());
            if (y(true)) {
                l(true);
            }
        } else if (aVar != null && o()) {
            aVar.k();
        }
        this.f3766d.b(this, this.f3777o);
    }

    @Override // com.google.android.exoplayer2.drm.m
    public Map c() {
        byte[] bArr = this.f3782t;
        if (bArr == null) {
            return null;
        }
        return this.f3764b.d(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.m
    public void d(t.a aVar) {
        com.google.android.exoplayer2.util.a.g(this.f3777o > 0);
        int i6 = this.f3777o - 1;
        this.f3777o = i6;
        if (i6 == 0) {
            this.f3776n = 0;
            ((e) s0.j(this.f3775m)).removeCallbacksAndMessages(null);
            ((c) s0.j(this.f3779q)).removeCallbacksAndMessages(null);
            this.f3779q = null;
            ((HandlerThread) s0.j(this.f3778p)).quit();
            this.f3778p = null;
            this.f3780r = null;
            this.f3781s = null;
            this.f3784v = null;
            this.f3785w = null;
            byte[] bArr = this.f3782t;
            if (bArr != null) {
                this.f3764b.e(bArr);
                this.f3782t = null;
            }
            k(new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.drm.g
                @Override // com.google.android.exoplayer2.util.g
                public final void a(Object obj) {
                    ((t.a) obj).m();
                }
            });
        }
        if (aVar != null) {
            if (o()) {
                aVar.m();
            }
            this.f3771i.b(aVar);
        }
        this.f3766d.a(this, this.f3777o);
    }

    @Override // com.google.android.exoplayer2.drm.m
    public final y e() {
        return this.f3780r;
    }

    @Override // com.google.android.exoplayer2.drm.m
    public final m.a f() {
        if (this.f3776n == 1) {
            return this.f3781s;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.m
    public final int getState() {
        return this.f3776n;
    }

    public boolean n(byte[] bArr) {
        return Arrays.equals(this.f3782t, bArr);
    }

    public void u(int i6) {
        if (i6 != 2) {
            return;
        }
        t();
    }

    public void v() {
        if (y(false)) {
            l(true);
        }
    }

    public void w(Exception exc) {
        q(exc);
    }
}
