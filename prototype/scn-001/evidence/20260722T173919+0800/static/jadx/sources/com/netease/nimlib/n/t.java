package com.netease.nimlib.n;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.n.e.j f15648a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final t f15649a = new t();
    }

    public static t a() {
        return a.f15649a;
    }

    private long c() {
        com.netease.nimlib.n.e.j jVar = this.f15648a;
        if (jVar != null) {
            return com.netease.nimlib.n.f.a.a(jVar.b());
        }
        com.netease.nimlib.log.c.b.a.f("UISyncEventManager", " getServerNow syncEventModel51==null ");
        return 0L;
    }

    public boolean b() {
        if (this.f15648a != null) {
            return false;
        }
        try {
            this.f15648a = new com.netease.nimlib.n.e.j();
            boolean zA = com.netease.nimlib.n.f.a.a();
            this.f15648a.b(zA);
            this.f15648a.a(com.netease.nimlib.e.b());
            this.f15648a.b(com.netease.nimlib.biz.i.a().d());
            this.f15648a.a(com.netease.nimlib.n.b.q.K_SYNC_ACTION_5_1);
            this.f15648a.c(com.netease.nimlib.n.f.a.a(zA));
            com.netease.nimlib.log.b.G("UISyncEventManager startTrackEvent51 model = " + this.f15648a.n());
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UISyncEventManager", " startTrackEvent51 Exception", th);
            return false;
        }
    }

    public boolean a(boolean z, int i) {
        String str;
        if (this.f15648a == null) {
            return false;
        }
        Context contextB = com.netease.nimlib.c.b();
        if (contextB != null) {
            str = String.format(Locale.ENGLISH, "stopTrackEvent51 code: %d, isNetAvailable: %s isNetworkConnected: %s", Integer.valueOf(i), Boolean.valueOf(com.netease.nimlib.o.p.b(contextB)), Boolean.valueOf(com.netease.nimlib.network.f.a(contextB)));
        } else {
            str = "stopTrackEvent51 context is null,code = " + i;
        }
        return a(z, str);
    }

    public boolean a(boolean z, String str) {
        com.netease.nimlib.n.e.j jVar = this.f15648a;
        if (jVar == null) {
            return false;
        }
        if (!z) {
            com.netease.nimlib.log.b.G("UISyncEventManager stopTrackEvent51 error," + str);
            this.f15648a = null;
            return false;
        }
        try {
            jVar.c(z);
            this.f15648a.d(str);
            long jC = c();
            this.f15648a.e(jC);
            if (this.f15648a.t() <= 0) {
                this.f15648a.d(jC);
            }
            com.netease.nimlib.log.b.G("UISyncEventManager stopTrackEvent51 model = " + this.f15648a.n());
            com.netease.nimlib.apm.a.a(this.f15648a.p(), (com.netease.nimlib.apm.b.b<? extends com.netease.nimlib.apm.b.a>) this.f15648a);
            this.f15648a = null;
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UISyncEventManager", " stopTrackEvent51 Exception", th);
            return false;
        }
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            com.netease.nimlib.log.b.G("UISyncEventManager receiveEventString = " + jSONObject);
            com.netease.nimlib.n.b.q qVarA = com.netease.nimlib.n.b.q.a(jSONObject.optString(com.umeng.ccg.a.z));
            if (qVarA == null) {
                return;
            }
            long jOptLong = jSONObject.optLong("sync_end_time", -1L);
            long jOptLong2 = jSONObject.optLong("sync_begin_time", -1L);
            if (jOptLong <= 0) {
                if (this.f15648a == null) {
                    com.netease.nimlib.n.e.j jVar = new com.netease.nimlib.n.e.j();
                    this.f15648a = jVar;
                    jVar.b(com.netease.nimlib.n.f.a.a());
                    this.f15648a.a(qVarA);
                    this.f15648a.a(jSONObject.optString("user_id"));
                    this.f15648a.b(jSONObject.optString("trace_id"));
                    if (jOptLong2 > 0) {
                        com.netease.nimlib.n.e.j jVar2 = this.f15648a;
                        jVar2.c(com.netease.nimlib.n.f.a.a(jVar2.b(), jOptLong2));
                        return;
                    } else {
                        this.f15648a.c(c());
                        return;
                    }
                }
                return;
            }
            com.netease.nimlib.n.e.j jVar3 = this.f15648a;
            if (jVar3 == null) {
                return;
            }
            if (jVar3.s() <= 0 && jOptLong2 > 0) {
                com.netease.nimlib.n.e.j jVar4 = this.f15648a;
                jVar4.c(com.netease.nimlib.n.f.a.a(jVar4.b(), jOptLong2));
            }
            com.netease.nimlib.n.e.j jVar5 = this.f15648a;
            jVar5.d(com.netease.nimlib.n.f.a.a(jVar5.b(), jOptLong));
            this.f15648a.e(c());
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("UISyncEventManager", "receiveEventString Exception", th);
        }
    }

    public boolean a(com.netease.nimlib.push.packet.a aVar, int i) {
        com.netease.nimlib.n.b.r rVarA;
        if (this.f15648a == null || aVar == null || (rVarA = com.netease.nimlib.n.b.r.a(aVar.j(), aVar.k())) == null) {
            return false;
        }
        if (rVarA != com.netease.nimlib.n.b.r.K_SYNC_TYPE_4_4 && rVarA != com.netease.nimlib.n.b.r.K_SYNC_TYPE_4_9) {
            return false;
        }
        List listM = this.f15648a.m();
        if (listM == null) {
            listM = new ArrayList();
            this.f15648a.a(listM);
        }
        Iterator it = listM.iterator();
        com.netease.nimlib.n.c.l lVar = null;
        com.netease.nimlib.n.c.l lVar2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.netease.nimlib.n.c.l lVar3 = (com.netease.nimlib.n.c.l) it.next();
            if (lVar3.e() == rVarA.a()) {
                lVar = lVar3;
                break;
            }
            lVar2 = lVar3;
        }
        if (lVar == null) {
            lVar = new com.netease.nimlib.n.c.l();
            lVar.a();
            lVar.a(rVarA);
            lVar.b("[SID " + ((int) aVar.j()) + " , CID " + ((int) aVar.k()) + "]");
            listM.add(lVar);
        }
        com.netease.nimlib.n.c.m mVar = new com.netease.nimlib.n.c.m();
        mVar.a(i);
        mVar.b(a(aVar.q()));
        mVar.c(c());
        if (com.netease.nimlib.o.f.c((Collection) lVar.f())) {
            if (lVar2 == null) {
                mVar.a(this.f15648a.s());
            } else {
                List<com.netease.nimlib.n.c.m> listF = lVar2.f();
                if (com.netease.nimlib.o.f.c((Collection) listF)) {
                    mVar.a(this.f15648a.s());
                } else {
                    mVar.a(listF.get(listF.size() - 1).c());
                }
            }
        }
        com.netease.nimlib.log.b.G("UISyncEventManager addTrackEventItem, syncEventItem = " + mVar);
        lVar.a(mVar);
        com.netease.nimlib.log.b.G("UISyncEventManager addTrackEventItem, currentSyncEventExtension = " + lVar);
        return true;
    }

    private long a(long j) {
        com.netease.nimlib.n.e.j jVar = this.f15648a;
        if (jVar == null) {
            com.netease.nimlib.log.c.b.a.f("UISyncEventManager", " getServerTimestamp syncEventModel51==null ");
            return 0L;
        }
        return com.netease.nimlib.n.f.a.b(jVar.b(), j);
    }
}
