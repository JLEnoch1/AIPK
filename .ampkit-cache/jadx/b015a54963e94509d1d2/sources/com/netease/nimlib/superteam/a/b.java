package com.netease.nimlib.superteam.a;

import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.biz.c.i {

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SessionTypeEnum f16752a = SessionTypeEnum.SUPER_TEAM;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f16753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f16754c;

        public a(String str, long j) {
            this.f16753b = str;
            this.f16754c = j;
        }

        public String toString() {
            return "SessionAckInfo{sessionType=" + this.f16752a + ", sessionId='" + this.f16753b + "', time=" + this.f16754c + '}';
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof com.netease.nimlib.superteam.b.b) {
            a((com.netease.nimlib.superteam.b.b) aVar);
        } else if (aVar instanceof com.netease.nimlib.superteam.b.w) {
            a((com.netease.nimlib.superteam.b.w) aVar);
        }
    }

    private void a(com.netease.nimlib.superteam.b.b bVar) {
        String strA = bVar.a();
        long jB = bVar.b();
        a aVar = new a(strA, jB);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(aVar);
        a(arrayList);
        com.netease.nimlib.log.b.y("onOnlineSyncSessionAckNotify, sessionId=" + strA + ",time=" + jB);
    }

    private void a(com.netease.nimlib.superteam.b.w wVar) {
        long jB = wVar.b();
        com.netease.nimlib.log.b.y("onLoginSyncSuperTeamSession syncTimeTag=" + jB);
        Map<String, Long> mapA = wVar.a();
        ArrayList arrayList = new ArrayList(mapA.size());
        for (Map.Entry<String, Long> entry : mapA.entrySet()) {
            arrayList.add(new a(entry.getKey(), entry.getValue().longValue()));
        }
        a(arrayList);
        com.netease.nimlib.biz.l.f(jB);
    }

    private void a(List<a> list) {
        for (a aVar : list) {
            com.netease.nimlib.log.b.y("onSuperTeamSessionAck" + aVar.toString());
            if (com.netease.nimlib.session.v.a(aVar.f16753b, aVar.f16752a, aVar.f16754c)) {
                com.netease.nimlib.session.v.c(aVar.f16753b, aVar.f16752a);
            }
        }
    }
}
