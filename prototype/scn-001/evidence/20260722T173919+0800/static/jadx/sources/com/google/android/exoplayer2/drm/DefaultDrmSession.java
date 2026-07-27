package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.drm.m;
import com.google.android.exoplayer2.upstream.c;
import defpackage.mf;
import defpackage.n32;
import defpackage.or;
import defpackage.p54;
import defpackage.qx2;
import defpackage.s50;
import defpackage.sv1;
import defpackage.td4;
import defpackage.v20;
import defpackage.y40;
import defpackage.yy1;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(18)
class DefaultDrmSession implements DrmSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final List<DrmInitData.SchemeData> f9361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f9362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f9363c;
    private final b d;
    private final int e;
    private final boolean f;
    private final boolean g;
    private final HashMap<String, String> h;
    private final y40<h.a> i;
    private final com.google.android.exoplayer2.upstream.c j;
    private final qx2 k;
    final p l;
    final UUID m;
    final e n;
    private int o;
    private int p;

    @Nullable
    private HandlerThread q;

    @Nullable
    private c r;

    @Nullable
    private s50 s;

    @Nullable
    private DrmSession.DrmSessionException t;

    @Nullable
    private byte[] u;
    private byte[] v;

    @Nullable
    private m.a w;

    @Nullable
    private m.d x;

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(@Nullable Throwable th) {
            super(th);
        }
    }

    public interface a {
        void a(Exception exc, boolean z);

        void b(DefaultDrmSession defaultDrmSession);

        void c();
    }

    public interface b {
        void a(DefaultDrmSession defaultDrmSession, int i);

        void b(DefaultDrmSession defaultDrmSession, int i);
    }

    @SuppressLint({"HandlerLeak"})
    private class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @GuardedBy("this")
        private boolean f9364a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            d dVar = (d) message.obj;
            if (!dVar.f9367b) {
                return false;
            }
            int i = dVar.e + 1;
            dVar.e = i;
            if (i > DefaultDrmSession.this.j.b(3)) {
                return false;
            }
            long jA = DefaultDrmSession.this.j.a(new c.C0438c(new sv1(dVar.f9366a, mediaDrmCallbackException.dataSpec, mediaDrmCallbackException.uriAfterRedirects, mediaDrmCallbackException.responseHeaders, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f9368c, mediaDrmCallbackException.bytesLoaded), new n32(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), dVar.e));
            if (jA == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                if (this.f9364a) {
                    return false;
                }
                sendMessageDelayed(Message.obtain(message), jA);
                return true;
            }
        }

        void b(int i, Object obj, boolean z) {
            obtainMessage(i, new d(sv1.a(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.f9364a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objA;
            d dVar = (d) message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    DefaultDrmSession defaultDrmSession = DefaultDrmSession.this;
                    objA = defaultDrmSession.l.a(defaultDrmSession.m, (m.d) dVar.d);
                } else {
                    if (i != 1) {
                        throw new RuntimeException();
                    }
                    DefaultDrmSession defaultDrmSession2 = DefaultDrmSession.this;
                    objA = defaultDrmSession2.l.b(defaultDrmSession2.m, (m.a) dVar.d);
                }
            } catch (MediaDrmCallbackException e) {
                boolean zA = a(message, e);
                objA = e;
                if (zA) {
                    return;
                }
            } catch (Exception e2) {
                yy1.j("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                objA = e2;
            }
            DefaultDrmSession.this.j.d(dVar.f9366a);
            synchronized (this) {
                if (!this.f9364a) {
                    DefaultDrmSession.this.n.obtainMessage(message.what, Pair.create(dVar.d, objA)).sendToTarget();
                }
            }
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f9367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f9368c;
        public final Object d;
        public int e;

        public d(long j, boolean z, long j2, Object obj) {
            this.f9366a = j;
            this.f9367b = z;
            this.f9368c = j2;
            this.d = obj;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                DefaultDrmSession.this.A(obj, obj2);
            } else {
                if (i != 1) {
                    return;
                }
                DefaultDrmSession.this.u(obj, obj2);
            }
        }
    }

    public DefaultDrmSession(UUID uuid, m mVar, a aVar, b bVar, @Nullable List<DrmInitData.SchemeData> list, int i, boolean z, boolean z2, @Nullable byte[] bArr, HashMap<String, String> map, p pVar, Looper looper, com.google.android.exoplayer2.upstream.c cVar, qx2 qx2Var) {
        if (i == 1 || i == 3) {
            mf.e(bArr);
        }
        this.m = uuid;
        this.f9363c = aVar;
        this.d = bVar;
        this.f9362b = mVar;
        this.e = i;
        this.f = z;
        this.g = z2;
        if (bArr != null) {
            this.v = bArr;
            this.f9361a = null;
        } else {
            this.f9361a = Collections.unmodifiableList((List) mf.e(list));
        }
        this.h = map;
        this.l = pVar;
        this.i = new y40<>();
        this.j = cVar;
        this.k = qx2Var;
        this.o = 2;
        this.n = new e(looper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(Object obj, Object obj2) {
        if (obj == this.x) {
            if (this.o == 2 || q()) {
                this.x = null;
                if (obj2 instanceof Exception) {
                    this.f9363c.a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f9362b.f((byte[]) obj2);
                    this.f9363c.c();
                } catch (Exception e2) {
                    this.f9363c.a(e2, true);
                }
            }
        }
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    private boolean B() {
        if (q()) {
            return true;
        }
        try {
            byte[] bArrC = this.f9362b.c();
            this.u = bArrC;
            this.f9362b.h(bArrC, this.k);
            this.s = this.f9362b.i(this.u);
            final int i = 3;
            this.o = 3;
            m(new v20() { // from class: com.google.android.exoplayer2.drm.b
                @Override // defpackage.v20
                public final void accept(Object obj) {
                    ((h.a) obj).k(i);
                }
            });
            mf.e(this.u);
            return true;
        } catch (NotProvisionedException unused) {
            this.f9363c.b(this);
            return false;
        } catch (Exception e2) {
            t(e2, 1);
            return false;
        }
    }

    private void C(byte[] bArr, int i, boolean z) {
        try {
            this.w = this.f9362b.m(bArr, this.f9361a, i, this.h);
            ((c) p54.j(this.r)).b(1, mf.e(this.w), z);
        } catch (Exception e2) {
            v(e2, true);
        }
    }

    @RequiresNonNull({"sessionId", "offlineLicenseKeySetId"})
    private boolean E() {
        try {
            this.f9362b.d(this.u, this.v);
            return true;
        } catch (Exception e2) {
            t(e2, 1);
            return false;
        }
    }

    private void m(v20<h.a> v20Var) {
        Iterator<h.a> it = this.i.elementSet().iterator();
        while (it.hasNext()) {
            v20Var.accept(it.next());
        }
    }

    @RequiresNonNull({"sessionId"})
    private void n(boolean z) {
        if (this.g) {
            return;
        }
        byte[] bArr = (byte[]) p54.j(this.u);
        int i = this.e;
        if (i != 0 && i != 1) {
            if (i == 2) {
                if (this.v == null || E()) {
                    C(bArr, 2, z);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
            mf.e(this.v);
            mf.e(this.u);
            C(this.v, 3, z);
            return;
        }
        if (this.v == null) {
            C(bArr, 1, z);
            return;
        }
        if (this.o == 4 || E()) {
            long jO = o();
            if (this.e != 0 || jO > 60) {
                if (jO <= 0) {
                    t(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.o = 4;
                    m(new v20() { // from class: oe0
                        @Override // defpackage.v20
                        public final void accept(Object obj) {
                            ((h.a) obj).j();
                        }
                    });
                    return;
                }
            }
            yy1.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jO);
            C(bArr, 2, z);
        }
    }

    private long o() {
        if (!or.d.equals(this.m)) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        Pair pair = (Pair) mf.e(td4.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    @EnsuresNonNullIf(expression = {"sessionId"}, result = true)
    private boolean q() {
        int i = this.o;
        return i == 3 || i == 4;
    }

    private void t(final Exception exc, int i) {
        this.t = new DrmSession.DrmSessionException(exc, j.a(exc, i));
        yy1.d("DefaultDrmSession", "DRM session error", exc);
        m(new v20() { // from class: com.google.android.exoplayer2.drm.c
            @Override // defpackage.v20
            public final void accept(Object obj) {
                ((h.a) obj).l(exc);
            }
        });
        if (this.o != 4) {
            this.o = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(Object obj, Object obj2) {
        if (obj == this.w && q()) {
            this.w = null;
            if (obj2 instanceof Exception) {
                v((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.e == 3) {
                    this.f9362b.l((byte[]) p54.j(this.v), bArr);
                    m(new v20() { // from class: me0
                        @Override // defpackage.v20
                        public final void accept(Object obj3) {
                            ((h.a) obj3).i();
                        }
                    });
                    return;
                }
                byte[] bArrL = this.f9362b.l(this.u, bArr);
                int i = this.e;
                if ((i == 2 || (i == 0 && this.v != null)) && bArrL != null && bArrL.length != 0) {
                    this.v = bArrL;
                }
                this.o = 4;
                m(new v20() { // from class: ne0
                    @Override // defpackage.v20
                    public final void accept(Object obj3) {
                        ((h.a) obj3).h();
                    }
                });
            } catch (Exception e2) {
                v(e2, true);
            }
        }
    }

    private void v(Exception exc, boolean z) {
        if (exc instanceof NotProvisionedException) {
            this.f9363c.b(this);
        } else {
            t(exc, z ? 1 : 2);
        }
    }

    private void w() {
        if (this.e == 0 && this.o == 4) {
            p54.j(this.u);
            n(false);
        }
    }

    public void D() {
        this.x = this.f9362b.b();
        ((c) p54.j(this.r)).b(0, mf.e(this.x), true);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void a(@Nullable h.a aVar) {
        if (this.p < 0) {
            yy1.c("DefaultDrmSession", "Session reference count less than zero: " + this.p);
            this.p = 0;
        }
        if (aVar != null) {
            this.i.a(aVar);
        }
        int i = this.p + 1;
        this.p = i;
        if (i == 1) {
            mf.g(this.o == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.q = handlerThread;
            handlerThread.start();
            this.r = new c(this.q.getLooper());
            if (B()) {
                n(true);
            }
        } else if (aVar != null && q() && this.i.count(aVar) == 1) {
            aVar.k(this.o);
        }
        this.d.a(this, this.p);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void b(@Nullable h.a aVar) {
        int i = this.p;
        if (i <= 0) {
            yy1.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.p = i2;
        if (i2 == 0) {
            this.o = 0;
            ((e) p54.j(this.n)).removeCallbacksAndMessages(null);
            ((c) p54.j(this.r)).c();
            this.r = null;
            ((HandlerThread) p54.j(this.q)).quit();
            this.q = null;
            this.s = null;
            this.t = null;
            this.w = null;
            this.x = null;
            byte[] bArr = this.u;
            if (bArr != null) {
                this.f9362b.k(bArr);
                this.u = null;
            }
        }
        if (aVar != null) {
            this.i.c(aVar);
            if (this.i.count(aVar) == 0) {
                aVar.m();
            }
        }
        this.d.b(this, this.p);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final UUID c() {
        return this.m;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean d() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    public final s50 e() {
        return this.s;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    public Map<String, String> f() {
        byte[] bArr = this.u;
        if (bArr == null) {
            return null;
        }
        return this.f9362b.a(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean g(String str) {
        return this.f9362b.j((byte[]) mf.i(this.u), str);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    public final DrmSession.DrmSessionException getError() {
        if (this.o == 1) {
            return this.t;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
        return this.o;
    }

    public boolean p(byte[] bArr) {
        return Arrays.equals(this.u, bArr);
    }

    public void x(int i) {
        if (i != 2) {
            return;
        }
        w();
    }

    public void y() {
        if (B()) {
            n(true);
        }
    }

    public void z(Exception exc, boolean z) {
        t(exc, z ? 1 : 3);
    }
}
