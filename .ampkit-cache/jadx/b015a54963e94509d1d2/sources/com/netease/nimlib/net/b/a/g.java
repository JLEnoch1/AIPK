package com.netease.nimlib.net.b.a;

import android.os.SystemClock;
import android.util.SparseArray;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.net.b.a.a f15775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f15776b = new j(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l f15777c;
    private com.netease.nimlib.net.b.c.f d;
    private c e;
    private i f;

    private class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f15786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f15787c;
        private c d;

        public a(d dVar, Object obj, c cVar) {
            this.f15786b = dVar;
            this.f15787c = obj;
            this.d = cVar;
        }

        protected void a(d dVar, Object obj, c cVar) {
            if (!g.this.f15775a.b().b()) {
                cVar.a((Throwable) new b("Throwable in ChannelPipeline write", com.netease.nimlib.net.b.e.a.a(g.this.f15775a)));
                return;
            }
            com.netease.nimlib.net.b.c.g gVarF = dVar.f();
            if (gVarF != null) {
                gVarF.a(obj, cVar);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                a(this.f15786b, this.f15787c, this.d);
            } finally {
                this.f15786b = null;
                this.f15787c = null;
                this.d = null;
            }
        }
    }

    public g(com.netease.nimlib.net.b.a.a aVar, com.netease.nimlib.net.b.c.f fVar) {
        this.f15775a = aVar;
        this.d = fVar;
        l lVar = new l(this);
        this.f15777c = lVar;
        this.f15776b.f15774c = lVar;
        this.f15777c.f15773b = this.f15776b;
    }

    private void g() {
        try {
            SelectionKey selectionKeyF = this.f15775a.f();
            if (selectionKeyF.isValid()) {
                int iInterestOps = selectionKeyF.interestOps();
                if ((iInterestOps & 1) == 0) {
                    selectionKeyF.interestOps(iInterestOps | 1);
                }
            }
        } catch (Exception e) {
            this.d.execute(new Runnable() { // from class: com.netease.nimlib.net.b.a.g.4
                @Override // java.lang.Runnable
                public void run() {
                    g.this.f15776b.a(e);
                }
            });
            this.f15775a.e();
        }
    }

    void e() {
        d dVarC = this.f15776b.c();
        if (dVarC != null) {
            ((com.netease.nimlib.net.b.c.d) dVarC.j()).l();
        }
    }

    void f() {
        d dVarC = this.f15776b.c();
        if (dVarC != null) {
            ((com.netease.nimlib.net.b.c.d) dVarC.j()).k();
        }
        i iVar = this.f;
        if (iVar != null) {
            iVar.b();
            this.f = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[PHI: r1
      0x0029: PHI (r1v3 com.netease.nimlib.net.b.a.i) = (r1v2 com.netease.nimlib.net.b.a.i), (r1v9 com.netease.nimlib.net.b.a.i) binds: [B:12:0x0027, B:7:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b() {
        i iVar;
        try {
            this.f15775a.b().f();
            b((Throwable) null);
            if (this.f15775a.b().b()) {
                g();
            }
            iVar = this.f;
        } catch (Throwable th) {
            try {
                b(th);
                iVar = this.f;
                if (iVar != null) {
                }
            } catch (Throwable th2) {
                if (this.f != null) {
                    this.f.b();
                    this.f = null;
                }
                this.e = null;
                throw th2;
            }
        }
        if (iVar != null) {
            iVar.b();
            this.f = null;
        }
        this.e = null;
    }

    public void c() {
        if (this.d.h()) {
            this.f15777c.f().a(new c(this.f15775a));
        } else {
            com.netease.nimlib.net.b.e.a.a(this.d, new Runnable() { // from class: com.netease.nimlib.net.b.a.g.2
                @Override // java.lang.Runnable
                public void run() {
                    g.this.f15777c.f().a(new c(g.this.f15775a));
                }
            });
        }
    }

    public com.netease.nimlib.net.b.c.f d() {
        return this.d;
    }

    public com.netease.nimlib.net.b.a.a a() {
        return this.f15775a;
    }

    public void a(String str, com.netease.nimlib.net.b.c.c cVar) {
        h hVar = new h(this, str, cVar);
        cVar.a(hVar);
        hVar.f15774c = this.f15777c;
        hVar.f15773b = this.f15777c.f15773b;
        this.f15777c.f15773b.f15774c = hVar;
        this.f15777c.f15773b = hVar;
    }

    public c a(final String str, final int i, final SparseArray<Object> sparseArray, final e eVar, final long j) {
        final c cVar = new c(this.f15775a);
        this.d.execute(new Runnable() { // from class: com.netease.nimlib.net.b.a.g.1
            @Override // java.lang.Runnable
            public void run() {
                if (g.this.e != null) {
                    cVar.a((Throwable) new b("Already in connection progress"));
                }
                try {
                    g.this.a((SparseArray<Object>) sparseArray, eVar);
                } catch (Throwable th) {
                    g.this.f15775a.e();
                    cVar.a((Throwable) new b("Throwable in ChannelPipeline connect", th));
                }
                g.this.a(new InetSocketAddress(str, i), cVar, j);
            }
        });
        return cVar;
    }

    public void a(Throwable th) {
        this.f15776b.a(th);
    }

    public c a(Object obj) {
        c cVar = new c(this.f15775a);
        com.netease.nimlib.net.b.e.a.a(this.d, new a(this.f15777c, obj, cVar));
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Throwable th) {
        c cVar = this.e;
        this.e = null;
        if (cVar != null) {
            if (th != null) {
                cVar.a((Throwable) new b("Throwable in ChannelPipeline fulfillConnectFuture", th));
            } else {
                cVar.a((Object) null);
            }
        }
    }

    void a(ByteBuffer byteBuffer) {
        d dVarC = this.f15776b.c();
        if (dVarC != null) {
            ((com.netease.nimlib.net.b.c.d) dVarC.j()).a(byteBuffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SparseArray<Object> sparseArray, e eVar) throws Exception {
        this.f15775a.a(sparseArray);
        eVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SocketAddress socketAddress, c cVar, long j) {
        d dVarD = this.f15777c.d();
        if (dVarD != null) {
            try {
                if (((com.netease.nimlib.net.b.c.g) dVarD.j()).a(socketAddress)) {
                    g();
                    cVar.a((Object) null);
                } else {
                    this.e = cVar;
                    a(j);
                }
            } catch (Exception e) {
                cVar.a((Throwable) new b("Throwable in ChannelPipeline doConnect", e));
            }
        }
    }

    private void a(long j) {
        i iVar = this.f;
        if (iVar != null) {
            iVar.b();
        }
        i iVar2 = new i(SystemClock.elapsedRealtime() + j) { // from class: com.netease.nimlib.net.b.a.g.3
            @Override // java.lang.Runnable
            public void run() {
                if (c()) {
                    return;
                }
                g.this.b(new SocketTimeoutException("connect timeout"));
            }
        };
        this.f = iVar2;
        this.d.a(iVar2);
    }
}
