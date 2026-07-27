package com.netease.nimlib.v2.a.c;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.netease.nim.highavailable.NativeHighAvailableGetLbsResponseCallback;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.o.o;
import com.netease.nimlib.o.p;
import com.netease.nimlib.o.y;
import com.netease.nimlib.push.h;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncLevel;
import com.netease.nimlib.sdk.v2.auth.model.V2NIMKickedOfflineDetail;
import com.netease.nimlib.v2.a.c;
import com.netease.nimlib.v2.a.c.a.a;
import com.netease.nimlib.v2.a.c.a.c;
import com.netease.nimlib.v2.a.c.b;
import com.netease.nimlib.v2.a.c.b.d;
import com.netease.nimlib.v2.a.e;
import com.netease.nimlib.v2.a.f;
import com.netease.nimlib.v2.g;
import com.netease.nimlib.v2.l.b.q;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class a extends b<e> {
    public a(Context context, b.a<e> aVar) {
        super(context, aVar);
    }

    private synchronized void r() {
        b((e) null);
        l.h(false);
        com.netease.nimlib.v2.d.a().e();
        com.netease.nimlib.v2.b.a().d();
    }

    private synchronized String s() {
        return "loginRetryCount(" + this.m + ") loginRetryCountMax(" + l().f() + ")";
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void b(boolean z) {
        super.b(z);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected Object c() {
        return null;
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected synchronized void c(boolean z) {
        super.c(z);
        if (z) {
            l.h(true);
        } else {
            r();
        }
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected boolean d() {
        return !l.N();
    }

    public synchronized V2NIMDataSyncLevel f() {
        e eVarL = l();
        if (eVarL == null || eVarL.c() == null) {
            return null;
        }
        return eVarL.c().getSyncLevel();
    }

    public String toString() {
        return "V2IMLoginStateMachine{loginInfo=" + l() + ", loginByAPI=" + j() + ", autoLoginByAPI=" + this.j + ", loginRetryReason399=" + this.k + ", loginRetryCount=" + this.m + '}';
    }

    private synchronized void d(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof com.netease.nimlib.push.a.c.b) {
            com.netease.nimlib.biz.c.c.b(aVar.j(), ((com.netease.nimlib.push.a.c.b) aVar).a());
        } else {
            com.netease.nimlib.log.c.b.a.f("V2IMLoginStateMachine", "sendLoginResponseToUI " + aVar);
            h.k().a(a.C0543a.a(new com.netease.nimlib.push.a.b.c().i(), g.a(91, 4)));
        }
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void b() {
        h.k().a(new q());
    }

    private synchronized void b(e eVar) {
        if (eVar == null) {
            com.netease.nimlib.d.b(null);
        } else {
            com.netease.nimlib.d.b(new LoginInfo(eVar.a(), eVar.b()));
        }
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected /* bridge */ /* synthetic */ boolean a(com.netease.nimlib.v2.a.c.b.c cVar, f fVar) {
        return a((com.netease.nimlib.v2.a.c.b.c<e>) cVar, (e) fVar);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected synchronized void a(@NonNull com.netease.nimlib.v2.a.c.b.a<e> aVar, @NonNull com.netease.nimlib.v2.a.c.b.a<e> aVar2, @NonNull com.netease.nimlib.v2.a.c.a.a aVar3) {
        if (aVar == aVar2) {
            return;
        }
        if (aVar3 instanceof c.a) {
            com.netease.nimlib.i.c.b();
        }
        com.netease.nimlib.ipc.e.a(aVar2);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(com.netease.nimlib.v2.a.c.b.a<e> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.b<e> bVar) {
        super.a(aVar, aVar2, bVar);
        com.netease.nimlib.log.c.b.a.d("V2IMLoginStateMachine", "V2LoginStateConnecting " + s());
        com.netease.nimlib.i.c.c();
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(com.netease.nimlib.v2.a.c.b.a<e> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.c<e> cVar) {
        super.a(aVar, aVar2, cVar);
        com.netease.nimlib.log.c.b.a.d("V2IMLoginStateMachine", "V2LoginStateLoggedIn " + s());
        com.netease.nimlib.push.net.lbs.c.a().a(this.e.a());
        com.netease.nimlib.log.c.b.a.b();
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(com.netease.nimlib.v2.a.c.b.a<e> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.e<e> eVar) {
        super.a(aVar, aVar2, eVar);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(com.netease.nimlib.v2.a.c.b.a<e> aVar, com.netease.nimlib.v2.a.c.a.a aVar2, com.netease.nimlib.v2.a.c.b.f<e> fVar) {
        super.a(aVar, aVar2, fVar);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(com.netease.nimlib.v2.a.c.b.d<e> dVar, c.d dVar2) {
        super.a(dVar, dVar2);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(com.netease.nimlib.v2.a.c.b.a<e> aVar, com.netease.nimlib.v2.a.c.b.d<e> dVar, c.b bVar, c.b bVar2) {
        super.a(aVar, dVar, bVar, bVar2);
        d.a aVarA = bVar2.a();
        boolean z = aVar instanceof com.netease.nimlib.v2.a.c.b.b;
        if (z) {
            com.netease.nimlib.i.c.a(aVarA.a());
        } else {
            com.netease.nimlib.i.c.b(aVarA.a());
        }
        boolean zC = p.c(this.f16871a);
        com.netease.nimlib.log.c.b.a.d("V2IMLoginStateMachine", String.format("on connection broken, network connected %s, %s", Boolean.valueOf(zC), bVar.a()));
        if (zC) {
            if (aVarA instanceof d.a.C0582a) {
                com.netease.nimlib.net.trace.a.c().b();
                if (z) {
                    com.netease.nimlib.n.l.a().a(V2NIMErrorCode.V2NIM_ERROR_CODE_CONNECT_FAILED.getCode(), com.netease.nimlib.n.b.e.BROKEN);
                    return;
                } else {
                    com.netease.nimlib.n.l.a().a(V2NIMErrorCode.V2NIM_ERROR_CODE_DISCONNECTED.getCode(), com.netease.nimlib.n.b.e.BROKEN);
                    return;
                }
            }
            if (aVarA instanceof d.a.b) {
                com.netease.nimlib.net.trace.a.c().a();
                com.netease.nimlib.n.l.a().c();
            }
        }
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(com.netease.nimlib.v2.a.c.b.d<e> dVar) {
        super.a((com.netease.nimlib.v2.a.c.b.d) dVar);
        h.k().c();
        if (dVar.e() != null) {
            i.a().a(dVar.e().getCode(), dVar.e().getDesc());
        } else {
            i.a().a(200, "");
        }
        com.netease.nimlib.n.l.a().a(V2NIMErrorCode.V2NIM_ERROR_CODE_DISCONNECTED.getCode(), com.netease.nimlib.n.b.e.CLOSE);
        r();
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected synchronized void a(c.C0581c c0581c) {
        com.netease.nimlib.log.c.b.a.O("SDK on kick out, restart... " + c0581c);
        h.k().c();
        if (c0581c.a() instanceof com.netease.nimlib.v2.l.c.b) {
            com.netease.nimlib.v2.a.b.b bVar = new com.netease.nimlib.v2.a.b.b(((com.netease.nimlib.v2.l.c.b) c0581c.a()).b(), ((com.netease.nimlib.v2.l.c.b) c0581c.a()).c(), ((com.netease.nimlib.v2.l.c.b) c0581c.a()).a(), ((com.netease.nimlib.v2.l.c.b) c0581c.a()).d());
            com.netease.nimlib.i.c.a(bVar);
            com.netease.nimlib.v2.b.a().a(bVar);
        }
        r();
        i.a().k();
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(com.netease.nimlib.v2.a.c.b.d<e> dVar, c.d dVar2, final int i, boolean z) {
        com.netease.nimlib.log.c.b.a.d("V2IMLoginStateMachine", "onEnterLoggedOutByLoginFailedTo399 " + z);
        if (z) {
            com.netease.nimlib.d.a(true);
            com.netease.nimlib.log.c.b.a.d("V2IMLoginStateMachine", String.format("regUpdateResponse for RES_NEED_CHANGE_LBS %s", Boolean.valueOf(this.k)));
            final long jA = y.a();
            final String strD = com.netease.nimlib.c.d();
            com.netease.nimlib.push.net.lbs.c.a().a(new NativeHighAvailableGetLbsResponseCallback() { // from class: com.netease.nimlib.v2.a.c.a.1
                @Override // com.netease.nim.highavailable.NativeHighAvailableGetLbsResponseCallback
                public void onGetLbsResponse(int i2, String str) {
                    com.netease.nimlib.log.c.b.a.d("V2IMLoginStateMachine", String.format("onGetLbsResponse for RES_NEED_CHANGE_LBS %s", Boolean.valueOf(a.this.k)));
                    com.netease.nimlib.d.a(false);
                    a aVar = a.this;
                    if (aVar.k) {
                        Runnable runnable = aVar.l;
                        if (runnable != null) {
                            aVar.f16872b.removeCallbacks(runnable);
                        }
                        a.this.l = new Runnable() { // from class: com.netease.nimlib.v2.a.c.a.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (a.this.l() != null) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    a aVar2 = a.this;
                                    aVar2.k = false;
                                    if (com.netease.nimlib.d.c(i, strD, aVar2.l().a())) {
                                        return;
                                    }
                                    long jA2 = y.a();
                                    com.netease.nimlib.log.c.b.a.d("V2IMLoginStateMachine", String.format("updateLBS cost: %s = %s - %s", Long.valueOf(jA2 - jA), Long.valueOf(jA2), Long.valueOf(jA)));
                                    a aVar3 = a.this;
                                    aVar3.a(aVar3.l(), true, a.this.k());
                                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                    com.netease.nimlib.d.a(i, strD, a.this.l().a());
                                }
                            }
                        };
                        a aVar2 = a.this;
                        aVar2.f16872b.post(aVar2.l);
                    }
                }
            });
            com.netease.nimlib.d.b(i, strD, l().a());
            this.k = true;
            com.netease.nimlib.push.net.lbs.c.a().b(true);
            return;
        }
        com.netease.nimlib.d.a(true);
        com.netease.nimlib.push.net.lbs.c.a().a(new NativeHighAvailableGetLbsResponseCallback() { // from class: com.netease.nimlib.v2.a.c.a.2
            @Override // com.netease.nim.highavailable.NativeHighAvailableGetLbsResponseCallback
            public void onGetLbsResponse(int i2, String str) {
                com.netease.nimlib.d.a(false);
            }
        });
        a(false);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(com.netease.nimlib.v2.a.c.b.d<e> dVar, c.d dVar2, boolean z) {
        super.a(dVar, dVar2, z);
        if (z) {
            d(dVar.f());
        }
        com.netease.nimlib.i.c.a(new com.netease.nimlib.v2.f.a(dVar2.a().r()));
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(boolean z) {
        super.a(z);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected void a(@NonNull com.netease.nimlib.v2.a.c.b.a<e> aVar, com.netease.nimlib.v2.a.c.b.d<e> dVar, d.a aVar2, boolean z) {
        int code;
        super.a(aVar, dVar, aVar2, z);
        if (aVar2 instanceof d.a.b) {
            if (z) {
                i.a().a(V2NIMErrorCode.V2NIM_ERROR_CODE_TIMEOUT.getCode());
                return;
            } else {
                i.a().a(V2NIMErrorCode.V2NIM_ERROR_CODE_PROTOCOL_TIMEOUT.getCode());
                return;
            }
        }
        if (aVar2 instanceof d.a.C0582a) {
            if ((aVar2.a() != null && (aVar2.a().getCause() instanceof SocketTimeoutException)) || (aVar2.a() instanceof SocketTimeoutException)) {
                i.a().a(V2NIMErrorCode.V2NIM_ERROR_CODE_CONNECT_TIMEOUT.getCode());
                return;
            }
            i iVarA = i.a();
            if (aVar instanceof com.netease.nimlib.v2.a.c.b.b) {
                code = V2NIMErrorCode.V2NIM_ERROR_CODE_CONNECT_FAILED.getCode();
            } else {
                code = V2NIMErrorCode.V2NIM_ERROR_CODE_DISCONNECTED.getCode();
            }
            iVarA.a(code);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.netease.nimlib.v2.a.c.b
    public synchronized void a(com.netease.nimlib.push.net.d dVar) {
        super.a(dVar);
        com.netease.nimlib.v2.b.a().a((com.netease.nimlib.v2.a.c.b.a<e>) this.h);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public com.netease.nimlib.v2.a.c a(c.a aVar) {
        return new com.netease.nimlib.v2.a.d(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.netease.nimlib.v2.a.c.b
    public synchronized void a() {
        super.a();
        com.netease.nimlib.v2.b.a().a((com.netease.nimlib.v2.a.c.b.a<e>) this.h);
        b((e) null);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    protected boolean a(a.C0580a<e> c0580a) {
        e eVarA = c0580a.a();
        if (eVarA == null) {
            h.k().a(a.C0543a.a(new com.netease.nimlib.push.a.b.c().i(), V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode()));
            return false;
        }
        boolean zA = super.a((a.C0580a) c0580a);
        if (zA) {
            i.a().a((String) null);
            r();
            b(eVarA);
        }
        return zA;
    }

    protected boolean a(com.netease.nimlib.v2.a.c.b.c<e> cVar, e eVar) {
        com.netease.nimlib.log.c.b.a.d("V2IMLoginStateMachine", String.format("preprocessLoginEvent V2LoginStateLoggedIn: %s %s", l(), eVar));
        i.a().a(V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS.getCode());
        return true;
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(e eVar) {
        boolean zN = (eVar.c() == null || eVar.c().getForceMode() == null || !eVar.c().getForceMode().booleanValue()) ? l.N() : false;
        com.netease.nimlib.v2.b.a().a((V2NIMKickedOfflineDetail) null);
        a(eVar, true, zN, false);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public boolean a(a.C0580a<e> c0580a, long j, boolean z, boolean z2) {
        com.netease.nimlib.log.c.b.a.d("V2IMLoginStateMachine", String.format("login %s %s", c0580a.a(), Boolean.valueOf(c0580a.c())));
        com.netease.nimlib.a.a(m(), com.netease.nimlib.c.d());
        o.c();
        return a(j, z, z2);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public void a(e eVar, boolean z) {
        com.netease.nimlib.n.l.a().b();
        com.netease.nimlib.v2.l.b.p pVar = new com.netease.nimlib.v2.l.b.p();
        Pair<com.netease.nimlib.push.packet.b.c, V2NIMErrorCode> pairA = com.netease.nimlib.v2.a.c.b.b.a(m(), z, eVar);
        Object obj = pairA.first;
        if (obj == null) {
            com.netease.nimlib.push.packet.a aVarI = pVar.i();
            aVarI.a(((V2NIMErrorCode) pairA.second).getCode());
            com.netease.nimlib.push.a.c.d dVar = new com.netease.nimlib.push.a.c.d();
            dVar.a(aVarI);
            h.k().b(dVar);
            return;
        }
        pVar.a((com.netease.nimlib.push.packet.b.c) obj);
        h.k().a(pVar);
    }

    @Override // com.netease.nimlib.v2.a.c.b
    public synchronized boolean a(final long j, boolean z, boolean z2) {
        if (this.e == null) {
            com.netease.nimlib.log.c.b.a.d("V2IMLoginStateMachine", "auth connect, linkClient is null!!");
            return false;
        }
        e eVarL = l();
        if (eVarL == null) {
            com.netease.nimlib.log.c.b.a.d("V2IMLoginStateMachine", "auth connect, linkClient is null!!");
            return false;
        }
        this.e.c();
        com.netease.nimlib.n.l.a().a(new LoginInfo(eVarL.a(), l().b()), z2, true, true);
        com.netease.nimlib.push.net.lbs.c.a().a(new com.netease.nimlib.c.a<com.netease.nimlib.push.net.lbs.b>() { // from class: com.netease.nimlib.v2.a.c.a.3
            @Override // com.netease.nimlib.c.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onCallback(com.netease.nimlib.push.net.lbs.b bVar) {
                StringBuilder sb = new StringBuilder();
                sb.append("connect server ");
                sb.append(bVar);
                sb.append(", rel=");
                sb.append(!com.netease.nimlib.d.e.a());
                com.netease.nimlib.log.c.b.a.O(sb.toString());
                com.netease.nimlib.push.net.d dVar = a.this.e;
                if (dVar != null) {
                    dVar.a(bVar, j);
                }
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.netease.nimlib.v2.a.c.b
    public void a(e eVar, e eVar2) {
        r();
        super.a(eVar, eVar2);
    }
}
