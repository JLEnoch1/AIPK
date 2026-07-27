package com.netease.nimlib.v2.chatroom.e;

import android.os.SystemClock;
import com.netease.nimlib.biz.d.d.c;
import com.netease.nimlib.biz.e.d.b;
import com.netease.nimlib.e;
import com.netease.nimlib.o.v;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.netease.nimlib.biz.g.a f16991a = new com.netease.nimlib.biz.g.a(2, 30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.v2.chatroom.p.a f16992b;

    public a(com.netease.nimlib.v2.chatroom.p.a aVar) {
        this.f16992b = aVar;
    }

    public void a(com.netease.nimlib.v2.chatroom.a aVar) {
        if (e.r()) {
            long jA = this.f16992b.a();
            com.netease.nimlib.log.c.b.a.c("V2ChatroomGrayConfigManager", "app gray config expiration = " + jA + "，elapsedRealtime = " + SystemClock.elapsedRealtime());
            if (jA >= SystemClock.elapsedRealtime()) {
                com.netease.nimlib.log.c.b.a.d("V2ChatroomGrayConfigManager", "[SID 6,CID 27] app gray in ttl");
                if (a()) {
                    com.netease.nimlib.log.c.b.a.d("V2ChatroomGrayConfigManager", "[SID 6,CID 27] app gray mix store enable");
                    return;
                } else {
                    com.netease.nimlib.log.c.b.a.d("V2ChatroomGrayConfigManager", "[SID 6,CID 27] app gray mix store disable");
                    return;
                }
            }
            String strA = v.a();
            String strB = v.b();
            c cVar = new c(strA, strB);
            com.netease.nimlib.log.c.b.a.d("V2ChatroomGrayConfigManager", "[SID 6,CID 27] app gray out ttl,phoneModel = " + strA + ", versionRelease = " + strB);
            aVar.a(new com.netease.nimlib.biz.g.c(cVar, f16991a) { // from class: com.netease.nimlib.v2.chatroom.e.a.1
                @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                public void a(com.netease.nimlib.biz.e.a aVar2) {
                    if (!aVar2.n()) {
                        com.netease.nimlib.log.c.b.a.d("V2ChatroomGrayConfigManager", "[SID 6,CID 27] request failed, error code = " + aVar2.r());
                        return;
                    }
                    b bVar = (b) aVar2;
                    a.this.f16992b.a(SystemClock.elapsedRealtime() + (bVar.c() * 1000));
                    a.this.f16992b.a(bVar.a());
                    a.this.f16992b.b(bVar.b());
                    com.netease.nimlib.log.c.b.a.d("V2ChatroomGrayConfigManager", "[SID 6,CID 27] request success");
                    com.netease.nimlib.log.c.b.a.c("V2ChatroomGrayConfigManager", "[SID 6,CID 27] ttl = " + bVar.c());
                    com.netease.nimlib.log.c.b.a.c("V2ChatroomGrayConfigManager", "[SID 6,CID 27] mixStoreEnable = " + bVar.a());
                    com.netease.nimlib.log.c.b.a.c("V2ChatroomGrayConfigManager", "[SID 6,CID 27] growDeviceEnable = " + bVar.d());
                    com.netease.nimlib.log.c.b.a.c("V2ChatroomGrayConfigManager", "[SID 6,CID 27] abtestIntervalFlag = " + bVar.b());
                    if (e.r() && bVar.a()) {
                        com.netease.nimlib.log.c.b.a.d("V2ChatroomGrayConfigManager", "[SID 6,CID 27] app gray mix store enable");
                    } else {
                        com.netease.nimlib.log.c.b.a.d("V2ChatroomGrayConfigManager", "[SID 6,CID 27] app gray mix store disable");
                    }
                }
            });
        }
    }

    public boolean a() {
        boolean zB = this.f16992b.b();
        boolean zR = e.r();
        boolean z = zB && zR;
        com.netease.nimlib.log.c.b.a.d("V2ChatroomGrayConfigManager", "current mix store enable = " + zB + ",enableFcs option = " + zR);
        return z;
    }
}
