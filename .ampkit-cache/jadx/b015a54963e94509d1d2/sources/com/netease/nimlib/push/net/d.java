package com.netease.nimlib.push.net;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.netease.nimlib.biz.d.a;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.n.b.s;
import com.netease.nimlib.n.j;
import com.netease.nimlib.n.l;
import com.netease.nimlib.net.b.a.c;
import com.netease.nimlib.net.b.a.f;
import com.netease.nimlib.net.b.a.g;
import com.netease.nimlib.o.p;
import com.netease.nimlib.o.u;
import com.netease.nimlib.push.net.d;
import com.netease.nimlib.push.net.e;
import java.net.SocketException;
import java.nio.channels.UnresolvedAddressException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f15987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f15988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15989c;
    private String d;
    private AtomicInteger e;
    private com.netease.nimlib.net.b.a.a f;
    private com.netease.nimlib.net.b.a.c g;
    private e h;
    private com.netease.nimlib.net.b.a i;
    private com.netease.nimlib.push.net.b j;
    private com.netease.nimlib.push.net.lbs.b k;
    private boolean l;
    private long m;
    private f n;

    /* JADX INFO: renamed from: com.netease.nimlib.push.net.d$8, reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16000a;

        static {
            int[] iArr = new int[b.values().length];
            f16000a = iArr;
            try {
                iArr[b.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16000a[b.ROOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16000a[b.QCHAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface a {
        void a();

        void a(int i, Throwable th);

        void a(a.C0543a c0543a);

        void b();
    }

    public enum b {
        MAIN,
        ROOM,
        QCHAT
    }

    public d(a aVar, String str) {
        this(aVar, b.MAIN, "", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        f();
        this.i = new com.netease.nimlib.net.b.a();
        if (com.netease.nimlib.c.n()) {
            this.i.a(30000L);
        } else {
            this.i.a(com.netease.nimlib.c.h().b());
        }
        this.i.a(1, Boolean.TRUE).a(4098, 65536).a(new com.netease.nimlib.net.b.a.e() { // from class: com.netease.nimlib.push.net.d.7
            @Override // com.netease.nimlib.net.b.a.e
            public void a(g gVar) {
                gVar.a("decoder", new com.netease.nimlib.push.net.b.a(d.this.h));
                gVar.a("encoder", new com.netease.nimlib.push.net.b.b(d.this.h));
                gVar.a("handler", d.this.h());
            }
        });
    }

    public d(a aVar, final b bVar, String str, String str2) {
        this.d = null;
        this.e = new AtomicInteger(0);
        this.k = null;
        this.n = new f() { // from class: com.netease.nimlib.push.net.d.2
            @Override // com.netease.nimlib.net.b.a.f
            public void onComplete(com.netease.nimlib.net.b.a.c cVar) {
                d.this.a(cVar);
            }
        };
        this.f15987a = aVar;
        this.f15988b = bVar;
        this.f15989c = str;
        this.d = str2;
        k();
        int i = AnonymousClass8.f16000a[bVar.ordinal()];
        if (i == 1) {
            this.j = new com.netease.nimlib.push.net.a() { // from class: com.netease.nimlib.push.net.d.3
                @Override // com.netease.nimlib.push.net.b
                protected void e() {
                    d.this.a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.push.a.b.b());
                }

                @Override // com.netease.nimlib.push.net.b
                protected void f() {
                    d.a("MAIN keep alive on timeout", bVar);
                    d.this.b(false, "Heartbeat-discovered link failure");
                    d.this.a(new Throwable("MAIN KeepAlive onTimeout"));
                }
            };
            return;
        }
        if (i == 2) {
            this.j = new c() { // from class: com.netease.nimlib.push.net.d.4
                @Override // com.netease.nimlib.push.net.b
                protected void e() {
                    d.this.a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.push.a.b.b());
                }

                @Override // com.netease.nimlib.push.net.b
                protected void f() {
                    d.a("ROOM keep alive on timeout", bVar);
                    d.this.b(false, "Heartbeat-discovered link failure");
                    d.this.a(new Throwable("ROOM KeepAlive onTimeout"));
                }
            };
        } else if (i != 3) {
            a(String.format("LinkClient error LinkType:%s ExtraInfo:%s", bVar, str), bVar);
        } else {
            this.j = new c() { // from class: com.netease.nimlib.push.net.d.5
                @Override // com.netease.nimlib.push.net.b
                protected void e() {
                    d.this.a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.push.a.b.b());
                }

                @Override // com.netease.nimlib.push.net.b
                protected void f() {
                    d.a("QCHAT keep alive on timeout", bVar);
                    d.this.b(false, "Heartbeat-discovered link failure");
                    d.this.a(new Throwable("QCHAT KeepAlive onTimeout"));
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.netease.nimlib.net.b.c.e h() {
        return new com.netease.nimlib.net.b.c.e() { // from class: com.netease.nimlib.push.net.d.1
            @Override // com.netease.nimlib.net.b.c.b, com.netease.nimlib.net.b.c.c
            @SuppressLint({"DefaultLocale"})
            public void a(Throwable th) {
                boolean z;
                if (this.f15798a.i() != d.this.f && d.this.f != null) {
                    com.netease.nimlib.log.c.b.a.c("net", "on link channel exception, but not current one, cause: " + th);
                    return;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime() - d.this.m;
                Context contextB = com.netease.nimlib.c.b();
                String str = contextB != null ? String.format("network exception caught: %s isNetAvailable: %s isNetworkConnected: %s isAppForeground: %s", th, Boolean.valueOf(p.b(contextB)), Boolean.valueOf(com.netease.nimlib.network.f.a(contextB)), Boolean.valueOf(d.this.l)) : String.format("network exception caught: %s context is null", th);
                if (th instanceof UnresolvedAddressException) {
                    str = u.a(th.getStackTrace()) ? String.format("%s StackTrace: regular", str) : String.format("%s StackTrace: %s", str, u.b(th.getStackTrace()));
                }
                com.netease.nimlib.log.c.b.a.d("LinkClient", str, th);
                th.printStackTrace();
                if (!str.contains("java.net.SocketException: Software caused connection abort") || (d.this.l && jElapsedRealtime >= 100)) {
                    z = true;
                } else {
                    com.netease.nimlib.log.c.b.a.d("LinkClient", "in background or back to foreground 100ms, not report exception");
                    z = false;
                }
                d.this.a(false, z, str);
                if ((th instanceof SocketException) || (th instanceof UnresolvedAddressException)) {
                    d.a(String.format("on link channel throw socket exception %s, on disconnected", th), d.this.f15988b);
                    d.this.b(false, str);
                    d.this.a(th);
                } else if ((th instanceof com.netease.nimlib.net.b.b.b) && (th.getCause() instanceof com.netease.nimlib.push.packet.c.g)) {
                    d.a(String.format("on link channel throw unpack exception %s, on disconnected and setup netty", th), d.this.f15988b);
                    d.this.b(false, str);
                    d.this.a(th);
                    d.this.k();
                }
            }

            @Override // com.netease.nimlib.net.b.c.e, com.netease.nimlib.net.b.c.d
            public void k() {
                if (d.this.f == null || d.this.f != this.f15798a.i()) {
                    d.a("on link channel inactive, mChannel = " + d.this.f, d.this.f15988b);
                    return;
                }
                d.a("on link channel inactive, on disconnected", d.this.f15988b);
                d.this.a(false, "on link channel inactive, on disconnected");
                d.this.b(false, "on link channel inactive, on disconnected");
                d.this.a(new Throwable("InoutBoundHandler channelInactive"));
            }

            @Override // com.netease.nimlib.net.b.c.e, com.netease.nimlib.net.b.c.d
            public void a(Object obj) {
                if (d.this.f != null && d.this.f == this.f15798a.i()) {
                    if (obj instanceof a.C0543a) {
                        a.C0543a c0543a = (a.C0543a) obj;
                        if (c0543a.f14604a.j() == 6 && c0543a.f14604a.k() == 23) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            Log.e("LinkClient", String.format("channelRead %s %s", Short.valueOf(c0543a.f14604a.l()), Long.valueOf(jElapsedRealtime)));
                            com.netease.nimlib.m.e.b(c0543a.f14604a.l(), jElapsedRealtime);
                        }
                        d.this.a(c0543a);
                        d.this.j.a(false);
                        return;
                    }
                    return;
                }
                d.a("on link channel read after disconnected, mChannel = " + d.this.f, d.this.f15988b);
            }

            @Override // com.netease.nimlib.net.b.c.b, com.netease.nimlib.net.b.c.g
            public void a(Object obj, com.netease.nimlib.net.b.a.c cVar) {
                super.a(obj, cVar);
                d.this.j.a(true);
            }
        };
    }

    private int i() {
        com.netease.nimlib.net.b.a.a aVar = this.f;
        com.netease.nimlib.net.b.a.c cVar = this.g;
        synchronized (this) {
            this.f = null;
            this.g = null;
        }
        if (cVar != null) {
            cVar.b(this.n);
            cVar.f();
        }
        if (aVar != null) {
            aVar.e();
        }
        int andSet = this.e.getAndSet(0);
        if (andSet == 1) {
            a("on link channel unreachable", this.f15988b);
            this.f15987a.b();
        }
        this.j.d();
        com.netease.nimlib.log.c.b.a.d("linkClient", "do disconnect from " + andSet);
        return andSet;
    }

    private void j() {
        a aVar = this.f15987a;
        if (aVar != null) {
            aVar.a(2, null);
        }
    }

    public String b() {
        com.netease.nimlib.push.net.lbs.b bVar = this.k;
        return bVar != null ? bVar.toString() : "";
    }

    public void c() {
        if (this.e.get() != 0) {
            b(true, "");
            i();
        }
    }

    public boolean d() {
        return this.e.get() == 2 || this.e.get() == 3;
    }

    public void e() {
        if (d()) {
            this.j.h();
        }
    }

    public void f() {
        com.netease.nimlib.net.b.a aVar = this.i;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void g() {
        a(new Throwable("LinkClient mockOnDisconnect"));
    }

    private void b(com.netease.nimlib.push.net.lbs.b bVar, long j) {
        b(bVar);
        this.k = bVar;
        if (this.h == null) {
            this.h = new e(com.netease.nimlib.c.b(), this.f15988b, this.d, new e.b() { // from class: com.netease.nimlib.push.net.d.6
                @Override // com.netease.nimlib.push.net.e.b
                public void a(a.C0542a c0542a, boolean z) {
                    d.this.e.compareAndSet(2, 3);
                    if (!z) {
                        d.this.j.a();
                        return;
                    }
                    a.C0543a c0543aA = a.C0543a.a(c0542a.f14429a, 201);
                    if (c0543aA == null || d.this.f15987a == null) {
                        return;
                    }
                    d.this.a(c0543aA, "need update public key");
                    d.this.f15987a.a(c0543aA);
                }

                @Override // com.netease.nimlib.push.net.e.b
                public void a() {
                    if (d.this.f15987a != null) {
                        d.this.f15987a.a();
                    }
                    d.this.a(false, "link Low version");
                    d.this.b(false, "link Low version");
                    d.this.a((Throwable) new Exception("PackagePacker onFail"));
                }
            });
        }
        this.h.a(bVar);
        this.h.a();
        if (j > 0) {
            try {
                this.i.a(j);
            } catch (Exception e) {
                e.printStackTrace();
                String str = "connect link address failed: " + e;
                a(false, str);
                a(str, this.f15988b);
                a((Throwable) e);
                if (e instanceof com.netease.nimlib.net.b.a.b) {
                    a("connect server failed, e=ChannelException " + e.getMessage(), this.f15988b);
                    return;
                }
                return;
            }
        }
        com.netease.nimlib.net.b.a.c cVarA = this.i.a(bVar.f16022b, bVar.f16023c);
        synchronized (this) {
            this.g = cVarA;
        }
        cVarA.a(this.n);
    }

    private void c(com.netease.nimlib.push.net.lbs.b bVar) {
        if (bVar == null || !bVar.a()) {
            return;
        }
        com.netease.nimlib.n.e.b(bVar, com.netease.nimlib.n.b.g.LINK);
    }

    public void a(boolean z) {
        this.l = z;
        if (z) {
            this.m = SystemClock.elapsedRealtime();
        }
        com.netease.nimlib.log.c.b.a.d("LinkClient", "setAppForeground " + z + " appForegroundTime: " + this.m);
    }

    public com.netease.nimlib.push.net.lbs.b a() {
        return this.k;
    }

    public boolean a(com.netease.nimlib.push.net.lbs.b bVar) {
        return a(bVar, 0L);
    }

    public boolean a(com.netease.nimlib.push.net.lbs.b bVar, long j) {
        if (!this.e.compareAndSet(0, 1)) {
            return false;
        }
        b(bVar, j);
        return true;
    }

    public boolean a(com.netease.nimlib.biz.d.a aVar) {
        if (!d()) {
            return false;
        }
        a((Object) aVar);
        return true;
    }

    public boolean a(com.netease.nimlib.ipc.a.d dVar) {
        if (!d()) {
            com.netease.nimlib.log.c.b.a.d("LinkClient", "sendPacket not connected");
            return false;
        }
        a((Object) dVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a.C0543a c0543a, String str) {
        b(c0543a);
        com.netease.nimlib.push.packet.a aVar = c0543a.f14604a;
        if (aVar == null) {
            return;
        }
        int iM = aVar.m();
        com.netease.nimlib.n.e.a(this.k, s.kConnect, iM, str, iM == 200);
    }

    public void a(boolean z, String str) {
        if (this.f15988b == b.MAIN) {
            if (z) {
                l.a().b(j.a().a(this.k, this.f15988b));
            } else {
                l.a().b(j.a().a(str, this.k, this.f15988b));
            }
        }
        com.netease.nimlib.n.e.a(this.k, s.kConnect, 0, str, z);
    }

    private void b(com.netease.nimlib.push.net.lbs.b bVar) {
        if (bVar.a()) {
            j.a().b(this.f15988b);
            com.netease.nimlib.n.e.a(bVar, com.netease.nimlib.n.b.g.LINK);
        }
    }

    public void b(boolean z, String str) {
        com.netease.nimlib.n.e.a(this.k, 0, str, z);
    }

    private void b(a.C0543a c0543a) {
        if (this.f15988b != b.MAIN) {
            return;
        }
        try {
            com.netease.nimlib.push.packet.a aVar = c0543a.f14604a;
            if (aVar.j() == 2 && aVar.k() == 2) {
                l.a().a(aVar);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(boolean z, boolean z2, String str) {
        com.netease.nimlib.log.c.b.a.d("LinkClient", "stopTrackConnectEvent isSuccess: " + z + " reportException: " + z2 + " description: " + str);
        if (this.f15988b == b.MAIN) {
            if (z) {
                l.a().b(j.a().a(this.k, this.f15988b));
            } else {
                l.a().b(j.a().a(str, this.k, this.f15988b));
            }
        }
        if (z2) {
            com.netease.nimlib.n.e.a(this.k, s.kConnect, 0, str, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.netease.nimlib.net.b.a.c cVar) {
        String str;
        String str2;
        synchronized (this) {
            this.g = null;
        }
        int i = cVar.d() ? 2 : 0;
        Throwable thB = cVar.b();
        StringBuilder sb = new StringBuilder();
        sb.append("on connect completed, state=");
        if (cVar.d()) {
            str = "CONNECTED";
        } else {
            str = "DISCONNECTED,cause = " + thB;
        }
        sb.append(str);
        a(sb.toString(), this.f15988b);
        if (this.e.get() != 1) {
            if (i == 2) {
                cVar.a().e();
                return;
            }
            return;
        }
        if (i == 2) {
            this.e.set(i);
            synchronized (this) {
                this.f = cVar.a();
            }
            a(true, (String) null);
            c(this.k);
            j();
            return;
        }
        if (thB != null) {
            str2 = "link connect failed,cause = " + thB;
            com.netease.nimlib.log.c.b.a.d("LinkClient", "link connect failed", thB);
        } else {
            str2 = "link connect failed,cause = null";
        }
        a(false, str2);
        a(cVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Throwable th) {
        com.netease.nimlib.log.c.b.a.d("LinkClient", String.format("onDisconnect %s", th));
        int i = i();
        a aVar = this.f15987a;
        if (aVar == null || i == 0) {
            return;
        }
        aVar.a(0, th);
    }

    private void a(Object obj) {
        com.netease.nimlib.net.b.a.a aVar = this.f;
        if (aVar == null) {
            return;
        }
        if (obj instanceof com.netease.nimlib.push.a.b.b) {
            com.netease.nimlib.m.e.a(false);
        }
        if (obj instanceof com.netease.nimlib.ipc.a.d) {
            com.netease.nimlib.push.packet.a aVarB = ((com.netease.nimlib.ipc.a.d) obj).b();
            if (aVarB.j() == 6 && aVarB.k() == 23) {
                final short sL = aVarB.l();
                Log.e("LinkClient", String.format("writeRequest %s %s", Short.valueOf(sL), Long.valueOf(SystemClock.elapsedRealtime())));
                aVar.a(obj).a(new f() { // from class: e05
                    @Override // com.netease.nimlib.net.b.a.f
                    public final void onComplete(c cVar) {
                        d.a(sL, cVar);
                    }
                });
                return;
            }
        }
        aVar.a(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(short s, com.netease.nimlib.net.b.a.c cVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Log.e("LinkClient", String.format("writeRequest %s %s isCanceled: %s  isDone: %s isSuccess: %s", Short.valueOf(s), Long.valueOf(jElapsedRealtime), Boolean.valueOf(cVar.e()), Boolean.valueOf(cVar.c()), Boolean.valueOf(cVar.d())));
        com.netease.nimlib.m.e.a(s, jElapsedRealtime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a.C0543a c0543a) {
        b(c0543a);
        a aVar = this.f15987a;
        if (aVar != null) {
            aVar.a(c0543a);
        }
    }

    public static void a(String str, b bVar) {
        int i = AnonymousClass8.f16000a[bVar.ordinal()];
        if (i == 2) {
            com.netease.nimlib.log.b.g(str);
        } else if (i != 3) {
            com.netease.nimlib.log.c.b.a.O(str);
        } else {
            com.netease.nimlib.log.b.h(str);
        }
    }
}
