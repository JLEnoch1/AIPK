package com.netease.nimlib.biz.c;

import android.os.Handler;
import com.netease.nimlib.biz.e.a;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f14395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.c.b.b f14396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f14397c;

    public static class a extends com.netease.nimlib.biz.e.a {
        @Override // com.netease.nimlib.biz.e.a
        public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
            return null;
        }
    }

    public b(e eVar, com.netease.nimlib.c.b.b bVar, h hVar) {
        this.f14396b = bVar;
        this.f14397c = hVar;
        this.f14395a = eVar;
    }

    private void b(com.netease.nimlib.push.packet.a aVar, com.netease.nimlib.push.packet.c.f fVar, int i) {
        c(aVar, fVar, i);
    }

    private void c(com.netease.nimlib.push.packet.a aVar, com.netease.nimlib.push.packet.c.f fVar, int i) {
        com.netease.nimlib.push.packet.c.f fVarA;
        com.netease.nimlib.biz.e.a aVarA = a(aVar, fVar);
        if (aVarA == null) {
            return;
        }
        aVarA.a(aVar);
        aVarA.a(i);
        boolean z = true;
        boolean z2 = !aVarA.k() || fVar == null;
        com.netease.nimlib.push.packet.a aVar2 = null;
        if (z2) {
            z = z2;
            fVarA = null;
        } else {
            try {
                fVarA = aVarA.a(fVar);
                z = fVarA != null;
                if (z) {
                    try {
                        com.netease.nimlib.push.packet.a aVar3 = new com.netease.nimlib.push.packet.a();
                        try {
                            aVar3.a(aVar.c());
                            fVarA.a(aVar3);
                            aVar2 = aVar3;
                        } catch (Throwable th) {
                            th = th;
                            aVar2 = aVar3;
                            th.printStackTrace();
                            z = z2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fVarA = null;
            }
        }
        if (z) {
            if (z) {
                aVar2.a(aVar.p());
                aVar2.a(aVar.q());
                a(aVar2, fVarA, i);
            }
            com.netease.nimlib.log.c.b.a.d("core", "handle packet: " + aVar);
            b(aVarA);
        }
    }

    public void a(a.C0543a c0543a) {
        b(c0543a.f14604a, c0543a.f14605b, c0543a.f14606c);
    }

    protected boolean a(com.netease.nimlib.biz.e.a aVar) {
        return false;
    }

    private void b(final com.netease.nimlib.biz.e.a aVar) {
        try {
            Runnable runnable = new Runnable() { // from class: gs4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21641a.c(aVar);
                }
            };
            if (a(aVar)) {
                a().post(runnable);
            } else {
                aVar.b(this.f14396b.d());
                this.f14396b.a(runnable, this.f14395a.b(aVar.j()).intValue());
            }
        } catch (Throwable th) {
            th.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("core", "process response exception: " + th + " on packet: " + aVar.j(), th);
        }
    }

    protected void a(com.netease.nimlib.push.packet.a aVar, com.netease.nimlib.push.packet.c.f fVar, int i) {
        c(aVar, fVar, i);
    }

    protected com.netease.nimlib.biz.e.a a(com.netease.nimlib.push.packet.a aVar, com.netease.nimlib.push.packet.c.f fVar) {
        com.netease.nimlib.biz.e.a aVarD = this.f14395a.d(aVar);
        return aVarD == null ? new a() : aVarD;
    }

    private Handler a() {
        return com.netease.nimlib.c.b.a.a(com.netease.nimlib.c.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.biz.c.a aVarC = this.f14395a.c(aVar.j());
        try {
            h hVar = this.f14397c;
            if (hVar != null) {
                hVar.a(aVar);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("core", "onPreProcess response exception: " + th + " on packet: " + aVar.j(), th);
        }
        if (aVarC != null) {
            try {
                com.netease.nimlib.log.c.b.a.N("handler response " + aVar.j());
                aVarC.a(aVar);
            } catch (Throwable th2) {
                th2.printStackTrace();
                com.netease.nimlib.log.c.b.a.d("core", "process response exception: " + th2 + " on packet: " + aVar.j(), th2);
            }
        }
        try {
            h hVar2 = this.f14397c;
            if (hVar2 != null) {
                hVar2.b(aVar);
            }
        } catch (Throwable th3) {
            com.netease.nimlib.log.c.b.a.d("core", "onProcessed response exception: " + th3 + " on packet: " + aVar.j(), th3);
        }
    }
}
