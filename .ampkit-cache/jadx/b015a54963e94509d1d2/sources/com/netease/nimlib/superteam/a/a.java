package com.netease.nimlib.superteam.a;

import com.netease.nimlib.o.f;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.SessionAckInfo;
import com.netease.nimlib.superteam.a.a;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if ((aVar.n() || aVar.r() == 700) && com.netease.nimlib.c.f().sessionReadAck && (aVar instanceof com.netease.nimlib.superteam.b.a)) {
            a((com.netease.nimlib.superteam.b.a) aVar);
        }
    }

    private void a(com.netease.nimlib.superteam.b.a aVar) {
        a(aVar, com.netease.nimlib.o.f.c(aVar.a(), new f.b() { // from class: ml4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return a.a((c) obj);
            }
        }), 200);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SessionAckInfo a(com.netease.nimlib.push.packet.b.c cVar) {
        SessionTypeEnum sessionTypeEnum = SessionTypeEnum.SUPER_TEAM;
        String strC = cVar.c(2);
        long jE = cVar.e(3);
        com.netease.nimlib.session.v.b(strC, sessionTypeEnum, jE);
        return new com.netease.nimlib.session.w(sessionTypeEnum, strC, jE);
    }
}
