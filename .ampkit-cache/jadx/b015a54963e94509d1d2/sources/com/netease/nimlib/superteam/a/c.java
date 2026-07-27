package com.netease.nimlib.superteam.a;

import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.biz.d.h.b bVar = (com.netease.nimlib.biz.d.h.b) b(aVar);
        if (bVar != null) {
            com.netease.nimlib.session.v.b(bVar.d(), SessionTypeEnum.SUPER_TEAM, bVar.e());
            com.netease.nimlib.log.b.y("super team ack response, sessionId=" + bVar.d() + ", timetag=" + bVar.e());
        }
    }
}
